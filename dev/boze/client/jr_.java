/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.Globals;
import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.sH;
import dev.boze.client.sQ;
import java.lang.invoke.CallSite;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

public class jr_ {
    private static final long a = 23501036312337L;
    private static final Map d = new HashMap(13);

    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = a ^ l) ^ 0x247E68E4FFF2L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = sQ.g;
        objectArray2[1] = l10;
        objectArray2[0] = "addonDir";
        jr_.c(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            l = a ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-8403353729144904989L, (long)l);
            boolean bl = sH.a();
            if (callSite == null) {
                try {
                    if (!bl) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                sH.Z(false);
                bl = false;
            }
            sH.aa(bl);
        }
    }

    private static void c(Object[] objectArray) {
        String string = (String)objectArray[0];
        ((Long)objectArray[1]).longValue();
        Object object = objectArray[2];
        try {
            Field field = Globals.class.getDeclaredField(string);
            field.setAccessible(true);
            field.set(null, object);
        }
        catch (IllegalAccessException | NoSuchFieldException reflectiveOperationException) {
            Boze.a.error("Failed to initialize Boze globals, exiting");
            Minecraft.getInstance().exitWorldAndClose();
        }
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

