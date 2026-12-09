/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.api.internal.interfaces.IWorldRender;
import dev.boze.api.render.ClientColor;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eg_;
import dev.boze.client.p8;
import dev.boze.client.qM;
import dev.boze.client.qk_;
import dev.boze.client.qq_;
import dev.boze.client.qs_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class jR
implements IWorldRender {
    private final qk_ a;
    private boolean b;
    private static final long c = 59203213073523L;
    private static final Map f = new HashMap(13);

    public jR() {
        long l = c ^ 0x2BB0A0F280B0L;
        long l10 = l ^ 0x6E051CE1ED6EL;
        this.a = new qk_(false, l10, true);
        this.b = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void start() {
        block5: {
            jR jR2;
            block6: {
                long l = c ^ 0x7EFF212A9F57L;
                String[] stringArray = ModuleRegistry.b();
                try {
                    jR2 = this;
                    if (stringArray == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw new RuntimeException(runtimeException);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw new RuntimeException(runtimeException2);
                    }
                }
                if (!jR2.b) break block6;
                throw new RuntimeException("World rendering session already started");
            }
            jR2 = this;
        }
        jR2.b = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void draw(PoseStack poseStack, RenderTarget renderTarget) {
        block5: {
            jR jR2;
            long l;
            block6: {
                long l10 = c ^ 0x5D279F0D68CFL;
                l = l10 ^ 0x639D9DCF2A63L;
                String[] stringArray = ModuleRegistry.b();
                try {
                    jR2 = this;
                    if (stringArray == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw new RuntimeException(runtimeException);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw new RuntimeException(runtimeException2);
                    }
                }
                if (jR2.b) break block6;
                throw new RuntimeException("World rendering session not started");
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = renderTarget;
            objectArray[0] = poseStack;
            this.a.d(objectArray);
            jR2 = this;
        }
        jR2.b = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void boxLines(ClientColor clientColor, float f, double d, double d9, double d10, double d11, double d12, double d13, float f5) {
        boolean bl;
        long l;
        block9: {
            boolean bl2;
            long l10 = c ^ 0xA6F734E6D23L;
            l = l10 ^ 0x732DD3FE328EL;
            String[] stringArray = ModuleRegistry.b();
            try {
                bl2 = this.b;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw new RuntimeException(runtimeException);
                }
                catch (RuntimeException runtimeException2) {
                    throw new RuntimeException(runtimeException2);
                }
            }
            if (bl2) break block9;
            throw new RuntimeException("World rendering session not started");
        }
        try {
            bl = clientColor instanceof eg_;
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        if (!bl) return;
        eg_ eg_2 = (eg_)clientColor;
        try {
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        float f10 = 1.0f - Math.max(0.0f, f5);
        float f11 = 1.0f + Math.min(0.0f, f5);
        Object[] objectArray = new Object[11];
        objectArray[10] = 0;
        objectArray[9] = Float.valueOf(f * f11);
        objectArray[8] = Float.valueOf(f * f10);
        objectArray[7] = eg_2.a(new Object[0]);
        objectArray[6] = d13;
        objectArray[5] = l;
        objectArray[4] = d12;
        objectArray[3] = d11;
        objectArray[2] = d10;
        objectArray[1] = d9;
        objectArray[0] = d;
        this.a.m(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void boxSides(ClientColor clientColor, float f, double d, double d9, double d10, double d11, double d12, double d13, float f5) {
        boolean bl;
        long l;
        block9: {
            boolean bl2;
            long l10 = c ^ 0x4470925DC5EEL;
            l = l10 ^ 0x5F67B4234203L;
            String[] stringArray = ModuleRegistry.b();
            try {
                bl2 = this.b;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw new RuntimeException(runtimeException);
                }
                catch (RuntimeException runtimeException2) {
                    throw new RuntimeException(runtimeException2);
                }
            }
            if (bl2) break block9;
            throw new RuntimeException("World rendering session not started");
        }
        try {
            bl = clientColor instanceof eg_;
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        if (!bl) return;
        eg_ eg_2 = (eg_)clientColor;
        try {
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        float f10 = 1.0f - Math.max(0.0f, f5);
        float f11 = 1.0f + Math.min(0.0f, f5);
        Object[] objectArray = new Object[11];
        objectArray[10] = 0;
        objectArray[9] = Float.valueOf(f * f11);
        objectArray[8] = l;
        objectArray[7] = Float.valueOf(f * f10);
        objectArray[6] = eg_2.a(new Object[0]);
        objectArray[5] = d13;
        objectArray[4] = d12;
        objectArray[3] = d11;
        objectArray[2] = d10;
        objectArray[1] = d9;
        objectArray[0] = d;
        this.a.j(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void side(ClientColor clientColor, float f, byte by, double d, double d9, double d10, double d11, double d12, double d13) {
        int n;
        eg_ eg_2;
        long l;
        block29: {
            int n10;
            int n11;
            block28: {
                block27: {
                    block26: {
                        block25: {
                            block24: {
                                boolean bl;
                                block23: {
                                    boolean bl2;
                                    long l10 = c ^ 0x247792380892L;
                                    l = l10 ^ 0x1979286DF53FL;
                                    String[] stringArray = ModuleRegistry.b();
                                    try {
                                        bl2 = this.b;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        try {
                                            throw new RuntimeException(runtimeException);
                                        }
                                        catch (RuntimeException runtimeException2) {
                                            throw new RuntimeException(runtimeException2);
                                        }
                                    }
                                    if (bl2) break block23;
                                    throw new RuntimeException("World rendering session not started");
                                }
                                try {
                                    bl = clientColor instanceof eg_;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw new RuntimeException(runtimeException);
                                }
                                if (!bl) return;
                                eg_2 = (eg_)clientColor;
                                try {
                                }
                                catch (RuntimeException runtimeException) {
                                    throw new RuntimeException(runtimeException);
                                }
                                n = 0;
                                try {
                                    if (by == 2) break block24;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw new RuntimeException(runtimeException);
                                }
                                n |= 2;
                            }
                            try {
                                if (by == 4) break block25;
                            }
                            catch (RuntimeException runtimeException) {
                                throw new RuntimeException(runtimeException);
                            }
                            n |= 4;
                        }
                        try {
                            if (by == 8) break block26;
                        }
                        catch (RuntimeException runtimeException) {
                            throw new RuntimeException(runtimeException);
                        }
                        n |= 8;
                    }
                    try {
                        if (by == 16) break block27;
                    }
                    catch (RuntimeException runtimeException) {
                        throw new RuntimeException(runtimeException);
                    }
                    n |= 0x10;
                }
                try {
                    if (by == 32) break block28;
                }
                catch (RuntimeException runtimeException) {
                    throw new RuntimeException(runtimeException);
                }
                n |= 0x20;
            }
            try {
                try {
                    if (by == 64) break block29;
                }
                catch (RuntimeException runtimeException) {
                    throw new RuntimeException(runtimeException);
                }
                n11 = n;
                n10 = 64;
            }
            catch (RuntimeException runtimeException) {
                throw new RuntimeException(runtimeException);
            }
            n = n11 | n10;
        }
        Object[] objectArray = new Object[10];
        objectArray[9] = n;
        objectArray[8] = Float.valueOf(f);
        objectArray[7] = eg_2.a(new Object[0]);
        objectArray[6] = d13;
        objectArray[5] = d12;
        objectArray[4] = d11;
        objectArray[3] = d10;
        objectArray[2] = l;
        objectArray[1] = d9;
        objectArray[0] = d;
        this.a.i(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void line(ClientColor clientColor, float f, double d, double d9, double d10, double d11, double d12, double d13) {
        boolean bl;
        long l;
        block9: {
            boolean bl2;
            long l10 = c ^ 0x72FFF424FE8EL;
            l = l10 ^ 0x7CEA6E6A76B6L;
            String[] stringArray = ModuleRegistry.b();
            try {
                bl2 = this.b;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw new RuntimeException(runtimeException);
                }
                catch (RuntimeException runtimeException2) {
                    throw new RuntimeException(runtimeException2);
                }
            }
            if (bl2) break block9;
            throw new RuntimeException("World rendering session not started");
        }
        try {
            bl = clientColor instanceof eg_;
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        if (!bl) return;
        eg_ eg_2 = (eg_)clientColor;
        try {
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        Object[] objectArray = new Object[10];
        objectArray[9] = Float.valueOf(f);
        objectArray[8] = Float.valueOf(f);
        objectArray[7] = eg_2.a(new Object[0]);
        objectArray[6] = d13;
        objectArray[5] = l;
        objectArray[4] = d12;
        objectArray[3] = d11;
        objectArray[2] = d10;
        objectArray[1] = d9;
        objectArray[0] = d;
        this.a.p(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void triangle(ClientColor clientColor, float f, double d, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        boolean bl;
        long l;
        block9: {
            boolean bl2;
            long l10 = c ^ 0x7ABBBFF90165L;
            l = l10 ^ 0xF3B9EEBEE37L;
            String[] stringArray = ModuleRegistry.b();
            try {
                bl2 = this.b;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw new RuntimeException(runtimeException);
                }
                catch (RuntimeException runtimeException2) {
                    throw new RuntimeException(runtimeException2);
                }
            }
            if (bl2) break block9;
            throw new RuntimeException("World rendering session not started");
        }
        try {
            bl = clientColor instanceof eg_;
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        if (!bl) return;
        eg_ eg_2 = (eg_)clientColor;
        try {
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        Object[] objectArray = new Object[12];
        objectArray[11] = Float.valueOf(f);
        objectArray[10] = eg_2.a(new Object[0]);
        objectArray[9] = d16;
        objectArray[8] = l;
        objectArray[7] = d15;
        objectArray[6] = d14;
        objectArray[5] = d13;
        objectArray[4] = d12;
        objectArray[3] = d11;
        objectArray[2] = d10;
        objectArray[1] = d9;
        objectArray[0] = d;
        this.a.q(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void shaderBoxSides(ClientColor var1_1, float var2_2, double var3_3, double var5_4, double var7_5, double var9_6, double var11_7, double var13_8, float var15_9) {
        long v0 = 0L;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        long var16_10 = 0L;
        long var18_11 = 0L;
        long var20_12 = 0L;
        long var22_13 = 0L;
        long var24_14 = 0L;
        long var26_15 = 0L;
        Object var28_16 = null;
        Object var29_17 = null;
        Object var30_18 = null;
        Object var31_19 = null;
        Object var32_20 = null;
        block9: {
            block8: {
                v0 = var16_10 = jR.c ^ 92178079227966L;
                var18_11 = v0 ^ 120331741245711L;
                var20_12 = v0 ^ 19534779015562L;
                var22_13 = v0 ^ 97672737095782L;
                var24_14 = v0 ^ 80001413523411L;
                var26_15 = v0 ^ 5897136264993L;
                var28_16 = ModuleRegistry.b();
                try {
                    v1 = var1_1;
                    if (var28_16 == null) break block8;
                }
                catch (RuntimeException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (RuntimeException v3) {
                        throw new RuntimeException(v3);
                    }
                }
                {
                    if (!(v1 instanceof eg_)) { /* pseudo: GOTO lbl30 */ }
                }
                v1 = var1_1;
            }
            var29_17 = (eg_)v1;
            try {
                if (var28_16 != null) break block9;
lbl30:
                // 2 sources

                return;
            }
            catch (RuntimeException v4) {
                throw new RuntimeException(v4);
            }
        }
        var30_18 = 1.0f - Math.max(0.0f, var15_9);
        var31_19 = 1.0f + Math.min(0.0f, var15_9);
        var32_20 = var29_17.a(new Object[0]);
        v5 = new Object[2];
        v5[1] = var32_20;
        v5[0] = var18_11;
        this.a(v5);
        v6 = new Object[2];
        v6[1] = var32_20;
        v6[0] = var20_12;
        v7 = new Object[1];
        v7[0] = var22_13;
        v8 = new Object[11];
        v8[10] = 0;
        v8[9] = Float.valueOf(var2_2 * var31_19);
        v8[8] = var24_14;
        v8[7] = Float.valueOf(var2_2 * var30_18);
        v8[6] = var32_20.a(v7);
        v8[5] = var13_8;
        v8[4] = var11_7;
        v8[3] = var9_6;
        v8[2] = var7_5;
        v8[1] = var5_4;
        v8[0] = var3_3;
        this.a(v6).j(v8);
        v9 = new Object[2];
        v9[1] = var26_15;
        v9[0] = var32_20;
        this.b(v9);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void shaderSide(ClientColor clientColor, float f, byte by, double d, double d9, double d10, double d11, double d12, double d13, float f5) {
        int n;
        qq_ qq_2;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        block25: {
            int n10;
            int n11;
            block24: {
                block23: {
                    block22: {
                        block21: {
                            block20: {
                                ClientColor clientColor2;
                                long l14;
                                long l15 = l14 = c ^ 0x66439F31B56AL;
                                l13 = l15 ^ 0x58E6942BA45BL;
                                l12 = l15 ^ 0x2452350AF4DEL;
                                l11 = l15 ^ 0x6D434A561532L;
                                l10 = l15 ^ 0x7D54B94F3287L;
                                l = l15 ^ 0x30CB762CC275L;
                                String[] stringArray = ModuleRegistry.b();
                                ClientColor clientColor3 = clientColor;
                                {
                                    if (true) { // pseudo catch (RuntimeException runtimeException)
                                        throw new RuntimeException(runtimeException);
                                    }
                                }
                                try {
                                    if (!(clientColor3 instanceof eg_)) return;
                                    clientColor2 = clientColor;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw new RuntimeException(runtimeException);
                                }
                                eg_ eg_2 = (eg_)clientColor2;
                                try {
                                }
                                catch (RuntimeException runtimeException) {
                                    throw new RuntimeException(runtimeException);
                                }
                                qq_2 = eg_2.a(new Object[0]);
                                n = 0;
                                try {
                                    if (by == 2) break block20;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw new RuntimeException(runtimeException);
                                }
                                n |= 2;
                            }
                            try {
                                if (by == 4) break block21;
                            }
                            catch (RuntimeException runtimeException) {
                                throw new RuntimeException(runtimeException);
                            }
                            n |= 4;
                        }
                        try {
                            if (by == 8) break block22;
                        }
                        catch (RuntimeException runtimeException) {
                            throw new RuntimeException(runtimeException);
                        }
                        n |= 8;
                    }
                    try {
                        if (by == 16) break block23;
                    }
                    catch (RuntimeException runtimeException) {
                        throw new RuntimeException(runtimeException);
                    }
                    n |= 0x10;
                }
                try {
                    if (by == 32) break block24;
                }
                catch (RuntimeException runtimeException) {
                    throw new RuntimeException(runtimeException);
                }
                n |= 0x20;
            }
            try {
                if (by == 64) break block25;
                n11 = n;
                n10 = 64;
            }
            catch (RuntimeException runtimeException) {
                throw new RuntimeException(runtimeException);
            }
            n = n11 | n10;
        }
        float f10 = 1.0f - Math.max(0.0f, f5);
        float f11 = 1.0f + Math.min(0.0f, f5);
        Object[] objectArray = new Object[2];
        objectArray[1] = qq_2;
        objectArray[0] = l13;
        this.a(objectArray);
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = qq_2;
            objectArray2[0] = l12;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            Object[] objectArray4 = new Object[11];
            objectArray4[10] = n;
            objectArray4[9] = Float.valueOf(f * f11);
            objectArray4[8] = l10;
            objectArray4[7] = Float.valueOf(f * f10);
            objectArray4[6] = qq_2.a(objectArray3);
            objectArray4[5] = d13;
            objectArray4[4] = d12;
            objectArray4[3] = d11;
            objectArray4[2] = d10;
            objectArray4[1] = d9;
            objectArray4[0] = d;
            this.a(objectArray2).j(objectArray4);
        }
        catch (Throwable throwable) {
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l;
            objectArray5[0] = qq_2;
            this.b(objectArray5);
            throw throwable;
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = qq_2;
        this.b(objectArray6);
    }

    private void a(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                qq_ qq_2 = (qq_)objectArray[1];
                l = c ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)1557800698151596040L, (long)l);
                bl = qq_2 instanceof qs_;
                if (callSite == null) break block2;
                if (!bl) break block3;
                bl = true;
            }
            p8.a = bl;
        }
    }

    private void b(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                qq_ qq_2 = (qq_)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)8336166581892093478L, (long)l);
                bl = qq_2 instanceof qs_;
                if (callSite == null) break block2;
                if (!bl) break block3;
                bl = false;
            }
            p8.a = bl;
        }
    }

    // removed duplicate method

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

