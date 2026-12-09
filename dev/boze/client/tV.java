/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ds_;
import dev.boze.client.oa_;
import dev.boze.client.p4;
import dev.boze.client.qh_;
import dev.boze.client.t_;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector3d;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tV
implements MinecraftAccess {
    private static final Vector4f a;
    private static final Vector4f b;
    private static final Vector4f c;
    public static final Vector3d d;
    private static final Vector3d e;
    private static final Matrix4f f;
    private static final Matrix4f g;
    private static double h;
    public static double i;
    private static final long j;

    public static void a(Object[] objectArray) {
        Matrix4f matrix4f = (Matrix4f)objectArray[0];
        f.set(matrix4f);
        g.set(qh_.d);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = tV.l.gameRenderer.mainCamera().position();
        objectArray2[0] = d;
        t_.a(objectArray2);
        e.set(d);
        e.negate();
        h = l.getWindow().calculateScale(tV.l.options.guiScale().get(), false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vector3d vector3d = (Vector3d)objectArray[1];
        double d = (Double)objectArray[2];
        l = j ^ l;
        i = d;
        CallSite callSite = StringDecryptor.a("r", (long)-3334566838718887253L, (long)l);
        a.set(tV.e.x + vector3d.x, tV.e.y + vector3d.y, tV.e.z + vector3d.z, 1.0);
        a.mul(f, b);
        b.mul(g, c);
        float f = tV.c.w;
        float f5 = 0.0f;
        if (callSite != null) {
            try {
                if (f <= f5) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            tV.g(new Object[]{c});
            f = tV.c.x;
            f5 = tV.l.getWindow().getWidth();
        }
        double d9 = f * f5;
        double d10 = tV.c.y * (float)tV.l.getWindow().getHeight();
        boolean bl = Double.isInfinite(d9);
        if (callSite == null) return bl;
        try {
            if (bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = Double.isInfinite(d10);
        if (bl2) return false;
        vector3d.set(d9 / h, ((double)tV.l.getWindow().getHeight() - d10) / h, tV.c.z);
        return true;
    }

    // removed duplicate method

    public static void c(Object[] objectArray) {
        Vector3d vector3d = (Vector3d)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        tV.b(new Object[]{vector3d});
        Matrix3x2fStack matrix3x2fStack = guiGraphicsExtractor.pose();
        matrix3x2fStack.pushMatrix();
        matrix3x2fStack.translate((float)vector3d.x, (float)vector3d.y);
        matrix3x2fStack.scale((float)i, (float)i);
    }

    private static void d(Object[] objectArray) {
        Matrix4fStack matrix4fStack = (Matrix4fStack)objectArray[0];
        Vector3d vector3d = (Vector3d)objectArray[1];
        matrix4fStack.pushMatrix();
        matrix4fStack.translate((float)vector3d.x, (float)vector3d.y, 0.0f);
        matrix4fStack.scale((float)i, (float)i, 1.0f);
    }

    public static void e(Object[] objectArray) {
        RenderSystem.getModelViewStack().popMatrix();
    }

    public static void f(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        tV.e(new Object[0]);
        guiGraphicsExtractor.pose().popMatrix();
    }

    private static void g(Object[] objectArray) {
        Vector4f vector4f = (Vector4f)objectArray[0];
        float f = 1.0f / vector4f.w * 0.5f;
        vector4f.x = vector4f.x * f + 0.5f;
        vector4f.y = vector4f.y * f + 0.5f;
        vector4f.z = vector4f.z * f + 0.5f;
        vector4f.w = f;
    }

    static {
        j = 85910599607588L;
        a = new Vector4f();
        b = new Vector4f();
        c = new Vector4f();
        d = new Vector3d();
        e = new Vector3d();
        f = new Matrix4f();
        g = new Matrix4f();
    }
}

