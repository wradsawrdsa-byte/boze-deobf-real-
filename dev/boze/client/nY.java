/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.stb.STBImage
 *  org.lwjgl.system.MemoryStack
 */
package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dn_;
import dev.boze.client.j_;
import dev.boze.client.rD;
import dev.boze.client.uA;
import dev.boze.client.wB;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nY
extends Module
implements j_ {
    public static final nY x;
    public final FloatOption y;
    public final FloatOption z;
    public final IntOption A;
    public final ModeOption B;
    public final FloatOption C;
    public final IntOption D;
    public final FloatOption E;
    public final BooleanOption F;
    public final rD G;
    public final FloatOption H;
    public final IntOption I;
    private String J;
    private wB K;
    private static final long L;
    private static final Map O;
    private static final long P;

    @Override
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x7A8C2E8A91B6L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return uA.a(objectArray2);
    }

    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x55D3450E345BL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return uA.b(objectArray2);
    }

    private nY() {
        long l;
        long l10 = l = L ^ 0x76CDC9AFE7D3L;
        long l11 = l10 ^ 0x99C275AF147L;
        long l12 = l10 ^ 0x20FD611E3607L;
        long l13 = l10 ^ 0x62B8432DED17L;
        super("Shader", "Configure shader for 3D renders", ModuleCategory.Render, l13);
        this.y = new FloatOption("Fill", 0.1f, 0.0f, 1.0f, 0.01f, "Opacity of shader fill\nSet to 0 to disable fill\n");
        this.z = new FloatOption("Outline", 1.0f, 0.1f, 1.0f, 0.01f, "Opacity of shader outline\n");
        this.A = new IntOption("Radius", 1, 0, (int)P, 1, "Radius of shader outline\nSet to 0 to disable outline\n");
        this.B = new ModeOption("Quality", dn_.High, "Outline quality\nHigher quality means more fps impact\nLower quality can cause artifacts\n", () -> {
            int n;
            long l = L ^ 0x1A810CD4511CL;
            int n10 = di_.b();
            try {
                n = this.A.a(new Object[0]);
                if (n10 != 0) return n != 0;
            }
            catch (MatchException matchException) {
                try {
                    throw nY.a((Throwable)matchException);
                }
                catch (MatchException matchException2) {
                    throw nY.a((Throwable)matchException2);
                }
            }
            if (n <= 3) return 0 != 0;
            return 1 != 0;
        });
        this.C = new FloatOption("Glow", 0.0f, 0.0f, 0.5f, 0.01f, "Glow intensity of outline\nSet to 0 to disable glow\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = L ^ 0x6DC2785397B9L;
                    int n = di_.b();
                    try {
                        bl = this.A.a(new Object[0]).intValue();
                        if (n != 0) break block2;
                        if (bl <= false) break block3;
                    }
                    catch (MatchException matchException) {
                        throw nY.a((Throwable)matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.D = new IntOption("Bloom", 0, 0, 5, 1, "Bloom passes\nSet to 0 to disable bloom\n");
        this.E = new FloatOption("Spread", 1.0f, 1.0f, 5.0f, 0.01f, "Spread of bloom", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = L ^ 0x22CF7A8FFE3FL;
                    int n = di_.b();
                    try {
                        bl = this.D.a(new Object[0]).intValue();
                        if (n != 0) break block2;
                        if (bl <= false) break block3;
                    }
                    catch (MatchException matchException) {
                        throw nY.a((Throwable)matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, l11, this.D);
        this.F = new BooleanOption("KeepOriginal", false, l12, "Keep original un-blurred output\nThen, add blur on top of it\nInstead of replacing original output with blurred one\n", (Option)this.D);
        this.G = new rD("Image", "", "Image to use for shader\nSet ImageOpacity to 0 to disable\n");
        this.H = new FloatOption("ImageOpacity", 0.5f, 0.0f, 1.0f, 0.01f, "Opacity of image for fill", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = L ^ 0x3E3E2A0E6AF2L;
                    int n = di_.c();
                    try {
                        bl = this.G.b(new Object[0]).isEmpty();
                        if (n == 0) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw nY.a((Throwable)matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.I = new IntOption("Thickness", 3, 1, 5, 1, "Bloom passes for Line shader mode\nHigher = thicker bloom\n");
        this.J = "";
        this.K = null;
        this.h(new Object[0]);
    }

    /*
     * Unable to fully structure code
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        L = 109619782994696L;
        O = new HashMap(13);
        long l = L ^ 0x7EFE7634A019L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 2578964134837007176L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                P = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new nY();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

