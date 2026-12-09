/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.PointerBuffer
 *  org.lwjgl.system.MemoryStack
 *  org.lwjgl.system.MemoryUtil
 *  org.lwjgl.util.freetype.FT_Face
 *  org.lwjgl.util.freetype.FreeType
 */
package dev.boze.client;

import com.mojang.blaze3d.font.GlyphProvider;
import com.mojang.blaze3d.font.TrueTypeGlyphProvider;
import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.qj_;
import dev.boze.client.sQ;
import dev.boze.client.sR;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.font.FontOption;
import net.minecraft.client.gui.font.FontSet;
import net.minecraft.client.gui.font.providers.FreeTypeUtil;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FreeType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class qp_ {
    private static volatile FontSet a;
    private static volatile List b;
    private static volatile String c;
    private static volatile GlyphProvider d;
    private static final long e;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void a(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        long var1_2 = 0L;
        String var3_1 = null;
        long var4_3 = 0L;
        Object var6_4 = null;
        block13: {
            var3_1 = (String)var0[0];
            var1_2 = (Long)var0[1];
            var4_3 = (var1_2 = qp_.e ^ var1_2) ^ 83294078277956L;
            var6_4 = StringDecryptor.a("r", (long)4339885600095060747L, (long)var1_2);
            try {
                v0 = var3_1;
                if (var6_4 != null) break block13;
            }
            catch (IllegalStateException v1) {
                try {
                    throw StringDecryptor.a("r", (Object)v1, (long)4504527080511706488L, (long)var1_2);
                }
                catch (IllegalStateException v2) {
                    try {
                        throw StringDecryptor.a("r", (Object)v2, (long)4504527080511706488L, (long)var1_2);
                    }
                    catch (IllegalStateException v3) {
                        try {
                            throw StringDecryptor.a("r", (Object)v3, (long)4504527080511706488L, (long)var1_2);
                        }
                        catch (IllegalStateException v4) {
                            throw StringDecryptor.a("r", (Object)v4, (long)4504527080511706488L, (long)var1_2);
                        }
                    }
                }
            }
            {
                if (v0 == null) { /* pseudo: GOTO lbl_1000 */ }
                v5 = var3_1;
            }
            if (v5.isBlank()) lbl_1000:
            // 2 sources

            {
                v0 = "vanilla";
            } else {
                v0 = var3_1;
            }
        }
        qp_.c = v0;
        v6 = new Object[1];
        v6[0] = var4_3;
        qp_.c(v6);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        block5: {
            FontSet fontSet = (FontSet)objectArray[0];
            List list = (List)objectArray[1];
            long l = (Long)objectArray[2];
            l = e ^ l;
            try {
                a = fontSet;
                b = List.copyOf(list);
                if (d != null) break block5;
            }
            catch (IllegalStateException illegalStateException) {
                try {
                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)-4079400751968293736L, (long)l);
                }
                catch (IllegalStateException illegalStateException2) {
                    throw StringDecryptor.a("r", (Object)illegalStateException2, (long)-4079400751968293736L, (long)l);
                }
            }
            {
                if ("vanilla".equals(c)) return;
            }
        }
        qp_.d();
    }

    /*
     * Unable to fully structure code
     */
    private static void c(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        long var1_1 = 0L;
        Object var3_3 = null;
        Object var4_2 = null;
        block10: {
            block9: {
                var1_1 = (Long)var0[0];
                var1_1 = qp_.e ^ var1_1;
                var4_2 = Minecraft.getInstance();
                var3_3 = StringDecryptor.a("r", (long)1376470040920058923L, (long)var1_1);
                try {
                    if (var4_2 != null) break block9;
                }
                catch (IllegalStateException v0) {
                    throw StringDecryptor.a("r", (Object)v0, (long)1270896094673975896L, (long)var1_1);
                }
                return;
            }
            try {
                try {
                    if (!var4_2.isSameThread()) {
                    }
                    // pseudo: GOTO lbl27
                }
                catch (IllegalStateException v1) {
                    throw StringDecryptor.a("r", (Object)v1, (long)1270896094673975896L, (long)var1_1);
                }
                v2 = var4_2;
            }
            catch (IllegalStateException v3) {
                throw StringDecryptor.a("r", (Object)v3, (long)1270896094673975896L, (long)var1_1);
            }
            try {
                // pseudo: v2.execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, d(), ()V)());
                break block10;
lbl27:
                // 1 sources

                qp_.d();
            }
            catch (IllegalStateException v4) {
                throw StringDecryptor.a("r", (Object)v4, (long)1270896094673975896L, (long)var1_1);
            }
        }
    }

    private static synchronized void d() {
        block2: {
            long l;
            long l10 = l = e ^ 0x457C0A6C3910L;
            long l11 = l10 ^ 0x5FE1121D7400L;
            long l12 = l10 ^ 0x14237ADC177BL;
            String string = qj_.b();
            Object[] objectArray = new Object[2];
            objectArray[1] = c;
            objectArray[0] = l11;
            GlyphProvider glyphProvider = qp_.a(objectArray);
            GlyphProvider glyphProvider2 = d;
            d = glyphProvider;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            qp_.e(objectArray2);
            String string2 = string;
            try {
                if (glyphProvider2 == null) break block2;
            }
            catch (IllegalStateException illegalStateException) {
                throw qp_.a((Throwable)illegalStateException);
            }
            glyphProvider2.close();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void e(Object[] objectArray) {
        Set set;
        List list;
        FontSet fontSet;
        block12: {
            CallSite callSite;
            block11: {
                long l;
                long l10;
                block10: {
                    l10 = (Long)objectArray[0];
                    l = (l10 = e ^ l10) ^ 0x7D11C25B6A55L;
                    fontSet = a;
                    callSite = StringDecryptor.a("r", (long)3150010026056209542L, (long)l10);
                    list = b;
                    try {
                        if (fontSet == null) return;
                    }
                    catch (IllegalStateException illegalStateException) {
                        try {
                            throw StringDecryptor.a("r", (Object)illegalStateException, (long)2958302124507071221L, (long)l10);
                        }
                        catch (IllegalStateException illegalStateException2) {
                            throw StringDecryptor.a("r", (Object)illegalStateException2, (long)2958302124507071221L, (long)l10);
                        }
                    }
                    {
                        if (list != null) break block10;
                        return;
                    }
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                set = qp_.a(objectArray2);
                try {
                    if (callSite != null) break block11;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)2958302124507071221L, (long)l10);
                    }
                    catch (IllegalStateException illegalStateException3) {
                        throw StringDecryptor.a("r", (Object)illegalStateException3, (long)2958302124507071221L, (long)l10);
                    }
                }
                {
                    if (d != null) break block12;
                }
                fontSet.reload(list, set);
            }
            if (callSite == null) return;
        }
        ArrayList<GlyphProvider.Conditional> arrayList = new ArrayList<GlyphProvider.Conditional>(list.size() + 1);
        arrayList.add(new GlyphProvider.Conditional(d, FontOption.Filter.ALWAYS_PASS));
        arrayList.addAll(list);
        fontSet.reload(arrayList, set);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        e = 36289647523428L;
        c = "vanilla";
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

