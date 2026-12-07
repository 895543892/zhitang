/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#include <jni.h>
#include "inout.hpp"
#include "scanstate.hpp"
struct AlgorithmResults;
struct outobj;
namespace libre2_imp {
// JugglucoNG: value of a state's FAKE slot when this backend saved it (the vendor path uses 0 and 1).
inline constexpr int open_backend_state=2;
bool bluetooth_supported(const data_t *info);
bool needs_activation(const data_t *fram);
bool usable_state(scanstate *state,const data_t *info);
AlgorithmResults *scan(const data_t *uid,const data_t *info,data_t *data,
    scanstate *previous,scanstate *next,unsigned now,outobj *start,outobj *end,int warmup,unsigned known_start=0);
AlgorithmResults *stream(const data_t *uid,const data_t *info,const data_t *packet,
    scanstate *previous,scanstate *next,unsigned now,unsigned known_start=0, bool plaintext=false,
    const char **why=nullptr,bool *past_wear=nullptr);
jint family(JNIEnv *,jobject,jint,jbyteArray,jbyteArray);
jboolean times(JNIEnv *,jobject,jint,jbyteArray,jobject,jobject,jbyteArray);
jbyte activation_command(JNIEnv *,jobject,jint,jbyteArray,jbyteArray);
jbyteArray activation_payload(JNIEnv *,jobject,jint,jbyteArray,jbyteArray,jbyte,jbyteArray);
jbyteArray enable_payload(JNIEnv *,jobject,jint,jbyteArray,jbyteArray,jbyte,jint,jbyteArray);
jbyteArray unlock_payload(JNIEnv *,jobject,jint,jbyteArray,jbyteArray,jbyte,jint,jint,jbyteArray);
jbyteArray activate_state(JNIEnv *,jobject,jbyteArray,jint,jint,jbyteArray,jbyteArray);
}
