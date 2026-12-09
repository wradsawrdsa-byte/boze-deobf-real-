/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kY;
import dev.boze.client.nM;
import dev.boze.client.q6;
import dev.boze.client.qv_;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oW {
    private final String a;
    private final qv_ b;

    public oW(String string, qv_ qv_2) {
        this.a = string;
        this.b = qv_2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        Boolean bl;
        q6 q62;
        long l;
        double d;
        double d9;
        block7: {
            BooleanOption booleanOption;
            block6: {
                block5: {
                    d9 = (Double)objectArray[0];
                    d = (Double)objectArray[1];
                    long l10 = (Long)objectArray[2];
                    long l11 = l10;
                    long l12 = l11 ^ 0x759A236E5C75L;
                    l = l11 ^ 0x3024AB0896F6L;
                    CallSite callSite = StringDecryptor.a("r", (long)2258396095597282642L, (long)l10);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l12;
                    q62 = q6.a(objectArray2);
                    booleanOption = kY.aa.S;
                    if (callSite == null) break block6;
                    try {
                        if (!booleanOption.a().booleanValue()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = kY.aa.Y.a();
                    break block7;
                }
                booleanOption = nM.x.M;
            }
            bl = booleanOption.a();
        }
        boolean bl2 = bl;
        qv_ qv_2 = this.b;
        double d10 = d;
        double d11 = d9;
        String string = this.a;
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = bl2;
        objectArray3[4] = qv_2;
        objectArray3[3] = d10;
        objectArray3[2] = d11;
        objectArray3[1] = string;
        objectArray3[0] = l;
        q62.i(objectArray3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}

