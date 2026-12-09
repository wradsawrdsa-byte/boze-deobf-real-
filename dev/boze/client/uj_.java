/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.uk_;
import java.lang.invoke.CallSite;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class uj_ {
    private static volatile boolean a;
    private static volatile boolean b;
    private static boolean c;
    private static Method d;
    private static Method e;
    private static Method f;
    private static Method g;
    private static Method h;
    private static Method i;
    private static Method j;
    private static Object k;
    private static Object l;
    private static Object m;
    private static Class n;
    private static final long o;
    private static final Map r;

    /*
     * Unable to fully structure code
     */
    public static uk_ a(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        Object var10_8 = null;
        Object var11_9 = null;
        Object var12_10 = null;
        Object var13_11 = null;
        Object var1_1 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        Object var9_7 = null;
        block11: {
            var1_1 = (Integer)var0[0];
            var2_2 = (Long)var0[1];
            v0 = var2_2 = uj_.o ^ var2_2;
            var4_3 = v0 ^ 15268232786491L;
            var6_4 = v0 ^ 46340167843467L;
            var8_5 = StringDecryptor.a("r", (long)5454894134744917911L, (long)var2_2);
            v1 = FabricLoader.getInstance().isModLoaded("viafabricplus");
            if (var8_5 == false) { /* pseudo: GOTO lbl27 */ }
            {
                if (true) { // pseudo catch (ReflectiveOperationException v2)
                    throw StringDecryptor.a("r", (Object)v2, (long)5421004785625590807L, (long)var2_2);
                }
            }
            try {
                if (v1) break block11;
                return null;
            }
            catch (ReflectiveOperationException v3) {
                throw StringDecryptor.a("r", (Object)v3, (long)5421004785625590807L, (long)var2_2);
            }
        }
        try {
            block14: {
                block15: {
                    block12: {
                        block13: {
                            v4 = new Object[1];
                            v4[0] = var4_3;
                            uj_.a(v4);
                            v1 = uj_.b;
lbl27:
                            // 2 sources

                            if (v1) {
                                return null;
                            }
                            var9_6 = uj_.d.invoke(null, new Object[0]);
                            var10_8 = uj_.e.invoke(var9_6, new Object[0]);
                            try {
                                v5 = (Boolean)uj_.g.invoke(var10_8, new Object[]{uj_.k});
                                if (var8_5 == false) break block12;
                                if (v5.booleanValue()) break block13;
                            }
                            catch (ReflectiveOperationException v6) {
                                throw StringDecryptor.a("r", (Object)v6, (long)5421004785625590807L, (long)var2_2);
                            }
                            return null;
                        }
                        v5 = uj_.f.invoke(var9_6, new Object[0]);
                    }
                    var11_9 = v5;
                    try {
                        v7 = var11_9;
                        if (var8_5 == false) break block14;
                        if (v7 != null) break block15;
                    }
                    catch (ReflectiveOperationException v8) {
                        throw StringDecryptor.a("r", (Object)v8, (long)5421004785625590807L, (long)var2_2);
                    }
                    return null;
                }
                v9 = new Object[3];
                v9[2] = 0;
                v9[1] = var1_1;
                v9[0] = var11_9;
                v7 = uj_.a(v9);
            }
            var12_10 = v7;
            v10 = new Object[3];
            v10[2] = 1;
            v10[1] = var1_1;
            v10[0] = var11_9;
            var13_11 = uj_.a(v10);
            return new uk_(var12_10, var13_11);
        }
        catch (LinkageError | ReflectiveOperationException | RuntimeException var9_7) {
            v11 = new Object[2];
            v11[1] = var9_7;
            v11[0] = var6_4;
            uj_.b(v11);
            return null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static synchronized void b(Object[] objectArray) {
        Throwable throwable;
        block11: {
            Throwable throwable2;
            block10: {
                long l = (Long)objectArray[0];
                throwable2 = (Throwable)objectArray[1];
                l = o ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)1483364807526283441L, (long)l);
                boolean bl = c;
                if (callSite != false) {
                    if (bl) {
                        return;
                    }
                    c = true;
                    bl = throwable2 instanceof InvocationTargetException;
                }
                if (!bl) break block10;
                InvocationTargetException invocationTargetException = (InvocationTargetException)throwable2;
                throwable = invocationTargetException.getCause();
                if (callSite != false) {
                    try {
                        if (throwable == null) break block10;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    throwable = invocationTargetException.getCause();
                }
                break block11;
            }
            throwable = throwable2;
        }
        Throwable throwable3 = throwable;
        Boze.a.warn("ViaFabricPlus sneak compatibility failed; using native 26.1.2 input packets", throwable3);
    }

    static {
        o = 139758051287469L;
        r = new HashMap(13);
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

