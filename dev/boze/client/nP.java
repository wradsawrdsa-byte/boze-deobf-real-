/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.FloatOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dx_;
import dev.boze.client.fV;
import dev.boze.client.g1;
import dev.boze.client.gS;
import dev.boze.client.gT;
import dev.boze.client.gv_;
import dev.boze.client.j_;
import dev.boze.client.nR;
import dev.boze.client.pK;
import dev.boze.client.qX;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rP;
import dev.boze.client.rt_;
import dev.boze.client.tV;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nP
extends Module
implements j_ {
    public static final nP x;
    private final BooleanOption y;
    private final BooleanOption z;
    public final BooleanOption A;
    private final FloatOption B;
    public final rt_ C;
    public final qX D;
    private final rP E;
    private final BooleanOption F;
    private final rt_ G;
    private final ArrayList H;
    private final CopyOnWriteArrayList I;
    private final List J;
    private final List K;
    private String L;
    private boolean M;
    private static final long N;
    private static final Map Q;

    public nP() {
        long l;
        long l10 = l = N ^ 0x195B89730DDCL;
        long l11 = l10 ^ 0x5EC3D1CA009FL;
        long l12 = l10 ^ 0x1E0961E783BCL;
        long l13 = l10 ^ 0x5C4C43D458ACL;
        super("LogoutSpots", "Shows where players have logged out", ModuleCategory.Render, l13);
        this.y = new BooleanOption("Notify", true, "Notify when a player logs back in");
        this.z = new BooleanOption("Model", true, "Use player model instead of box");
        this.A = new BooleanOption("HideOuterLayer", false, "Hide outer skin layer for players", this.z::a);
        this.B = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = N ^ 0x18BB4F7265FDL;
                    int n = di_.b();
                    bl = this.z.a();
                    if (n != 0) break block2;
                    if (bl) break block3;
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.C = new rt_("Color", qx_.i, "Color for render");
        this.D = new qX();
        this.E = new rP("Nametag", "Nametag settings - only works when Nametags module enabled");
        this.F = new BooleanOption("ShowHealth", true, l12, "Show logout health on nametag", (Option)this.E);
        this.G = new rt_(l11, "Color", qx_.a, "Color for name", (Option)this.E);
        this.H = new ArrayList<String>(Arrays.asList("soon_1", "soon_2", "soon_3", "soon_4", "soon_5", "help_desk_npc"));
        this.I = new CopyOnWriteArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = false;
        this.D.a(new Object[]{this.z::a});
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
            CallSite callSite = StringDecryptor.a("r", (long)-5809378482974493892L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
            if (callSite == false) {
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
                object = this.D.a(objectArray2);
            }
            if (callSite == false) {
                try {
                    if (object == false) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.I.isEmpty();
            }
            if (callSite == false) {
                try {
                    if (object != false) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.C.a((Object[])new Object[0]).b instanceof qs_;
            }
            if (callSite != false) return (boolean)object;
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
                object = this.D.a(objectArray2);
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
                object = this.I.isEmpty();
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
                object = this.C.a((Object[])new Object[0]).b instanceof qs_;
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

    // removed duplicate method

    @Override
    public void k(Object[] objectArray) {
        long l;
        long l10;
        block2: {
            boolean bl;
            block3: {
                l10 = (Long)objectArray[0];
                long l11 = l10;
                long l12 = l11 ^ 0x6DC56EF633CEL;
                l = l11 ^ 0x1BCB803328F1L;
                CallSite callSite = StringDecryptor.a("r", (long)-301812366344149101L, (long)l10);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                bl = r1.a(objectArray2);
                if (callSite != false) break block2;
                if (bl) break block3;
                return;
            }
            bl = this.J.addAll(nP.l.getConnection().getOnlinePlayers());
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-294197563301821327L, (long)l10);
        this.L = nP.l.level.dimension().identifier().getPath();
        this.M = false;
    }

    @Override
    public void l() {
        this.I.clear();
        this.J.clear();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @EventHandler
    private void a(g1 g12) {
        long l = N ^ 0x5A1675AB07A0L;
        StringDecryptor.a("\u00fd", (Object)this, (long)-7532148324245928268L, (long)l);
        this.M = true;
    }

    @EventHandler
    private void a(gS gS2) {
        long l;
        long l10 = l = N ^ 0x3250AFF23B3AL;
        long l11 = l10 ^ 0x4CDB5FE625F4L;
        long l12 = l10 ^ 0x567684536BB7L;
        Iterator iterator = this.I.iterator();
        int n = di_.b();
        while (iterator.hasNext()) {
            pK pK2 = (pK)iterator.next();
            Vec3 vec3 = pK2.a.add(0.0, pK2.c + 0.2, 0.0);
            Vector3d vector3d = new Vector3d(vec3.x, vec3.y, vec3.z);
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = nR.x.A;
            objectArray[0] = vector3d;
            boolean bl = tV.a(objectArray);
            if (bl) {
                Object[] objectArray2 = new Object[8];
                objectArray2[7] = gS2.b;
                objectArray2[6] = null;
                objectArray2[5] = Float.valueOf(pK2.f);
                objectArray2[4] = l12;
                objectArray2[3] = (boolean)this.F.a();
                objectArray2[2] = this.G.a(new Object[0]);
                objectArray2[1] = vec3;
                objectArray2[0] = pK2.e;
                StringDecryptor.a("r", (Object)objectArray2, (long)-6093059027592737580L, (long)l);
            }
            if (n == 0) continue;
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
        long l10 = l = N ^ 0x617E54E22190L;
        long l11 = l10 ^ 0xFC537B11EC4L;
        long l12 = l10 ^ 0x6A61A3CA3C9BL;
        long l13 = l10 ^ 0x1F7CC09B551BL;
        long l14 = l10 ^ 0x740C2D47A328L;
        long l15 = l10 ^ 0x21360F2B46EDL;
        long l16 = l10 ^ 0x11662A81610EL;
        int n = di_.c();
        try {
            if (this.I.isEmpty()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Iterator iterator = this.I.iterator();
        while (iterator.hasNext()) {
            Object object;
            double d;
            pK pK2;
            block18: {
                pK2 = (pK)iterator.next();
                d = pK2.b / 2.0;
                try {
                    if (!this.z.a().booleanValue()) break block18;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                qX qX2 = this.D;
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (qX2.a(objectArray)) {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l14;
                    objectArray2[0] = this.C.a(new Object[0]);
                    this.D.p(objectArray2);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l13;
                    objectArray3[0] = this.C.a(new Object[0]);
                    object = this.D.b(objectArray3);
                    Object[] objectArray4 = new Object[4];
                    objectArray4[3] = l15;
                    objectArray4[2] = Float.valueOf(gT2.e);
                    objectArray4[1] = this.C.a(new Object[0]);
                    objectArray4[0] = object;
                    StringDecryptor.a("\u00fd", (Object)pK2.g, (Object)objectArray4, (long)-5501858778888057522L, (long)l);
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = this.C.a(new Object[0]);
                    objectArray5[0] = l16;
                    this.D.r(objectArray5);
                    continue;
                }
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = l15;
                objectArray6[2] = Float.valueOf(gT2.e);
                objectArray6[1] = this.C.a(new Object[0]);
                objectArray6[0] = gT2.d;
                StringDecryptor.a("\u00fd", (Object)pK2.g, (Object)objectArray6, (long)-5501858778888057522L, (long)l);
                continue;
            }
            object = new AABB(pK2.a.x - d, pK2.a.y, pK2.a.z - d, pK2.a.x + d, pK2.a.y + pK2.c, pK2.a.z + d);
            Object[] objectArray = new Object[7];
            objectArray[6] = 0;
            objectArray[5] = Float.valueOf(this.B.a(new Object[0]).floatValue());
            objectArray[4] = dx_.Full;
            objectArray[3] = this.C.a(new Object[0]);
            objectArray[2] = l11;
            objectArray[1] = object;
            objectArray[0] = gT2;
            this.D.k(objectArray);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gv_ gv_2) {
        block11: {
            long l = N ^ 0x11C0BE8CEF26L;
            long l10 = l ^ 0x129848E8844CL;
            int n = di_.c();
            try {
                if (!this.M) break block11;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)9015495449634841587L, (long)l);
        }
        if (!(gv_2.b instanceof Player)) return;
        int n = -1;
        for (int i = 0; i < this.I.size(); ++i) {
            if (!((pK)this.I.get((int)i)).d.equals(gv_2.b.getUUID())) continue;
            n = i;
            break;
        }
        if (n == -1) return;
        this.I.remove(n);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fV fV2) {
        long l = N ^ 0x7AD2DD98DE87L;
        long l10 = l ^ 0x73A31E75AEF9L;
        int n = di_.b();
        try {
            Object object = fV2.c;
            if (!(object instanceof ClientboundPlayerInfoUpdatePacket)) return;
            ClientboundPlayerInfoUpdatePacket clientboundPlayerInfoUpdatePacket = (ClientboundPlayerInfoUpdatePacket)object;
            object = clientboundPlayerInfoUpdatePacket.actions().iterator();
            Iterator<ClientboundPlayerInfoUpdatePacket.Entry> iterator = clientboundPlayerInfoUpdatePacket.entries().iterator();
            while (object.hasNext() && iterator.hasNext()) {
                ClientboundPlayerInfoUpdatePacket.Action action = (ClientboundPlayerInfoUpdatePacket.Action)((Object)object.next());
                ClientboundPlayerInfoUpdatePacket.Entry entry = iterator.next();
                if (action != ClientboundPlayerInfoUpdatePacket.Action.ADD_PLAYER) continue;
                for (pK pK2 : this.I) {
                    if (!pK2.d.equals(entry.profileId())) continue;
                    this.I.remove(pK2);
                    if (!this.y.a().booleanValue()) continue;
                    Object[] objectArray = new Object[4];
                    objectArray[0] = entry.displayName().getString();
                    objectArray[1] = (int)pK2.a.x;
                    objectArray[2] = (int)pK2.a.y;
                    objectArray[3] = (int)pK2.a.z;
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = objectArray;
                    objectArray2[2] = "%s logged back in at (%d, %d, %d)";
                    objectArray2[1] = this.a();
                    objectArray2[0] = l10;
                    ChatUtility.d(objectArray2);
                }
            }
            return;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PostPlayerTickEvent postPlayerTickEvent) {
        Object object;
        long l;
        long l10;
        int n;
        int n10;
        int n11;
        long l11;
        block17: {
            long l12 = l11 = N ^ 0x5E78C694B44CL;
            long l13 = l12 ^ 0x208A85832BE3L;
            n11 = (int)(l13 >>> 32);
            n10 = (int)(l13 << 32 >>> 40);
            n = (int)(l13 << 56 >>> 56);
            long l14 = l12 ^ 0x5D2030F0DF26L;
            l10 = l12 ^ 0x46EBB0C3F7D7L;
            l = l12 ^ 0x5C13896E33A0L;
            int n12 = di_.b();
            try {
                if (!this.M) break block17;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l14;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)2771744431869196441L, (long)l11);
        }
        if (nP.l.getConnection().getOnlinePlayers().size() != this.J.size()) {
            object = this.J.iterator();
            while (object.hasNext()) {
                PlayerInfo playerInfo;
                PlayerInfo playerInfo3 = playerInfo = (PlayerInfo)object.next();
                if (nP.l.getConnection().getOnlinePlayers().stream().anyMatch(playerInfo2 -> playerInfo2.getProfile().equals(playerInfo3.getProfile()))) continue;
                for (Player player : this.K) {
                    if (!player.getUUID().equals(playerInfo.getProfile().id())) continue;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = new pK(n11, n10, this, (byte)n, player);
                    objectArray[0] = l;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)2768305075066218653L, (long)l11);
                }
            }
            this.J.clear();
            this.J.addAll(nP.l.getConnection().getOnlinePlayers());
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)2651654808396421975L, (long)l11);
        }
        if (nP.l.player.tickCount % 40 == 0) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)2651654808396421975L, (long)l11);
        }
        if (!((String)(object = nP.l.level.dimension().identifier().getPath())).equals(this.L)) {
            this.I.clear();
        }
        this.L = object;
    }

    // removed duplicate method

    static {
        N = 55871486596284L;
        Q = new HashMap(13);
        x = new nP();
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

