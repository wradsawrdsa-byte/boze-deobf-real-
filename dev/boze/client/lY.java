/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.bj_;
import dev.boze.client.bk_;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.fY;
import dev.boze.client.hc_;
import dev.boze.client.lc_;
import dev.boze.client.nL;
import dev.boze.client.r1;
import dev.boze.client.rv_;
import dev.boze.client.sL;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lY
extends Module {
    public static final lY x;
    private final BooleanOption y;
    private final BooleanOption z;
    private final ModeOption A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final IntOption D;
    private final DoubleOption E;
    private final BooleanOption F;
    private final DoubleOption G;
    private final rv_ H;
    private final DoubleOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final IntOption L;
    private final ModeOption M;
    private final BooleanOption N;
    private final BooleanOption O;
    private final Comparator P;
    private final Timer Q;
    private final ConcurrentHashMap R;
    private static final long S;
    private static final Map V;
    private static final long Z;

    public lY() {
        Object var1_1 = null;
        long l = S ^ 0x2EEA04EFB10FL;
        long l10 = l ^ 0x3756227DABC4L;
        super("CrystalAssist", "Assists in targeting crystals", ModuleCategory.Legit, l10);
        this.y = new BooleanOption("AntiSuicide", true, "Try to avoid aiming at crystals that may kill you");
        this.z = new BooleanOption("OnlyOwn", false, "Only aim at crystals that you placed");
        this.A = new ModeOption("AimPoint", bj_.Closest, "Aim point to use");
        this.B = new BooleanOption("StopOverCrystal", false, "Stop assisting when looking at crystal");
        this.C = new BooleanOption("OnlyWhenClicking", true, "Only assist when clicking attack key");
        this.D = new IntOption("Ticks", 5, 1, 40, 1, "Ticks to assist for after clicking", this.C::a);
        this.E = new DoubleOption("Range", 3.0, 1.0, 7.0, 0.1, "Range to target crystals within");
        this.F = new BooleanOption("ThroughWalls", false, "Target through walls");
        this.G = new DoubleOption("BoxScale", 0.95, 0.1, 1.0, 0.01, "Scale of the box to target within\nLower value = smaller effective hitbox to aim at\n");
        this.H = new rv_("Speed", new double[]{1.0, 2.0}, 0.1, 10.0, 0.1, "Assist speed");
        this.I = new DoubleOption("MaxDelta", 5.0, 0.01, 10.0, 0.02, "Max mouse delta change per poll");
        this.J = new BooleanOption("DontResist", false, "Don't resist mouse movement in opposite directions");
        this.K = new BooleanOption("Vertical", true, "Assist vertical rotation");
        this.L = new IntOption("FOV", 180, 1, 180, 1, "Maximum FOV to target within");
        this.M = new ModeOption("Priority", bk_.Distance, "The priority to target crystals with");
        this.N = new BooleanOption("DisableOnDeath", true, "Disable when you die");
        this.O = new BooleanOption("DisableOnTP", true, "Disable when you get teleported");
        this.P = Comparator.comparing(var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        });
        this.Q = new Timer();
        this.R = new ConcurrentHashMap();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW fW2) {
        Object object;
        Packet packet;
        int n;
        block10: {
            long l = S ^ 0x68DB6988E619L;
            n = nL.l();
            if (this.z.a() == false) return;
            Packet packet2 = fW2.c;
            try {
                packet = packet2;
                if (n != 0) break block10;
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
                if (!(packet instanceof ServerboundUseItemOnPacket)) return;
            }
            packet = packet2;
        }
        ServerboundUseItemOnPacket serverboundUseItemOnPacket = (ServerboundUseItemOnPacket)packet;
        try {
            object = lY.l.player.getItemInHand(serverboundUseItemOnPacket.getHand()).getItem();
            if (n != 0) return;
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
            if (object != Items.END_CRYSTAL) return;
        }
        object = this.R.put(serverboundUseItemOnPacket.getHitResult().getBlockPos(), System.currentTimeMillis());
    }

    @EventHandler
    public void a(RotationEvent rotationEvent) {
        block5: {
            boolean bl;
            block6: {
                long l = S ^ 0x699EDBBFFC92L;
                int n = nL.l();
                try {
                    if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    bl = this.z.a();
                    if (n != 0) break block5;
                    if (bl) break block6;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            bl = this.R.entrySet().removeIf(entry -> {
                long l;
                block2: {
                    block3: {
                        long l10 = S ^ 0x34B9A21CE42AL;
                        int n = nL.l();
                        try {
                            long l11 = System.currentTimeMillis() - (Long)entry.getValue() - Z;
                            l = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                            if (n != 0) break block2;
                            if (l <= 0) break block3;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        l = 1;
                        break block2;
                    }
                    l = 0;
                }
                return (boolean)l;
            });
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(f4 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [40[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fY fY2) {
        block10: {
            boolean bl;
            long l;
            block9: {
                long l10 = S ^ 0x708767CC469AL;
                l = l10 ^ 0x7F95E1A9CF8L;
                int n = nL.m();
                try {
                    bl = fY2.d instanceof DeathScreen;
                    if (n == 0) break block9;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw new RuntimeException(matchException2);
                        }
                        catch (MatchException matchException3) {
                            throw new RuntimeException(matchException3);
                        }
                    }
                }
                {
                    if (!bl) break block10;
                    bl = this.N.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                this.m(objectArray);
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
    public void a(fV fV2) {
        int n;
        long l;
        block25: {
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
            int n10;
            block24: {
                block23: {
                    Packet packet;
                    long l10;
                    block22: {
                        long l11;
                        long l12 = l11 = S ^ 0x1474726C4D78L;
                        l = l12 ^ 0x630A4BBA971AL;
                        l10 = l12 ^ 0x264206CB5A67L;
                        Packet packet2 = fV2.c;
                        n10 = nL.m();
                        try {
                            packet = packet2;
                            if (n10 == 0) break block22;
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
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    try {
                        n = this.O.a().booleanValue();
                        if (n10 == 0) break block23;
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
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    n = r1.a(objectArray) ? 1 : 0;
                }
                try {
                    if (n10 == 0) break block24;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
                {
                    if (n == 0) return;
                }
                n = clientboundPlayerPositionPacket.relatives().contains((Object)Relative.X) ? 1 : 0;
            }
            try {
                if (n10 == 0) break block25;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException5) {
                    throw new RuntimeException(matchException5);
                }
            }
            {
                if (n == 0) return;
            }
            double d = lY.l.player.position().distanceTo(clientboundPlayerPositionPacket.change().position()) - lc_.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        try {
            if (n <= 0) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            this.m(objectArray);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Entity a(Object[] objectArray) {
        Entity entity;
        block19: {
            lY lY2;
            block20: {
                long l = (Long)objectArray[0];
                long l10 = (l = S ^ l) ^ 0x4682570D8532L;
                ArrayList arrayList = new ArrayList();
                CallSite callSite = StringDecryptor.a("r", (long)5225321541322322222L, (long)l);
                Iterator<Entity> iterator = lY.l.level.entitiesForRendering().iterator();
                block14: while (true) {
                    Object object = iterator.hasNext();
                    while (object) {
                        block24: {
                            CallSite callSite2;
                            Object object2;
                            Entity entity2;
                            block21: {
                                block22: {
                                    entity = iterator.next();
                                    if (l <= 0L) break block19;
                                    entity2 = entity;
                                    lY2 = this;
                                    if (l <= 0L || callSite != false) break block20;
                                    try {
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = l10;
                                        objectArray2[0] = entity2;
                                        object2 = StringDecryptor.a("\u00fd", (Object)lY2, (Object)objectArray2, (long)5318079024289963455L, (long)l);
                                        callSite2 = callSite;
                                        if (l <= 0L) break block21;
                                        if (callSite2 != false) break block22;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (object2 == false && l > 0L) continue block14;
                                    double d = (double)entity2.distanceTo(lY.l.player) - (this.E.a(new Object[0]) + 1.0);
                                    object2 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                }
                                callSite2 = callSite;
                            }
                            if (l > 0L) {
                                if (callSite2 == false) {
                                    if (object2 > 0 && l > 0L) continue block14;
                                    object2 = this.F.a();
                                }
                                callSite2 = callSite;
                            }
                            if (callSite2 == false) {
                                block23: {
                                    try {
                                        if (object2 != false) break block23;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    object = lY.l.player.hasLineOfSight(entity2);
                                    if (l < 0L) break block24;
                                    if (!object && l >= 0L) continue block14;
                                }
                                object2 = arrayList.add(entity2);
                            }
                            object = callSite;
                        }
                        if (l <= 0L) continue;
                        if (object) break block14;
                        continue block14;
                    }
                    break;
                }
                lY2 = arrayList.stream().min(this.P).orElse(null);
            }
            entity = (Entity)((Object)lY2);
        }
        return entity;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        S = 121476508932871L;
        V = new HashMap(13);
        long l = S ^ 0x7FBC3BE35E2L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 8663037514693201758L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                Z = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new lY();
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

