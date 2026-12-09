/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.gT;
import dev.boze.client.mixininterfaces.ISimpleOption;
import dev.boze.client.oa_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import meteordevelopment.orbit.EventHandler;
import org.joml.Matrix4f;

public class n6
extends Module {
    public static final n6 x;
    public final IntOption y;
    public final FloatOption z;
    public final FloatOption A;
    public final FloatOption B;
    private final Matrix4f C;
    private final Matrix4f D;
    private final Matrix4f E;
    private static final long F;
    private static final Map I;

    public n6() {
        long l = F ^ 0x7B8B3FD820B7L;
        long l10 = l ^ 0x64D896715694L;
        super("ViewTweaks", "Tweaks for camera and view settings", ModuleCategory.Render, l10);
        this.y = new IntOption("FOV", 120, 1, 179, 1, "In-game FOV");
        this.z = new FloatOption("Ratio", 1.5f, 0.1f, 3.0f, 0.1f, "Aspect ratio");
        this.A = new FloatOption("ViewDistMod", 1.0f, 0.1f, 2.0f, 0.1f, "View distance modifier");
        this.B = new FloatOption("FovMod", 1.0f, 0.1f, 2.0f, 0.1f, "FOV modifier");
        this.C = new Matrix4f();
        this.D = new Matrix4f();
        this.E = new Matrix4f();
        this.y.f(new Object[]{n -> {
            long l = F ^ 0x61256905A0BAL;
            try {
                if (this.m(new Object[0])) {
                    ((ISimpleOption)((Object)n6.l.options.fov())).boze$setOptionValue(n);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gT gT2) {
        boolean bl;
        block7: {
            long l = F ^ 0x382B81794F55L;
            int n = di_.c();
            try {
                bl = Objects.equals(n6.l.options.fov().get(), this.y.a(new Object[0]));
                if (n == 0) break block7;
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
                if (bl) return;
            }
            bl = oa_.x.m(new Object[0]);
        }
        try {
            if (bl) return;
            ((ISimpleOption)((Object)n6.l.options.fov())).boze$setOptionValue(this.y.a(new Object[0]));
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Matrix4f a(Object[] objectArray) {
        float f;
        Matrix4f matrix4f;
        Matrix4f matrix4f2;
        block5: {
            matrix4f2 = (Matrix4f)objectArray[0];
            matrix4f = (Matrix4f)objectArray[1];
            f = ((Float)objectArray[2]).floatValue();
            long l = (Long)objectArray[3];
            l = F ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-2484261917743720931L, (long)l);
            n6 n62 = this;
            if (callSite == false) return n62.C.set(matrix4f2);
            try {
                if (StringDecryptor.a("\u00fd", (Object)n62, (Object)new Object[0], (long)-2475421013606992840L, (long)l) != false) break block5;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n62 = this;
            return n62.C.set(matrix4f2);
        }
        float f5 = (float)(2.0 * Math.atan(1.0 / (double)matrix4f.m11()));
        float f10 = (float)l.getWindow().getWidth() / (float)l.getWindow().getHeight() * this.z.a(new Object[0]).floatValue();
        this.C.setPerspective(f5 * this.B.a(new Object[0]).floatValue(), f10, f * this.A.a(new Object[0]).floatValue(), 0.05f, RenderSystem.getDevice().getDeviceInfo().isZZeroToOne());
        matrix4f.invert(this.D).mul(matrix4f2);
        return this.C.mul(this.D);
    }

    public Matrix4f b(Object[] objectArray) {
        return this.C;
    }

    public Matrix4f c(Object[] objectArray) {
        Matrix4f matrix4f = (Matrix4f)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        long l = (Long)objectArray[2];
        l = F ^ l;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)116697153025878019L, (long)l) == false) {
            return matrix4f;
        }
        float f5 = (float)(2.0 * Math.atan(1.0 / (double)matrix4f.m11()));
        float f10 = matrix4f.m11() / matrix4f.m00();
        return this.E.setPerspective(f5 * Math.max(1.0f, this.B.a(new Object[0]).floatValue()), f10 * Math.max(1.0f, this.z.a(new Object[0]).floatValue()), 0.05f, f * Math.max(1.0f, this.A.a(new Object[0]).floatValue()), RenderSystem.getDevice().getDeviceInfo().isZZeroToOne());
    }

    static {
        F = 114989076756463L;
        I = new HashMap(13);
        x = new n6();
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

