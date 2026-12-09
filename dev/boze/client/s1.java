/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.serialization.JsonOps;
import dev.boze.client.Boze;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.ServerPacksSource;
import net.minecraft.server.packs.resources.MultiPackResourceManager;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SingleRecipeInput;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class s1
implements MinecraftAccess {
    private static boolean a;
    private static final Map b;
    private static final Map c;
    private static final long e;
    private static final Map h;

    public static synchronized void a(Object[] objectArray) {
        block8: {
            long l = (Long)objectArray[0];
            long l10 = (l = e ^ l) ^ 0x233EF3122B46L;
            try {
                if (a) {
                    return;
                }
            }
            catch (Throwable throwable) {
                throw StringDecryptor.a("r", (Object)throwable, (long)4303084321873130816L, (long)l);
            }
            try {
                if (l < 0L) break block8;
                if (s1.l.getConnection() == null) {
                    return;
                }
            }
            catch (Throwable throwable) {
                throw StringDecryptor.a("r", (Object)throwable, (long)4303084321873130816L, (long)l);
            }
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                s1.b(objectArray2);
                a = true;
            }
            catch (Throwable throwable) {
                Boze.a.error("<UNRESOLVED_ZKM_STRING:dev/boze/client/s1.a>", throwable);
                a = true;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static void b(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var11_11 = null;
        Object var12_12 = null;
        Object var13_13 = null;
        Object var14_14 = null;
        Object var14_15 = null;
        Object var14_16 = null;
        long var1_1 = 0L;
        Object var3_4 = null;
        Object var4_2 = null;
        Object var5_3 = null;
        Object var6_5 = null;
        Object var6_6 = null;
        Object var7_7 = null;
        Object var8_8 = null;
        Object var9_9 = null;
        block30: {
            var1_1 = (Long)var0[0];
            var1_1 = s1.e ^ var1_1;
            var4_2 = s1.l.getConnection().registryAccess();
            var5_3 = ServerPacksSource.createVanillaPackSource();
            var3_4 = StringDecryptor.a("r", (long)5425271717625808476L, (long)var1_1);
            try {
                var6_5 = new MultiPackResourceManager(PackType.SERVER_DATA, List.of(var5_3));
                var7_7 = new TreeMap<K, V>();
                SimpleJsonResourceReloadListener.scanDirectory((ResourceManager)var6_5, FileToIdConverter.registry(Registries.RECIPE), var4_2.createSerializationContext(JsonOps.INSTANCE), Recipe.CODEC, var7_7);
                s1.b.clear();
                s1.c.clear();
                var8_8 = 0;
                var9_9 = 0;
                for (Map.Entry<K, V> var11_11 : var7_7.entrySet()) {
                    block31: {
                        block32: {
                            block33: {
                                block34: {
                                    var13_13 /* !! */  = var11_11.getValue();
                                    if (var1_1 <= 0L) break block30;
                                    v0 /* !! */  = var3_4;
                                    if (var1_1 < 0L) { /* pseudo: GOTO lbl26 */ }
                                    if (v0 /* !! */  != null) break block30;
                                    {
                                        if (true) { // pseudo catch (Throwable v1)
                                            throw StringDecryptor.a("r", (Object)v1, (long)5344260204387730653L, (long)var1_1);
                                        }
                                    }
                                    try {
                                        v0 /* !! */  = var13_13 /* !! */ ;
lbl26:
                                        // 2 sources

                                        v2 = v0 /* !! */  instanceof AbstractCookingRecipe;
                                        if (var3_4 != null) break block31;
                                        if (!v2) break block32;
                                    }
                                    catch (Throwable v3) {
                                        throw StringDecryptor.a("r", (Object)v3, (long)5344260204387730653L, (long)var1_1);
                                    }
                                    var12_12 = (AbstractCookingRecipe)var13_13 /* !! */ ;
                                    try {
                                        var13_13 /* !! */  = var12_12.assemble(new SingleRecipeInput(ItemStack.EMPTY)).getItem();
                                    }
                                    catch (Throwable var14_15) {
                                        continue;
                                    }
                                    try {
                                        if (var1_1 <= 0L) break block33;
                                        if (var13_13 /* !! */  != null) break block34;
                                    }
                                    catch (Throwable v4) {
                                        throw StringDecryptor.a("r", (Object)v4, (long)5344260204387730653L, (long)var1_1);
                                    }
                                    if (var1_1 > 0L) continue;
                                }
                                // pseudo: s1.c.computeIfAbsent(var13_13 /* !! */ , (Function<Item, List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$load$0(net.minecraft.world.item.Item ), (Lnet/minecraft/world/item/Item;)Ljava/util/List;)()).add(var12_12);
                                ++var9_9;
                            }
                            v5 /* !! */  = var3_4;
                            if (var1_1 > 0L) {
                                if (v5 /* !! */  == null) continue;
                            }
                            // pseudo: GOTO lbl59
                        }
                        var13_13 /* !! */  = var11_11.getValue();
                        try {
                            v5 /* !! */  = var13_13 /* !! */ ;
lbl59:
                            // 2 sources

                            v2 = v5 /* !! */  instanceof CraftingRecipe;
                        }
                        catch (Throwable v6) {
                            throw StringDecryptor.a("r", (Object)v6, (long)5344260204387730653L, (long)var1_1);
                        }
                    }
                    if (!v2) continue;
                    var12_12 = (CraftingRecipe)var13_13 /* !! */ ;
                    v7 = var12_12;
                    if (var3_4 != null) { /* pseudo: GOTO lbl80 */ }
                    {
                        if (true) { // pseudo catch (Throwable v8)
                            throw StringDecryptor.a("r", (Object)v8, (long)5344260204387730653L, (long)var1_1);
                        }
                    }
                    try {
                        if (v7.isSpecial()) {
                            continue;
                        }
                    }
                    catch (Throwable v9) {
                        throw StringDecryptor.a("r", (Object)v9, (long)5344260204387730653L, (long)var1_1);
                    }
                    try {
                        v7 = var12_12;
lbl80:
                        // 2 sources

                        var13_13 /* !! */  = v7.assemble(CraftingInput.EMPTY).getItem();
                    }
                    catch (Throwable var14_16) {
                        continue;
                    }
                    try {
                        if (var13_13 /* !! */  == null) {
                            continue;
                        }
                    }
                    catch (Throwable v10) {
                        throw StringDecryptor.a("r", (Object)v10, (long)5344260204387730653L, (long)var1_1);
                    }
                    var14_14 = ResourceKey.create(Registries.RECIPE, (Identifier)var11_11.getKey());
                    // pseudo: s1.b.computeIfAbsent(var13_13 /* !! */ , (Function<Item, List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$load$1(net.minecraft.world.item.Item ), (Lnet/minecraft/world/item/Item;)Ljava/util/List;)()).add(new RecipeHolder<Recipe<CraftingInput>>(var14_14, var12_12));
                    ++var8_8;
                    if (var1_1 > 0L) {
                        if (var3_4 == null) continue;
                    }
                    break block30;
                }
                Boze.a.info("<UNRESOLVED_ZKM_STRING:dev/boze/client/s1.b>" + var8_8 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/s1.b>" + var9_9 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/s1.b>");
            }
            finally {
                try {
                    var5_3.close();
                }
                catch (Exception var6_6) {}
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static /* synthetic */ List lambda$load$1(Item item) {
        return new ArrayList();
    }

    private static /* synthetic */ List lambda$load$0(Item item) {
        return new ArrayList();
    }

    static {
        e = 38541242882779L;
        long l = e ^ 0x459592B04408L;
        h = new HashMap(13);
        a = false;
        b = new HashMap();
        c = new HashMap();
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

