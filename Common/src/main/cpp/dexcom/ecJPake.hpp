/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#ifdef TEST
#define LOGGER(...) fprintf(stderr,__VA_ARGS__)
#else
#include "logs.hpp"
#endif
#include <stdint.h>
typedef struct bignum_st BIGNUM;
typedef struct ec_point_st EC_POINT;
struct Point;
struct PCert {
   const EC_POINT* pubkey1;
   const EC_POINT*  pubkey2;
   const BIGNUM* hash;
   void free();
   ~PCert() ;
  PCert(): pubkey1(nullptr), pubkey2(nullptr),hash(nullptr)
  { 
      LOGGER("PCert() this=%p\n",this);
  };
  PCert(PCert &&cert): pubkey1(cert.pubkey1), pubkey2(cert.pubkey2), hash(cert.hash) {
      LOGGER("PCert(&&) this=%p\n",this);
      cert.pubkey1=nullptr;
      cert.pubkey2=nullptr;
      cert.hash=nullptr;
      }
 PCert(const PCert &cert); 
  void frombytes(const uint8_t *bytes);
template <typename T>
void frombytes(T *bytes){
    frombytes(reinterpret_cast<const uint8_t *>(bytes));
}
/*  void fill(const EC_POINT * p1,const EC_POINT * pub_key,const BIGNUM *  private_key,const BIGNUM * exponent);
  void fill(const EC_POINT * p1, EC_POINT * &&pub_key,const BIGNUM *  private_key,const BIGNUM * exponent);
  void fill(const EC_POINT * p1,Point &&pub_key,const BIGNUM *  private_key,const BIGNUM * exponent);
  void fill(const EC_POINT * p1,const Point &pub_key,const BIGNUM *  private_key,const BIGNUM * exponent);
*/
void fill(const EC_POINT * p1, const EC_POINT * pub_key,const BIGNUM *  private_key,const BIGNUM * rannum);

  bool valid() const {
      return pubkey1!=nullptr;
       }
  std::array<uint8_t,160> byteify() const;
  };
typedef struct ec_key_st EC_KEY;

struct KeyPair {
   EC_KEY *keyptr; 
   bool invalid() const {
        return keyptr==nullptr;
        }
   KeyPair();
   ~KeyPair();
   const BIGNUM *getprivate() const;
   const EC_POINT *getpublic() const;
   };
