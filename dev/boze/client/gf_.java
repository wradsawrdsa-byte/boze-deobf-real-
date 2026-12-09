/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Event;
import dev.boze.client.StringDecryptor;
import dev.boze.client.jT;
import java.lang.invoke.CallSite;
import java.util.LinkedList;

public class gf_
extends Event {
    private static final gf_ c;
    public double d;
    public double e;
    public double f;
    public float g;
    public float h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final LinkedList l = new LinkedList();
    public boolean m = false;
    private static final long n;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        jT jT2 = (jT)objectArray[0];
        long l = (Long)objectArray[1];
        l = n ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)3415218672165734679L, (long)l);
        boolean bl = jT2.a;
        if (callSite == false) {
            block12: {
                try {
                    if (!bl) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl2 = this.a(new Object[0]);
                if (bl2) break block12;
                this.b(new Object[]{true});
                this.g = jT2.c;
                this.h = jT2.d;
            }
            bl = this.l.add(jT2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static gf_ a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    double d = (Double)objectArray[0];
                    double d9 = (Double)objectArray[1];
                    long l10 = (Long)objectArray[2];
                    double d10 = (Double)objectArray[3];
                    float f = ((Float)objectArray[4]).floatValue();
                    float f5 = ((Float)objectArray[5]).floatValue();
                    boolean bl2 = (Boolean)objectArray[6];
                    boolean bl3 = (Boolean)objectArray[7];
                    int n = (Integer)objectArray[8];
                    boolean bl4 = (Boolean)objectArray[9];
                    l = (l10 << 8 | (long)n << 56 >>> 56) ^ gf_.n;
                    gf_.c.d = d;
                    gf_.c.e = d9;
                    CallSite callSite = StringDecryptor.a("r", (long)-276731695832739584L, (long)l);
                    gf_.c.f = d10;
                    gf_.c.g = f;
                    gf_.c.h = f5;
                    gf_.c.i = bl2;
                    gf_.c.j = bl3;
                    gf_.c.k = bl4;
                    gf_.c.l.clear();
                    gf_.c.m = false;
                    c.b(new Object[]{false});
                    if (callSite != false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)-216623865504454794L, (long)l) == false) break block5;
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
            StringDecryptor.a("r", (boolean)bl, (long)-278704186912801120L, (long)l);
        }
        return c;
    }

    static {
        n = 107256051308916L;
        c = new gf_();
    }
}

