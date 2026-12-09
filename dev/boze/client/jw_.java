/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.internal.interfaces.IBillboard;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.tV;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

public class jw_
implements IBillboard {
    private final Vector3d a = new Vector3d();
    private boolean b = false;
    private static final long c = 12512640565301L;
    private static final Map f = new HashMap(13);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean start(Vec3 vec3, GuiGraphicsExtractor guiGraphicsExtractor, double d, double d9, double d10) {
        block12: {
            boolean bl;
            jw_ jw_2;
            String[] stringArray;
            long l;
            block10: {
                block11: {
                    long l10 = c ^ 0x67F24E3A8C14L;
                    l = l10 ^ 0x51B1704BFF99L;
                    stringArray = ModuleRegistry.b();
                    try {
                        jw_2 = this;
                        if (stringArray == null) break block10;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw new RuntimeException(runtimeException);
                        }
                        catch (RuntimeException runtimeException2) {
                            throw new RuntimeException(runtimeException2);
                        }
                    }
                    if (!jw_2.b) break block11;
                    throw new RuntimeException("Billboard rendering session already started");
                }
                jw_2 = this;
            }
            jw_2.a.set(vec3.x, vec3.y, vec3.z);
            double d11 = tV.d.distance(this.a);
            double d12 = Math.max(d9, Math.min(d10, 1.0 / d11)) * d * 3.0;
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = d12;
                objectArray[1] = this.a;
                objectArray[0] = l;
                bl = tV.b(objectArray);
                if (stringArray == null) return bl;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw new RuntimeException(runtimeException);
                }
                catch (RuntimeException runtimeException3) {
                    throw new RuntimeException(runtimeException3);
                }
            }
            if (bl) break block12;
            return false;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = guiGraphicsExtractor;
        objectArray[0] = this.a;
        tV.c(objectArray);
        this.b = true;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean start(Vec3 vec3, GuiGraphicsExtractor guiGraphicsExtractor, double d) {
        block12: {
            boolean bl;
            jw_ jw_2;
            String[] stringArray;
            long l;
            block10: {
                block11: {
                    long l10 = c ^ 0x6DAD875B03B0L;
                    l = l10 ^ 0x5BEEB92A703DL;
                    stringArray = ModuleRegistry.b();
                    try {
                        jw_2 = this;
                        if (stringArray == null) break block10;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw new RuntimeException(runtimeException);
                        }
                        catch (RuntimeException runtimeException2) {
                            throw new RuntimeException(runtimeException2);
                        }
                    }
                    if (!jw_2.b) break block11;
                    throw new RuntimeException("Billboard rendering session already started");
                }
                jw_2 = this;
            }
            jw_2.a.set(vec3.x, vec3.y, vec3.z);
            double d9 = tV.d.distance(this.a);
            double d10 = Math.max(0.5, 1.0 - d9 * 0.01) * d;
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = d10;
                objectArray[1] = this.a;
                objectArray[0] = l;
                bl = tV.b(objectArray);
                if (stringArray == null) return bl;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw new RuntimeException(runtimeException);
                }
                catch (RuntimeException runtimeException3) {
                    throw new RuntimeException(runtimeException3);
                }
            }
            if (bl) break block12;
            return false;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = guiGraphicsExtractor;
        objectArray[0] = this.a;
        tV.c(objectArray);
        this.b = true;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void stop(GuiGraphicsExtractor guiGraphicsExtractor) {
        block5: {
            jw_ jw_2;
            block6: {
                long l = c ^ 0x3566F3F60389L;
                String[] stringArray = ModuleRegistry.b();
                try {
                    jw_2 = this;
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
                if (jw_2.b) break block6;
                throw new RuntimeException("Billboard rendering session not started");
            }
            tV.f(new Object[]{guiGraphicsExtractor});
            jw_2 = this;
        }
        jw_2.b = false;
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

