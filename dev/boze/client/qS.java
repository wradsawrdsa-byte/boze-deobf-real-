/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.qC;
import dev.boze.client.qD;
import dev.boze.client.qE;
import dev.boze.client.qg_;
import dev.boze.client.qi_;
import dev.boze.client.qt_;
import dev.boze.client.vZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qS
implements MinecraftAccess {
    public static final qS a;
    private RenderTarget b;
    private final qC c;
    private int d;
    private static final long e;
    private static final Map h;

    private qS() {
        long l = e ^ 0x59AA9C472467L;
        long l10 = l ^ 0x93E855886F5L;
        this.c = new qC(0, 1.0f, l10, false);
        this.d = 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public RenderTarget a(Object[] objectArray) {
        RenderTarget renderTarget;
        block14: {
            int n = (Integer)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = (l = e ^ l) ^ 0x3F6759678DF3L;
            CallSite callSite = StringDecryptor.a("r", (long)-3445240239190119300L, (long)l);
            int n10 = n;
            if (callSite != false) {
                try {
                    if (n10 <= 0) {
                        return null;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n10 = n;
            }
            if (n10 != this.d) {
                this.d = n;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = n;
                this.c.j(objectArray2);
                this.c.k(new Object[]{Float.valueOf(1.0f)});
                this.c.l(new Object[]{false});
            }
            renderTarget = this.b;
            if (callSite == false) return renderTarget;
            try {
                if (renderTarget != null) break block14;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.b = new TextureTarget("Boze Star Bloom", qS.l.getWindow().getWidth(), qS.l.getWindow().getHeight(), true, GpuFormat.RGBA8_UNORM);
        }
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Star Bloom Clear", this.b.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f)), this.b.getDepthTextureView(), OptionalDouble.of(0.0)).close();
        renderTarget = this.b;
        return renderTarget;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int n11 = (Integer)objectArray[2];
        int n12 = (Integer)objectArray[3];
        int n13 = (Integer)objectArray[4];
        long l = ((long)n << 32 | (long)n10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ e;
        long l10 = l ^ 0x352991E48CACL;
        CallSite callSite = StringDecryptor.a("r", (long)-297799686792099950L, (long)l);
        qS qS2 = this;
        if (callSite != false) {
            block6: {
                try {
                    if (qS2.b == null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.b.resize(n12, n13);
            }
            qS2 = this;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        objectArray2[1] = n13;
        objectArray2[0] = n12;
        qS2.c.i(objectArray2);
    }

    static {
        e = 78980456182985L;
        h = new HashMap(13);
        a = new qS();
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

