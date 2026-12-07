/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
 #include "ascon.h"
typedef ascon_aead_ctx_t crypt_t;
inline void resetctx(ascon_aead_ctx_t *ctx) {

      //  ctx->bufstate.buffer_len = 0;
        }


