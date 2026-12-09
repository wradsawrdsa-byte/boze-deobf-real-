/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.lb_;
import dev.boze.client.qj_;
import dev.boze.client.qx_;
import dev.boze.client.uq_;
import java.lang.invoke.CallSite;

public class up_ {
    private static final long a = 130925601742659L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block8: {
            qj_ qj_2;
            long l;
            long l10;
            double d;
            double d9;
            double d10;
            double d11;
            block7: {
                d11 = (Double)objectArray[0];
                d10 = (Double)objectArray[1];
                d9 = (Double)objectArray[2];
                long l11 = (Long)objectArray[3];
                d = (Double)objectArray[4];
                long l12 = l11 = a ^ l11;
                long l13 = l12 ^ 0xE07400C5A5L;
                l10 = l12 ^ 0x4B80FFE061B5L;
                l = l12 ^ 0x5C1CAE97E445L;
                CallSite callSite = StringDecryptor.a("r", (long)-2656115929179507501L, (long)l11);
                Object[] objectArray2 = new Object[6];
                objectArray2[5] = lb_.x.B.a(new Object[0]);
                objectArray2[4] = d;
                objectArray2[3] = d9;
                objectArray2[2] = d10;
                objectArray2[1] = l13;
                objectArray2[0] = d11;
                qj_.g(objectArray2);
                CallSite callSite2 = callSite;
                if (!lb_.x.V.a().booleanValue()) break block8;
                try {
                    qj_2 = uq_.d;
                    if (callSite2 != null) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (qj_2 == null) break block8;
                qj_2 = uq_.d;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l10;
            Object[] objectArray4 = new Object[7];
            objectArray4[6] = l;
            objectArray4[5] = Float.valueOf(1.0f);
            objectArray4[4] = qx_.a.b.a(objectArray3);
            objectArray4[3] = d;
            objectArray4[2] = d9;
            objectArray4[1] = d10;
            objectArray4[0] = d11;
            qj_2.r(objectArray4);
        }
    }
}

