/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dJ;
import dev.boze.client.dx_;
import dev.boze.client.f0;
import dev.boze.client.fW;
import dev.boze.client.g1;
import dev.boze.client.gS;
import dev.boze.client.gT;
import dev.boze.client.gr_;
import dev.boze.client.j_;
import dev.boze.client.nR;
import dev.boze.client.qX;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rI;
import dev.boze.client.rP;
import dev.boze.client.rX;
import dev.boze.client.rt_;
import dev.boze.client.t6;
import dev.boze.client.tF;
import dev.boze.client.tG;
import dev.boze.client.tH;
import dev.boze.client.tI;
import dev.boze.client.tJ;
import dev.boze.client.tK;
import dev.boze.client.tL;
import dev.boze.client.tV;
import dev.boze.client.t__;
import dev.boze.client.tl_;
import dev.boze.client.vh_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class k9
extends Module
implements j_ {
    public static final k9 x;
    public final rX y;
    public final rI z;
    public final BooleanOption A;
    private final rP B;
    private final BooleanOption C;
    private final rt_ D;
    private final BooleanOption E;
    private final BooleanOption F;
    public final rt_ G;
    public final rt_ H;
    private final qX I;
    private final Queue J;
    private static final long K;
    private static final Map N;

    public k9() {
        long l;
        long l10 = l = K ^ 0x17371BC1A70AL;
        long l11 = l10 ^ 0x5618EB676823L;
        long l12 = l10 ^ 0x36B7A4412792L;
        long l13 = l10 ^ 0x6F8B80E570D5L;
        long l14 = l10 ^ 0x5BFCBBDB4730L;
        long l15 = l10 ^ 0x2DCEA2D6ABC5L;
        super("IRC", "Chat with other Boze users", ModuleCategory.Client, l15);
        this.y = new rX("PrefixChat", "$", "Prefix for Boze IRC chat");
        this.z = new rI("OpenChat", tl_.b(new Object[]{257}), "Opens chat with the IRC prefix typed in");
        this.A = new BooleanOption("Anonymous", false, "Hide your cape and tab-list highlight, and stay out of friend and party autocomplete\nFriends can still add or invite you by name, you just won't be suggested\nYou still chat and DM normally under your username");
        this.B = new rP("Pings", "Party ping rendering");
        this.C = new BooleanOption("Nametags", true, l13, "Show a nametag at each ping (pinger name + distance/coords)", (Option)this.B);
        this.D = new rt_(l12, "Color", qx_.a, "Color for ping nametags", this.C::a, this.B);
        this.E = new BooleanOption("Distance", false, "Show distance instead of coordinates", l14, this.C::a, this.B);
        this.F = new BooleanOption("Boxes", true, l13, "Show ping boxes", (Option)this.B);
        this.G = new rt_(l12, "Blocks", qx_.i, "Color for block pings", this.F::a, this.B);
        this.H = new rt_(l12, "Entities", qx_.i, "Color for entity pings", this.F::a, this.B);
        this.I = new qX();
        this.J = new ConcurrentLinkedQueue();
        Object[] objectArray = new Object[2];
        objectArray[1] = l11;
        objectArray[0] = true;
        this.n(objectArray);
        this.I.a(new Object[]{this.F::a});
        this.I.b(new Object[]{this.B});
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x1517D64AAF4FL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        tG.a.a(objectArray2);
    }

    @Override
    public void l() {
        long l = K ^ 0x39BFCEDCCC83L;
        long l10 = l ^ 0x4CFB04CAD455L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        tG.a.b(objectArray);
    }

    @EventHandler
    public void a(gr_ gr_2) {
        long l;
        long l10 = l = K ^ 0x7436CB1866DAL;
        long l11 = l10 ^ 0x24FF9B126E40L;
        long l12 = l10 ^ 0x525D534A7302L;
        long l13 = l10 ^ 0x7EFE43A0D457L;
        long l14 = l10 ^ 0x5CD3666CB775L;
        long l15 = l10 ^ 0x1F073040AEC2L;
        long l16 = l10 ^ 0x7126D3F16446L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l13;
        tG.a.c(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        tF.b(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l16;
        tH.a.a(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        tI.a.b(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        tJ.a.e(objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l15;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-5992253159246690038L, (long)l);
    }

    @EventHandler
    private void a(g1 g12) {
        tL.a.c(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(f0 f02) {
        block11: {
            long l;
            long l10 = l = K ^ 0x73F1A98C5A50L;
            long l11 = l10 ^ 0x628242AE5B4BL;
            long l12 = l10 ^ 0x78F0D08DE10FL;
            try {
                if (f02.g != dJ.Press) {
                    return;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-8070269242399413779L, (long)l);
            }
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = f02.d;
                objectArray[1] = true;
                objectArray[0] = l12;
                if (!this.z.a(new Object[0]).b(objectArray)) {
                    return;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-8070269242399413779L, (long)l);
            }
            try {
                if (k9.l.gui.screen() != null) return;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-8070269242399413779L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)-8070269242399413779L, (long)l);
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            if (r1.a(objectArray)) break block11;
            return;
        }
        k9.l.gui.setScreen(new ChatScreen(this.y.b(new Object[0]), false));
        f02.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fW var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        Object var10_5 = null;
        Object var11_8 = null;
        Object var12_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_6 = null;
        Object var9_7 = null;
        v0 = var2_2 = k9.K ^ 24567823651255L;
        var4_3 = v0 ^ 60076787867228L;
        var6_4 = v0 ^ 24957024424695L;
        var10_5 = var1_1.c;
        var8_6 = t__.b();
        try {
            v1 = var10_5;
        }
        catch (IllegalArgumentException v2) {
            try {
                throw StringDecryptor.a("r", (Object)v2, (long)2010788275118088714L, (long)var2_2);
            }
            catch (IllegalArgumentException v3) {
                throw StringDecryptor.a("r", (Object)v3, (long)2010788275118088714L, (long)var2_2);
            }
        }
        {
            if (v1 instanceof ServerboundChatPacket == false) return;
        }
        var9_7 = (ServerboundChatPacket)var10_5;
        var10_5 = var9_7.message();
        var11_8 = this.y.b(new Object[0]);
        try {
            v4 = var11_8.isEmpty();
        }
        catch (IllegalArgumentException v5) {
            try {
                throw StringDecryptor.a("r", (Object)v5, (long)2010788275118088714L, (long)var2_2);
            }
            catch (IllegalArgumentException v6) {
                try {
                    throw StringDecryptor.a("r", (Object)v6, (long)2010788275118088714L, (long)var2_2);
                }
                catch (IllegalArgumentException v7) {
                    throw StringDecryptor.a("r", (Object)v7, (long)2010788275118088714L, (long)var2_2);
                }
            }
        }
        {
            if (v4 != false) return;
            // pseudo: if (var10_5.startsWith((String)var11_8)) goto lbl37
        }
lbl36:
        // 1 sources

        return;
lbl37:
        // 1 sources

        var1_1.a(new Object[0]);
        var12_9 = var10_5.substring(var11_8.length());
        try {
            if (var12_9.isEmpty()) {
                return;
            }
        }
        catch (IllegalArgumentException v8) {
            throw StringDecryptor.a("r", (Object)v8, (long)2010788275118088714L, (long)var2_2);
        }
        try {
            if (var12_9.startsWith("/")) {
                v9 = new Object[2];
                v9[1] = var12_9.substring(1);
                v9[0] = var4_3;
                tG.a.g(v9);
                return;
            }
        }
        catch (IllegalArgumentException v10) {
            try {
                throw StringDecryptor.a("r", (Object)v10, (long)2010788275118088714L, (long)var2_2);
            }
            catch (IllegalArgumentException v11) {
                throw StringDecryptor.a("r", (Object)v11, (long)2010788275118088714L, (long)var2_2);
            }
        }
        v12 = new Object[2];
        v12[1] = var6_4;
        v12[0] = var12_9;
        tG.a.d(v12);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        long l;
        block17: {
            Object object;
            block16: {
                l = (Long)objectArray[0];
                long l10 = l;
                long l11 = l10 ^ 0x460BEEF122CEL;
                long l12 = l10 ^ 0x68D4E1D3DBE0L;
                CallSite callSite = StringDecryptor.a("r", (long)-6017358588830513958L, (long)l);
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l12;
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5830127906841646288L, (long)l);
                    if (callSite != false) return (boolean)object;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-6040763156595173945L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        try {
                            throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)-6040763156595173945L, (long)l);
                        }
                        catch (IllegalArgumentException illegalArgumentException3) {
                            throw StringDecryptor.a("r", (Object)illegalArgumentException3, (long)-6040763156595173945L, (long)l);
                        }
                    }
                }
                {
                    if (object == false) break block16;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l11;
                    if (this.I.a(objectArray3)) break block17;
                }
            }
            object = false;
            return (boolean)object;
        }
        try {
            try {
                if (!(this.G.a((Object[])new Object[0]).b instanceof qs_)) return true;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-6040763156595173945L, (long)l);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            try {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-6040763156595173945L, (long)l);
            }
            catch (IllegalArgumentException illegalArgumentException4) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException4, (long)-6040763156595173945L, (long)l);
            }
        }
        {
            if (this.H.a((Object[])new Object[0]).b instanceof qs_) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        long l;
        block17: {
            Object object;
            block16: {
                l = (Long)objectArray[0];
                long l10 = l;
                long l11 = l10 ^ 0x4905FFD882D5L;
                long l12 = l10 ^ 0x67DAF0FA7BFBL;
                CallSite callSite = StringDecryptor.a("r", (long)893123608945435841L, (long)l);
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l12;
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)1084301537107577643L, (long)l);
                    if (callSite != false) return (boolean)object;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)878741667418027484L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        try {
                            throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)878741667418027484L, (long)l);
                        }
                        catch (IllegalArgumentException illegalArgumentException3) {
                            throw StringDecryptor.a("r", (Object)illegalArgumentException3, (long)878741667418027484L, (long)l);
                        }
                    }
                }
                {
                    if (object == false) break block16;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l11;
                    if (this.I.a(objectArray3)) break block17;
                }
            }
            object = false;
            return (boolean)object;
        }
        try {
            try {
                if (this.G.a((Object[])new Object[0]).b instanceof qs_) return true;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)878741667418027484L, (long)l);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            try {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)878741667418027484L, (long)l);
            }
            catch (IllegalArgumentException illegalArgumentException4) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException4, (long)878741667418027484L, (long)l);
            }
        }
        {
            if (!(this.H.a((Object[])new Object[0]).b instanceof qs_)) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object[] v3 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        block14: {
            block15: {
                block13: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (var2_2 = k9.K ^ var2_2) ^ 7024606998914L;
                    var6_4 = StringDecryptor.a("r", (long)-5086369856686734029L, (long)var2_2);
                    try {
                        v0 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4970356556448755048L, (long)var2_2);
                        if (var6_4 == false) break block13;
                    }
                    catch (IllegalArgumentException v1) {
                        try {
                            throw StringDecryptor.a("r", (Object)v1, (long)-4987244005623364828L, (long)var2_2);
                        }
                        catch (IllegalArgumentException v2) {
                            throw StringDecryptor.a("r", (Object)v2, (long)-4987244005623364828L, (long)var2_2);
                        }
                    }
                    {
                        if (v0 /* !! */  == false) break block14;
                    }
                    v3 = new Object[1];
                    v3[0] = var4_3;
                    v0 /* !! */  = (CallSite)r1.a(v3);
                }
                try {
                    v4 = var6_4;
                    if (var2_2 >= 0L) {
                        if (v4 == false) break block15;
                    }
                    // pseudo: GOTO lbl37
                }
                catch (IllegalArgumentException v5) {
                    try {
                        throw StringDecryptor.a("r", (Object)v5, (long)-4987244005623364828L, (long)var2_2);
                    }
                    catch (IllegalArgumentException v6) {
                        throw StringDecryptor.a("r", (Object)v6, (long)-4987244005623364828L, (long)var2_2);
                    }
                }
                {
                    if (v0 /* !! */  == false) break block14;
                }
                v0 /* !! */  = (CallSite)tJ.a.a(new Object[0]).isEmpty();
            }
            try {
                v4 = var6_4;
lbl37:
                // 2 sources

                if (v4 == false) return (boolean)v0 /* !! */ ;
                if (v0 /* !! */  != false) break block14;
            }
            catch (IllegalArgumentException v7) {
                throw StringDecryptor.a("r", (Object)v7, (long)-4987244005623364828L, (long)var2_2);
            }
            v0 /* !! */  = (CallSite)true;
            return (boolean)v0 /* !! */ ;
        }
        v0 /* !! */  = (CallSite)false;
        return (boolean)v0 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        String string;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            tK tK2 = (tK)objectArray[1];
            l = K ^ l;
            callSite = StringDecryptor.a("r", (long)-6848311028772381521L, (long)l);
            try {
                string = tK2.d;
                if (callSite == false) break block7;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-6677223102359758152L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)-6677223102359758152L, (long)l);
                }
            }
            {
                if (string == null) return false;
            }
            string = tK2.d;
        }
        try {
            boolean bl = string.equals(k9.l.level.dimension().identifier().toString());
            if (callSite == false) return bl;
            if (!bl) return false;
            return true;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-6677223102359758152L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gS gS2) {
        long l;
        long l10;
        long l11;
        long l12;
        block27: {
            block25: {
                boolean bl;
                boolean bl2;
                long l13 = l12 = K ^ 0x6FF2182F3E05L;
                l11 = l13 ^ 0x6E979B8B7974L;
                l10 = l13 ^ 0x492BCEDA9A03L;
                l = l13 ^ 0x743A403E3737L;
                long l14 = l13 ^ 0x7E81F30D3F1EL;
                boolean bl3 = t__.b();
                try {
                    bl2 = this.m(new Object[0]);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-840562472943956552L, (long)l12);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)-840562472943956552L, (long)l12);
                    }
                }
                {
                    if (!bl2) break block25;
                }
                try {
                    try {
                        if (!this.C.a().booleanValue()) break block25;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-840562472943956552L, (long)l12);
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l14;
                    bl = r1.a(objectArray);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-840562472943956552L, (long)l12);
                }
                if (bl) break block27;
            }
            return;
        }
        Vec3 vec3 = t6.a(new Object[]{k9.l.player});
        Iterator iterator = tJ.a.a(new Object[0]).iterator();
        while (true) {
            String string;
            Vec3 vec32;
            tK tK2;
            block28: {
                block26: {
                    boolean bl;
                    double d;
                    double d9;
                    Vec3 vec33;
                    if (!iterator.hasNext()) {
                        return;
                    }
                    tK2 = (tK)iterator.next();
                    try {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = tK2;
                        objectArray[0] = l10;
                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-589166168527455520L, (long)l12) == false) {
                            continue;
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-840562472943956552L, (long)l12);
                    }
                    Vec3 vec34 = new Vec3(tK2.e, tK2.f, tK2.g);
                    try {
                        vec33 = vec34;
                        d9 = 0.0;
                        d = tK2.b.equals("entity") ? 2.3 : 1.2;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-840562472943956552L, (long)l12);
                    }
                    vec32 = vec33.add(d9, d, 0.0);
                    Vector3d vector3d = new Vector3d(vec32.x, vec32.y, vec32.z);
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l11;
                    objectArray[1] = nR.x.A;
                    objectArray[0] = vector3d;
                    if (!tV.a(objectArray)) continue;
                    double d10 = vec34.distanceTo(vec3);
                    try {
                        bl = this.E.a();
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-840562472943956552L, (long)l12);
                        }
                        catch (IllegalArgumentException illegalArgumentException3) {
                            throw StringDecryptor.a("r", (Object)illegalArgumentException3, (long)-840562472943956552L, (long)l12);
                        }
                    }
                    {
                        if (!bl) break block26;
                    }
                    string = " " + (int)d10;
                    break block28;
                }
                int n = (int)tK2.g;
                int n10 = (int)tK2.f;
                int n11 = (int)tK2.e;
                string = " " + n11 + ", " + n10 + ", " + n;
            }
            String string2 = string;
            String string3 = tK2.c + string2;
            Object[] objectArray = new Object[8];
            objectArray[7] = gS2.b;
            objectArray[6] = null;
            objectArray[5] = Float.valueOf(0.0f);
            objectArray[4] = l;
            objectArray[3] = false;
            objectArray[2] = this.D.a(new Object[0]);
            objectArray[1] = vec32;
            objectArray[0] = string3;
            StringDecryptor.a("r", (Object)objectArray, (long)-580619843800903596L, (long)l12);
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
        long l12;
        block24: {
            block23: {
                boolean bl;
                boolean bl2;
                long l13 = l12 = K ^ 0x2C0A602CBDD2L;
                l11 = l13 ^ 0xAD3B6D919D4L;
                long l14 = l13 ^ 0x3D798B0EBCC9L;
                l10 = l13 ^ 0x43221A3D099L;
                l = l13 ^ 0x7B430C8B4BC5L;
                boolean bl3 = t__.b();
                try {
                    bl2 = this.m(new Object[0]);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)8611721527054126703L, (long)l12);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)8611721527054126703L, (long)l12);
                    }
                }
                {
                    if (!bl2) break block23;
                }
                boolean bl4 = this.F.a();
                try {
                    try {
                        if (!bl4) break block23;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)8611721527054126703L, (long)l12);
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l14;
                    bl = r1.a(objectArray);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)8611721527054126703L, (long)l12);
                }
                if (bl) break block24;
            }
            return;
        }
        Iterator iterator = tJ.a.a(new Object[0]).iterator();
        while (iterator.hasNext()) {
            tK tK2 = (tK)iterator.next();
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = tK2;
                objectArray[0] = l11;
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)8360263680004045111L, (long)l12) == false) {
                    continue;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)8611721527054126703L, (long)l12);
            }
            try {
                if (tK2.b.equals("entity")) {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = tK2;
                    objectArray[1] = gT2;
                    objectArray[0] = l10;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)8566071984862734376L, (long)l12);
                    continue;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)8611721527054126703L, (long)l12);
                }
                catch (IllegalArgumentException illegalArgumentException3) {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException3, (long)8611721527054126703L, (long)l12);
                }
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = tK2;
            objectArray[0] = gT2;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)8519340872069207827L, (long)l12);
        }
        return;
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    // removed duplicate method
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] var1_1) {
        Object[] v0 = new Object[0];
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        String var2_3 = null;
        long var3_4 = 0L;
        boolean var5_2 = false;
        long var6_5 = 0L;
        Object var8_6 = null;
        block21: {
            block20: {
                block18: {
                    block19: {
                        var5_2 = (Boolean)var1_1[0];
                        var2_3 = (String)var1_1[1];
                        var3_4 = (Long)var1_1[2];
                        var6_5 = (var3_4 = k9.K ^ var3_4) ^ 38117035791128L;
                        var8_6 = StringDecryptor.a("r", (long)-3385296549254268511L, (long)var3_4);
                        try {
                            v0 = new Object[1];
                            v0[0] = var6_5;
                            v1 /* !! */  = StringDecryptor.a("r", (Object)v0, (long)-3421179955102001938L, (long)var3_4);
                            if (var8_6 != false) break block18;
                        }
                        catch (IllegalArgumentException v2) {
                            try {
                                throw StringDecryptor.a("r", (Object)v2, (long)-3363648589960320836L, (long)var3_4);
                            }
                            catch (IllegalArgumentException v3) {
                                throw StringDecryptor.a("r", (Object)v3, (long)-3363648589960320836L, (long)var3_4);
                            }
                        }
                        {
                            if (v1 /* !! */  == false) break block19;
                        }
                        v4 = new Object[2];
                        v4[1] = var2_3;
                        v4[0] = var5_2;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)-3408557860757258555L, (long)var3_4);
                        return;
                    }
                    v1 /* !! */  = (CallSite)var5_2;
                }
                try {
                    if (var3_4 >= 0L) {
                        if (v1 /* !! */  == false) break block20;
                    }
                    // pseudo: GOTO lbl41
                }
                catch (IllegalArgumentException v5) {
                    try {
                        throw StringDecryptor.a("r", (Object)v5, (long)-3363648589960320836L, (long)var3_4);
                    }
                    catch (IllegalArgumentException v6) {
                        throw StringDecryptor.a("r", (Object)v6, (long)-3363648589960320836L, (long)var3_4);
                    }
                }
                {
                    Boze.a.error("<UNRESOLVED_ZKM_STRING:dev/boze/client/k9.e>" + var2_3);
                    v1 /* !! */  = var8_6;
lbl41:
                    // 2 sources

                    if (var3_4 > 0L) {
                        if (v1 /* !! */  == false) break block21;
                    }
                    // pseudo: GOTO lbl49
                }
            }
            Boze.a.info("<UNRESOLVED_ZKM_STRING:dev/boze/client/k9.e>" + var2_3);
        }
        try {
            v1 /* !! */  = (CallSite)this.J.size();
lbl49:
            // 2 sources

            v7 /* !! */  = var8_6;
            if (var3_4 >= 0L) {
                if (v7 /* !! */  != false) return;
            }
            // pseudo: GOTO lbl60
        }
        catch (IllegalArgumentException v8) {
            try {
                throw StringDecryptor.a("r", (Object)v8, (long)-3363648589960320836L, (long)var3_4);
            }
            catch (IllegalArgumentException v9) {
                throw StringDecryptor.a("r", (Object)v9, (long)-3363648589960320836L, (long)var3_4);
            }
        }
        {
            v7 /* !! */  = (CallSite)false;
lbl60:
            // 2 sources

            if (v1 /* !! */  >= v7 /* !! */ ) return;
        }
        v1 /* !! */  = (CallSite)this.J.add(new vh_(var5_2, var2_3));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        block11: {
            block10: {
                block9: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (var2_2 = k9.K ^ var2_2) ^ 62502414503170L;
                    var6_4 = StringDecryptor.a("r", (long)-3522069119933225029L, (long)var2_2);
                    try {
                        v0 /* !! */  = this.J.isEmpty();
                        if (var6_4 != false) break block9;
                    }
                    catch (IllegalArgumentException v1) {
                        try {
                            throw StringDecryptor.a("r", (Object)v1, (long)-3509446367338695002L, (long)var2_2);
                        }
                        catch (IllegalArgumentException v2) {
                            throw StringDecryptor.a("r", (Object)v2, (long)-3509446367338695002L, (long)var2_2);
                        }
                    }
                    {
                        if (v0 /* !! */ ) break block10;
                    }
                    v3 = new Object[1];
                    v3[0] = var4_3;
                    v0 /* !! */  = StringDecryptor.a("r", (Object)v3, (long)-3557953079831475468L, (long)var2_2);
                }
                if (v0 /* !! */ ) break block11;
            }
            return;
        }
        while ((var7_5 = (vh_)this.J.poll()) != null) {
            v4 = new Object[2];
            v4[1] = StringDecryptor.a("\u00fd", (Object)var7_5, (long)-3526020889701537952L, (long)var2_2);
            v4[0] = (boolean)StringDecryptor.a("\u00fd", (Object)var7_5, (long)-3586217948935086674L, (long)var2_2);
            StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)-3555516185747087137L, (long)var2_2);
lbl30:
            // 2 sources

            // pseudo: while (var6_4 != false)
lbl31:
            // 1 sources

lbl32:
        // 2 sources

        if (var2_2 <= 0L) { /* pseudo: GOTO lbl30 */ }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    }
    // removed duplicate method

    private void g(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = string;
        boolean bl2 = bl;
        k9 k92 = this;
        Minecraft.getInstance().execute(() -> k92.lambda$display$0(bl2, string2));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$display$0(boolean var1_1, String var2_2) {
        block7: {
            v0 = var3_3 = k9.K ^ 107970376044913L;
            var5_4 = v0 ^ 22735404415152L;
            var7_5 = v0 ^ 125500393156417L;
            var9_6 = t__.c();
            try {
                if (!var9_6) break block7;
            }
            catch (IllegalArgumentException v1) {
                try {
                    throw StringDecryptor.a("r", (Object)v1, (long)-2656643144528895284L, (long)var3_3);
                }
                catch (IllegalArgumentException v2) {
                    throw StringDecryptor.a("r", (Object)v2, (long)-2656643144528895284L, (long)var3_3);
                }
            }
            {
                if (!var1_1) { /* pseudo: GOTO lbl33 */ }
            }
            v3 = new Object[4];
            v3[3] = new Object[0];
            v3[2] = var2_2;
            v3[1] = this.a();
            v3[0] = var7_5;
            ChatUtility.i(v3);
        }
        try {
            if (var9_6 != false) return;
lbl33:
            // 2 sources

            v4 = new Object[4];
            v4[3] = new Object[0];
            v4[2] = var2_2;
            v4[1] = this.a();
            v4[0] = var5_4;
            ChatUtility.d(v4);
            return;
        }
        catch (IllegalArgumentException v5) {
            throw StringDecryptor.a("r", (Object)v5, (long)-2656643144528895284L, (long)var3_3);
        }
    }

    static {
        K = 84932637281539L;
        N = new HashMap(13);
        x = new k9();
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

