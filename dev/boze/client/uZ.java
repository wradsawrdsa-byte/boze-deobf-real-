/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.r1;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uZ {
    private static Module a;
    private static int b;
    private static double c;
    private static boolean d;
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        double d;
        int n;
        Module module;
        block17: {
            int n10;
            module = (Module)objectArray[0];
            n = (Integer)objectArray[1];
            d = (Double)objectArray[2];
            long l = (Long)objectArray[3];
            l = f ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)6544888168554769270L, (long)l);
            if (module == a) {
                b = n;
                c = d;
                uZ.d = true;
                return;
            }
            try {
                n10 = n;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (n10 > b) break block17;
            boolean bl = uZ.d;
            if (bl) return;
        }
        a = module;
        b = n;
        c = d;
        uZ.d = true;
    }

    public static void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Module module = (Module)objectArray[1];
        l = f ^ l;
        if (a == module) {
            uZ.c(new Object[0]);
        }
    }

    public static void c(Object[] objectArray) {
        a = null;
        b = 0;
        c = 1.0;
        d = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        f = 98844399413489L;
        long l = f ^ 0x14AAE6CB7BA5L;
        int[] cfr_ignored_0 = new int[2];
        d = false;
    }
}

