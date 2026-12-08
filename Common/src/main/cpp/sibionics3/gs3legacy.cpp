/*      This file is part of Juggluco, an Android app to receive and display         */
/*      glucose values from Freestyle Libre 2, Libre 3, Dexcom G7/ONE+,              */
/*      Sibionics GS1Sb and Accu-Chek SmartGuide sensors.                            */
/*                                                                                   */
/*      Copyright (C) 2021 Jaap Korthals Altes <jaapkorthalsaltes@gmail.com>         */
/*                                                                                   */
/*      Juggluco is free software: you can redistribute it and/or modify             */
/*      it under the terms of the GNU General Public License as published            */
/*      by the Free Software Foundation, either version 3 of the License, or         */
/*      (at your option) any later version.                                          */
/*                                                                                   */
/*      Juggluco is distributed in the hope that it will be useful, but              */
/*      WITHOUT ANY WARRANTY; without even the implied warranty of                   */
/*      MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.                         */
/*      See the GNU General Public License for more details.                         */
/*                                                                                   */
/*      You should have received a copy of the GNU General Public License            */
/*      along with Juggluco. If not, see <https://www.gnu.org/licenses/>.            */
/*                                                                                   */
/*      GS3 legacy RC4 authentication and the account-id digest.                     */

#ifdef SIBIONICS
#include <cstdint>
#include <cstring>
#include <ctime>
#include <vector>

// extern: a plain const array at namespace scope would have internal linkage.
extern const uint8_t rc4key[16]{0x01, 0x38, 0x0b, 0x9a, 0x00, 0x5b, 0x02, 0x5d,
                                0xcd, 0x9e, 0xc3, 0x99, 0x09, 0x37, 0xaa, 0xe8};

void Rc4XorWithKey(const uint8_t *key, uint32_t key_len, int skip_count,
                   const uint8_t *input, uint8_t *output, uint32_t out_len) {
  uint8_t S[256];
  for (int i = 0; i < 256; i++)
    S[i] = static_cast<uint8_t>(i);
  uint32_t j = 0;
  for (uint32_t i = 0; i < 256; i++) {
    j = (j + S[i] + key[i % key_len]) & 0xFF;
    const uint8_t tmp = S[i];
    S[i] = S[j];
    S[j] = tmp;
  }
  uint32_t si = 0, sj = 0;
  for (int k = 0; k < skip_count; k++) {
    si = (si + 1) & 0xFF;
    const uint8_t a = S[si];
    sj = (sj + a) & 0xFF;
    const uint8_t b = S[sj];
    S[si] = b;
    S[sj] = a;
  }
  for (uint32_t k = 0; k < out_len; k++) {
    si = (si + 1) & 0xFF;
    const uint8_t a = S[si];
    sj = (sj + a) & 0xFF;
    const uint8_t b = S[sj];
    S[si] = b;
    S[sj] = a;
    output[k] = S[(a + b) & 0xFF] ^ input[k];
  }
}

static const uint8_t *gs3RegistrationKey(int subtype) {
  static constexpr const char *keys[]{
      "THE544U0TYITE461", // com.sisensing.sijoy
      "LQSS54U0RURUA99J", // com.sisensing.rusibionics
      "GKSHGDU0TYA456G4", // com.sisensing.sisensingcgm
      "GKSHGDU0TYA456G4", // com.sisensing.eco
      "THE544U0TYITE461", // com.sisensing.gs3
      "GKSHGDU0TYA456G4", // com.sibionics.gstoc
  };
  if (subtype < 0 || subtype >= static_cast<int>(sizeof(keys) / sizeof(keys[0])))
    subtype = 4;
  return reinterpret_cast<const uint8_t *>(keys[subtype]);
}

int64_t v120_apply_authentication(int sisubtype, const uint8_t *deviceName,
                                 uint8_t *dest_buf, uint16_t dest_size) {
  if (!dest_buf || !deviceName || dest_size < 26)
    return -2;
  uint8_t buf[26];
  buf[0] = 0x19;
  buf[1] = 0x01;
  buf[2] = 0;
  memcpy(&buf[3], deviceName, 6);
  memcpy(&buf[9], gs3RegistrationKey(sisubtype), 16);
  uint8_t sum = 0;
  for (int i = 0; i < 25; i++)
    sum = static_cast<uint8_t>(sum + buf[i]);
  buf[25] = static_cast<uint8_t>(0 - sum);
  Rc4XorWithKey(rc4key, 16, 0, buf, dest_buf, 26);
  return 26;
}

struct SecPayload {
  uint16_t magic;
  union {
    uint32_t time;
    uint8_t tb[4];
  };
  uint8_t checksum;
} __attribute__((packed));

int v120_isec_update(bool encrypt, uint32_t timesec, uint8_t *output, uint16_t maxoutput) {
  if (!output || maxoutput <= 6)
    return -2;
  SecPayload payload{.magic = 0x0306, .time = timesec};
  payload.checksum = static_cast<uint8_t>(
      -9 - (payload.tb[0] + payload.tb[1] + payload.tb[2] + payload.tb[3]));
  if (encrypt)
    Rc4XorWithKey(rc4key, 0x10, 0, reinterpret_cast<uint8_t *>(&payload), output, 7);
  else
    memcpy(output, &payload, 7);
  return 7;
}

void getSItimecmd(std::vector<uint8_t> &vect) {
  constexpr int maxcmd = 7;
  vect.resize(maxcmd);
  v120_isec_update(true, static_cast<uint32_t>(time(nullptr)), vect.data(), maxcmd);
}

namespace {
constexpr uint32_t md5rol(uint32_t x, uint32_t n) {
  return (x << n) | (x >> (32 - n));
}
void md5block(uint32_t state[4], const uint8_t block[64]) {
  static constexpr uint32_t K[64] = {
      0xd76aa478, 0xe8c7b756, 0x242070db, 0xc1bdceee, 0xf57c0faf, 0x4787c62a,
      0xa8304613, 0xfd469501, 0x698098d8, 0x8b44f7af, 0xffff5bb1, 0x895cd7be,
      0x6b901122, 0xfd987193, 0xa679438e, 0x49b40821, 0xf61e2562, 0xc040b340,
      0x265e5a51, 0xe9b6c7aa, 0xd62f105d, 0x02441453, 0xd8a1e681, 0xe7d3fbc8,
      0x21e1cde6, 0xc33707d6, 0xf4d50d87, 0x455a14ed, 0xa9e3e905, 0xfcefa3f8,
      0x676f02d9, 0x8d2a4c8a, 0xfffa3942, 0x8771f681, 0x6d9d6122, 0xfde5380c,
      0xa4beea44, 0x4bdecfa9, 0xf6bb4b60, 0xbebfbc70, 0x289b7ec6, 0xeaa127fa,
      0xd4ef3085, 0x04881d05, 0xd9d4d039, 0xe6db99e5, 0x1fa27cf8, 0xc4ac5665,
      0xf4292244, 0x432aff97, 0xab9423a7, 0xfc93a039, 0x655b59c3, 0x8f0ccc92,
      0xffeff47d, 0x85845dd1, 0x6fa87e4f, 0xfe2ce6e0, 0xa3014314, 0x4e0811a1,
      0xf7537e82, 0xbd3af235, 0x2ad7d2bb, 0xeb86d391};
  static constexpr uint32_t S[64] = {
      7, 12, 17, 22, 7, 12, 17, 22, 7, 12, 17, 22, 7, 12, 17, 22,
      5, 9,  14, 20, 5, 9,  14, 20, 5, 9,  14, 20, 5, 9,  14, 20,
      4, 11, 16, 23, 4, 11, 16, 23, 4, 11, 16, 23, 4, 11, 16, 23,
      6, 10, 15, 21, 6, 10, 15, 21, 6, 10, 15, 21, 6, 10, 15, 21};
  uint32_t M[16];
  for (int i = 0; i < 16; i++) {
    M[i] = static_cast<uint32_t>(block[i * 4]) |
           (static_cast<uint32_t>(block[i * 4 + 1]) << 8) |
           (static_cast<uint32_t>(block[i * 4 + 2]) << 16) |
           (static_cast<uint32_t>(block[i * 4 + 3]) << 24);
  }
  uint32_t a = state[0], b = state[1], c = state[2], d = state[3];
  for (uint32_t i = 0; i < 64; i++) {
    uint32_t f, g;
    if (i < 16) {
      f = (b & c) | (~b & d);
      g = i;
    } else if (i < 32) {
      f = (d & b) | (~d & c);
      g = (5 * i + 1) % 16;
    } else if (i < 48) {
      f = b ^ c ^ d;
      g = (3 * i + 5) % 16;
    } else {
      f = c ^ (b | ~d);
      g = (7 * i) % 16;
    }
    const uint32_t next = b + md5rol(a + f + K[i] + M[g], S[i]);
    a = d;
    d = c;
    c = b;
    b = next;
  }
  state[0] += a;
  state[1] += b;
  state[2] += c;
  state[3] += d;
}
} // namespace

bool md5sum(const unsigned char msg[], int msglen, unsigned char out[16]) {
  if (!msg || msglen < 0 || !out)
    return false;
  uint32_t state[4] = {0x67452301, 0xefcdab89, 0x98badcfe, 0x10325476};
  uint8_t block[64];
  int offset = 0;
  while (msglen - offset >= 64) {
    md5block(state, msg + offset);
    offset += 64;
  }
  const int tail = msglen - offset;
  memset(block, 0, sizeof(block));
  if (tail)
    memcpy(block, msg + offset, tail);
  block[tail] = 0x80;
  const uint64_t bits = static_cast<uint64_t>(msglen) * 8u;
  if (tail >= 56) {
    md5block(state, block);
    memset(block, 0, sizeof(block));
  }
  for (int i = 0; i < 8; i++)
    block[56 + i] = static_cast<uint8_t>(bits >> (8 * i));
  md5block(state, block);
  for (int i = 0; i < 4; i++) {
    out[i * 4] = static_cast<unsigned char>(state[i]);
    out[i * 4 + 1] = static_cast<unsigned char>(state[i] >> 8);
    out[i * 4 + 2] = static_cast<unsigned char>(state[i] >> 16);
    out[i * 4 + 3] = static_cast<unsigned char>(state[i] >> 24);
  }
  return true;
}
#endif
