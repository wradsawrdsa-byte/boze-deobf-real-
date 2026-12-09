/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import com.google.common.io.Files;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dF;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fH;
import dev.boze.client.fL;
import dev.boze.client.k4;
import dev.boze.client.sQ;
import dev.boze.client.sS;
import dev.boze.client.sV;
import dev.boze.client.ub_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.minecraft.nbt.CompoundTag;
import org.lwjgl.glfw.GLFW;

public class ez_
extends ek_ {
    public static final boolean f;
    private static final long g;
    private static final Map k;

    public ez_() {
        super("preset", "Preset", "Save and load module presets", new String[]{"presets"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(ez_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>"}).executes(commandContext -> {
            block15: {
                long l;
                block13: {
                    ArrayList<String> arrayList;
                    int n;
                    block14: {
                        long l10;
                        long l11 = l10 = g ^ 0x3A065F09F7DAL;
                        long l12 = l11 ^ 0x46F031591AFAL;
                        l = l11 ^ 0x498697B1610EL;
                        ArrayList<String> arrayList2 = new ArrayList<String>();
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l12;
                        objectArray[0] = dF.CONFIG;
                        String[] stringArray = sQ.a(objectArray);
                        int n10 = stringArray.length;
                        n = eU.a();
                        for (int i = 0; i < n10; ++i) {
                            String string2 = stringArray[i];
                            try {
                                arrayList2.add(Files.getNameWithoutExtension(string2));
                                if (n != 0) {
                                    continue;
                                }
                                break block13;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                        }
                        try {
                            arrayList = arrayList2;
                            if (n == 0) break block14;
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
                            if (arrayList.isEmpty()) break block13;
                        }
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = l;
                        objectArray2[1] = new Object[]{arrayList2.size()};
                        objectArray2[0] = "Presets (%d):";
                        this.d(objectArray2);
                        arrayList = arrayList2;
                    }
                    arrayList.forEach(string -> {
                        long l = g ^ 0x7018445313D9L;
                        long l10 = l ^ 0x3988CEB850DL;
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l10;
                        objectArray[1] = new Object[]{string};
                        objectArray[0] = " - (highlight)%s";
                        this.d(objectArray);
                    });
                    if (n != 0) break block15;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "No presets found";
                this.d(objectArray);
            }
            return 1;
        }));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fH.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>";
        literalArgumentBuilder.then(ez_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>"}).then(ez_.a(objectArray2).executes(commandContext -> {
            String string;
            String string2 = string = commandContext.getArgument("config", String.class);
            ez_ ez_2 = this;
            ub_.b(new Object[]{() -> {
                long l;
                long l10 = l = g ^ 0x51AD9E7E3665L;
                long l11 = l10 ^ 0x2D5BF02EDB45L;
                long l12 = l10 ^ 0x1D3A5B00AC72L;
                long l13 = l10 ^ 0x222D56C6A0B1L;
                long l14 = l10 ^ 0x4CEE9862C900L;
                Object[] objectArray = new Object[2];
                objectArray[1] = l11;
                objectArray[0] = dF.CONFIG;
                String[] stringArray = sQ.a(objectArray);
                int n = eU.e();
                int n10 = stringArray.length;
                int n11 = 0;
                while (n11 < n10) {
                    block10: {
                        block11: {
                            String string2;
                            block12: {
                                String string3 = stringArray[n11];
                                try {
                                    if (n != 0) break block10;
                                    if (!string3.equalsIgnoreCase(string2)) break block11;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = dF.CONFIG;
                                objectArray2[1] = string3;
                                objectArray2[0] = l14;
                                CompoundTag compoundTag = sQ.a(objectArray2);
                                compoundTag.putString("ConfigName", string2);
                                Object[] objectArray3 = new Object[4];
                                objectArray3[3] = "PS";
                                objectArray3[2] = compoundTag;
                                objectArray3[1] = string2;
                                objectArray3[0] = l12;
                                string2 = sQ.a(objectArray3);
                                try {
                                    try {
                                        if (f) break block12;
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw new RuntimeException(matchException);
                                    }
                                    catch (MatchException matchException2) {
                                        throw new RuntimeException(matchException2);
                                    }
                                }
                                if (string2 != null) break block12;
                                throw new AssertionError();
                            }
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = l13;
                            objectArray4[1] = new Object[0];
                            objectArray4[0] = "Preset " + string2 + " has been shared with code " + string2 + " (copied to clipboard)";
                            this.d(objectArray4);
                            Object[] objectArray5 = new Object[3];
                            objectArray5[2] = l13;
                            objectArray5[1] = new Object[0];
                            objectArray5[0] = "Load it using the command " + k4.c(new Object[0]) + "load " + string2;
                            this.d(objectArray5);
                            GLFW.glfwSetClipboardString((long)l.getWindow().handle(), (CharSequence)string2);
                            return;
                        }
                        ++n11;
                    }
                    if (n == 0) continue;
                }
            }});
            return 1;
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.word();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringArgumentType.greedyString();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>";
        literalArgumentBuilder.then(ez_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>"}).then(ez_.a(objectArray3).then(ez_.a(objectArray4).executes(this::lambda$build$4))));
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = StringArgumentType.string();
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>";
        literalArgumentBuilder.then(ez_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>"}).then(ez_.a(objectArray5).executes(this::lambda$build$7)));
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = StringArgumentType.string();
        objectArray6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>";
        literalArgumentBuilder.then(ez_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>"}).then(ez_.a(objectArray6).executes(commandContext -> {
            long l;
            long l10 = l = g ^ 0x533FED9BFE07L;
            long l11 = l10 ^ 0x2FC983CB1327L;
            long l12 = l10 ^ 0x3218AC325514L;
            long l13 = l10 ^ 0x20BF252368D3L;
            long l14 = l10 ^ 0x23BCC6CCBF09L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l11;
            objectArray[0] = dF.CONFIG;
            String[] stringArray = sQ.a(objectArray);
            int n = eU.e();
            int n10 = stringArray.length;
            int n11 = 0;
            while (n11 < n10) {
                block9: {
                    block10: {
                        String string = stringArray[n11];
                        try {
                            if (n != 0) break block9;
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
                            boolean bl = Files.getNameWithoutExtension(string).equalsIgnoreCase(commandContext.getArgument("title", String.class));
                            if (!bl) break block10;
                        }
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = dF.CONFIG;
                        objectArray2[1] = string;
                        objectArray2[0] = l12;
                        sQ.g(objectArray2);
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = l13;
                        objectArray3[1] = new Object[0];
                        objectArray3[0] = "Deleted preset " + commandContext.getArgument("title", String.class);
                        this.d(objectArray3);
                        return 1;
                    }
                    ++n11;
                }
                if (n == 0) continue;
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l14;
            objectArray4[1] = new Object[0];
            objectArray4[0] = "Preset " + commandContext.getArgument("title", String.class) + " not found";
            this.f(objectArray4);
            return 1;
        })));
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = StringArgumentType.string();
        objectArray7[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>";
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = fL.a(new Object[0]);
        objectArray8[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>";
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = StringArgumentType.string();
        objectArray9[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>";
        literalArgumentBuilder.then(((LiteralArgumentBuilder)ez_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>"}).then(ez_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ez_.c>"}).then(ez_.a(objectArray7).executes(commandContext -> {
            long l;
            long l10 = l = g ^ 0x6C75657E412AL;
            long l11 = l10 ^ 0x1FF5ADC6D7FEL;
            long l12 = l10 ^ 0x262BCC8F90FBL;
            String string = commandContext.getArgument("title", String.class);
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = string;
            sS.c(objectArray);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l11;
            objectArray2[1] = new Object[0];
            objectArray2[0] = "Saved preset for all modules to " + string;
            this.d(objectArray2);
            return 1;
        })))).then(ez_.a(objectArray8).then(ez_.a(objectArray9).executes(commandContext -> {
            long l;
            long l10 = l = g ^ 0x37EED2243F3AL;
            long l11 = l10 ^ 0x453CEB6363FCL;
            long l12 = l10 ^ 0x446E1A9CA9EEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = "module";
            objectArray[0] = commandContext;
            Module module = fL.a(objectArray);
            String string = commandContext.getArgument("title", String.class);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = string;
            objectArray2[1] = l11;
            objectArray2[0] = module;
            sS.b(objectArray2);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l12;
            objectArray3[1] = new Object[0];
            objectArray3[0] = "Saved preset for " + module.c + " to " + string;
            this.d(objectArray3);
            return 1;
        }))));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private ModuleCategory a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = g ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-5750683291882600142L, (long)l);
        int n = ((CallSite)callSite).length;
        CallSite callSite2 = StringDecryptor.a("r", (long)-5602827545139582324L, (long)l);
        int n10 = 0;
        while (n10 < n) {
            block6: {
                block7: {
                    CallSite callSite3 = callSite[n10];
                    if (callSite2 != false) break block6;
                    if (!((Enum)((Object)callSite3)).name().equalsIgnoreCase(string)) break block7;
                    return callSite3;
                }
                ++n10;
            }
            if (callSite2 == false) continue;
        }
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$7(CommandContext var1_1) {
        v0 = var2_2 = ez_.g ^ 116019666146012L;
        var4_3 = v0 ^ 23581529227260L;
        var6_4 = v0 ^ 68930574765143L;
        var8_5 = v0 ^ 80309292558207L;
        var10_6 = v0 ^ 28605124199432L;
        var12_7 = v0 ^ 17186056201739L;
        var14_8 = v0 ^ 128401954319801L;
        var16_9 = v0 ^ 46929423844252L;
        var18_10 = v0 ^ 13286737048658L;
        var21_11 = new ArrayList<Object>();
        v1 = new Object[2];
        v1[1] = var4_3;
        v1[0] = dF.CONFIG;
        var22_12 = sQ.a(v1);
        var23_13 = var22_12.length;
        var20_15 = eU.a();
        for (var24_14 = 0; var24_14 < var23_13; ++var24_14) {
            block81: {
                block82: {
                    block80: {
                        block78: {
                            block79: {
                                var25_16 = var22_12[var24_14];
                                try {
                                    try {
                                        v2 = Files.getNameWithoutExtension(var25_16).equalsIgnoreCase(var1_1.getArgument("title", String.class));
                                    }
                                    catch (MatchException v3) {
                                        throw new RuntimeException(v3);
                                    }
                                    if (!v2) continue;
                                }
                                catch (MatchException v4) {
                                    throw new RuntimeException(v4);
                                }
                                var26_17 = Files.getFileExtension(var25_16);
                                try {
                                    v5 = var26_17;
                                }
                                catch (MatchException v6) {
                                    try {
                                        throw new RuntimeException(v6);
                                    }
                                    catch (MatchException v7) {
                                        throw new RuntimeException(v7);
                                    }
                                }
                                {
                                    if (!v5.equals("All")) { /* pseudo: GOTO lbl144 */ }
                                }
                                v8 = new Object[3];
                                v8[2] = dF.CONFIG;
                                v8[1] = var25_16;
                                v8[0] = var14_8;
                                var28_19 = sQ.a(v8);
                                try {
                                    if (var28_19 == null) break block78;
                                }
                                catch (MatchException v9) {
                                    try {
                                        throw new RuntimeException(v9);
                                    }
                                    catch (MatchException v10) {
                                        try {
                                            throw new RuntimeException(v10);
                                        }
                                        catch (MatchException v11) {
                                            throw new RuntimeException(v11);
                                        }
                                    }
                                }
                                {
                                    v12 = new Object[3];
                                    v12[2] = var28_19;
                                    v12[1] = var25_16;
                                    v12[0] = var6_4;
                                    if (sV.d(v12)) break block79;
                                    return 1;
                                }
                            }
                            try {
                                var21_11.add("All modules");
                                v13 = var28_19.getCompound("v2.modules").isPresent();
                            }
                            catch (MatchException v14) {
                                throw new RuntimeException(v14);
                            }
                            if (!v13) { /* pseudo: GOTO lbl112 */ }
                            var29_20 = var28_19.getCompound("v2.modules").get();
                            for (Optional<CompoundTag> var31_22 : Boze.a((Object[])new Object[0]).a) {
                                try {
                                    if (!var29_20.getCompound(var31_22.c).isPresent()) continue;
                                    v15 = new Object[3];
                                    v15[2] = var18_10;
                                    v15[1] = var29_20.getCompound(var31_22.c).get();
                                    v15[0] = var31_22;
                                    sS.a(v15);
                                }
                                catch (MatchException v16) {
                                    throw new RuntimeException(v16);
                                }
                            }
                            try {
                                break block78;
lbl112:
                                // 1 sources

                                v17 = Boze.a((Object[])new Object[0]).a;
                            }
                            catch (MatchException v18) {
                                throw new RuntimeException(v18);
                            }
                            for (Object var30_21 : v17) {
                                try {
                                    v19 = var28_19.contains(var30_21.c);
                                }
                                catch (MatchException v20) {
                                    throw new RuntimeException(v20);
                                }
                                try {
                                    if (!v19) continue;
                                    v21 = var28_19;
                                    v22 = var30_21.c;
                                }
                                catch (MatchException v23) {
                                    throw new RuntimeException(v23);
                                }
                                var31_22 = v21.getCompound(v22);
                                // pseudo: var31_22.ifPresent((Consumer<CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, a(net.minecraft.nbt.CompoundTag ), (Lnet/minecraft/nbt/CompoundTag;)V)(var30_21));
                            }
                        }
                        try {
                            continue;
lbl144:
                            // 1 sources

                            v24 = new Object[2];
                            v24[1] = var26_17;
                            v24[0] = var12_7;
                            v25 = this.a(v24);
                            v26 = v25;
                            v27 = v25;
                        }
                        catch (MatchException v28) {
                            throw new RuntimeException(v28);
                        }
                        var27_18 = v26;
                        if (v27 == null) break block82;
                        v29 = new Object[3];
                        v29[2] = dF.CONFIG;
                        v29[1] = var25_16;
                        v29[0] = var14_8;
                        var28_19 = sQ.a(v29);
                        try {
                            if (var28_19 == null) continue;
                        }
                        catch (MatchException v30) {
                            try {
                                throw new RuntimeException(v30);
                            }
                            catch (MatchException v31) {
                                try {
                                    throw new RuntimeException(v31);
                                }
                                catch (MatchException v32) {
                                    throw new RuntimeException(v32);
                                }
                            }
                        }
                        {
                            v33 = new Object[3];
                            v33[2] = var28_19;
                            v33[1] = var25_16;
                            v33[0] = var6_4;
                            if (sV.d(v33)) break block80;
                            return 1;
                        }
                    }
                    try {
                        var21_11.add(var27_18.name() + " modules");
                        v34 = var28_19.getCompound("v2.modules").isPresent();
                    }
                    catch (MatchException v35) {
                        throw new RuntimeException(v35);
                    }
                    if (!v34) { /* pseudo: GOTO lbl227 */ }
                    var29_20 = var28_19.getCompound("v2.modules").get();
                    var30_21 = Boze.a((Object[])new Object[0]).a.iterator();
                    while (var30_21.hasNext()) {
                        var31_22 = (Module)var30_21.next();
                        try {
                            if (var31_22.g != var27_18) continue;
                        }
                        catch (MatchException v36) {
                            try {
                                throw new RuntimeException(v36);
                            }
                            catch (MatchException v37) {
                                throw new RuntimeException(v37);
                            }
                        }
                        {
                            if (!var29_20.getCompound(var31_22.c).isPresent()) continue;
                        }
                        v38 = new Object[3];
                        v38[2] = var18_10;
                        v38[1] = var29_20.getCompound(var31_22.c).get();
                        v38[0] = var31_22;
                        sS.a(v38);
                    }
                    try {
                        continue;
lbl227:
                        // 1 sources

                        v39 = Boze.a((Object[])new Object[0]).a;
                    }
                    catch (MatchException v40) {
                        throw new RuntimeException(v40);
                    }
                    for (Object var30_21 : v39) {
                        try {
                            if (var30_21.g != var27_18) continue;
                        }
                        catch (MatchException v41) {
                            try {
                                throw new RuntimeException(v41);
                            }
                            catch (MatchException v42) {
                                try {
                                    throw new RuntimeException(v42);
                                }
                                catch (MatchException v43) {
                                    throw new RuntimeException(v43);
                                }
                            }
                        }
                        {
                            v44 = var28_19;
                            v45 = var30_21.c;
                            if (!v44.contains(v45)) continue;
                        }
                        var31_22 = var28_19.getCompound(var30_21.c);
                        // pseudo: var31_22.ifPresent((Consumer<CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, a(net.minecraft.nbt.CompoundTag ), (Lnet/minecraft/nbt/CompoundTag;)V)((Module)var30_21));
                    }
                    continue;
                }
                v46 = new Object[2];
                v46[1] = var26_17;
                v46[0] = var8_5;
                var28_19 = Boze.a(new Object[0]).a(v46);
                v47 = new Object[3];
                v47[2] = dF.CONFIG;
                v47[1] = var25_16;
                v47[0] = var14_8;
                var29_20 = sQ.a(v47);
                try {
                    try {
                        if (var29_20 == null) continue;
                    }
                    catch (MatchException v48) {
                        throw new RuntimeException(v48);
                    }
                }
                catch (MatchException v49) {
                    try {
                        throw new RuntimeException(v49);
                    }
                    catch (MatchException v50) {
                        try {
                            throw new RuntimeException(v50);
                        }
                        catch (MatchException v51) {
                            throw new RuntimeException(v51);
                        }
                    }
                }
                {
                    v52 = new Object[4];
                    v52[3] = var29_20;
                    v52[2] = var25_16;
                    v52[1] = var16_9;
                    v52[0] = var28_19;
                    if (sV.e(v52)) break block81;
                    return 1;
                }
            }
            try {
                if (var29_20.getCompound("v2.data").isPresent()) {
                }
                // pseudo: GOTO lbl325
            }
            catch (MatchException v53) {
                throw new RuntimeException(v53);
            }
            var30_21 = var29_20.getCompound("v2.data").get();
            try {
                v54 = new Object[3];
                v54[2] = var18_10;
                v54[1] = var30_21;
                v54[0] = var28_19;
                sS.a(v54);
                var21_11.add(var28_19.c);
                continue;
lbl325:
                // 1 sources

                var28_19.a((CompoundTag)var29_20);
                var21_11.add(var28_19.c);
                continue;
            }
            catch (MatchException v55) {
                throw new RuntimeException(v55);
            }
        }
        try {
            try {
                if (var21_11.isEmpty() != false) return 1;
            }
            catch (MatchException v56) {
                throw new RuntimeException(v56);
            }
            v57 = new Object[3];
            v57[2] = var10_6;
            v57[1] = new Object[0];
            v57[0] = "Loaded preset " + var1_1.getArgument("title", String.class) + " for:";
            this.d(v57);
            // pseudo: var21_11.forEach((Consumer<Object>)(Consumer<String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$build$8(java.lang.String ), (Ljava/lang/String;)V)((ez_)this));
            return 1;
        }
        catch (MatchException v58) {
            throw new RuntimeException(v58);
        }
    }

    private /* synthetic */ void lambda$build$8(String string) {
        long l = g ^ 0xD00C675B1E8L;
        long l10 = l ^ 0x7E800ECD273CL;
        Object[] objectArray = new Object[3];
        objectArray[2] = l10;
        objectArray[1] = new Object[]{string};
        objectArray[0] = " - (highlight)%s";
        this.d(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$4(CommandContext var1_1) {
        var2_2 = ez_.g ^ 10691356570506L;
        var4_3 = var2_2 ^ 133291857801860L;
        var7_4 = StringArgumentType.getString(var1_1, "title");
        var8_5 = StringArgumentType.getString(var1_1, "codes");
        var10_7 = var9_6 = var8_5.split(" ");
        var11_8 = var10_7.length;
        var6_9 = eU.e();
        var12_10 = 0;
        while (true) {
            block16: {
                if (var12_10 >= var11_8) {
                    var16_12 = var7_4;
                    var15_13 = var9_6;
                    var14_14 = this;
                    // pseudo: ub_.b(new Object[]{(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$build$5(java.lang.String[] java.lang.String ), ()V)((ez_)var14_14, (String[])var15_13, (String)var16_12)});
                    return 1;
                }
                var13_11 = var10_7[var12_10];
                try {
                    try {
                        v0 = var13_11.startsWith("PS");
                    }
                    catch (MatchException v1) {
                        throw new RuntimeException(v1);
                    }
                }
                catch (MatchException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (MatchException v3) {
                        try {
                            throw new RuntimeException(v3);
                        }
                        catch (MatchException v4) {
                            try {
                                throw new RuntimeException(v4);
                            }
                            catch (MatchException v5) {
                                throw new RuntimeException(v5);
                            }
                        }
                    }
                }
                {
                    if (v0) break block16;
                    // pseudo: if (var13_11.startsWith((String)"CF")) goto lbl56
                }
lbl_1000:
                // 1 sources

                {
                    v6 = new Object[3];
                    v6[2] = var4_3;
                    v6[1] = new Object[0];
                    v6[0] = "Invalid code " + var13_11;
                    this.f(v6);
                    return 1;
                }
            }
            ++var12_10;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$build$5(String[] stringArray, String string) {
        Object object;
        long l;
        block24: {
            int n;
            Object object2;
            ConcurrentHashMap<String, CompletableFuture<CompoundTag>> concurrentHashMap;
            long l10;
            block21: {
                long l11;
                long l12 = l11 = g ^ 0x16075277A61FL;
                l10 = l12 ^ 0x5A9097093C08L;
                l = l12 ^ 0x65879ACF30CBL;
                concurrentHashMap = new ConcurrentHashMap<String, CompletableFuture<CompoundTag>>();
                object2 = stringArray;
                n = eU.e();
                for (String string2 : object2) {
                    try {
                        String string3 = string2;
                        concurrentHashMap.put(string2, CompletableFuture.supplyAsync(() -> {
                            long l = g ^ 0x7D6A8339F3AL;
                            long l10 = l ^ 0x5B8897BA9D76L;
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l10;
                            objectArray[0] = string3;
                            return sQ.c(objectArray);
                        }, ub_.a));
                        if (n == 0) {
                            continue;
                        }
                        break block21;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                CompletableFuture.allOf(concurrentHashMap.values().toArray(new CompletableFuture[0])).join();
            }
            object2 = new CompoundTag();
            ((CompoundTag)object2).putBoolean("v2.group", true);
            CompoundTag compoundTag = new CompoundTag();
            object = stringArray;
            int n10 = ((String[])object).length;
            int n11 = 0;
            while (n11 < n10) {
                block22: {
                    block23: {
                        String string4 = object[n11];
                        CompoundTag compoundTag2 = (CompoundTag)((CompletableFuture)concurrentHashMap.get(string4)).join();
                        try {
                            if (n != 0) break block22;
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
                            if (compoundTag2 == null) break block23;
                        }
                        compoundTag.put(string4, compoundTag2);
                    }
                    ++n11;
                }
                if (n == 0) continue;
            }
            ((CompoundTag)object2).put("v2.codes", compoundTag);
            Object[] objectArray = new Object[4];
            objectArray[3] = "PS";
            objectArray[2] = object2;
            objectArray[1] = string;
            objectArray[0] = l10;
            object = sQ.a(objectArray);
            try {
                if (n != 0) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException4) {
                    try {
                        throw new RuntimeException(matchException4);
                    }
                    catch (MatchException matchException5) {
                        throw new RuntimeException(matchException5);
                    }
                }
            }
            {
                if (f || object != null) break block24;
                throw new AssertionError();
            }
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[0];
        objectArray[0] = "Grouped preset " + string + " has been shared with code " + (String)object;
        this.d(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "Load it using the command " + k4.c(new Object[0]) + "load " + (String)object;
        this.d(objectArray2);
        GLFW.glfwSetClipboardString((long)ez_.l.getWindow().handle(), (CharSequence)object);
    }

    static {
        g = 26173795554800L;
        k = new HashMap(13);
        f = !ez_.class.desiredAssertionStatus();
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

