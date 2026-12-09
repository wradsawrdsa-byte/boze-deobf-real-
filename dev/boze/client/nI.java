/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.gP;
import dev.boze.client.gr_;
import dev.boze.client.kd_;
import dev.boze.client.lc_;
import dev.boze.client.r1;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.CameraType;
import net.minecraft.client.Options;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nI
extends Module {
    public static final nI x;
    private final BooleanOption y;
    private float z;
    private float A;
    private float B;
    private float C;
    private CameraType D;
    private long E;
    private static final long F;
    private static final Map I;

    public nI() {
        long l = F ^ 0x37CECE8CA8B6L;
        long l10 = l ^ 0x2A10A703AFF9L;
        super("FreeLook", "Look around in third person, without rotating player", ModuleCategory.Render, l10);
        this.y = new BooleanOption("Ghost", false, "Ghost mode\nWon't let you rotate your player with arrow keys\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = F ^ 0x468892349E8FL;
                    long l10 = l ^ 0x7641B66DBE0DL;
                    int n = di_.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        bl = lc_.x.b(objectArray);
                        if (n != 0) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.D = null;
        this.E = 0L;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void k(Object[] objectArray) {
        long l;
        long l10;
        block5: {
            long l11 = (Long)objectArray[0];
            long l12 = l11;
            long l13 = l12 ^ 0x6DC56EF633CEL;
            l10 = l12 ^ 0x12BF3D253F31L;
            l = l12 ^ 0xB51891262BFL;
            CallSite callSite = StringDecryptor.a("r", (long)-474428359885655311L, (long)l11);
            if (callSite == false) return;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            if (r1.a(objectArray2)) break block5;
            return;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        this.B = this.z = kd_.x.d(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        this.C = this.A = kd_.x.c(objectArray4);
        this.D = nI.l.options.getCameraType();
        nI.l.options.setCameraType(CameraType.THIRD_PERSON_BACK);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        CameraType cameraType;
        Options options;
        block5: {
            long l = F ^ 0x1E981E44C703L;
            int n = di_.b();
            try {
                options = nI.l.options;
                cameraType = this.D;
                if (n != 0) break block5;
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
                cameraType = cameraType != null ? this.D : CameraType.FIRST_PERSON;
            }
        }
        options.setCameraType(cameraType);
        this.D = null;
    }

    public void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        this.z = this.B;
        this.A = this.C;
        this.B = (float)((double)this.B + d);
        this.C = (float)((double)this.C + d9);
        this.C = Mth.clamp(this.C, -90.0f, 90.0f);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float b(Object[] objectArray) {
        float f;
        float f5;
        float f10;
        block5: {
            long l = (Long)objectArray[0];
            f10 = ((Float)objectArray[1]).floatValue();
            l = F ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-6307255313088142365L, (long)l);
            f5 = f10;
            f = 1.0f;
            if (callSite == false) return Mth.lerp(f5, f, this.B);
            if (f5 != f) break block5;
            return this.B;
        }
        f5 = f10;
        f = this.z;
        return Mth.lerp(f5, f, this.B);
    }

    @EventHandler
    public void a(gr_ gr_2) {
        this.z = this.B;
        this.A = this.C;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gP gP2) {
        boolean bl;
        float f;
        float f5;
        float f10;
        block31: {
            block32: {
                int n;
                block29: {
                    block30: {
                        block27: {
                            block28: {
                                block26: {
                                    Options options;
                                    block25: {
                                        boolean bl2;
                                        block24: {
                                            long l;
                                            block23: {
                                                long l10;
                                                long l11 = l10 = F ^ 0x4303FBAD4BE5L;
                                                long l12 = l11 ^ 0x7557C017417EL;
                                                l = l11 ^ 0x73CADFF46B67L;
                                                n = di_.c();
                                                try {
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l12;
                                                    bl2 = r1.a(objectArray);
                                                    if (n == 0) break block23;
                                                    if (!bl2) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException matchException) {
                                                    throw new RuntimeException(matchException);
                                                }
                                                bl2 = this.y.a();
                                            }
                                            try {
                                                if (n == 0) break block24;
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
                                                if (bl2) return;
                                            }
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l;
                                            bl2 = lc_.x.b(objectArray);
                                        }
                                        if (bl2) {
                                            return;
                                        }
                                        try {
                                            options = nI.l.options;
                                            if (n == 0) break block25;
                                        }
                                        catch (MatchException matchException) {
                                            try {
                                                throw new RuntimeException(matchException);
                                            }
                                            catch (MatchException matchException3) {
                                                throw new RuntimeException(matchException3);
                                            }
                                        }
                                        {
                                            if (options.getCameraType() == CameraType.THIRD_PERSON_BACK) break block26;
                                        }
                                        options = nI.l.options;
                                    }
                                    options.setCameraType(CameraType.THIRD_PERSON_BACK);
                                }
                                f10 = (float)(System.currentTimeMillis() - this.E) / 5.0f;
                                this.E = System.currentTimeMillis();
                                f5 = 0.0f;
                                f = 0.0f;
                                try {
                                    bl = InputConstants.isKeyDown(l.getWindow(), 263);
                                    if (n == 0) break block27;
                                    if (!bl) break block28;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                f5 -= f10;
                            }
                            bl = InputConstants.isKeyDown(l.getWindow(), 262);
                        }
                        try {
                            if (n == 0) break block29;
                            if (!bl) break block30;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        f5 += f10;
                    }
                    bl = InputConstants.isKeyDown(l.getWindow(), 265);
                }
                try {
                    if (n == 0) break block31;
                    if (!bl) break block32;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                f -= f10;
            }
            try {
                bl = InputConstants.isKeyDown(l.getWindow(), 264);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        if (bl) {
            f += f10;
        }
        nI.l.player.setYRot(nI.l.player.getYRot() + f5);
        nI.l.player.setXRot(Mth.clamp(nI.l.player.getXRot() + f, -90.0f, 90.0f));
    }

    static {
        F = 116656600041091L;
        I = new HashMap(13);
        x = new nI();
    }

    private static String b(byte[] byArray) {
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

