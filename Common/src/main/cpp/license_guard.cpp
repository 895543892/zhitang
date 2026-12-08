#include <jni.h>
#include <cstdint>
#include <cstdio>
#include <cstring>
#include <fstream>
#include <string>
#include <vector>

namespace {

constexpr uint8_t kXor[16] = {
    0xA7, 0x3C, 0x91, 0x5E, 0x22, 0xD4, 0x6B, 0x18,
    0xF0, 0x4A, 0xC3, 0x7D, 0x29, 0xBE, 0x55, 0x81,
};

constexpr uint8_t kSecretXor[64] = {
    0xDD, 0x54, 0xF8, 0x2A, 0x43, 0xBA, 0x0C, 0x35, 0x80, 0x38, 0xAC, 0x19, 0x04, 0xD6, 0x38, 0xE0,
    0xC4, 0x11, 0xE7, 0x6F, 0x0F, 0xEC, 0x20, 0x7D, 0xB5, 0x03, 0xB4, 0x44, 0x04, 0xD6, 0x27, 0xEC,
    0xCA, 0x6E, 0xC7, 0x08, 0x0F, 0xB1, 0x09, 0x61, 0x87, 0x7F, 0xAE, 0x49, 0x1D, 0xF5, 0x13, 0xD0,
    0xE4, 0x7B, 0xFD, 0x28, 0x13, 0x91, 0x39, 0x5C, 0xB5, 0x07, 0xF4, 0x4D, 0x11, 0xDC, 0x0D, 0xF2,
};

// XOR-encoded SHA-256 pins (same material as LicenseIntegrity.ALLOWED_SIGNING_CERT_SHA256_HEX).
// Append another row before shipping a re-signed APK so old installs keep working.
constexpr uint8_t kPinXorTable[][32] = {
    {
        0x91, 0x73, 0x3B, 0x7A, 0xAD, 0x77, 0x46, 0xB8, 0x2A, 0xB4, 0xD2, 0xD6, 0xA1, 0x2A, 0x40, 0x68,
        0x9F, 0xB7, 0xF3, 0xC5, 0x4C, 0x40, 0x06, 0x02, 0xB2, 0x98, 0x8D, 0x2B, 0xED, 0x58, 0x33, 0x1C,
    },
};

void xorDecode(const uint8_t *in, size_t n, uint8_t *out) {
    for (size_t i = 0; i < n; ++i) {
        out[i] = static_cast<uint8_t>(in[i] ^ kXor[i % 16]);
    }
}

struct Sha256 {
    uint32_t s[8]{};
    uint64_t bits = 0;
    uint8_t buf[64]{};
    size_t n = 0;

    static uint32_t rotr(uint32_t x, uint32_t r) { return (x >> r) | (x << (32 - r)); }

    void init() {
        s[0] = 0x6a09e667;
        s[1] = 0xbb67ae85;
        s[2] = 0x3c6ef372;
        s[3] = 0xa54ff53a;
        s[4] = 0x510e527f;
        s[5] = 0x9b05688c;
        s[6] = 0x1f83d9ab;
        s[7] = 0x5be0cd19;
        bits = 0;
        n = 0;
    }

    void compress(const uint8_t block[64]) {
        static const uint32_t K[64] = {
            0x428a2f98, 0x71374491, 0xb5c0fbcf, 0xe9b5dba5, 0x3956c25b, 0x59f111f1, 0x923f82a4, 0xab1c5ed5,
            0xd807aa98, 0x12835b01, 0x243185be, 0x550c7dc3, 0x72be5d74, 0x80deb1fe, 0x9bdc06a7, 0xc19bf174,
            0xe49b69c1, 0xefbe4786, 0x0fc19dc6, 0x240ca1cc, 0x2de92c6f, 0x4a7484aa, 0x5cb0a9dc, 0x76f988da,
            0x983e5152, 0xa831c66d, 0xb00327c8, 0xbf597fc7, 0xc6e00bf3, 0xd5a79147, 0x06ca6351, 0x14292967,
            0x27b70a85, 0x2e1b2138, 0x4d2c6dfc, 0x53380d13, 0x650a7354, 0x766a0abb, 0x81c2c92e, 0x92722c85,
            0xa2bfe8a1, 0xa81a664b, 0xc24b8b70, 0xc76c51a3, 0xd192e819, 0xd6990624, 0xf40e3585, 0x106aa070,
            0x19a4c116, 0x1e376c08, 0x2748774c, 0x34b0bcb5, 0x391c0cb3, 0x4ed8aa4a, 0x5b9cca4f, 0x682e6ff3,
            0x748f82ee, 0x78a5636f, 0x84c87814, 0x8cc70208, 0x90befffa, 0xa4506ceb, 0xbef9a3f7, 0xc67178f2,
        };
        uint32_t w[64];
        for (int i = 0; i < 16; ++i) {
            w[i] = (uint32_t)block[i * 4] << 24 | (uint32_t)block[i * 4 + 1] << 16 |
                   (uint32_t)block[i * 4 + 2] << 8 | (uint32_t)block[i * 4 + 3];
        }
        for (int i = 16; i < 64; ++i) {
            const uint32_t s0 = rotr(w[i - 15], 7) ^ rotr(w[i - 15], 18) ^ (w[i - 15] >> 3);
            const uint32_t s1 = rotr(w[i - 2], 17) ^ rotr(w[i - 2], 19) ^ (w[i - 2] >> 10);
            w[i] = w[i - 16] + s0 + w[i - 7] + s1;
        }
        uint32_t a = s[0], b = s[1], c = s[2], d = s[3], e = s[4], f = s[5], g = s[6], h = s[7];
        for (int i = 0; i < 64; ++i) {
            const uint32_t S1 = rotr(e, 6) ^ rotr(e, 11) ^ rotr(e, 25);
            const uint32_t ch = (e & f) ^ ((~e) & g);
            const uint32_t t1 = h + S1 + ch + K[i] + w[i];
            const uint32_t S0 = rotr(a, 2) ^ rotr(a, 13) ^ rotr(a, 22);
            const uint32_t maj = (a & b) ^ (a & c) ^ (b & c);
            const uint32_t t2 = S0 + maj;
            h = g;
            g = f;
            f = e;
            e = d + t1;
            d = c;
            c = b;
            b = a;
            a = t1 + t2;
        }
        s[0] += a;
        s[1] += b;
        s[2] += c;
        s[3] += d;
        s[4] += e;
        s[5] += f;
        s[6] += g;
        s[7] += h;
    }

    void update(const uint8_t *data, size_t len) {
        bits += static_cast<uint64_t>(len) * 8;
        while (len > 0) {
            const size_t take = (64 - n) < len ? (64 - n) : len;
            memcpy(buf + n, data, take);
            n += take;
            data += take;
            len -= take;
            if (n == 64) {
                compress(buf);
                n = 0;
            }
        }
    }

    void finish(uint8_t out[32]) {
        buf[n++] = 0x80;
        if (n > 56) {
            while (n < 64) buf[n++] = 0;
            compress(buf);
            n = 0;
        }
        while (n < 56) buf[n++] = 0;
        for (int i = 7; i >= 0; --i) {
            buf[n++] = static_cast<uint8_t>((bits >> (i * 8)) & 0xff);
        }
        compress(buf);
        for (int i = 0; i < 8; ++i) {
            out[i * 4] = static_cast<uint8_t>(s[i] >> 24);
            out[i * 4 + 1] = static_cast<uint8_t>(s[i] >> 16);
            out[i * 4 + 2] = static_cast<uint8_t>(s[i] >> 8);
            out[i * 4 + 3] = static_cast<uint8_t>(s[i]);
        }
    }
};

void hmacSha256Raw(const uint8_t *key, size_t keyLen, const uint8_t *data, size_t dataLen, uint8_t out[32]) {
    uint8_t k[64]{};
    if (keyLen > 64) {
        Sha256 kh;
        kh.init();
        kh.update(key, keyLen);
        kh.finish(k);
    } else {
        memcpy(k, key, keyLen);
    }
    uint8_t ipad[64], opad[64];
    for (int i = 0; i < 64; ++i) {
        ipad[i] = static_cast<uint8_t>(k[i] ^ 0x36);
        opad[i] = static_cast<uint8_t>(k[i] ^ 0x5c);
    }
    uint8_t inner[32];
    Sha256 hi;
    hi.init();
    hi.update(ipad, 64);
    hi.update(data, dataLen);
    hi.finish(inner);
    Sha256 ho;
    ho.init();
    ho.update(opad, 64);
    ho.update(inner, 32);
    ho.finish(out);
}

bool tracerAttached() {
    std::ifstream in("/proc/self/status");
    std::string line;
    while (std::getline(in, line)) {
        if (line.rfind("TracerPid:", 0) == 0) {
            int pid = 0;
            sscanf(line.c_str() + 10, "%d", &pid);
            return pid > 0;
        }
    }
    return false;
}

jbyteArray hmacSha256(JNIEnv *env, jclass, jbyteArray data) {
    if (data == nullptr) return nullptr;
    const jsize len = env->GetArrayLength(data);
    std::vector<uint8_t> payload(static_cast<size_t>(len));
    env->GetByteArrayRegion(data, 0, len, reinterpret_cast<jbyte *>(payload.data()));
    uint8_t secret[64];
    xorDecode(kSecretXor, 64, secret);
    uint8_t mac[32];
    hmacSha256Raw(secret, 64, payload.data(), payload.size(), mac);
    memset(secret, 0, sizeof(secret));
    jbyteArray out = env->NewByteArray(32);
    env->SetByteArrayRegion(out, 0, 32, reinterpret_cast<jbyte *>(mac));
    return out;
}

bool sha256JavaBytes(JNIEnv *env, jbyteArray bytes, uint8_t out[32]) {
    if (bytes == nullptr) return false;
    const jsize len = env->GetArrayLength(bytes);
    std::vector<uint8_t> raw(static_cast<size_t>(len));
    env->GetByteArrayRegion(bytes, 0, len, reinterpret_cast<jbyte *>(raw.data()));
    Sha256 h;
    h.init();
    h.update(raw.data(), raw.size());
    h.finish(out);
    return true;
}

jboolean apkIntact(JNIEnv *env, jclass, jobject context) {
    if (context == nullptr) return JNI_FALSE;
    jclass ctxCl = env->GetObjectClass(context);
    jmethodID getPm = env->GetMethodID(ctxCl, "getPackageManager", "()Landroid/content/pm/PackageManager;");
    jmethodID getPkg = env->GetMethodID(ctxCl, "getPackageName", "()Ljava/lang/String;");
    if (!getPm || !getPkg) return JNI_FALSE;
    jobject pm = env->CallObjectMethod(context, getPm);
    auto pkg = (jstring)env->CallObjectMethod(context, getPkg);
    if (!pm || !pkg) return JNI_FALSE;

    jclass pmCl = env->GetObjectClass(pm);
    jobject signatures = nullptr;
    jmethodID getInfo = env->GetMethodID(
        pmCl, "getPackageInfo", "(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;");
    if (!getInfo) return JNI_FALSE;

    // Prefer GET_SIGNING_CERTIFICATES (0x08000000) on API 28+, fall back to GET_SIGNATURES (0x40).
    jobject info = env->CallObjectMethod(pm, getInfo, pkg, 0x08000000);
    if (env->ExceptionCheck()) {
        env->ExceptionClear();
        info = nullptr;
    }
    if (info != nullptr) {
        jclass infoCl = env->GetObjectClass(info);
        jfieldID signingField = env->GetFieldID(infoCl, "signingInfo", "Landroid/content/pm/SigningInfo;");
        if (signingField) {
            jobject signing = env->GetObjectField(info, signingField);
            if (signing) {
                jclass sCl = env->GetObjectClass(signing);
                jmethodID hasMulti = env->GetMethodID(sCl, "hasMultipleSigners", "()Z");
                const bool multi = hasMulti && env->CallBooleanMethod(signing, hasMulti);
                jmethodID getters = env->GetMethodID(
                    sCl,
                    multi ? "getApkContentsSigners" : "getSigningCertificateHistory",
                    "()[Landroid/content/pm/Signature;");
                if (getters) signatures = env->CallObjectMethod(signing, getters);
            }
        }
    }
    if (signatures == nullptr) {
        info = env->CallObjectMethod(pm, getInfo, pkg, 0x40);
        if (env->ExceptionCheck() || info == nullptr) {
            env->ExceptionClear();
            return JNI_FALSE;
        }
        jclass infoCl = env->GetObjectClass(info);
        jfieldID sigField = env->GetFieldID(infoCl, "signatures", "[Landroid/content/pm/Signature;");
        if (!sigField) return JNI_FALSE;
        signatures = env->GetObjectField(info, sigField);
    }
    if (signatures == nullptr) return JNI_FALSE;
    auto arr = (jobjectArray)signatures;
    if (env->GetArrayLength(arr) < 1) return JNI_FALSE;
    jobject sig0 = env->GetObjectArrayElement(arr, 0);
    if (!sig0) return JNI_FALSE;
    jclass sigCl = env->GetObjectClass(sig0);
    jmethodID toBytes = env->GetMethodID(sigCl, "toByteArray", "()[B");
    if (!toBytes) return JNI_FALSE;
    auto cert = (jbyteArray)env->CallObjectMethod(sig0, toBytes);
    uint8_t digest[32];
    if (!sha256JavaBytes(env, cert, digest)) return JNI_FALSE;
    for (size_t p = 0; p < sizeof(kPinXorTable) / sizeof(kPinXorTable[0]); ++p) {
        uint8_t pin[32];
        xorDecode(kPinXorTable[p], 32, pin);
        uint8_t diff = 0;
        for (int i = 0; i < 32; ++i) diff |= static_cast<uint8_t>(digest[i] ^ pin[i]);
        memset(pin, 0, sizeof(pin));
        if (diff == 0) return JNI_TRUE;
    }
    return JNI_FALSE;
}

jboolean runtimeHostile(JNIEnv *, jclass) {
    return tracerAttached() ? JNI_TRUE : JNI_FALSE;
}

}  // namespace

extern "C" bool registerLicenseNatives(JNIEnv *env) {
    jclass cl = env->FindClass("com/zkcarl/zhitang/license/LicenseNative");
    if (!cl) {
        env->ExceptionClear();
        return true;
    }
    JNINativeMethod methods[] = {
        {"hmacSha256", "([B)[B", reinterpret_cast<void *>(hmacSha256)},
        {"apkIntact", "(Landroid/content/Context;)Z", reinterpret_cast<void *>(apkIntact)},
        {"runtimeHostile", "()Z", reinterpret_cast<void *>(runtimeHostile)},
    };
    const bool ok = env->RegisterNatives(cl, methods, 3) == 0;
    env->DeleteLocalRef(cl);
    return ok;
}
