/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.mi_;
import dev.boze.client.rH;
import dev.boze.client.v4;
import dev.boze.client.vf_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

public class eo_
extends ek_ {
    private static final long f = 6358976603715L;
    private static final Map i = new HashMap(13);
    private static final long k;

    public eo_() {
        super("autocraft", "AutoCraft", "Set item to craft", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        Object v4 = null;
        Object v42 = null;
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eo_.c>";
        literalArgumentBuilder.then(eo_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eo_.c>"}).then(eo_.a(objectArray2).suggests(eo_::a).executes(this::lambda$build$0)));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.greedyString();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eo_.c>";
        literalArgumentBuilder.then(eo_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eo_.c>"}).then(eo_.a(objectArray3).suggests(eo_::a).executes(commandContext -> {
            String string;
            eo_ eo_2;
            Item item;
            vf_ vf_2;
            long l;
            long l10;
            long l11;
            block7: {
                Item item2;
                block8: {
                    long l12;
                    long l13 = l12 = f ^ 0x32292B05B2DAL;
                    l11 = l13 ^ 0x20D9309BD37CL;
                    long l14 = l13 ^ 0x724DEF28B72AL;
                    long l15 = l13 ^ 0x50AC9F110067L;
                    l10 = l13 ^ 0x53AF7CFED7BDL;
                    long l16 = l13 ^ 0x3BD2D265F1FBL;
                    l = l13 ^ 0x350477D95E47L;
                    Object[] objectArray = new Object[3];
                    objectArray[2] = 1;
                    objectArray[1] = StringArgumentType.getString(commandContext, "item");
                    objectArray[0] = l14;
                    vf_2 = eo_.a(objectArray);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l16;
                    objectArray2[0] = vf_2.a;
                    item2 = rH.a(objectArray2);
                    int n = eU.e();
                    try {
                        item = item2;
                        if (n != 0) break block7;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw eo_.a((NumberFormatException)numberFormatException);
                        }
                        catch (NumberFormatException numberFormatException2) {
                            throw eo_.a((NumberFormatException)numberFormatException2);
                        }
                    }
                    {
                        if (item != null) break block8;
                    }
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l15;
                    objectArray3[1] = new Object[0];
                    objectArray3[0] = "Item not found: " + vf_2.a;
                    this.f(objectArray3);
                    return 0;
                }
                item = item2;
            }
            String string2 = item.getDefaultInstance().getHoverName().getString();
            Object[] objectArray = new Object[3];
            objectArray[2] = vf_2.b;
            objectArray[1] = string2;
            objectArray[0] = l;
            boolean bl = mi_.x.C.h(objectArray);
            try {
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l11;
                mi_.x.b(objectArray4);
                eo_2 = this;
                string = bl ? "Added " : "Updated ";
            }
            catch (NumberFormatException numberFormatException) {
                throw eo_.a((NumberFormatException)numberFormatException);
            }
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l10;
            objectArray5[1] = new Object[0];
            objectArray5[0] = string + string2 + " x" + vf_2.b + " in the craft list";
            eo_2.d(objectArray5);
            return 1;
        })));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringArgumentType.greedyString();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eo_.c>";
        literalArgumentBuilder.then(eo_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eo_.c>"}).then(eo_.a(objectArray4).suggests(eo_::a).executes(this::lambda$build$2)));
        literalArgumentBuilder.then(eo_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eo_.c>"}).executes(commandContext -> {
            List list;
            int n;
            long l;
            block6: {
                List list2;
                block7: {
                    long l10 = f ^ 0xB1D3B6367D1L;
                    l = l10 ^ 0x6A9B6C9802B6L;
                    list2 = mi_.x.C.a(new Object[0]);
                    n = eU.a();
                    try {
                        list = list2;
                        if (n == 0) break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw eo_.a((NumberFormatException)numberFormatException);
                        }
                        catch (NumberFormatException numberFormatException2) {
                            throw eo_.a((NumberFormatException)numberFormatException2);
                        }
                    }
                    {
                        if (!list.isEmpty()) break block7;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Craft list is empty";
                    this.d(objectArray);
                    return 1;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "Craft list (" + list2.size() + "):";
                this.d(objectArray);
                list = list2;
            }
            for (v4 v42 : list) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = " - " + v42.bB() + " x" + v42.bC();
                this.d(objectArray);
                if (n != 0) continue;
            }
            return 1;
        }));
        literalArgumentBuilder.then(eo_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eo_.c>"}).executes(commandContext -> {
            long l;
            long l10 = l = f ^ 0x5D6E02D9C2EDL;
            long l11 = l10 ^ 0x7AEB6574B855L;
            long l12 = l10 ^ 0x3CE85522A78AL;
            mi_.x.A.d(new Object[]{""});
            Object[] objectArray = new Object[2];
            objectArray[1] = l11;
            objectArray[0] = 0;
            mi_.x.B.c(objectArray);
            mi_.x.C.b(new Object[0]);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l12;
            objectArray2[1] = new Object[0];
            objectArray2[0] = "Cleared AutoCraft item and craft list";
            this.d(objectArray2);
            return 1;
        }));
    }

    private static CompletableFuture a(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest(BuiltInRegistries.ITEM.stream().map(item -> {
            long l = f ^ 0x33B073E97C3L;
            return item.getDefaultInstance().getHoverName().getString();
        }).collect(Collectors.toList()), suggestionsBuilder);
    }

    private static vf_ a(Object[] objectArray) {
        String string;
        int n;
        block6: {
            long l = (Long)objectArray[0];
            String string2 = (String)objectArray[1];
            int n10 = (Integer)objectArray[2];
            l = f ^ l;
            string2 = string2.trim();
            CallSite callSite = StringDecryptor.a("r", (long)139701736161687449L, (long)l);
            n = n10;
            string = string2;
            int n11 = string2.lastIndexOf((int)k);
            if (n11 != -1) {
                String string3 = string2.substring(n11 + 1);
                try {
                    int n12;
                    block5: {
                        int n13 = Integer.parseInt(string3);
                        try {
                            n12 = n13;
                            if (callSite == false) break block5;
                            if (n12 <= 0) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw StringDecryptor.a("r", (Object)numberFormatException, (long)187764024332200161L, (long)l);
                        }
                        n12 = n13;
                    }
                    n = n12;
                    string = string2.substring(0, n11).trim();
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
        return new vf_(string, n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$2(CommandContext var1_1) {
        block11: {
            block12: {
                block10: {
                    block9: {
                        v0 = var2_2 = eo_.f ^ 2356716179506L;
                        var4_3 = v0 ^ 109551206561109L;
                        var6_4 = v0 ^ 106244659454607L;
                        var8_5 = v0 ^ 13053720220435L;
                        var11_6 = StringArgumentType.getString(var1_1, "item").trim();
                        var10_7 = eU.e();
                        v1 = new Object[2];
                        v1[1] = var8_5;
                        v1[0] = var11_6;
                        var12_8 = rH.a(v1);
                        try {
                            v2 = var12_8;
                            if (var10_7 != 0) break block9;
                            if (v2 == null) break block10;
                        }
                        catch (NumberFormatException v3) {
                            throw eo_.a((NumberFormatException)v3);
                        }
                        v2 = var12_8;
                    }
                    v4 = v2.getDefaultInstance().getHoverName().getString();
                    break block12;
                }
                v4 = var11_6;
            }
            var13_9 = v4;
            try {
                if (var10_7 != 0) break block11;
            }
            catch (NumberFormatException v5) {
                try {
                    throw eo_.a((NumberFormatException)v5);
                }
                catch (NumberFormatException v6) {
                    throw eo_.a((NumberFormatException)v6);
                }
            }
            {
                if (!mi_.x.C.i(new Object[]{var13_9})) { /* pseudo: GOTO lbl56 */ }
            }
            v7 = new Object[3];
            v7[2] = var4_3;
            v7[1] = new Object[0];
            v7[0] = "Removed " + var13_9 + " from the craft list";
            this.d(v7);
        }
        try {
            if (var10_7 == 0) return 1;
lbl56:
            // 2 sources

            v8 = new Object[3];
            v8[2] = var6_4;
            v8[1] = new Object[0];
            v8[0] = var13_9 + " is not in the craft list";
            this.f(v8);
            return 1;
        }
        catch (NumberFormatException v9) {
            throw eo_.a((NumberFormatException)v9);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block14: {
            block12: {
                block13: {
                    v0 = var2_2 = eo_.f ^ 16934714352L;
                    var4_3 = v0 ^ 43459009200456L;
                    var6_4 = v0 ^ 17907499815667L;
                    var8_5 = v0 ^ 70812020129280L;
                    var10_6 = v0 ^ 108328830601549L;
                    var12_7 = v0 ^ 107226653548183L;
                    var14_8 = v0 ^ 10960890984657L;
                    v1 = new Object[3];
                    v1[2] = 0;
                    v1[1] = StringArgumentType.getString(var1_1, "item");
                    v1[0] = var8_5;
                    var17_9 = eo_.a(v1);
                    v2 = new Object[2];
                    v2[1] = var14_8;
                    v2[0] = var17_9.a;
                    var18_10 = rH.a(v2);
                    var16_11 = eU.a();
                    try {
                        v3 = var18_10;
                        if (var16_11 == 0) break block12;
                    }
                    catch (NumberFormatException v4) {
                        try {
                            throw eo_.a((NumberFormatException)v4);
                        }
                        catch (NumberFormatException v5) {
                            throw eo_.a((NumberFormatException)v5);
                        }
                    }
                    {
                        if (v3 != null) break block13;
                    }
                    v6 = new Object[3];
                    v6[2] = var10_6;
                    v6[1] = new Object[0];
                    v6[0] = "Item not found: " + var17_9.a;
                    this.f(v6);
                    return 0;
                }
                v3 = var18_10;
            }
            var19_12 = v3.getDefaultInstance().getHoverName().getString();
            try {
                mi_.x.A.d(new Object[]{var19_12});
                v7 = new Object[2];
                v7[1] = var4_3;
                v7[0] = var17_9.b;
                mi_.x.B.c(v7);
                v8 = new Object[1];
                v8[0] = var6_4;
                mi_.x.a(v8);
                if (var16_11 == 0) break block14;
            }
            catch (NumberFormatException v9) {
                try {
                    throw eo_.a((NumberFormatException)v9);
                }
                catch (NumberFormatException v10) {
                    throw eo_.a((NumberFormatException)v10);
                }
            }
            {
                if (var17_9.b <= 0) { /* pseudo: GOTO lbl88 */ }
            }
            v11 = new Object[3];
            v11[2] = var12_7;
            v11[1] = new Object[0];
            v11[0] = "Set AutoCraft item to " + var19_12 + " x" + var17_9.b;
            this.d(v11);
        }
        try {
            if (var16_11 != 0) return 1;
lbl88:
            // 2 sources

            v12 = new Object[3];
            v12[2] = var12_7;
            v12[1] = new Object[0];
            v12[0] = "Set AutoCraft item to " + var19_12 + " (unlimited)";
            this.d(v12);
            return 1;
        }
        catch (NumberFormatException v13) {
            throw eo_.a((NumberFormatException)v13);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = f ^ 0x6DF9816BFAAFL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 4882887592672397872L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                k = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

