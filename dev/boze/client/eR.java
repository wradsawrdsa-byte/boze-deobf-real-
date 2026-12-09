/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.ChatUtility;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.mz_;
import dev.boze.client.rH;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

public class eR
extends ek_ {
    private static final long f = 29038182557356L;
    private static final Map i = new HashMap(13);

    public eR() {
        super("invcleaner", "InvCleaner", "Manage InvCleaner trash items", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eR.c>";
        literalArgumentBuilder.then(eR.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eR.c>"}).then(eR.a(objectArray2).suggests(eR::a).executes(commandContext -> {
            Item item;
            long l;
            long l10;
            long l11;
            block10: {
                long l12;
                long l13 = l12 = f ^ 0x3F645B1EC808L;
                l11 = l13 ^ 0x4241850EBA5AL;
                l10 = l13 ^ 0x414266E16D80L;
                long l14 = l13 ^ 0x293FC87A4BC6L;
                l = l13 ^ 0x7049C44C1283L;
                String string = StringArgumentType.getString(commandContext, "item").trim();
                int n = eU.a();
                Object[] objectArray = new Object[2];
                objectArray[1] = l14;
                objectArray[0] = string;
                item = rH.a(objectArray);
                try {
                    if (n == 0) return 0;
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
                    if (item != null) break block10;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l11;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Item not found: " + string;
                this.f(objectArray2);
                return 0;
            }
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = item;
                objectArray[0] = l;
                if (mz_.x.C.h(objectArray)) {
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l10;
                    objectArray3[1] = new Object[0];
                    objectArray3[0] = "Added " + rH.a(item);
                    this.d(objectArray3);
                    return 1;
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = new Object[0];
            objectArray[0] = "Item already in the list";
            this.f(objectArray);
            return 1;
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.greedyString();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eR.c>";
        literalArgumentBuilder.then(eR.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eR.c>"}).then(eR.a(objectArray3).suggests((commandContext, suggestionsBuilder) -> SharedSuggestionProvider.suggest(mz_.x.C.b(new Object[0]), suggestionsBuilder)).executes(this::lambda$build$2)));
        literalArgumentBuilder.then(eR.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eR.c>"}).executes(commandContext -> {
            long l;
            long l10 = l = f ^ 0x51174C35DE54L;
            long l11 = l10 ^ 0x2F3171CA7BDCL;
            long l12 = l10 ^ 0x55BFAD3D1449L;
            List list = mz_.x.C.b(new Object[0]);
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = new Object[0];
            objectArray[0] = "Items: " + list.size();
            this.d(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = list;
            ChatUtility.l(objectArray2);
            return 1;
        }));
        literalArgumentBuilder.then(eR.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eR.c>"}).executes(commandContext -> {
            long l = f ^ 0x277AEFDF7C3CL;
            long l10 = l ^ 0x595CD220D9B4L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all items...";
            this.d(objectArray);
            mz_.x.C.c(new Object[0]);
            return 1;
        }));
    }

    private static CompletableFuture a(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest(BuiltInRegistries.ITEM.stream().map(rH::a).collect(Collectors.toList()), suggestionsBuilder);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$2(CommandContext var1_1) {
        block7: {
            v0 = var2_2 = eR.f ^ 3927190937609L;
            var4_3 = v0 ^ 62213659840346L;
            var6_4 = v0 ^ 138213711512961L;
            var8_5 = v0 ^ 139326604333659L;
            var11_6 = StringArgumentType.getString(var1_1, "item").trim();
            var10_7 = eU.e();
            try {
                if (var10_7 != 0) break block7;
            }
            catch (MatchException v1) {
                try {
                    throw new RuntimeException(v1);
                }
                catch (MatchException v2) {
                    throw new RuntimeException(v2);
                }
            }
            {
                v3 = new Object[2];
                v3[1] = var4_3;
                v3[0] = var11_6;
                if (!mz_.x.C.k(v3)) { /* pseudo: GOTO lbl36 */ }
            }
            v4 = new Object[3];
            v4[2] = var6_4;
            v4[1] = new Object[0];
            v4[0] = "Removed " + var11_6;
            this.d(v4);
        }
        try {
            if (var10_7 == 0) return 1;
lbl36:
            // 2 sources

            v5 = new Object[3];
            v5[2] = var8_5;
            v5[1] = new Object[0];
            v5[0] = var11_6 + " is not in the list";
            this.f(v5);
            return 1;
        }
        catch (MatchException v6) {
            throw new RuntimeException(v6);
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

