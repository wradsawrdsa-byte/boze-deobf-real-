/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fG;
import dev.boze.client.k5;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class ex_
extends ek_ {
    private static final long f = 55930729108706L;
    private static final Map i = new HashMap(13);

    public ex_() {
        super("colors", "Colors", "Manage colors", new String[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int[] a(Object[] objectArray) {
        String[] stringArray;
        long l;
        block30: {
            long l10;
            block29: {
                block28: {
                    int n;
                    l = (Long)objectArray[0];
                    stringArray = (String[])objectArray[1];
                    l10 = (l = f ^ l) ^ 0x3E5DC4D87C01L;
                    CallSite callSite = StringDecryptor.a("r", (long)-5814910673117669084L, (long)l);
                    try {
                        if (stringArray == null) return null;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw StringDecryptor.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
                    }
                    try {
                        n = stringArray.length;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw StringDecryptor.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
                        }
                        catch (NumberFormatException numberFormatException2) {
                            throw StringDecryptor.a("r", (Object)numberFormatException2, (long)-5800455225300657879L, (long)l);
                        }
                    }
                    {
                        if (n != 0) break block28;
                        return null;
                    }
                }
                try {
                    try {
                        if (stringArray[0].startsWith("#")) break block29;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw StringDecryptor.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    try {
                        throw StringDecryptor.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
                    }
                    catch (NumberFormatException numberFormatException3) {
                        try {
                            throw StringDecryptor.a("r", (Object)numberFormatException3, (long)-5800455225300657879L, (long)l);
                        }
                        catch (NumberFormatException numberFormatException4) {
                            throw StringDecryptor.a("r", (Object)numberFormatException4, (long)-5800455225300657879L, (long)l);
                        }
                    }
                }
                {
                    if (stringArray[0].length() != 6) break block30;
                }
            }
            int[] nArray = new int[stringArray.length * 3];
            int n = 0;
            String[] stringArray2 = stringArray;
            int n10 = stringArray2.length;
            int n11 = 0;
            while (n11 < n10) {
                int[] nArray2;
                block31: {
                    int[] nArray3;
                    String string = stringArray2[n11];
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l10;
                    objectArray2[0] = string;
                    nArray2 = this.b(objectArray2);
                    try {
                        try {
                            nArray3 = nArray2;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw StringDecryptor.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw StringDecryptor.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
                        }
                        catch (NumberFormatException numberFormatException5) {
                            throw StringDecryptor.a("r", (Object)numberFormatException5, (long)-5800455225300657879L, (long)l);
                        }
                    }
                    {
                        if (nArray3 != null) break block31;
                        return null;
                    }
                }
                nArray[n++] = nArray2[0];
                nArray[n++] = nArray2[1];
                nArray[n++] = nArray2[2];
                ++n11;
            }
            return nArray;
        }
        int[] nArray = new int[stringArray.length];
        int n = 0;
        while (n < stringArray.length) {
            try {
                nArray[n] = Integer.parseInt(stringArray[n]);
                ++n;
            }
            catch (NumberFormatException numberFormatException) {
                throw StringDecryptor.a("r", (Object)numberFormatException, (long)-5800455225300657879L, (long)l);
            }
        }
        return nArray;
    }

    /*
     * Unable to fully structure code
     */
    private int[] b(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        String var2_2 = null;
        long var3_3 = 0L;
        Object var5_4 = null;
        Object var6_5 = null;
        Object var7_6 = null;
        Object var7_7 = null;
        Object var8_8 = null;
        Object var9_9 = null;
        block16: {
            block14: {
                block15: {
                    block12: {
                        block13: {
                            var2_2 = (String)var1_1[0];
                            var3_3 = (Long)var1_1[1];
                            var3_3 = ex_.f ^ var3_3;
                            var5_4 = StringDecryptor.a("r", (long)5165141751619678663L, (long)var3_3);
                            v0 = var2_2;
                            if (var5_4 == false) break block12;
                            {
                                if (true) { // pseudo catch (NumberFormatException v1)
                                    throw StringDecryptor.a("r", (Object)v1, (long)5144140157045223882L, (long)var3_3);
                                }
                            }
                            try {
                                if (v0 != null) break block13;
                                return null;
                            }
                            catch (NumberFormatException v2) {
                                throw StringDecryptor.a("r", (Object)v2, (long)5144140157045223882L, (long)var3_3);
                            }
                        }
                        v0 = var2_2.trim();
                    }
                    var6_5 = v0;
                    try {
                        v3 = var6_5.startsWith("#");
                        if (var5_4 == false) break block14;
                        if (v3 == 0) break block15;
                    }
                    catch (NumberFormatException v4) {
                        throw StringDecryptor.a("r", (Object)v4, (long)5144140157045223882L, (long)var3_3);
                    }
                    var6_5 = var6_5.substring(1);
                }
                v3 = var6_5.length();
            }
            if (var5_4 == false) { /* pseudo: GOTO lbl45 */ }
            {
                if (true) { // pseudo catch (NumberFormatException v5)
                    throw StringDecryptor.a("r", (Object)v5, (long)5144140157045223882L, (long)var3_3);
                }
            }
            try {
                if (v3 == 6) break block16;
                return null;
            }
            catch (NumberFormatException v6) {
                throw StringDecryptor.a("r", (Object)v6, (long)5144140157045223882L, (long)var3_3);
            }
        }
        try {
            v3 = Integer.parseInt(var6_5.substring(0, 2), 16);
lbl45:
            // 2 sources

            var7_6 = v3;
            var8_8 = Integer.parseInt(var6_5.substring(2, 4), 16);
            var9_9 = Integer.parseInt(var6_5.substring(4, 6), 16);
            return new int[]{var7_6, var8_8, var9_9};
        }
        catch (NumberFormatException var7_7) {
            return null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] var1_1) {
        Object[] v0 = new Object[0];
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        block6: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (LiteralArgumentBuilder)var1_1[1];
            // pseudo: var4_3.then(ex_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>"}).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$0(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((ex_)this)));
            v0 = new Object[2];
            v0[1] = fG.a(new Object[0]);
            v0[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
            // pseudo: var4_3.then(ex_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>"}).then(ex_.a(v0).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$1(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((ex_)this))));
            v1 = new Object[2];
            v1[1] = StringArgumentType.word();
            v1[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
            v2 = new Object[2];
            v2[1] = StringArgumentType.greedyString();
            v2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
            // pseudo: var4_3.then(ex_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>"}).then(ex_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>"}).then(ex_.a(v1).then(ex_.a(v2).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$2(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((ex_)this))))));
            v3 = StringDecryptor.a("r", (long)4598035099493132157L, (long)var2_2);
            v4 = new Object[2];
            v4[1] = StringArgumentType.word();
            v4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
            v5 = new Object[2];
            v5[1] = BoolArgumentType.bool();
            v5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
            v6 = new Object[2];
            v6[1] = BoolArgumentType.bool();
            v6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
            v7 = new Object[2];
            v7[1] = FloatArgumentType.floatArg(-3.0f, 3.0f);
            v7[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
            v8 = new Object[2];
            v8[1] = StringArgumentType.greedyString();
            v8[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
            // pseudo: var4_3.then(ex_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>"}).then(ex_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>"}).then(ex_.a(v4).then(ex_.a(v5).then(ex_.a(v6).then(ex_.a(v7).then(ex_.a(v8).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$3(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((ex_)this)))))))));
            var5_4 = v3;
            try {
                v9 = new Object[2];
                v9[1] = StringArgumentType.word();
                v9[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
                v10 = new Object[2];
                v10[1] = BoolArgumentType.bool();
                v10[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
                v11 = new Object[2];
                v11[1] = BoolArgumentType.bool();
                v11[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
                v12 = new Object[2];
                v12[1] = FloatArgumentType.floatArg(0.0f, 1.0f);
                v12[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
                v13 = new Object[2];
                v13[1] = FloatArgumentType.floatArg(-1.0f, 1.0f);
                v13[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
                v14 = new Object[2];
                v14[1] = FloatArgumentType.floatArg(0.05f, 10.0f);
                v14[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
                v15 = new Object[2];
                v15[1] = FloatArgumentType.floatArg(-10.0f, 10.0f);
                v15[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
                v16 = new Object[2];
                v16[1] = StringArgumentType.greedyString();
                v16[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>";
                // pseudo: var4_3.then(ex_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>"}).then(ex_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ex_.c>"}).then(ex_.a(v9).then(ex_.a(v10).then(ex_.a(v11).then(ex_.a(v12).then(ex_.a(v13).then(ex_.a(v14).then(ex_.a(v15).then(ex_.a(v16).executes((Command<S>)LambdaMetafactory.metafactory(null, null, null, (Lcom/mojang/brigadier/context/CommandContext;)I, lambda$build$4(com.mojang.brigadier.context.CommandContext ), (Lcom/mojang/brigadier/context/CommandContext;)I)((ex_)this))))))))))));
                v17 = var5_4;
                if (var2_2 >= 0L) {
                    if (v17 == false) break block6;
                }
                // pseudo: GOTO lbl76
            }
            catch (NumberFormatException v18) {
                try {
                    throw StringDecryptor.a("r", (Object)v18, (long)4461897361157901122L, (long)var2_2);
                }
                catch (NumberFormatException v19) {
                    throw StringDecryptor.a("r", (Object)v19, (long)4461897361157901122L, (long)var2_2);
                }
            }
            {
                v17 = StringDecryptor.a("r", (long)4331000886822620846L, (long)var2_2);
lbl76:
                // 2 sources

                StringDecryptor.a("r", (boolean)(v17 == false), (long)4466115150430945147L, (long)var2_2);
            }
        }
    }

    private void a(String string, qq_ qq_2) {
        long l = f ^ 0x2555EA4CDB0FL;
        long l10 = l ^ 0x73C54E008CC9L;
        Object[] objectArray = new Object[3];
        objectArray[2] = l10;
        objectArray[1] = new Object[]{string, qq_2.toString()};
        objectArray[0] = " - (highlight)%s (default)%s";
        this.d(objectArray);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private /* synthetic */ int lambda$build$4(CommandContext commandContext) {
        int[] nArray;
        float f;
        float f5;
        float f10;
        float f11;
        boolean bl;
        boolean bl2;
        String string;
        long l;
        block17: {
            long l10;
            long l11;
            block16: {
                long l12;
                long l13 = l12 = ex_.f ^ 0x3EBB9ABB4BB1L;
                l11 = l13 ^ 0x6B28DD18CBADL;
                l = l13 ^ 0x682B3EF71C77L;
                l10 = l13 ^ 0x66AF48CBE0FCL;
                string = StringArgumentType.getString(commandContext, "name");
                HashMap hashMap = k5.x.y;
                synchronized (hashMap) {
                    block15: {
                        int n = eU.e();
                        try {
                            if (!k5.x.y.containsKey(string)) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ex_.a((NumberFormatException)numberFormatException);
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l11;
                        objectArray[1] = new Object[]{string};
                        objectArray[0] = "Color (highlight)%s(default) already exists";
                        this.f(objectArray);
                        return 1;
                    }
                }
                bl2 = BoolArgumentType.getBool(commandContext, "hsb");
                bl = BoolArgumentType.getBool(commandContext, "mirror");
                f11 = FloatArgumentType.getFloat(commandContext, "angle");
                f10 = FloatArgumentType.getFloat(commandContext, "spin");
                try {
                    if (!(f11 > 1.0f)) break block16;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ex_.a((NumberFormatException)numberFormatException);
                }
                f11 /= 360.0f;
                f11 %= 1.0f;
            }
            f5 = FloatArgumentType.getFloat(commandContext, "scale");
            f = FloatArgumentType.getFloat(commandContext, "motion");
            String[] stringArray = StringArgumentType.getString(commandContext, "colors").split(" ");
            Object[] objectArray = new Object[2];
            objectArray[1] = stringArray;
            objectArray[0] = l10;
            nArray = this.a(objectArray);
            try {
                if (nArray != null) break block17;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l11;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Invalid color format. Please use hex codes (e.g., #FF0000 or FF0000) or RGB values (e.g., 255 0 0).";
                this.f(objectArray2);
            }
            catch (NumberFormatException numberFormatException) {
                throw ex_.a((NumberFormatException)numberFormatException);
            }
            return 1;
        }
        qs_ qs_2 = new qs_(string);
        for (int i = 0; i < nArray.length; i += 3) {
            try {
                qs_2.e.add(new qt_(nArray[i], nArray[i + 1], nArray[i + 2]));
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                throw ex_.a((NumberFormatException)numberFormatException);
            }
        }
        qs_2.g = bl2;
        qs_2.h = bl;
        qs_2.i = f11;
        qs_2.j = f10;
        qs_2.k = f5;
        qs_2.l = f;
        HashMap hashMap = k5.x.y;
        synchronized (hashMap) {
            k5.x.y.put(string, qs_2);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[]{string, qs_2.toString()};
        objectArray[0] = "Added color (highlight)%s (default)%s";
        this.d(objectArray);
        return 1;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private /* synthetic */ int lambda$build$3(CommandContext commandContext) {
        long l;
        long l10 = l = f ^ 0x638612166BB6L;
        long l11 = l10 ^ 0x361555B5EBAAL;
        long l12 = l10 ^ 0x3516B65A3C70L;
        long l13 = l10 ^ 0x3B92C066C0FBL;
        String string = StringArgumentType.getString(commandContext, "name");
        HashMap hashMap2 = k5.x.y;
        synchronized (hashMap2) {
            int[] nArray;
            float f;
            boolean bl;
            boolean bl2;
            block18: {
                block17: {
                    int n;
                    block15: {
                        HashMap hashMap2;
                        block16: {
                            n = eU.e();
                            try {
                                hashMap2 = k5.x.y;
                                if (n != 0) break block15;
                                if (!hashMap2.containsKey(string)) break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ex_.a((NumberFormatException)numberFormatException);
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = l11;
                            objectArray[1] = new Object[]{string};
                            objectArray[0] = "Color (highlight)%s(default) already exists";
                            this.f(objectArray);
                            return 1;
                        }
                        hashMap2 = hashMap2;
                    }
                    // /* pseudo: MonitorExit[v1] (shouldn't be in output) */
                    bl2 = BoolArgumentType.getBool(commandContext, "hsb");
                    bl = BoolArgumentType.getBool(commandContext, "mirror");
                    f = FloatArgumentType.getFloat(commandContext, "speed");
                    String[] stringArray = StringArgumentType.getString(commandContext, "colors").split(" ");
                    Object[] objectArray = new Object[2];
                    objectArray[1] = stringArray;
                    objectArray[0] = l13;
                    nArray = this.a(objectArray);
                    if (n != 0) break block17;
                    {
                        if (true) { // pseudo catch (NumberFormatException numberFormatException)
                            throw ex_.a((NumberFormatException)numberFormatException);
                        }
                    }
                    try {
                        if (nArray != null) break block18;
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = l11;
                        objectArray2[1] = new Object[0];
                        objectArray2[0] = "Invalid color format. Please use hex codes (e.g., #FF0000 or FF0000) or RGB values (e.g., 255 0 0).";
                        this.f(objectArray2);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ex_.a((NumberFormatException)numberFormatException);
                    }
                }
                return 1;
            }
            qr_ qr_2 = new qr_();
            for (int i = 0; i < nArray.length; i += 3) {
                try {
                    qr_2.d.add(new qt_(nArray[i], nArray[i + 1], nArray[i + 2]));
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ex_.a((NumberFormatException)numberFormatException);
                }
            }
            qr_2.e = bl2;
            qr_2.f = bl;
            qr_2.g = f;
            HashMap hashMap3 = k5.x.y;
            synchronized (hashMap3) {
                k5.x.y.put(string, qr_2);
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l12;
            objectArray[1] = new Object[]{string, qr_2.toString()};
            objectArray[0] = "Added color (highlight)%s (default)%s";
            this.d(objectArray);
            return 1;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private /* synthetic */ int lambda$build$2(CommandContext commandContext) {
        long l;
        long l10 = l = f ^ 0x311F60ADE5B6L;
        long l11 = l10 ^ 0x648C270E65AAL;
        long l12 = l10 ^ 0x678FC4E1B270L;
        long l13 = l10 ^ 0x690BB2DD4EFBL;
        String string = StringArgumentType.getString(commandContext, "name");
        String[] stringArray = k5.x.y;
        synchronized (k5.x.y) {
            int[] nArray;
            block15: {
                block14: {
                    int n;
                    block12: {
                        HashMap hashMap;
                        block13: {
                            n = eU.e();
                            try {
                                hashMap = k5.x.y;
                                if (n != 0) break block12;
                                if (!hashMap.containsKey(string)) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ex_.a((NumberFormatException)numberFormatException);
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = l11;
                            objectArray[1] = new Object[]{string};
                            objectArray[0] = "Color (highlight)%s(default) already exists";
                            this.f(objectArray);
                            // /* pseudo: MonitorExit[var12_7] (shouldn't be in output) */
                            return 1;
                        }
                        hashMap = stringArray;
                    }
                    // /* pseudo: MonitorExit[v1] (shouldn't be in output) */
                    stringArray = StringArgumentType.getString(commandContext, "color").split(" ");
                    Object[] objectArray = new Object[2];
                    objectArray[1] = stringArray;
                    objectArray[0] = l13;
                    nArray = this.a(objectArray);
                    if (n != 0) break block14;
                    {
                        if (true) { // pseudo catch (NumberFormatException numberFormatException)
                            throw ex_.a((NumberFormatException)numberFormatException);
                        }
                    }
                    try {
                        if (nArray != null) break block15;
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = l11;
                        objectArray2[1] = new Object[0];
                        objectArray2[0] = "Invalid color format. Please use hex codes (e.g., #FF0000 or FF0000) or RGB values (e.g., 255 0 0).";
                        this.f(objectArray2);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ex_.a((NumberFormatException)numberFormatException);
                    }
                }
                return 1;
            }
            qt_ qt_2 = new qt_(nArray[0], nArray[1], nArray[2]);
            HashMap hashMap = k5.x.y;
            synchronized (hashMap) {
                k5.x.y.put(string, qt_2);
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l12;
            objectArray[1] = new Object[]{string, qt_2.toString()};
            objectArray[0] = "Added color (highlight)%s (default)%s";
            this.d(objectArray);
            return 1;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private /* synthetic */ int lambda$build$1(CommandContext var1_1) {
        v0 = var2_2 = ex_.f ^ 84064997768170L;
        var4_3 = v0 ^ 88292632721188L;
        var6_4 = v0 ^ 29567831518252L;
        var8_5 = v0 ^ 28482880404470L;
        var11_6 = var1_1.getArgument("color", String.class);
        var12_7 = k5.x.y;
        synchronized (var12_7) {
            block11: {
                block10: {
                    var10_8 = eU.a();
                    if (var10_8 == 0) break block10;
                    {
                        if (true) { // pseudo catch (NumberFormatException v1)
                            throw ex_.a((NumberFormatException)v1);
                        }
                    }
                    try {
                        v2 = new Object[2];
                        v2[1] = var4_3;
                        v2[0] = var11_6;
                        if (!k5.x.a(v2)) { /* pseudo: GOTO lbl42 */ }
                        v3 = new Object[3];
                        v3[2] = var6_4;
                        v3[1] = new Object[]{var11_6};
                        v3[0] = "Deleted color (highlight)%s";
                        this.d(v3);
                    }
                    catch (NumberFormatException v4) {
                        throw ex_.a((NumberFormatException)v4);
                    }
                }
                try {
                    if (var10_8 != 0) break block11;
lbl42:
                    // 2 sources

                    v5 = new Object[3];
                    v5[2] = var8_5;
                    v5[1] = new Object[]{var11_6};
                    v5[0] = "Could not delete color (highlight)%s, as it does not exist";
                    this.f(v5);
                }
                catch (NumberFormatException v6) {
                    throw ex_.a((NumberFormatException)v6);
                }
            }
        }
        return 1;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        var2_2 = ex_.f ^ 106247922135576L;
        var4_3 = var2_2 ^ 59585723655646L;
        var7_4 = k5.x.y;
        synchronized (var7_4) {
            block11: {
                block10: {
                    var6_5 = eU.e();
                    var8_6 = k5.x.y;
                    v0 = var8_6;
                    if (var6_5 != 0) break block10;
                    {
                        if (true) { // pseudo catch (NumberFormatException v1)
                            throw ex_.a((NumberFormatException)v1);
                        }
                    }
                    try {
                        if (v0.isEmpty()) { /* pseudo: GOTO lbl37 */ }
                        v2 = new Object[3];
                        v2[2] = var4_3;
                        v2[1] = new Object[]{var8_6.size()};
                        v2[0] = "Colors (%d):";
                        this.d(v2);
                        v0 = var8_6;
                    }
                    catch (NumberFormatException v3) {
                        throw ex_.a((NumberFormatException)v3);
                    }
                }
                try {
                    // pseudo: v0.forEach((BiConsumer<String, qq_>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, a(java.lang.String dev.boze.client.qq_ ), (Ljava/lang/String;Ldev/boze/client/qq_;)V)((ex_)this));
                    if (var6_5 == 0) break block11;
lbl37:
                    // 2 sources

                    v4 = new Object[3];
                    v4[2] = var4_3;
                    v4[1] = new Object[0];
                    v4[0] = "No custom colors";
                    this.d(v4);
                }
                catch (NumberFormatException v5) {
                    throw ex_.a((NumberFormatException)v5);
                }
            }
        }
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

