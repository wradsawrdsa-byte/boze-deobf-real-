/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonObject;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eU;
import dev.boze.client.ei_;
import dev.boze.client.ek_;
import dev.boze.client.lB;
import dev.boze.client.lC;
import dev.boze.client.lH;
import dev.boze.client.lK;
import dev.boze.client.lL;
import dev.boze.client.lM;
import dev.boze.client.lO;
import dev.boze.client.mC;
import dev.boze.client.mJ;
import dev.boze.client.mR;
import dev.boze.client.mT;
import dev.boze.client.mb_;
import dev.boze.client.mc_;
import dev.boze.client.mw_;
import dev.boze.client.nA;
import dev.boze.client.nz_;
import dev.boze.client.qT;
import dev.boze.client.s2;
import dev.boze.client.s3;
import dev.boze.client.s4;
import dev.boze.client.s5;
import dev.boze.client.sQ;
import dev.boze.client.tB;
import dev.boze.client.tD;
import dev.boze.client.tw_;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;

public class eE
extends ek_ {
    public static boolean f;
    private static final long g;
    private static final Map k;

    public eE() {
        super("debug", "Debug", "Debug command", new String[0]);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void c(Object[] var1_1) {
        Object v0 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        Object var5_4 = null;
        block5: {
            var3_2 = (Long)var1_1[0];
            var2_3 = (LiteralArgumentBuilder)var1_1[1];
            var5_4 = StringDecryptor.a("r", (long)4598035099493132157L, (long)var3_2);
            v0 /* !! */  = var5_4;
            if (var3_2 <= 0L) { /* pseudo: GOTO lbl16 */ }
            if (v0 /* !! */  != false) return;
            v0 /* !! */  = (CallSite)ei_.b;
lbl16:
            // 2 sources

            if (v0 /* !! */  != false) break block5;
            return;
        }
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$0(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$1(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$2(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$3(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$4(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$5(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$6(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((eE)this)));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$7(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((eE)this)));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$8(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((eE)this)));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$9(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$10(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$11(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((eE)this)));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$12(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$13(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$14(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((eE)this)));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$15(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$16(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$17(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$18(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$19(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((eE)this)));
        // pseudo: var2_3.then(((LiteralArgumentBuilder)eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$20(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((eE)this)))).then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$21(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((eE)this))));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$22(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$23(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$24(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$25(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$26(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((eE)this)));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$27(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((eE)this)));
        // pseudo: var2_3.then(eE.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eE.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$28(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)()));
    }

    private static /* synthetic */ int lambda$build$28(CommandContext commandContext) {
        long l = g ^ 0x51876426CA25L;
        long l10 = l ^ 0x2B7CBB82F580L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        s5.d(objectArray);
        return 1;
    }

    private /* synthetic */ int lambda$build$27(CommandContext commandContext) {
        String string;
        eE eE2;
        boolean bl;
        long l;
        block4: {
            block5: {
                long l10 = g ^ 0x4688E05FA77AL;
                l = l10 ^ 0x1876335A98ABL;
                int n = eU.e();
                try {
                    bl = s2.a;
                    if (n != 0) break block4;
                    if (bl) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block4;
            }
            bl = false;
        }
        try {
            s2.a = bl;
            eE2 = this;
            string = s2.a ? "enabled" : "disabled";
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[0];
        objectArray[0] = "Color debug " + string;
        eE2.d(objectArray);
        return 1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$26(CommandContext commandContext) {
        boolean bl;
        long l;
        block7: {
            block8: {
                long l10 = g ^ 0x78C14153F6ACL;
                l = l10 ^ 0x263F9256C97DL;
                int n = eU.a();
                try {
                    bl = qT.a;
                    if (n == 0) break block7;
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
                    if (!bl) break block8;
                }
                Boze.d.unsubscribe(qT.class);
                qT.a = false;
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "Gradient debug disabled";
                this.d(objectArray);
                return 1;
            }
            Boze.d.subscribe(qT.class);
            bl = true;
        }
        qT.a = bl;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[0];
        objectArray[0] = "Gradient debug enabled";
        this.d(objectArray);
        return 1;
    }

    private static /* synthetic */ int lambda$build$25(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x1A175C25B6C4L;
                int n = eU.a();
                try {
                    bl = nA.y;
                    if (n == 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        nA.y = bl;
        return 1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$24(CommandContext commandContext) {
        boolean bl;
        block7: {
            block8: {
                long l = g ^ 0x3E0B53C18003L;
                int n = eU.a();
                try {
                    bl = s4.a;
                    if (n == 0) break block7;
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
                    if (!bl) break block8;
                }
                Boze.d.unsubscribe(s4.class);
                s4.a = false;
                s4.b = false;
                return 1;
            }
            Boze.d.subscribe(s4.class);
            s4.a = true;
            bl = true;
        }
        s4.b = bl;
        return 1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$23(CommandContext commandContext) {
        boolean bl;
        block7: {
            block8: {
                long l = g ^ 0x14A915168A52L;
                int n = eU.e();
                try {
                    bl = s4.a;
                    if (n != 0) break block7;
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
                    if (!bl) break block8;
                }
                Boze.d.unsubscribe(s4.class);
                s4.a = false;
                return 1;
            }
            Boze.d.subscribe(s4.class);
            bl = true;
        }
        s4.a = bl;
        return 1;
    }

    private static /* synthetic */ int lambda$build$22(CommandContext commandContext) {
        long l = g ^ 0x6D90A087E390L;
        long l10 = l ^ 0x5932FE7D622FL;
        try {
            FileWriter fileWriter = new FileWriter(new File(Boze.c, "features.md"));
            s3 s32 = new s3(fileWriter);
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            s32.a(objectArray);
            fileWriter.close();
        }
        catch (IOException iOException) {
            // empty catch block
        }
        return 1;
    }

    private /* synthetic */ int lambda$build$21(CommandContext commandContext) {
        long l;
        long l10 = l = g ^ 0x5B22BAB20443L;
        long l11 = l10 ^ 0x255124D8B91FL;
        long l12 = l10 ^ 0x6DF8A58EC48L;
        long l13 = l10 ^ 0x25E107B25E2EL;
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = l13;
            objectArray[1] = "fakeplayer";
            objectArray[0] = Boze.c;
            JsonObject jsonObject = sQ.a(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = jsonObject;
            objectArray2[0] = l11;
            mw_.x.b(objectArray2);
        }
        catch (Exception exception) {
            Object[] objectArray = new Object[3];
            objectArray[2] = l12;
            objectArray[1] = new Object[0];
            objectArray[0] = "Error loading path file, make sure it's .minecraft/Boze/fakeplayer.json";
            this.f(objectArray);
        }
        return 1;
    }

    private /* synthetic */ int lambda$build$20(CommandContext commandContext) {
        long l;
        long l10 = l = g ^ 0x68A60026749BL;
        long l11 = l10 ^ 0x6E37A46E2E8BL;
        long l12 = l10 ^ 0x3658D3234B4AL;
        long l13 = l10 ^ 0x2CC0212EDBFBL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l13;
        JsonObject jsonObject = mw_.x.c(objectArray);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = jsonObject;
        objectArray2[2] = "fakeplayer";
        objectArray2[1] = Boze.c;
        objectArray2[0] = l11;
        sQ.e(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l12;
        objectArray3[1] = new Object[0];
        objectArray3[0] = "Saved path to .minecraft/Boze";
        this.d(objectArray3);
        return 1;
    }

    private /* synthetic */ int lambda$build$19(CommandContext commandContext) {
        String string;
        eE eE2;
        boolean bl;
        long l;
        block4: {
            block5: {
                long l10 = g ^ 0x697CBD2C6D21L;
                l = l10 ^ 0x37826E2952F0L;
                int n = eU.a();
                try {
                    bl = lH.y;
                    if (n == 0) break block4;
                    if (bl) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block4;
            }
            bl = false;
        }
        try {
            lH.y = bl;
            eE2 = this;
            string = lH.y ? "enabled" : "disabled";
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[0];
        objectArray[0] = "SpearLunge debug " + string;
        eE2.d(objectArray);
        return 1;
    }

    private static /* synthetic */ int lambda$build$18(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x34803C7352EEL;
                int n = eU.a();
                try {
                    bl = lC.y;
                    if (n == 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        lC.y = bl;
        return 1;
    }

    private static /* synthetic */ int lambda$build$17(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x7CA78AF70759L;
                int n = eU.a();
                try {
                    bl = mJ.y;
                    if (n == 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        mJ.y = bl;
        return 1;
    }

    private static /* synthetic */ int lambda$build$16(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x74B34FE952CL;
                int n = eU.e();
                try {
                    bl = mR.y;
                    if (n != 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        mR.y = bl;
        return 1;
    }

    private static /* synthetic */ int lambda$build$15(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x558466BD0FE6L;
                int n = eU.a();
                try {
                    bl = mC.y;
                    if (n == 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        mC.y = bl;
        return 1;
    }

    private /* synthetic */ int lambda$build$14(CommandContext commandContext) {
        String string;
        eE eE2;
        boolean bl;
        long l;
        block4: {
            block5: {
                long l10 = g ^ 0x3B12BA4B5C69L;
                l = l10 ^ 0x65EC694E63B8L;
                int n = eU.a();
                try {
                    bl = tB.c;
                    if (n == 0) break block4;
                    if (bl) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block4;
            }
            bl = false;
        }
        try {
            tB.c = bl;
            eE2 = this;
            string = tB.c ? "enabled" : "disabled";
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[0];
        objectArray[0] = "Pickup debug " + string;
        eE2.d(objectArray);
        return 1;
    }

    private static /* synthetic */ int lambda$build$13(CommandContext commandContext) {
        boolean bl;
        block6: {
            block7: {
                boolean bl2;
                int n;
                block4: {
                    block5: {
                        long l = g ^ 0x6EDB4421D832L;
                        n = eU.e();
                        try {
                            bl2 = tB.a;
                            if (n != 0) break block4;
                            if (bl2) break block5;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        bl2 = true;
                        break block4;
                    }
                    bl2 = false;
                }
                try {
                    tB.a = bl2;
                    bl = tB.b;
                    if (n != 0) break block6;
                    if (bl) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block6;
            }
            bl = false;
        }
        tB.b = bl;
        return 1;
    }

    private static /* synthetic */ int lambda$build$12(CommandContext commandContext) {
        String string;
        PrintStream printStream;
        boolean bl;
        block4: {
            block5: {
                long l = g ^ 0x7610388CEAE5L;
                int n = eU.e();
                try {
                    bl = mT.y;
                    if (n != 0) break block4;
                    if (bl) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block4;
            }
            bl = false;
        }
        try {
            mT.y = bl;
            printStream = System.out;
            string = mT.y ? "enabled" : "disabled";
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        printStream.println("[Scaffold] debug " + string);
        return 1;
    }

    private /* synthetic */ int lambda$build$11(CommandContext commandContext) {
        String string;
        eE eE2;
        boolean bl;
        long l;
        long l10;
        block4: {
            block5: {
                long l11;
                long l12 = l11 = g ^ 0x57A3BA055381L;
                l10 = l12 ^ 0x7110EA00531FL;
                l = l12 ^ 0x95D69006C50L;
                int n = eU.e();
                try {
                    bl = tD.a;
                    if (n != 0) break block4;
                    if (bl) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block4;
            }
            bl = false;
        }
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = bl;
            objectArray[0] = l10;
            tD.a(objectArray);
            eE2 = this;
            string = tD.a ? "enabled" : "disabled";
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[0];
        objectArray[0] = "SwapDiag debug " + string + ", output goes to latest.log";
        eE2.d(objectArray);
        return 1;
    }

    private static /* synthetic */ int lambda$build$10(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x159DED94DB63L;
                int n = eU.e();
                try {
                    bl = lO.y;
                    if (n != 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        lO.y = bl;
        return 1;
    }

    private static /* synthetic */ int lambda$build$9(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x20906C82A344L;
                int n = eU.a();
                try {
                    bl = lB.y;
                    if (n == 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        lB.y = bl;
        return 1;
    }

    private /* synthetic */ int lambda$build$8(CommandContext commandContext) {
        String string;
        eE eE2;
        boolean bl;
        long l;
        block4: {
            block5: {
                long l10 = g ^ 0x3739E53531CCL;
                l = l10 ^ 0x69C736300E1DL;
                int n = eU.a();
                try {
                    bl = mb_.y;
                    if (n == 0) break block4;
                    if (bl) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block4;
            }
            bl = false;
        }
        try {
            mb_.y = bl;
            eE2 = this;
            string = mb_.y ? "enabled" : "disabled";
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[0];
        objectArray[0] = "AutoMace debug " + string;
        eE2.d(objectArray);
        return 1;
    }

    private /* synthetic */ int lambda$build$7(CommandContext commandContext) {
        String string;
        eE eE2;
        boolean bl;
        long l;
        block4: {
            block5: {
                long l10 = g ^ 0x424E06696F3DL;
                l = l10 ^ 0x1CB0D56C50ECL;
                int n = eU.e();
                try {
                    bl = mc_.y;
                    if (n != 0) break block4;
                    if (bl) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block4;
            }
            bl = false;
        }
        try {
            mc_.y = bl;
            eE2 = this;
            string = mc_.y ? "enabled" : "disabled";
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[0];
        objectArray[0] = "PearlCatch debug " + string;
        eE2.d(objectArray);
        return 1;
    }

    private /* synthetic */ int lambda$build$6(CommandContext commandContext) {
        String string;
        eE eE2;
        boolean bl;
        long l;
        block4: {
            block5: {
                long l10 = g ^ 0x77E673A524ADL;
                l = l10 ^ 0x2918A0A01B7CL;
                int n = eU.a();
                try {
                    bl = nz_.ax;
                    if (n == 0) break block4;
                    if (bl) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block4;
            }
            bl = false;
        }
        try {
            nz_.ax = bl;
            eE2 = this;
            string = nz_.ax ? "enabled" : "disabled";
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[0];
        objectArray[0] = "ElytraFly debug " + string;
        eE2.d(objectArray);
        return 1;
    }

    private static /* synthetic */ int lambda$build$5(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x62D94725C216L;
                int n = eU.a();
                try {
                    bl = lM.M;
                    if (n == 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        lM.M = bl;
        return 1;
    }

    private static /* synthetic */ int lambda$build$4(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x41920DDEB327L;
                int n = eU.a();
                try {
                    bl = lL.y;
                    if (n == 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        lL.y = bl;
        return 1;
    }

    private static /* synthetic */ int lambda$build$3(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x3992667B0069L;
                int n = eU.e();
                try {
                    bl = lK.A;
                    if (n != 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        lK.A = bl;
        return 1;
    }

    private static /* synthetic */ int lambda$build$2(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x357A60721F21L;
                int n = eU.a();
                try {
                    bl = tw_.d;
                    if (n == 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        tw_.d = bl;
        return 1;
    }

    private static /* synthetic */ int lambda$build$1(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0xFB83EDECE1FL;
                int n = eU.a();
                try {
                    bl = Module.a;
                    if (n == 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        Module.a = bl;
        return 1;
    }

    private static /* synthetic */ int lambda$build$0(CommandContext commandContext) {
        boolean bl;
        block2: {
            block3: {
                long l = g ^ 0x7206F9806F5CL;
                int n = eU.a();
                try {
                    bl = lK.z;
                    if (n == 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        lK.z = bl;
        return 1;
    }

    static {
        g = 64527931866357L;
        k = new HashMap(13);
        f = false;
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

