/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class s5 {
    public static boolean a;
    public static final Set b;
    private static final long d;
    private static final Map g;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        Module module = (Module)objectArray[0];
        long l = (Long)objectArray[1];
        l = d ^ l;
        if (module == null) return false;
        if (!b.contains(module.c)) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        block7: {
            Module module = (Module)objectArray[0];
            Object object = objectArray[1];
            long l = (Long)objectArray[2];
            boolean bl = (Boolean)objectArray[3];
            long l10 = (l = d ^ l) ^ 0x7B1C143CEE78L;
            CallSite callSite = StringDecryptor.a("r", (long)2106431462604358100L, (long)l);
            boolean bl2 = a;
            if (callSite != null) {
                try {
                    if (!bl2) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = module;
                bl2 = s5.a(objectArray2);
            }
            if (bl2) {
                boolean bl3 = bl;
                String string = String.valueOf((Object)module.r);
                CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)module, (Object)new Object[0], (long)2096318553253033098L, (long)l);
                String string2 = module.c;
                String string3 = String.valueOf(object);
                System.out.println("[Weirdbug] Mode switch -> " + string3 + " | " + string2 + " BEFORE: state=" + (boolean)callSite2 + ", prevState=" + string + ", allowed=" + bl3);
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] objectArray) {
        block7: {
            Module module = (Module)objectArray[0];
            Object object = objectArray[1];
            long l = (Long)objectArray[2];
            long l10 = (l = d ^ l) ^ 0x720A39026B82L;
            CallSite callSite = StringDecryptor.a("r", (long)-7439518498901736402L, (long)l);
            boolean bl = a;
            if (callSite != null) {
                try {
                    if (!bl) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = module;
                bl = s5.a(objectArray2);
            }
            if (bl) {
                String string = String.valueOf((Object)module.r);
                CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)module, (Object)new Object[0], (long)-7427113599496375952L, (long)l);
                String string2 = module.c;
                String string3 = String.valueOf(object);
                System.out.println("[Weirdbug] Mode switch -> " + string3 + " | " + string2 + " AFTER : state=" + (boolean)callSite2 + ", prevState=" + string);
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        long l;
        block10: {
            l = (Long)objectArray[0];
            long l10 = (l = d ^ l) ^ 0x65B7D07C477DL;
            CallSite callSite = StringDecryptor.a("r", (long)-6657849240239931531L, (long)l);
            boolean bl = a;
            if (callSite != null) {
                bl = !bl;
            }
            a = bl;
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l10;
            objectArray2[1] = new Object[0];
            objectArray2[0] = "Weirdbug debug " + (a ? "enabled" : "disabled");
            ChatUtility.c(objectArray2);
            if (callSite != null) {
                try {
                    if (!a) break block10;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l10;
                objectArray3[1] = new Object[0];
                objectArray3[0] = "Tracking setState on: " + String.join((CharSequence)", ", b);
                ChatUtility.c(objectArray3);
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l10;
            objectArray4[1] = new Object[0];
            objectArray4[0] = "See latest.log for stack traces";
            ChatUtility.c(objectArray4);
        }
        if (StringDecryptor.a("r", (long)-6833601569423852894L, (long)l) == false) return;
        StringDecryptor.a("r", (Object)new Module[4], (long)-6669540125789985146L, (long)l);
    }

    static {
        d = 42699496384121L;
        long l = d ^ 0x788854C38BFBL;
        g = new HashMap(13);
        s5.b((Module[])new Module[3]);
        a = false;
        b = Set.of("NoRotate", "FastFall", "AutoArmor");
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

