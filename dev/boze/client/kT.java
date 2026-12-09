/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a9;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.oO;
import dev.boze.client.oS;
import dev.boze.client.oe_;
import dev.boze.client.qb_;
import dev.boze.client.qj_;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.rx_;
import dev.boze.client.t2;
import dev.boze.client.uU;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class kT
extends kf_
implements oe_ {
    public static final kT K;
    private final IntOption L;
    private final BooleanOption M;
    private final DoubleOption N;
    private final BooleanOption O;
    private final DoubleOption P;
    private final BooleanOption Q;
    private final BooleanOption R;
    private final BooleanOption S;
    private final BooleanOption T;
    private final BooleanOption U;
    private final rx_ V;
    private final rt_ W;
    private final rt_ X;
    private final rt_ Y;
    private final rt_ Z;
    private final ModeOption aa;
    private final DoubleOption ab;
    private final DoubleOption ac;
    private final BooleanOption ad;
    private final rt_ ae;
    private final BooleanOption af;
    private final rt_ ag;
    private final DoubleOption ah;
    private final ArrayList ai;
    private final LinkedList aj;
    private static final long cb;
    private static final Map mb;

    public kT() {
        long l = cb ^ 0x357BF7D59FFL;
        long l10 = l ^ 0x5F4382349B83L;
        int n = (int)(l10 >>> 48);
        int n10 = (int)(l10 << 16 >>> 32);
        int n11 = (int)(l10 << 48 >>> 48);
        super((short)n, n10, n11, "Radar", "Minimap radar showing nearby entities", 80.0, 80.0);
        this.L = new IntOption("Radius", 160, 16, 256, 1, "Radar range in blocks");
        this.M = new BooleanOption("Rotate", true, "Rotate radar with player yaw");
        this.N = new DoubleOption("DotSize", 1.5, 0.5, 4.0, 0.5, "Size of entity dots");
        this.O = new BooleanOption("Heads", true, "Show player heads instead of dots");
        this.P = new DoubleOption("HeadSize", 4.0, 2.0, 10.0, 0.5, "Size of player heads", this.O::a);
        this.Q = new BooleanOption("Custom", false, "Manually pick which entities to show by type instead of the group toggles\n'.set radar entities add <entity>' - Add an entity\n'.set radar entities del <entity>' - Remove an entity\n'.set radar entities list' - List entities\n'.set radar entities clear' - Clear entities\n");
        this.R = new BooleanOption("Players", true, "Show players", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = cb ^ 0x5EFA43A065A0L;
                    String string = oO.b();
                    if (this.Q.a().booleanValue()) break block2;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.S = new BooleanOption("Friends", true, "Show friends", () -> {
            long l = cb ^ 0x16BD7D8F5F03L;
            long l10 = l ^ 0x779E540D08C5L;
            String string = oO.b();
            try {
                if (this.Q.a() == false) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-7715851439082480604L, (long)l);
            if (callSite != false) return true;
            return false;
        });
        this.T = new BooleanOption("Monsters", false, "Show monsters", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = cb ^ 0x8EBE6450C62L;
                    String string = oO.b();
                    if (this.Q.a().booleanValue()) break block2;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.U = new BooleanOption("Animals", false, "Show animals", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = cb ^ 0x3BC4B8BD0A00L;
                    String string = oO.b();
                    if (this.Q.a().booleanValue()) break block2;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.V = new rx_("Entities", "Entities to show on radar").a(new Object[]{kT::a});
        this.W = StringDecryptor.a("r", (Object)new Object[]{new rt_("Player", qx_.r, "Player dot color", this.R::a)}, (long)-8021601938748226115L, (long)l);
        this.X = StringDecryptor.a("r", (Object)new Object[]{new rt_("Friend", qx_.s, "Friend dot color", this.S::a)}, (long)-8021601938748226115L, (long)l);
        this.Y = StringDecryptor.a("r", (Object)new Object[]{new rt_("Monster", qx_.t, "Monster dot color", this.T::a)}, (long)-8021601938748226115L, (long)l);
        this.Z = StringDecryptor.a("r", (Object)new Object[]{new rt_("Animal", qx_.u, "Animal dot color", this.U::a)}, (long)-8021601938748226115L, (long)l);
        this.aa = new ModeOption("MapHeight", a9.Off, "Map Y-difference to dot visuals\n - Off: flat color\n - Opacity: fades opacity with Y distance\n - Down: brighter above, darker below\n - Up: darker above, brighter below\nNote: Up/Down only applies to changing colors, and non-head dots\n");
        this.ab = new DoubleOption("MaxDist", 16.0, 4.0, 64.0, 1.0, "Y distance at which opacity reaches minimum", () -> {
            long l = cb ^ 0x52CAFA585FABL;
            boolean bl = this.aa.a() == a9.Opacity;
            return bl;
        });
        this.ac = new DoubleOption("MinOpacity", 0.1, 0.0, 1.0, 0.05, "Minimum opacity at max Y distance", () -> {
            long l = cb ^ 0x63F98B358399L;
            boolean bl = this.aa.a() == a9.Opacity;
            return bl;
        });
        this.ad = new BooleanOption("Background", true, "Draw own background when HUD background is off", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = cb ^ 0x4BA5A6AEE872L;
                    String string = oO.b();
                    if (nM.x.aa.a().booleanValue()) break block2;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.ae = StringDecryptor.a("r", (Object)new Object[]{new rt_("BgColor", qx_.P, "Radar background color", () -> {
            long l = cb ^ 0x6BE41A6D3241L;
            String string = oO.b();
            try {
                if (this.ad.a() == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (nM.x.aa.a() != false) return false;
            return true;
        })}, (long)-8021601938748226115L, (long)l);
        this.af = new BooleanOption("CenterDot", false, "Show player marker at center");
        this.ag = StringDecryptor.a("r", (Object)new Object[]{new rt_("CenterColor", qx_.a, "Center dot color", this.af::a)}, (long)-8021601938748226115L, (long)l);
        this.ah = new DoubleOption("CenterSize", 1.5, 0.5, 4.0, 0.5, "Size of center dot", this.af::a);
        this.ai = new ArrayList();
        this.aj = new LinkedList();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        long l;
        long l10;
        block20: {
            block19: {
                l10 = cb ^ 0x66A27CAF3BA7L;
                l = l10 ^ 0xD48B736A6CBL;
                String string = oO.b();
                if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                    return;
                }
                try {
                    if (kT.l.level == null) break block19;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (kT.l.player != null) break block20;
            }
            return;
        }
        this.ai.clear();
        Iterator<Entity> iterator = kT.l.level.entitiesForRendering().iterator();
        while (iterator.hasNext()) {
            Entity entity = iterator.next();
            if (!(entity instanceof LivingEntity)) continue;
            LivingEntity livingEntity = (LivingEntity)entity;
            if (entity == kT.l.player || livingEntity.isDeadOrDying() || kT.l.player.distanceTo(entity) > (float)this.L.a(new Object[0]).intValue()) continue;
            Object[] objectArray = new Object[2];
            objectArray[1] = entity;
            objectArray[0] = l;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-917235302562495063L, (long)l10) == false) continue;
            this.ai.add(livingEntity);
        }
        return;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        Object var38_22 = null;
        double d;
        Object object;
        double d9;
        Vec3 vec3;
        double d10;
        double d11;
        reference var38_22;
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        block98: {
            double d12;
            block99: {
                block97: {
                    CallSite callSite4;
                    CallSite callSite5;
                    double d13;
                    block107: {
                        CallSite callSite6;
                        block95: {
                            CallSite callSite7;
                            boolean bl;
                            block93: {
                                block94: {
                                    block92: {
                                        long l16;
                                        block96: {
                                            l15 = (Long)objectArray[0];
                                            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                            long l17 = l15;
                                            long l18 = l17 ^ 0x180570883A4CL;
                                            l16 = l17 ^ 0x5365FB689E5CL;
                                            l14 = l17 ^ 0x211211188E0CL;
                                            l13 = l17 ^ 0x6EDDC1B2CAB4L;
                                            long l19 = l17 ^ 0x3100047F9BE1L;
                                            long l20 = l17 ^ 0x14B04C0ED353L;
                                            l12 = l17 ^ 0x90DD3209383L;
                                            l11 = l17 ^ 0x7874C72BA776L;
                                            l10 = l17 ^ 0x43D5D73A7F6AL;
                                            long l21 = l17 ^ 0xF9921FFBFBCL;
                                            l = l17 ^ 0xDFEE55836A3L;
                                            callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8942451388785295948L, (long)l15);
                                            callSite2 = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l15);
                                            d13 = 80.0 * callSite3;
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = d13;
                                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9086459215521021660L, (long)l15);
                                            Object[] objectArray3 = new Object[1];
                                            objectArray3[0] = d13;
                                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8998889138698315926L, (long)l15);
                                            Object[] objectArray4 = new Object[1];
                                            objectArray4[0] = l20;
                                            callSite6 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-9129062782000685416L, (long)l15);
                                            Object[] objectArray5 = new Object[1];
                                            objectArray5[0] = l19;
                                            callSite5 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-9061550572622596681L, (long)l15);
                                            bl = this.y.a();
                                            if (callSite2 == null) break block94;
                                            try {
                                                if (!bl) break block92;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            bl = nM.x.aa.a();
                                            callSite7 = callSite2;
                                            if (l15 <= 0L) break block93;
                                            if (callSite7 == null) break block94;
                                            if (l15 <= 0L) break block94;
                                            if (!bl) break block92;
                                            if (l15 < 0L) break block95;
                                            if (!nM.x.ac.a().booleanValue()) break block96;
                                            Object[] objectArray6 = new Object[1];
                                            objectArray6[0] = l18;
                                            Object[] objectArray7 = new Object[7];
                                            objectArray7[6] = l21;
                                            objectArray7[5] = Float.valueOf(1.0f);
                                            objectArray7[4] = qx_.a.b.a(objectArray6);
                                            objectArray7[3] = d13;
                                            objectArray7[2] = d13;
                                            objectArray7[1] = (double)callSite5;
                                            objectArray7[0] = (double)callSite6;
                                            qb_.a.r(objectArray7);
                                        }
                                        callSite4 = callSite6;
                                        if (l15 < 0L) break block107;
                                        Object[] objectArray8 = new Object[6];
                                        objectArray8[5] = nM.x.ab.a(new Object[0]);
                                        objectArray8[4] = d13;
                                        objectArray8[3] = d13;
                                        objectArray8[2] = (double)callSite5;
                                        objectArray8[1] = l16;
                                        objectArray8[0] = (double)callSite4;
                                        qj_.g(objectArray8);
                                        break block95;
                                    }
                                    bl = this.ad.a();
                                }
                                callSite7 = callSite2;
                            }
                            if (callSite7 != null) {
                                try {
                                    if (!bl) break block95;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl = nM.x.aa.a();
                            }
                            if (!bl) {
                                qv_ qv_2 = this.ae.a(new Object[0]);
                                Object[] objectArray9 = new Object[7];
                                objectArray9[6] = Float.valueOf(qv_2.c);
                                objectArray9[5] = qv_2.b;
                                objectArray9[4] = d13;
                                objectArray9[3] = l12;
                                objectArray9[2] = d13;
                                objectArray9[1] = (double)callSite5;
                                objectArray9[0] = (double)callSite6;
                                qj_.j(objectArray9);
                            }
                        }
                        callSite4 = callSite6 + d13 / 2.0;
                    }
                    callSite = callSite4;
                    var38_22 = callSite5 + d13 / 2.0;
                    d11 = d13 / 2.0;
                    kT kT2 = this;
                    if (callSite2 != null) {
                        try {
                            if (!kT2.af.a().booleanValue()) break block97;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        kT2 = this;
                    }
                    double d14 = kT2.ah.a(new Object[0]) * callSite3;
                    qv_ qv_3 = this.ag.a(new Object[0]);
                    Object[] objectArray10 = new Object[7];
                    objectArray10[6] = Float.valueOf(qv_3.c);
                    objectArray10[5] = qv_3.b;
                    objectArray10[4] = d14;
                    objectArray10[3] = l12;
                    objectArray10[2] = d14;
                    objectArray10[1] = (double)(var38_22 - d14 / 2.0);
                    objectArray10[0] = (double)(callSite - d14 / 2.0);
                    qj_.j(objectArray10);
                }
                Minecraft minecraft = kT.l;
                if (callSite2 != null) {
                    try {
                        if (minecraft.player == null) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    minecraft = kT.l;
                }
                float f = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(true);
                d10 = Math.toRadians(kT.l.player.getViewYRot(f));
                Object[] objectArray11 = new Object[2];
                objectArray11[1] = l14;
                objectArray11[0] = kT.l.player;
                vec3 = t2.a(objectArray11);
                d9 = vec3.y;
                double d15 = vec3.y;
                for (LivingEntity livingEntity : this.ai) {
                    double d16;
                    double d17;
                    Object[] objectArray12 = new Object[2];
                    objectArray12[1] = l14;
                    objectArray12[0] = livingEntity;
                    object = t2.a(objectArray12);
                    d = d17 = ((Vec3)object).y;
                    if (l15 < 0L) break block98;
                    d12 = d9;
                    if (callSite2 == null) break block99;
                    try {
                        double d18 = d - d12;
                        d16 = d18 == 0.0 ? 0 : (d18 < 0.0 ? -1 : 1);
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (d16 < 0) {
                        d9 = d17;
                    }
                    if (!(d17 > d15)) continue;
                    d15 = d17;
                }
                d = d15;
                if (l15 <= 0L) break block98;
                d12 = d9;
            }
            d = d - d12;
        }
        double d19 = d;
        object = this.ai.iterator();
        block65: while (true) {
            CallSite callSite8;
            block104: {
                block105: {
                    float f;
                    CallSite callSite9;
                    Object object2;
                    double d20;
                    double d21;
                    Vec3 vec32;
                    block106: {
                        kT kT3;
                        double d22;
                        double d23;
                        LivingEntity livingEntity;
                        block100: {
                            block101: {
                                boolean bl = object.hasNext();
                                do {
                                    LivingEntity livingEntity2;
                                    Object object3;
                                    block102: {
                                        int n;
                                        block109: {
                                            CallSite callSite10;
                                            block108: {
                                                if (!bl) return;
                                                livingEntity = (LivingEntity)object.next();
                                                Object[] objectArray13 = new Object[2];
                                                objectArray13[1] = l14;
                                                objectArray13[0] = livingEntity;
                                                vec32 = t2.a(objectArray13);
                                                double d24 = vec32.x - vec3.x;
                                                double d25 = vec32.z - vec3.z;
                                                double d26 = d11 / (double)this.L.a(new Object[0]).intValue();
                                                d23 = d24 * d26;
                                                d22 = d25 * d26;
                                                n = this.M.a().booleanValue();
                                                callSite10 = callSite2;
                                                if (l15 >= 0L) {
                                                    if (callSite10 != null) {
                                                        double d27;
                                                        if (n != 0) {
                                                            d21 = Math.sin(Math.PI - d10);
                                                            d20 = Math.cos(Math.PI - d10);
                                                            object2 = d23 * d20 - d22 * d21;
                                                            object3 = d23 * d21 + d22 * d20;
                                                            d23 = object2;
                                                            d22 = object3;
                                                        }
                                                        n = (d27 = Math.abs(d23) - d11) == 0.0 ? 0 : (d27 > 0.0 ? 1 : -1);
                                                    }
                                                    callSite10 = callSite2;
                                                }
                                                if (l15 < 0L) break block108;
                                                if (callSite10 != null) {
                                                    if (n > 0) continue block65;
                                                    double d28 = Math.abs(d22) - d11;
                                                    n = d28 == 0.0 ? 0 : (d28 > 0.0 ? 1 : -1);
                                                }
                                                if (l15 <= 0L) break block109;
                                                callSite10 = callSite2;
                                            }
                                            if (callSite10 != null) {
                                                if (n > 0 && l15 >= 0L) continue block65;
                                                kT3 = this;
                                                if (callSite2 == null) break block100;
                                                n = kT3.O.a().booleanValue() ? 1 : 0;
                                            }
                                        }
                                        if (n == 0) break block101;
                                        try {
                                            livingEntity2 = livingEntity;
                                            if (callSite2 == null) break block102;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (!(livingEntity2 instanceof Player)) break block101;
                                        livingEntity2 = livingEntity;
                                    }
                                    Player player = (Player)livingEntity2;
                                    PlayerInfo playerInfo = kT.l.getConnection().getPlayerInfo(player.getUUID());
                                    if (playerInfo == null) break block101;
                                    d20 = this.P.a(new Object[0]) * callSite3;
                                    object2 = callSite + d23 - d20 / 2.0;
                                    object3 = var38_22 + d22 - d20 / 2.0;
                                    bl = this.aj.add(new oS(playerInfo, (double)object2, (double)object3, (int)(d20 + 0.5)));
                                } while (l15 < 0L);
                                if (callSite2 != null) continue;
                            }
                            kT3 = this;
                        }
                        d21 = kT3.N.a(new Object[0]) * callSite3;
                        d20 = (double)(callSite + d23 - d21 / 2.0);
                        object2 = var38_22 + d22 - d21 / 2.0;
                        Object[] objectArray14 = new Object[2];
                        objectArray14[1] = livingEntity;
                        objectArray14[0] = l13;
                        callSite9 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray14, (long)-8958223941559959769L, (long)l15);
                        a9 a92 = (a9)this.aa.a();
                        double d29 = vec32.y - vec3.y;
                        f = ((qv_)((Object)callSite9)).c;
                        a9 a93 = a92;
                        a9 a94 = a9.Off;
                        if (l15 >= 0L && callSite2 != null) {
                            block103: {
                                try {
                                    if (a93 != a94) break block103;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray15 = new Object[7];
                                objectArray15[6] = Float.valueOf(f);
                                objectArray15[5] = ((qv_)((Object)callSite9)).b;
                                objectArray15[4] = d21;
                                objectArray15[3] = l12;
                                objectArray15[2] = d21;
                                objectArray15[1] = object2;
                                objectArray15[0] = d20;
                                qj_.j(objectArray15);
                                callSite8 = callSite2;
                                if (l15 < 0L) break block104;
                                if (callSite8 != null) break block105;
                            }
                            a93 = a92;
                            a94 = a9.Opacity;
                        }
                        if (a93 == a94) {
                            try {
                                Object[] objectArray16 = new Object[2];
                                objectArray16[1] = l11;
                                objectArray16[0] = d29;
                                Object[] objectArray17 = new Object[7];
                                objectArray17[6] = Float.valueOf(f * StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)-9192874082727856991L, (long)l15));
                                objectArray17[5] = ((qv_)((Object)callSite9)).b;
                                objectArray17[4] = d21;
                                objectArray17[3] = l12;
                                objectArray17[2] = d21;
                                objectArray17[1] = object2;
                                objectArray17[0] = d20;
                                qj_.j(objectArray17);
                                callSite8 = callSite2;
                                if (l15 <= 0L) break block104;
                                if (callSite8 != null) break block105;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                        }
                        if (!(((qv_)((Object)callSite9)).b instanceof qs_)) break block106;
                        Object[] objectArray18 = new Object[7];
                        objectArray18[6] = Float.valueOf(f);
                        objectArray18[5] = ((qv_)((Object)callSite9)).b;
                        objectArray18[4] = d21;
                        objectArray18[3] = l12;
                        objectArray18[2] = d21;
                        objectArray18[1] = object2;
                        objectArray18[0] = d20;
                        qj_.j(objectArray18);
                        callSite8 = callSite2;
                        if (l15 <= 0L) break block104;
                        if (callSite8 != null) break block105;
                    }
                    Object[] objectArray19 = new Object[5];
                    objectArray19[4] = d19;
                    objectArray19[3] = d9;
                    objectArray19[2] = vec32.y;
                    objectArray19[1] = l;
                    objectArray19[0] = callSite9;
                    CallSite callSite11 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray19, (long)-8819309019632167368L, (long)l15);
                    Object[] objectArray20 = new Object[7];
                    objectArray20[6] = Float.valueOf(f);
                    objectArray20[5] = callSite11;
                    objectArray20[4] = l10;
                    objectArray20[3] = d21;
                    objectArray20[2] = d21;
                    objectArray20[1] = object2;
                    objectArray20[0] = d20;
                    qj_.i(objectArray20);
                }
                callSite8 = callSite2;
            }
            if (callSite8 == null) break;
        }
    }

    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        CallSite callSite = StringDecryptor.a("r", (long)8469037135489789837L, (long)l);
        while (!this.aj.isEmpty()) {
            oS oS2 = (oS)this.aj.poll();
            PlayerFaceExtractor.extractRenderState(guiGraphicsExtractor, oS2.a.getSkin(), (int)oS2.b, (int)oS2.c, oS2.d);
            if (callSite != null) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(EntityType entityType) {
        long l;
        long l10 = l = cb ^ 0x7D6CD7FA16F7L;
        long l11 = l10 ^ 0x44A3DA41181FL;
        long l12 = l10 ^ 0x32BAB752D728L;
        String string = oO.b();
        try {
            if (entityType == EntityTypes.PLAYER) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = entityType;
        try {
            if (uU.c(objectArray)) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = entityType;
        boolean bl = uU.d(objectArray2);
        if (bl) return true;
        return false;
    }

    private boolean f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = cb ^ l) ^ 0x3BCA8BB22B58L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.V.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Entity entity = (Entity)objectArray[1];
        long l10 = l = cb ^ l;
        long l11 = l10 ^ 0x79C37110495BL;
        long l12 = l10 ^ 0x700DC09FB58FL;
        long l13 = l10 ^ 0x10FF2BEC8D50L;
        long l14 = l10 ^ 0x546895A495A5L;
        long l15 = l10 ^ 0x310369A9E1F2L;
        CallSite callSite = StringDecryptor.a("r", (long)-7428639210285825299L, (long)l);
        boolean bl = entity instanceof ww;
        if (callSite != null) {
            try {
                if (bl) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.Q.a();
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 != null) {
                block74: {
                    boolean bl2;
                    block75: {
                        CallSite callSite3;
                        Object object;
                        block76: {
                            block77: {
                                try {
                                    if (!bl) break block74;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl2 = entity instanceof Player;
                                if (callSite == null) return bl2;
                                if (!bl2) break block75;
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = entity;
                                objectArray2[0] = l14;
                                object = StringDecryptor.a("r", (Object)objectArray2, (long)-7319162730576926513L, (long)l);
                                callSite3 = callSite;
                                if (l <= 0L) break block76;
                                if (callSite3 == null) break block77;
                                if (object != false) {
                                    return false;
                                }
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = l15;
                                objectArray3[0] = EntityTypes.PLAYER;
                                object = this.V.i(objectArray3);
                            }
                            callSite3 = callSite;
                        }
                        if (l >= 0L) {
                            if (callSite3 != null) {
                                try {
                                    if (object == false) {
                                        return false;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = l12;
                                objectArray4[0] = entity;
                                object = StringDecryptor.a("r", (Object)objectArray4, (long)-7365100543822303892L, (long)l);
                            }
                            callSite3 = callSite;
                        }
                        if (callSite3 == null) return (boolean)object;
                        try {
                            if (object != false) {
                                return this.S.a();
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = true;
                        return (boolean)object;
                    }
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l15;
                    objectArray5[0] = entity.getType();
                    bl2 = this.V.i(objectArray5);
                    return bl2;
                }
                bl = entity instanceof Player;
            }
            callSite2 = callSite;
        }
        if (l >= 0L) {
            if (callSite2 != null) {
                block78: {
                    CallSite callSite4;
                    Object object;
                    block79: {
                        block80: {
                            try {
                                if (!bl) break block78;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray6 = new Object[2];
                            objectArray6[1] = entity;
                            objectArray6[0] = l14;
                            object = StringDecryptor.a("r", (Object)objectArray6, (long)-7319162730576926513L, (long)l);
                            callSite4 = callSite;
                            if (l < 0L) break block79;
                            if (callSite4 == null) break block80;
                            if (object != false) {
                                return false;
                            }
                            Object[] objectArray7 = new Object[2];
                            objectArray7[1] = l12;
                            objectArray7[0] = entity;
                            object = StringDecryptor.a("r", (Object)objectArray7, (long)-7365100543822303892L, (long)l);
                        }
                        callSite4 = callSite;
                    }
                    if (callSite4 == null) return (boolean)object;
                    try {
                        if (object != false) {
                            return this.S.a();
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = this.R.a();
                    return (boolean)object;
                }
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = l11;
                objectArray8[0] = entity;
                bl = uU.b(objectArray8);
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 != null) {
                try {
                    if (bl) {
                        return this.T.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = l13;
                objectArray9[0] = entity;
                bl = uU.a(objectArray9);
            }
            callSite2 = callSite;
        }
        if (callSite2 == null) return bl;
        try {
            if (!bl) return false;
            return this.U.a();
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    private double p(Object[] objectArray) {
        return this.x.a(new Object[0]) * nM.x.A.a(new Object[0]);
    }

    static {
        cb = 19637990771905L;
        mb = new HashMap(13);
        K = new kT();
    }

    private static String c(byte[] byArray) {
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

