/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.system.MemoryUtil
 */
package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.nio.ByteBuffer;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.lwjgl.system.MemoryUtil;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class wB
extends AbstractTexture {
    private static final long c = 121373945585L;
    private static final long h;

    public wB(int n, int n10, GpuFormat gpuFormat, FilterMode filterMode, long l, FilterMode filterMode2) {
        long l10 = (l = c ^ l) ^ 0x68CD56A6B7B4L;
        this(n, n10, gpuFormat, l10, filterMode, filterMode2, AddressMode.REPEAT);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public wB(int n, int n10, GpuFormat gpuFormat, long l, FilterMode filterMode, FilterMode filterMode2, AddressMode addressMode) {
        block5: {
            l = c ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)3436856981816443368L, (long)l);
            CallSite callSite2 = callSite;
            try {
                this.texture = RenderSystem.getDevice().createTexture("", (int)h, gpuFormat, n, n10, 1, 1);
                this.sampler = RenderSystem.getSamplerCache().getSampler(addressMode, addressMode, filterMode, filterMode2, false);
                this.textureView = RenderSystem.getDevice().createTextureView(this.texture);
                if (callSite2 != null) break block5;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)3354314209481990514L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)3354314209481990514L, (long)l);
                }
            }
            {
                StringDecryptor.a("r", (StringDecryptor.a("r", (long)3236332404661804637L, (long)l) == false ? 1 : 0) != 0, (long)3245364020981018504L, (long)l);
            }
        }
    }

    public int a(Object[] objectArray) {
        return this.getTexture().getWidth(0);
    }

    public int b(Object[] objectArray) {
        return this.getTexture().getHeight(0);
    }

    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = c ^ 0x6FF762056562L;
        if (wB.b() == null) {
            wB.b((String[])new String[4]);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -6897623974636119153L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                h = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

