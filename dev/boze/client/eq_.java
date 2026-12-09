/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.m4;
import dev.boze.client.sH;
import dev.boze.client.ux_;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.phys.Vec3;

public class eq_
extends ek_ {
    private static final long f = 121294332195338L;
    private static final Map i = new HashMap(13);

    public eq_() {
        super("autopilot", "AutoPilot", "Elytra Auto Pilot", new String[]{"ap"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = IntegerArgumentType.integer();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eq_.c>";
        literalArgumentBuilder.then(eq_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eq_.c>"}).then(eq_.a(objectArray2).executes(this::lambda$build$0)));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = IntegerArgumentType.integer();
        objectArray3[0] = "X";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = IntegerArgumentType.integer();
        objectArray4[0] = "Z";
        literalArgumentBuilder.then(eq_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eq_.c>"}).then(eq_.a(objectArray3).then(eq_.a(objectArray4).executes(commandContext -> {
            long l;
            block30: {
                long l10;
                block28: {
                    long l11;
                    long l12;
                    block29: {
                        long l13;
                        long l14;
                        block27: {
                            boolean bl;
                            long l15;
                            long l16 = l15 = f ^ 0x3C91D5050AA2L;
                            l14 = l16 ^ 0x371A938B3B5EL;
                            l13 = l16 ^ 0x5ED1C79A7A82L;
                            l12 = l16 ^ 0x1ADE9BA08FCFL;
                            l10 = l16 ^ 0x7877E044D5A3L;
                            l = l16 ^ 0x2EE20F22EC3EL;
                            l11 = l16 ^ 0x5C9F9D9C782EL;
                            int n = eU.e();
                            try {
                                bl = m4.x.m(new Object[0]);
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
                                if (bl) break block27;
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l13;
                            objectArray[0] = true;
                            m4.x.n(objectArray);
                        }
                        try {
                            try {
                                if (!eq_.l.level.dimension().identifier().getPath().equals("the_nether")) break block28;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException3) {
                                try {
                                    throw new RuntimeException(matchException3);
                                }
                                catch (MatchException matchException4) {
                                    throw new RuntimeException(matchException4);
                                }
                            }
                        }
                        {
                            if (sH.a()) break block29;
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l14;
                        objectArray[1] = new Object[0];
                        objectArray[0] = "Baritone is required for Nether AutoPilot.";
                        this.e(objectArray);
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l13;
                        objectArray2[0] = false;
                        m4.x.n(objectArray2);
                        return 1;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = true;
                    objectArray[0] = l12;
                    sH.bj(objectArray);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l11;
                    objectArray3[0] = "goto " + IntegerArgumentType.getInteger(commandContext, "X") + " " + IntegerArgumentType.getInteger(commandContext, "Z");
                    sH.a(objectArray3);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l11;
                    objectArray4[0] = "elytra";
                    sH.a(objectArray4);
                    return 1;
                }
                try {
                    try {
                        if (!eq_.l.player.isFallFlying()) break block30;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException5) {
                        try {
                            throw new RuntimeException(matchException5);
                        }
                        catch (MatchException matchException6) {
                            try {
                                throw new RuntimeException(matchException6);
                            }
                            catch (MatchException matchException7) {
                                throw new RuntimeException(matchException7);
                            }
                        }
                    }
                }
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    double d = ux_.E - (double)m4.x.B.a(objectArray);
                    if ((d == 0.0 ? 0 : (d > 0.0 ? 1 : -1)) <= 0) break block30;
                }
                ux_.j = true;
                ux_.w = IntegerArgumentType.getInteger(commandContext, "X");
                ux_.x = IntegerArgumentType.getInteger(commandContext, "Z");
                ux_.z = true;
                ux_.n = 3.0;
                return 1;
            }
            ux_.w = IntegerArgumentType.getInteger(commandContext, "X");
            ux_.x = IntegerArgumentType.getInteger(commandContext, "Z");
            ux_.y = true;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ux_.b(objectArray);
            return 1;
        }))));
        literalArgumentBuilder.then(eq_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eq_.c>"}).executes(this::lambda$build$2));
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = LongArgumentType.longArg();
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eq_.c>";
        literalArgumentBuilder.then(eq_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eq_.c>"}).then(eq_.a(objectArray5).executes(commandContext -> {
            long l;
            block5: {
                int n;
                long l10;
                long l11 = l10 = f ^ 0x6C64A4F129BBL;
                long l12 = l11 ^ 0x67EFE27F1847L;
                l = l11 ^ 0x4697AD3090F5L;
                int n10 = eU.a();
                try {
                    n = sH.a();
                    if (n10 == 0) return n;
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
                    if (n != 0) break block5;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l12;
                objectArray[1] = new Object[0];
                objectArray[0] = "Baritone is not loaded.";
                this.e(objectArray);
                return 1;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = LongArgumentType.getLong(commandContext, "value");
            sH.cm(objectArray);
            return 1;
        })));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$2(CommandContext var1_1) {
        block38: {
            block39: {
                block36: {
                    block37: {
                        block34: {
                            block35: {
                                v0 = var2_2 = eq_.f ^ 119151535655197L;
                                var4_3 = v0 ^ 114166245046497L;
                                var6_4 = v0 ^ 15522857646397L;
                                var8_5 = v0 ^ 112433353046067L;
                                var10_6 = v0 ^ 13539488856977L;
                                var12_7 = eU.e();
                                try {
                                    v1 = m4.x.m(new Object[0]);
                                    if (var12_7 != 0) break block34;
                                }
                                catch (MatchException v2) {
                                    try {
                                        throw new RuntimeException(v2);
                                    }
                                    catch (MatchException v3) {
                                        throw new RuntimeException(v3);
                                    }
                                }
                                {
                                    if (v1 != 0) break block35;
                                }
                                v4 = new Object[2];
                                v4[1] = var6_4;
                                v4[0] = true;
                                m4.x.n(v4);
                            }
                            v1 = eq_.l.level.dimension().identifier().getPath().equals("the_nether");
                        }
                        var13_8 = v1;
                        try {
                            v5 = var13_8;
                            if (var12_7 != 0) break block36;
                        }
                        catch (MatchException v6) {
                            try {
                                throw new RuntimeException(v6);
                            }
                            catch (MatchException v7) {
                                try {
                                    throw new RuntimeException(v7);
                                }
                                catch (MatchException v8) {
                                    try {
                                        throw new RuntimeException(v8);
                                    }
                                    catch (MatchException v9) {
                                        throw new RuntimeException(v9);
                                    }
                                }
                            }
                        }
                        {
                            if (v5 == 0) break block37;
                            // pseudo: if (sH.a()) goto lbl78
                        }
lbl_1000:
                        // 1 sources

                        {
                            v10 = new Object[3];
                            v10[2] = var4_3;
                            v10[1] = new Object[0];
                            v10[0] = "Baritone is required for Nether AutoPilot.";
                            this.e(v10);
                            v11 = new Object[2];
                            v11[1] = var6_4;
                            v11[0] = false;
                            m4.x.n(v11);
                            return 1;
                        }
                    }
                    v5 = (int)eq_.l.level.dimension().identifier().getPath().equals("the_nether");
                }
                try {
                    if (var12_7 != 0) break block38;
                }
                catch (MatchException v12) {
                    try {
                        throw new RuntimeException(v12);
                    }
                    catch (MatchException v13) {
                        throw new RuntimeException(v13);
                    }
                }
                {
                    if (v5 == 0) break block39;
                }
                v14 = new Object[2];
                v14[1] = var10_6;
                v14[0] = "stop";
                sH.a(v14);
                return 1;
            }
            v5 = ux_.j;
        }
        try {
            if (var12_7 != 0) return v5;
        }
        catch (MatchException v15) {
            try {
                throw new RuntimeException(v15);
            }
            catch (MatchException v16) {
                try {
                    throw new RuntimeException(v16);
                }
                catch (MatchException v17) {
                    try {
                        throw new RuntimeException(v17);
                    }
                    catch (MatchException v18) {
                        throw new RuntimeException(v18);
                    }
                }
            }
        }
        {
            if (v5 == 0) return 1;
            // pseudo: if (eq_.l.player != null) goto lbl128
        }
lbl127:
        // 1 sources

        return 1;
lbl128:
        // 1 sources

        v19 = new Object[3];
        v19[2] = var8_5;
        v19[1] = new Object[0];
        v19[0] = "Landing...";
        this.d(v19);
        eq_.l.options.keyUse.setDown(false);
        ux_.A = true;
        return 1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block31: {
            block30: {
                block29: {
                    v0 = var2_2 = eq_.f ^ 94626018738930L;
                    var4_3 = v0 ^ 102823944909582L;
                    var6_4 = v0 ^ 57517206188754L;
                    var8_5 = v0 ^ 123422740727711L;
                    var10_6 = v0 ^ 20795753111027L;
                    var12_7 = v0 ^ 75299569804398L;
                    var14_8 = v0 ^ 59380584329342L;
                    var16_9 = eU.a();
                    try {
                        v1 = m4.x.m(new Object[0]);
                    }
                    catch (MatchException v2) {
                        try {
                            throw new RuntimeException(v2);
                        }
                        catch (MatchException v3) {
                            throw new RuntimeException(v3);
                        }
                    }
                    {
                        if (v1) break block29;
                    }
                    v4 = new Object[2];
                    v4[1] = var6_4;
                    v4[0] = true;
                    m4.x.n(v4);
                }
                var17_10 = eq_.l.player.position().add(Vec3.directionFromRotation(0.0f, eq_.l.player.getViewYRot(eq_.l.getDeltaTracker().getGameTimeDeltaPartialTick(true))).normalize().scale(var1_1.getArgument("distance", Integer.class).intValue()));
                try {
                    v5 = eq_.l.level.dimension().identifier().getPath().equals("the_nether");
                }
                catch (MatchException v6) {
                    try {
                        throw new RuntimeException(v6);
                    }
                    catch (MatchException v7) {
                        try {
                            throw new RuntimeException(v7);
                        }
                        catch (MatchException v8) {
                            try {
                                throw new RuntimeException(v8);
                            }
                            catch (MatchException v9) {
                                throw new RuntimeException(v9);
                            }
                        }
                    }
                }
                {
                    if (!v5) break block30;
                    // pseudo: if (sH.a()) goto lbl75
                }
lbl_1000:
                // 1 sources

                {
                    v10 = new Object[3];
                    v10[2] = var4_3;
                    v10[1] = new Object[0];
                    v10[0] = "Baritone is required for Nether AutoPilot.";
                    this.e(v10);
                    v11 = new Object[2];
                    v11[1] = var6_4;
                    v11[0] = false;
                    m4.x.n(v11);
                    return 1;
                }
lbl75:
                // 1 sources

                v12 = new Object[2];
                v12[1] = true;
                v12[0] = var8_5;
                sH.bj(v12);
                v13 = new Object[2];
                v13[1] = var14_8;
                v13[0] = "goto " + (int)var17_10.x + " " + (int)var17_10.z;
                sH.a(v13);
                v14 = new Object[2];
                v14[1] = var14_8;
                v14[0] = "elytra";
                sH.a(v14);
                return 1;
            }
            try {
                try {
                    if (!eq_.l.player.isFallFlying()) break block31;
                }
                catch (MatchException v15) {
                    throw new RuntimeException(v15);
                }
            }
            catch (MatchException v16) {
                try {
                    throw new RuntimeException(v16);
                }
                catch (MatchException v17) {
                    try {
                        throw new RuntimeException(v17);
                    }
                    catch (MatchException v18) {
                        try {
                            throw new RuntimeException(v18);
                        }
                        catch (MatchException v19) {
                            throw new RuntimeException(v19);
                        }
                    }
                }
            }
            {
                v20 = new Object[1];
                v20[0] = var10_6;
                cfr_temp_0 = ux_.E - (double)m4.x.B.a(v20);
                if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) <= 0) break block31;
            }
            ux_.j = true;
            ux_.w = (int)var17_10.x;
            ux_.x = (int)var17_10.z;
            ux_.z = true;
            ux_.n = 3.0;
            return 1;
        }
        ux_.w = (int)var17_10.x;
        ux_.x = (int)var17_10.z;
        ux_.y = true;
        v21 = new Object[1];
        v21[0] = var12_7;
        ux_.b(v21);
        return 1;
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

