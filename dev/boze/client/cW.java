/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.ny_;
import dev.boze.client.pl_;
import dev.boze.client.pm_;
import dev.boze.client.pn_;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class cW
extends Enum {
    public static final cW Grim;
    public static final cW NCP;
    private pl_ a;
    private static final /* synthetic */ cW[] b;
    private static final long c;

    public static cW[] values() {
        return (cW[])b.clone();
    }

    public static cW valueOf(String string) {
        return Enum.valueOf(cW.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private cW() {
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public pl_ a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ny_ ny_2 = (ny_)objectArray[1];
        long l10 = (l = c ^ l) ^ 0xBA9D65DD50BL;
        CallSite callSite = StringDecryptor.a("r", (long)1364363727546362553L, (long)l);
        pl_ pl_2 = this.a;
        if (callSite == false) {
            block11: {
                try {
                    if (pl_2 != null) break block11;
                }
                catch (MatchException matchException) {
                    try {
                        throw matchException;
                    }
                    catch (MatchException matchException2) {
                        throw StringDecryptor.a("r", (Object)matchException2, (long)1348622927718263200L, (long)l);
                    }
                }
                this.a = switch (this.ordinal()) {
                    default -> throw new MatchException(null, null);
                    case 0 -> new pm_(ny_2, l10);
                    case 1 -> new pn_(ny_2);
                };
            }
            pl_2 = this.a;
        }
        return pl_2;
    }

    // removed duplicate method

    static {
        c = 29475544516659L;
        long l = c ^ 0x11B5EA1BF1C5L;
        Grim = new cW("Grim", 0);
        NCP = new cW("NCP", 1);
        b = cW.a(new Object[0]);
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

