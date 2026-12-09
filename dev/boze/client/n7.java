/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dx_;
import dev.boze.client.gS;
import dev.boze.client.gT;
import dev.boze.client.j_;
import dev.boze.client.nR;
import dev.boze.client.qX;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.rE;
import dev.boze.client.rZ;
import dev.boze.client.rt_;
import dev.boze.client.t6;
import dev.boze.client.tV;
import dev.boze.client.vb_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

public class n7
extends Module
implements j_ {
    public static final n7 x;
    public final rZ y;
    private final BooleanOption z;
    private final BooleanOption A;
    private final rt_ B;
    private final BooleanOption C;
    private final BooleanOption D;
    public final rt_ E;
    public final BooleanOption F;
    public final rE G;
    private final qX H;
    private static final long I;
    private static final Map L;

    public n7() {
        long l;
        long l10 = l = I ^ 0x7ACDBA51001EL;
        long l11 = l10 ^ 0x7C10E1C62254L;
        int n = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        long l13 = l10 ^ 0x58D0972B4466L;
        long l14 = l10 ^ 0x181A2706C745L;
        long l15 = l10 ^ 0x5A5F05351C55L;
        super("Waypoints", "Waypoints in the world", ModuleCategory.Render, l15);
        this.y = new rZ("Waypoints", new ArrayList(), "Waypoints");
        this.z = new BooleanOption("DualDimension", false, "Show Overworld waypoints in the Nether\nAnd vice-versa\n");
        this.A = new BooleanOption("Nametags", true, "Show Nametags for waypoints\nOnly works when Nametags module enabled\n");
        this.B = new rt_(l13, "NameColor", qx_.a, "Color for waypoint names", (Option)this.A);
        this.C = new BooleanOption("Distance", false, l14, "Show distance instead of coordinates", (Option)this.A);
        this.D = new BooleanOption("Boxes", true, "Show boxes for waypoints");
        this.E = new rt_(l13, "Color", qx_.i, "Color for waypoints", (Option)this.D);
        this.F = new BooleanOption("LimitRange", false, "Limit range for rendering");
        BooleanOption booleanOption = this.F;
        String string = "Range for rendering";
        int n10 = 10;
        int n11 = 100000;
        int n12 = 0;
        int[] nArray = new int[]{100, 10000};
        String string2 = "Range";
        this.G = new rE(n, string2, l12, nArray, n12, n11, n10, string, (Option)booleanOption);
        this.H = new qX();
        this.H.a(new Object[]{this.D::a});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        Object object;
        block20: {
            long l = (Long)objectArray[0];
            long l10 = l ^ 0x460BEEF122CEL;
            CallSite callSite = StringDecryptor.a("r", (long)-5925272940402071970L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
            if (callSite != false) {
                try {
                    if (object == false) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = this.H.a(objectArray2);
            }
            if (callSite != false) {
                try {
                    if (object == false) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.y.a(new Object[0]).isEmpty();
            }
            if (callSite != false) {
                try {
                    if (object != false) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.E.a((Object[])new Object[0]).b instanceof qs_;
            }
            if (callSite == false) return (boolean)object;
            if (object == false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        Object object;
        block20: {
            long l = (Long)objectArray[0];
            long l10 = l ^ 0x4905FFD882D5L;
            CallSite callSite = StringDecryptor.a("r", (long)999302865601168965L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
            if (callSite != false) {
                try {
                    if (object == false) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = this.H.a(objectArray2);
            }
            if (callSite != false) {
                try {
                    if (object == false) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.y.a(new Object[0]).isEmpty();
            }
            if (callSite != false) {
                try {
                    if (object != false) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.E.a((Object[])new Object[0]).b instanceof qs_;
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gS gS2) {
        block46: {
            long l;
            long l10;
            long l11;
            long l12;
            long l13;
            block49: {
                block45: {
                    long l14 = l13 = I ^ 0x5BB423FDD4A3L;
                    l12 = l14 ^ 0x40BAA62A8356L;
                    l11 = l14 ^ 0x5A177D9FCD15L;
                    l10 = l14 ^ 0x79235AF616A8L;
                    l = l14 ^ 0x11C389DEDD9L;
                    int n = di_.b();
                    try {
                        if (n7.l.getCurrentServer() == null) break block45;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    try {
                        if (n7.l.getCurrentServer().ip == null) break block45;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Minecraft minecraft = n7.l;
                    if (!minecraft.getCurrentServer().ip.isEmpty() && n7.l.level != null) break block49;
                }
                return;
            }
            Vec3 vec3 = t6.a(new Object[]{n7.l.player});
            try {
                if (!this.A.a().booleanValue()) break block46;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            for (vb_ vb_2 : this.y.a(new Object[0])) {
                String string;
                String string2;
                Vec3 vec32;
                block50: {
                    block48: {
                        boolean bl;
                        double d;
                        Vec3 vec33;
                        block47: {
                            if (!vb_2.f.equalsIgnoreCase(n7.l.getCurrentServer().ip)) continue;
                            vec33 = null;
                            if (vb_2.e.equals(n7.l.level.dimension().identifier().getPath())) {
                                vec33 = new Vec3(vb_2.b, vb_2.c, vb_2.d);
                            } else {
                                if (!this.z.a().booleanValue()) {
                                    return;
                                }
                                boolean bl2 = vb_2.e.equals("the_nether");
                                vec33 = bl2 ? new Vec3(vb_2.b * 8, vb_2.c, vb_2.d * 8) : new Vec3((double)vb_2.b / 8.0, vb_2.c, (double)vb_2.d / 8.0);
                            }
                            d = vec33.distanceTo(vec3);
                            try {
                                if (!this.F.a().booleanValue()) break block47;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l10;
                            if (d < (double)this.G.a(new Object[0])[this.G.d(objectArray)]) continue;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l;
                            if (d > (double)this.G.a(new Object[0])[this.G.e(objectArray2)]) continue;
                        }
                        vec32 = vec33.add(0.0, 2.0, 0.0);
                        Vector3d vector3d = new Vector3d(vec32.x, vec32.y, vec32.z);
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l12;
                        objectArray[1] = nR.x.A;
                        objectArray[0] = vector3d;
                        boolean bl3 = tV.a(objectArray);
                        if (!bl3) continue;
                        try {
                            string2 = vb_2.a;
                            bl = this.C.a();
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!bl) break block48;
                        string = " " + (int)d;
                        break block50;
                    }
                    int n = vb_2.d;
                    int n10 = vb_2.c;
                    int n11 = vb_2.b;
                    string = " X:" + n11 + " Y:" + n10 + " Z:" + n;
                }
                String string3 = string2 + string;
                Object[] objectArray = new Object[8];
                objectArray[7] = gS2.b;
                objectArray[6] = null;
                objectArray[5] = Float.valueOf(0.0f);
                objectArray[4] = l11;
                objectArray[3] = false;
                objectArray[2] = this.B.a(new Object[0]);
                objectArray[1] = vec32;
                objectArray[0] = string3;
                StringDecryptor.a("r", (Object)objectArray, (long)996165751860996726L, (long)l13);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gT gT2) {
        long l;
        long l10;
        long l11;
        block46: {
            block43: {
                block45: {
                    block42: {
                        long l12;
                        long l13 = l12 = I ^ 0x76155E004AE1L;
                        l11 = l13 ^ 0x3C5BF2F7C7C0L;
                        l10 = l13 ^ 0x5482270B88EAL;
                        l = l13 ^ 0x2CBD4560739BL;
                        int n = di_.b();
                        try {
                            if (!this.D.a().booleanValue()) break block42;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!this.y.a(new Object[0]).isEmpty()) break block45;
                    }
                    return;
                }
                try {
                    if (n7.l.getCurrentServer() == null) break block43;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                try {
                    if (n7.l.getCurrentServer().ip == null) break block43;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Minecraft minecraft = n7.l;
                if (!minecraft.getCurrentServer().ip.isEmpty() && n7.l.level != null) break block46;
            }
            return;
        }
        Vec3 vec3 = t6.a(new Object[]{n7.l.player});
        Iterator iterator = this.y.a(new Object[0]).iterator();
        while (true) {
            double d;
            Vec3 vec32;
            block44: {
                if (!iterator.hasNext()) {
                    return;
                }
                vb_ vb_2 = (vb_)iterator.next();
                try {
                    if (!vb_2.e.equals(n7.l.level.dimension().identifier().getPath())) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!vb_2.f.equalsIgnoreCase(n7.l.getCurrentServer().ip)) continue;
                vec32 = new Vec3(vb_2.b, vb_2.c, vb_2.d);
                d = vec32.distanceTo(vec3);
                try {
                    if (!this.F.a().booleanValue()) break block44;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (d < (double)this.G.a(new Object[0])[this.G.d(objectArray)]) continue;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                if (d > (double)this.G.a(new Object[0])[this.G.e(objectArray2)]) continue;
            }
            double d9 = 0.35;
            Vec3 vec33 = vec32.subtract(vec3).normalize();
            Vec3 vec34 = d > 255.0 ? vec3.add(vec33.scale(255.0)) : vec32;
            AABB aABB = new AABB(vec34.x - d9, vec34.y, vec34.z - d9, vec34.x + d9, vec34.y + 1.8, vec34.z + d9);
            Object[] objectArray = new Object[6];
            objectArray[5] = 0;
            objectArray[4] = dx_.Full;
            objectArray[3] = this.E.a(new Object[0]);
            objectArray[2] = aABB;
            objectArray[1] = l11;
            objectArray[0] = gT2;
            this.H.i(objectArray);
        }
    }

    static {
        I = 96026574708103L;
        L = new HashMap(13);
        x = new n7();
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

