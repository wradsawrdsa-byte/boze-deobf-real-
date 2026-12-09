/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.internal.interfaces.IHudRender;
import dev.boze.api.render.ClientColor;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.eg_;
import dev.boze.client.nM;
import dev.boze.client.qj_;
import java.util.HashMap;
import java.util.Map;

public class jB
implements IHudRender {
    private boolean a = false;
    private static final long b = 91494167103448L;
    private static final Map e = new HashMap(13);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void start() {
        block5: {
            jB jB2;
            block6: {
                long l = b ^ 0x7C42407AED0CL;
                String[] stringArray = ModuleRegistry.b();
                try {
                    jB2 = this;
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
                if (!jB2.a) break block6;
                throw new RuntimeException("HUD rendering session already started");
            }
            jB2 = this;
        }
        jB2.a = true;
        qj_.c(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void draw() {
        block5: {
            jB jB2;
            long l;
            block6: {
                long l10 = b ^ 0x5728A35A9A9EL;
                l = l10 ^ 0x16D4F2530D85L;
                String[] stringArray = ModuleRegistry.b();
                try {
                    jB2 = this;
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
                if (jB2.a) break block6;
                throw new RuntimeException("HUD rendering session not started");
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            qj_.d(objectArray);
            jB2 = this;
        }
        jB2.a = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void line(ClientColor clientColor, float f, double d, double d9, double d10, double d11) {
        boolean bl;
        long l;
        block9: {
            boolean bl2;
            long l10 = b ^ 0x7B0E6AC56A9FL;
            l = l10 ^ 0xF150A747292L;
            String[] stringArray = ModuleRegistry.b();
            try {
                bl2 = this.a;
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
            throw new RuntimeException("HUD rendering session not started");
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
        Object[] objectArray = new Object[7];
        objectArray[6] = Float.valueOf(f);
        objectArray[5] = eg_2.a(new Object[0]);
        objectArray[4] = d11;
        objectArray[3] = l;
        objectArray[2] = d10;
        objectArray[1] = d9;
        objectArray[0] = d;
        qj_.m(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void quad(ClientColor clientColor, float f, double d, double d9, double d10, double d11) {
        boolean bl;
        long l;
        block9: {
            boolean bl2;
            long l10 = b ^ 0x3C7F9F320E0DL;
            l = l10 ^ 0x40991ED55C31L;
            String[] stringArray = ModuleRegistry.b();
            try {
                bl2 = this.a;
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
            throw new RuntimeException("HUD rendering session not started");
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
        Object[] objectArray = new Object[7];
        objectArray[6] = Float.valueOf(f);
        objectArray[5] = eg_2.a(new Object[0]);
        objectArray[4] = d11;
        objectArray[3] = l;
        objectArray[2] = d10;
        objectArray[1] = d9;
        objectArray[0] = d;
        qj_.j(objectArray);
    }

    @Override
    public double getScale() {
        return nM.x.A.a(new Object[0]);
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

