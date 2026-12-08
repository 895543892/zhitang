package com.zkcarl.zhitang.NovoPen.opennov.mt;

import static com.zkcarl.zhitang.Log.doLog;

import com.zkcarl.zhitang.NovoPen.opennov.BaseMessage;
import com.zkcarl.zhitang.NovoPen.opennov.OpenNov;

import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

import com.zkcarl.zhitang.Log;

/**
 * JamOrHam
 * OpenNov Arguments Simple
 */
public class ArgumentsSimple extends BaseMessage {

static    public byte[] encode(int handle) {
        {if(doLog) {Log.i(OpenNov.TAG,"ArgumentsSimple("+handle+")");};};
        var b = ByteBuffer.allocate(6);
        putUnsignedShort(b, handle);
        putUnsignedShort(b, 0);
        putUnsignedShort(b, 0);
        return b.array();
    }

}
