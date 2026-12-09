/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import java.util.Objects;

public class oO {
    public final String a;
    public final String b;
    public final boolean c;
    private static String d;
    private static final long e;

    public oO(String string, long l, String string2, boolean bl) {
        this.a = string;
        this.b = string2 == null ? "" : string2;
        this.c = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        block14: {
            block13: {
                oO oO2;
                long l = e ^ 0x370D5D24FCABL;
                String string = oO.b();
                try {
                    oO2 = this;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                {
                    if (oO2 != object) break block13;
                    return true;
                }
            }
            try {
                if (object == null) return false;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
            }
            {
                if (this.getClass() == object.getClass()) break block14;
                return false;
            }
        }
        oO oO3 = (oO)object;
        return Objects.equals(this.a, oO3.a);
    }

    public int hashCode() {
        return Objects.hashCode(this.a);
    }

    public static void b(String string) {
        d = string;
    }

    public static String b() {
        return d;
    }

    static {
        e = 23342379944269L;
        long l = e ^ 0x1502ABC9F198L;
        if (oO.b() == null) {
            oO.b("INHXqb");
        }
    }
}

