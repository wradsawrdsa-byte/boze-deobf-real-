/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.nz_;
import dev.boze.client.pq_;
import dev.boze.client.pr_;
import dev.boze.client.ps_;
import dev.boze.client.pt_;
import dev.boze.client.pu_;
import dev.boze.client.pv_;
import dev.boze.client.pw_;
import dev.boze.client.px_;
import dev.boze.client.py_;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class cX
extends Enum {
    public static final cX Creative;
    public static final cX Control;
    public static final cX ControlStrict;
    public static final cX ControlRocket;
    public static final cX GrimRocket;
    public static final cX Packet;
    public static final cX Recast;
    public static final cX Ghost;
    private pq_ a;
    private static final cX[] b;
    private static final long c;

    public static cX[] values() {
        return (cX[])b.clone();
    }

    public static cX valueOf(String string) {
        return Enum.valueOf(cX.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private cX() {
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public pq_ a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        nz_ nz_2 = (nz_)objectArray[1];
        long l10 = l = c ^ l;
        long l11 = l10 ^ 0x77D73C5CCF3FL;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x97B88A87AABL;
        int n12 = (int)(l12 >>> 48);
        int n13 = (int)(l12 << 16 >>> 48);
        int n14 = (int)(l12 << 32 >>> 32);
        long l13 = l10 ^ 0x145E160F8E44L;
        CallSite callSite = StringDecryptor.a("r", (long)8293842145061756583L, (long)l);
        pq_ pq_2 = this.a;
        if (callSite == false) {
            block17: {
                try {
                    if (pq_2 != null) break block17;
                }
                catch (MatchException matchException) {
                    try {
                        throw matchException;
                    }
                    catch (MatchException matchException2) {
                        throw StringDecryptor.a("r", (Object)matchException2, (long)8083475289606885425L, (long)l);
                    }
                }
                this.a = switch (this.ordinal()) {
                    default -> throw new MatchException(null, null);
                    case 0 -> new ps_(nz_2);
                    case 1 -> new pr_(nz_2);
                    case 2 -> new pv_(nz_2);
                    case 3 -> new pt_(nz_2);
                    case 4 -> new pu_(nz_2, l13);
                    case 5 -> new px_(nz_2);
                    case 6 -> new py_((short)n, n10, (char)n11, nz_2);
                    case 7 -> new pw_((char)n12, nz_2, (short)n13, n14);
                };
            }
            pq_2 = this.a;
        }
        return pq_2;
    }

    // removed duplicate method

    static {
        c = 128210150401140L;
        long l = c ^ 0x100D856081DCL;
        long l10 = l ^ 0xD1D17DC6A21L;
        Creative = new cX("Creative", 0);
        Control = new cX("Control", 1);
        ControlStrict = new cX("ControlStrict", 2);
        ControlRocket = new cX("ControlRocket", 3);
        GrimRocket = new cX("GrimRocket", 4);
        Packet = new cX("Packet", 5);
        Recast = new cX("Recast", 6);
        Ghost = new cX("Ghost", 7);
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        b = cX.a(objectArray);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n10 = byArray.length;
        char[] cArray = new char[n10];
        for (int i = 0; i < n10; ++i) {
            char c;
            int n11 = 0xFF & byArray[i];
            if (n11 < 192) {
                cArray[n++] = (char)n11;
                continue;
            }
            if (n11 < 224) {
                c = (char)((char)(n11 & 0x1F) << 6);
                n11 = byArray[++i];
                c = (char)(c | (char)(n11 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n10 - 2) continue;
            c = (char)((char)(n11 & 0xF) << 12);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F) << 6);
            n11 = byArray[++i];
            c = (char)(c | (char)(n11 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

