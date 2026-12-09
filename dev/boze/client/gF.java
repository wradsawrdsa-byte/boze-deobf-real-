/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class gF {
    private static final gF a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    private static final long i;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static gF a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    boolean bl2 = (Boolean)objectArray[0];
                    boolean bl3 = (Boolean)objectArray[1];
                    boolean bl4 = (Boolean)objectArray[2];
                    boolean bl5 = (Boolean)objectArray[3];
                    boolean bl6 = (Boolean)objectArray[4];
                    boolean bl7 = (Boolean)objectArray[5];
                    boolean bl8 = (Boolean)objectArray[6];
                    l = (Long)objectArray[7];
                    l = i ^ l;
                    gF.a.b = bl2;
                    gF.a.c = bl3;
                    CallSite callSite = StringDecryptor.a("r", (long)-4207683249232574518L, (long)l);
                    gF.a.d = bl4;
                    gF.a.e = bl5;
                    gF.a.f = bl6;
                    gF.a.g = bl7;
                    gF.a.h = bl8;
                    if (callSite != null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)-4183780473047540104L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-4238023130329593938L, (long)l);
        }
        return a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = i ^ l;
        boolean bl = this.b;
        boolean bl2 = this.e;
        this.b = this.c;
        this.c = bl;
        this.e = this.d;
        this.d = bl2;
        CallSite callSite = StringDecryptor.a("r", (long)-7176636146113716682L, (long)l);
        if (StringDecryptor.a("r", (long)-7202380872673048700L, (long)l) != false) {
            StringDecryptor.a("r", "jSiTAb", (long)-6965980717198276351L, (long)l);
        }
    }

    static {
        i = 108578297864948L;
        a = new gF();
    }
}

