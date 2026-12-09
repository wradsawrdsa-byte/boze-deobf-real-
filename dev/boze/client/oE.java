/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.FloatOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.aH;
import dev.boze.client.aK;
import dev.boze.client.aN;
import dev.boze.client.aO;
import dev.boze.client.aP;
import dev.boze.client.aQ;
import dev.boze.client.aT;
import dev.boze.client.j3;
import dev.boze.client.lI;
import dev.boze.client.lK;
import dev.boze.client.lL;
import dev.boze.client.oG;
import dev.boze.client.rI;
import dev.boze.client.sL;
import dev.boze.client.sN;
import dev.boze.client.s_;
import dev.boze.client.t6;
import dev.boze.client.tl_;
import dev.boze.client.vn_;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oE
implements MinecraftAccess,
j3 {
    public static final sN a;
    public final BooleanOption b;
    private final ModeOption c;
    private final BooleanOption d;
    public final rI e;
    public final rI f;
    private final ModeOption g;
    private final BooleanOption h;
    public final BooleanOption i;
    private final BooleanOption j;
    public final BooleanOption k;
    public final rI m;
    public final BooleanOption n;
    public final ModeOption o;
    private final ModeOption p;
    private final ModeOption q;
    private final FloatOption r;
    private final FloatOption s;
    private final Option[] t;
    public vn_ u;
    public vn_ v;
    private vn_ w;
    private BlockPos x;
    public int y;
    public int z;
    public boolean A;
    private final ArrayList B;
    private static final long D;
    private static final Map G;

    public oE() {
        long l;
        long l10 = l = D ^ 0x6AB667D3E982L;
        long l11 = l10 ^ 0x2AC94ACA5154L;
        long l12 = l10 ^ 0x1F1C38790A93L;
        long l13 = l10 ^ 0x735C0187D82BL;
        long l14 = l10 ^ 0x5A3D47C31F6BL;
        long l15 = l10 ^ 0x3E2474AD59D7L;
        long l16 = l10 ^ 0x2450CCACD952L;
        long l17 = l10 ^ 0x6E4A7CFD288EL;
        this.b = new BooleanOption("AutoSelect", false, "Automatically selects blocks to mine");
        this.c = new ModeOption("Mode", aN.Smart, "Automatically selects blocks to mine\n - Smart: Selects a block when no good block is selected\n - Always: Always selects a block\n - Bind: Selects a block when you press the select bind (SelectBind)\n", l11, (Option)this.b);
        this.d = new BooleanOption("Sticky", false, "Special option for AutoSelect Always with DoubleMine\nOnly select twice, then keep last mined position until player moves\n", l17, () -> {
            boolean bl;
            long l = D ^ 0x35A85424038L;
            long l10 = l ^ 0x226EDD4F730L;
            int n = (int)(l10 >>> 48);
            long l11 = l10 << 16 >>> 16;
            String[] stringArray = oE.b();
            try {
                if (this.c.a() != aN.Always) return false;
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
                Object[] objectArray = new Object[2];
                objectArray[1] = l11;
                objectArray[0] = (int)((char)n);
                bl = lL.x.D.a(objectArray);
                if (stringArray == null) return bl;
            }
            if (!bl) return false;
            return true;
        }, this.b);
        this.e = new rI(l12, "Bind", tl_.a(new Object[0]), "The bind to toggle auto select (optional)", (Option)this.b);
        this.f = new rI("SelectBind", tl_.a(new Object[0]), l16, "The key to press to auto select a block", () -> {
            boolean bl;
            long l = D ^ 0x1578540273E2L;
            try {
                bl = this.c.a() == aN.Bind;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.b);
        this.g = new ModeOption("Sorting", aQ.Distance, "How to sort the players", l11, (Option)this.b);
        this.h = new BooleanOption("OnlySurrounded", false, l14, "Only auto selects blocks around players that are completely surrounded", (Option)this.b);
        this.i = new BooleanOption("AntiBurrow", true, l14, "Auto select burrowed players' burrows\nIf they're burrowed in Bedrock, mines the block underneath if possible", (Option)this.b);
        this.j = new BooleanOption("AvoidShared", false, l14, "Don't auto select blocks besides you", (Option)this.b);
        this.k = new BooleanOption("CrystalBomber", false, "Bomb players with crystals from above\nThis will only work when:\n - AutoCrystal is enabled\n - Target is surrounded, regardless of OnlySurrounded\n");
        this.m = new rI(l12, "Bind", tl_.a(new Object[0]), "The bind to toggle crystal bomber (optional)", (Option)this.k);
        this.n = new BooleanOption("AirPlace", false, l14, "Air place obsidian", (Option)this.k);
        this.o = new ModeOption("Priority", aO.SurroundPP, "What to prioritise when both surround is minable and head is bombable\n - Bomber: Always bomb\n - SurroundPP: Only mine out pre-placeable Surrounds, bomb otherwise\n - Surround: Always mine surround\n", l11, (Option)this.k);
        this.p = new ModeOption("Safety", aP.Custom, "Which safety settings to use for bombing\n - Off: No safety checks (will bomb even if it kills you)\n - AutoCrystal: Use AutoCrystal's safety settings\n - Custom: Use custom safety settings\n", l11, (Option)this.k);
        this.q = new ModeOption(l15, "Mode", aK.Balance, "Safety mode for placing and breaking crystals\n - MaxSelfDmg: Don't place/break if self damage is above max self damage\n - Balance: Don't place/break if self damage is above target damage * balance\n - Combined: Use both\n", () -> {
            boolean bl;
            long l = D ^ 0x127F64CDF63FL;
            try {
                bl = this.p.a() == aP.Custom;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.k);
        this.r = new FloatOption("MaxSelfDmg", 12.0f, 0.0f, 20.0f, 0.1f, "Maximum amount of self damage for placing/breaking crystals", () -> {
            Enum enum_;
            block7: {
                long l = D ^ 0x7174ECB63276L;
                String[] stringArray = oE.b();
                try {
                    enum_ = this.p.a();
                    if (stringArray == null) break block7;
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
                    if (enum_ != aP.Custom) return false;
                }
                enum_ = this.q.a();
            }
            try {
                if (enum_ == aK.Balance) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, l13, this.k);
        this.s = new FloatOption("Balance", 1.0f, 0.0f, 1.0f, 0.05f, "Balance between self and target damage", () -> {
            Enum enum_;
            block7: {
                long l = D ^ 0x2ACE0C50CB47L;
                String[] stringArray = oE.b();
                try {
                    enum_ = this.p.a();
                    if (stringArray == null) break block7;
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
                    if (enum_ != aP.Custom) return false;
                }
                enum_ = this.q.a();
            }
            try {
                if (enum_ == aK.MaxSelfDmg) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, l13, this.k);
        this.t = new Option[]{this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s};
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = -1;
        this.z = 0;
        this.A = false;
        this.B = new ArrayList();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        String string;
        block6: {
            long l10 = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = (l10 = D ^ l10) ^ 0x7A5A3E7589D7L;
            CallSite callSite = StringDecryptor.a("r", (long)7944047823216489816L, (long)l10);
            if (!lL.y) return;
            try {
                localPlayer = oE.l.player;
                if (callSite == null) break block6;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (localPlayer == null) {
                return;
            }
            localPlayer = oE.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[AutoMine.AutoSelect @" + localPlayer.tickCount + "] " + string;
        ChatUtility.c(objectArray2);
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = D ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)3193515507967653687L, (long)l);
        oE oE2 = this;
        if (callSite == null) return oE2.s.a(new Object[0]).floatValue();
        try {
            if (oE2.p.a() != aP.Custom) return lK.x.D.o.a(new Object[0]).floatValue();
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        oE2 = this;
        return oE2.s.a(new Object[0]).floatValue();
    }

    @Override
    // removed duplicate method

    // removed duplicate method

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
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public void c(Object[] objectArray) {
        this.u = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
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
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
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
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        Object object;
        long l;
        long l10;
        long l11;
        Player player;
        long l12;
        block23: {
            l12 = (Long)objectArray[0];
            player = (Player)objectArray[1];
            long l13 = l12 = D ^ l12;
            l11 = l13 ^ 0x1B7555ABE40L;
            l10 = l13 ^ 0x377583D6C0ABL;
            l = l13 ^ 0x7C709FC4E771L;
            long l14 = l13 ^ 0x6635C7964D92L;
            CallSite callSite = StringDecryptor.a("r", (long)4344823387509155629L, (long)l12);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l14;
            Object object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)4518787532363152808L, (long)l12);
            if (callSite != null) {
                try {
                    if (object2 == false) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object2 = oE.l.level.noCollision(player.getBoundingBox());
            }
            if (callSite == null) return (boolean)object2;
            try {
                if (object2 != false) break block23;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>" + (String)((Object)StringDecryptor.a("\u00fd", (Object)player.getName(), (long)4419333835005704291L, (long)l12)) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>";
            objectArray3[0] = l11;
            StringDecryptor.a("r", (Object)objectArray3, (long)4428562748280832110L, (long)l12);
            object2 = false;
            return (boolean)object2;
        }
        BlockPos blockPos = BlockPos.containing(player.getX(), player.getY(), player.getZ());
        BlockPos blockPos2 = blockPos.above(2);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = blockPos2;
        if (StringDecryptor.a("\u00fd", (Object)lK.x, (Object)objectArray4, (long)4355214233235381421L, (long)l12) == false) {
            block24: {
                object = new AABB(blockPos2.above());
                try {
                    if (!oE.l.level.getEntities(EntityTypeTest.forClass(EndCrystal.class), (AABB)object, endCrystal -> true).isEmpty()) break block24;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>" + (String)((Object)StringDecryptor.a("\u00fd", (Object)player.getName(), (long)4419333835005704291L, (long)l12)) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>" + blockPos2.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>";
                objectArray5[0] = l11;
                StringDecryptor.a("r", (Object)objectArray5, (long)4428562748280832110L, (long)l12);
                return false;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>" + blockPos2.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>";
            objectArray6[0] = l11;
            StringDecryptor.a("r", (Object)objectArray6, (long)4428562748280832110L, (long)l12);
        }
        object = new Vec3((double)blockPos2.getX() + 0.5, (double)blockPos2.getY() + 1.0, (double)blockPos2.getZ() + 0.5);
        Object[] objectArray7 = new Object[5];
        objectArray7[4] = player;
        objectArray7[3] = object;
        objectArray7[2] = l10;
        objectArray7[1] = blockPos;
        objectArray7[0] = blockPos2;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)4394725478619590905L, (long)l12);
        try {
            if (callSite != false) return (boolean)callSite;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>" + (String)((Object)StringDecryptor.a("\u00fd", (Object)player.getName(), (long)4419333835005704291L, (long)l12)) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>";
        objectArray8[0] = l11;
        StringDecryptor.a("r", (Object)objectArray8, (long)4428562748280832110L, (long)l12);
        return (boolean)callSite;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] objectArray) {
        Object v52 = null;
        double d;
        lK lK2;
        sN sN2;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        LivingEntity livingEntity;
        Vec3 vec3;
        long l16;
        BlockPos blockPos;
        block19: {
            blockPos = (BlockPos)objectArray[0];
            BlockPos blockPos2 = (BlockPos)objectArray[1];
            l16 = (Long)objectArray[2];
            vec3 = (Vec3)objectArray[3];
            livingEntity = (LivingEntity)objectArray[4];
            long l17 = l16 = D ^ l16;
            l15 = l17 ^ 0x29EEB23CD56FL;
            l14 = l17 ^ 0x33CB861492DEL;
            l13 = l17 ^ 0x4E030C4EEC4DL;
            l12 = l17 ^ 0x7BC35E80D0B1L;
            l11 = l17 ^ 0x606A55E450DCL;
            l10 = l17 ^ 0x591FA7EC0D5AL;
            l = l17 ^ 0x1330A33D849BL;
            CallSite callSite = StringDecryptor.a("r", (long)1213117177218255795L, (long)l16);
            if (livingEntity == null) {
                return false;
            }
            if (l16 <= 0L) return true;
            if (this.p.a() == aP.Off) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>";
                objectArray2[0] = l14;
                StringDecryptor.a("r", (Object)objectArray2, (long)1291222646851153136L, (long)l16);
                return true;
            }
            BlockPos blockPos4 = blockPos2;
            BlockPos blockPos5 = blockPos;
            sN2 = (v52, blockPos3) -> {
                float f;
                BlockState blockState;
                block13: {
                    String[] stringArray;
                    block12: {
                        long l = D ^ 0x7DB6BFAF3201L;
                        blockState = oE.l.level.getBlockState((BlockPos)blockPos3);
                        stringArray = oE.b();
                        try {
                            float f5 = blockState.getBlock().getExplosionResistance() - 600.0f;
                            f = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                            if (stringArray == null) break block12;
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
                            if (f < 0) return null;
                        }
                        f = (float)blockPos3.equals(blockPos5);
                    }
                    try {
                        if (stringArray == null) break block13;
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
                        if (f != false) return null;
                    }
                    f = (float)blockPos3.equals(blockPos4);
                }
                try {
                    if (f == false) return blockState.getCollisionShape(oE.l.level, (BlockPos)blockPos3).clip(v52.bD(), v52.bE(), (BlockPos)blockPos3);
                    return null;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            };
            lK2 = lK.x;
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l11;
            objectArray3[1] = aH.Break;
            objectArray3[0] = oE.l.player;
            Object[] objectArray4 = new Object[5];
            objectArray4[4] = sN2;
            objectArray4[3] = l15;
            objectArray4[2] = vec3;
            objectArray4[1] = StringDecryptor.a("\u00fd", (Object)lK2.af, (Object)objectArray3, (long)1426778620708324175L, (long)l16);
            objectArray4[0] = oE.l.player;
            d = sL.a(objectArray4);
            double d9 = d + 2.0 - (double)(oE.l.player.getHealth() + oE.l.player.getAbsorptionAmount());
            double d10 = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
            if (callSite == null) return (boolean)d10;
            try {
                if (d10 >= 0) {
                }
                break block19;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", d) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", Float.valueOf(oE.l.player.getHealth() + oE.l.player.getAbsorptionAmount())) + ")";
            objectArray5[0] = l14;
            StringDecryptor.a("r", (Object)objectArray5, (long)1291222646851153136L, (long)l16);
            d10 = 0.0;
            return (boolean)d10;
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l13;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)1331108423383273390L, (long)l16) != aK.Balance) {
            double d11;
            try {
                d11 = d;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l10;
            if (d11 > (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)1288558139487057717L, (long)l16)) {
                Object[] objectArray8 = new Object[1];
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l10;
                objectArray8[0] = Float.valueOf((float)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)1288558139487057717L, (long)l16));
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l13;
                String string = String.valueOf(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)1331108423383273390L, (long)l16));
                String string2 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", objectArray8);
                String string3 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", d);
                Object[] objectArray11 = new Object[2];
                objectArray11[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string2 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string + ")";
                objectArray11[0] = l14;
                StringDecryptor.a("r", (Object)objectArray11, (long)1291222646851153136L, (long)l16);
                return false;
            }
        }
        Object[] objectArray12 = new Object[3];
        objectArray12[2] = l11;
        objectArray12[1] = aH.Break;
        objectArray12[0] = livingEntity;
        Object[] objectArray13 = new Object[5];
        objectArray13[4] = sN2;
        objectArray13[3] = l15;
        objectArray13[2] = vec3;
        objectArray13[1] = StringDecryptor.a("\u00fd", (Object)lK2.af, (Object)objectArray12, (long)1426778620708324175L, (long)l16);
        objectArray13[0] = livingEntity;
        double d12 = sL.a(objectArray13);
        Object[] objectArray14 = new Object[3];
        objectArray14[2] = d12;
        objectArray14[1] = l;
        objectArray14[0] = d;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray14, (long)1377732211969523166L, (long)l16) == false) {
            Object[] objectArray15 = new Object[1];
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l12;
            objectArray15[0] = Float.valueOf((float)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)1320928351745174962L, (long)l16));
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l13;
            String string = String.valueOf(StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray17, (long)1331108423383273390L, (long)l16));
            String string4 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", objectArray15);
            String string5 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", d12);
            String string6 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", d);
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string6 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string5 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string4 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string + ")";
            objectArray18[0] = l14;
            StringDecryptor.a("r", (Object)objectArray18, (long)1291222646851153136L, (long)l16);
            return false;
        }
        String string = blockPos.toShortString();
        String string7 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", d12);
        String string8 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", d);
        Object[] objectArray19 = new Object[2];
        objectArray19[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string8 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string7 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string;
        objectArray19[0] = l14;
        StringDecryptor.a("r", (Object)objectArray19, (long)1291222646851153136L, (long)l16);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] objectArray) {
        int n;
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d9 = (Double)objectArray[2];
        long l10 = l = D ^ l;
        long l11 = l10 ^ 0x583AFFEB84E3L;
        long l12 = l10 ^ 0x6DFAAD25B81FL;
        CallSite callSite = StringDecryptor.a("r", (long)8681758779817173789L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8851572416396076800L, (long)l) == aK.MaxSelfDmg) return 1 != 0;
        try {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            double d10 = d - d9 * (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)8861667275739366684L, (long)l);
            n = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
            if (callSite == null) return n != 0;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (n <= 0) return 1 != 0;
        return 0 != 0;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        Object object;
        long l;
        BlockPos blockPos;
        long l10;
        block12: {
            l10 = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            Set set = (Set)objectArray[2];
            l = (l10 = D ^ l10) ^ 0x5002019F8ADBL;
            CallSite callSite = StringDecryptor.a("r", (long)1754406918820774718L, (long)l10);
            object = this.j.a();
            if (callSite == null) return object;
            try {
                if (!object) break block12;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl = set.contains(blockPos);
            if (bl) {
                return false;
            }
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = blockPos;
        objectArray2[0] = l;
        object = StringDecryptor.a("r", (Object)objectArray2, (long)1783436488828053016L, (long)l10);
        return object;
    }

    static {
        D = 5537565043765L;
        long l = D ^ 0x4083D696CD04L;
        G = new HashMap(13);
        oE.b((String[])new String[5]);
        a = (v52, blockPos) -> {
            float f;
            BlockState blockState;
            block7: {
                block8: {
                    long l = D ^ 0x5070FF48E2DL;
                    blockState = oE.l.level.getBlockState((BlockPos)blockPos);
                    String[] stringArray = oE.b();
                    try {
                        float f5 = blockState.getBlock().getExplosionResistance() - 600.0f;
                        f = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                        if (stringArray == null) break block7;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            throw new RuntimeException(matchException2);
                        }
                    }
                    if (f >= 0) break block8;
                    return null;
                }
                f = (float)blockPos.equals(lL.x.B.v);
            }
            try {
                if (f == false) return blockState.getCollisionShape(oE.l.level, (BlockPos)blockPos).clip(v52.bD(), v52.bE(), (BlockPos)blockPos);
                return null;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        };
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

