/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ek_;
import dev.boze.client.n_;
import dev.boze.client.rc_;
import dev.boze.client.rd_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class fA
extends ek_ {
    private static final Map f;
    private static final long g;

    public fA() {
        super("xray", "XRay", "Manage XRay blocks", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = rc_.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>";
        literalArgumentBuilder.then(fA.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).then(fA.a(objectArray2).executes(commandContext -> {
            long l;
            long l10 = l = g ^ 0x6E78D6A5178AL;
            long l11 = l10 ^ 0x21C961462AF2L;
            long l12 = l10 ^ 0x30C51820FE11L;
            long l13 = l10 ^ 0x62F09A347993L;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "block";
                objectArray[0] = commandContext;
                Block block = rc_.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l12;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Added " + block.getName().getString();
                this.d(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l13;
                objectArray3[0] = block.getName().getString();
                n_.x.y.h(objectArray3);
                n_.x.y.a();
                fA.l.levelExtractor.allChanged();
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l11;
                objectArray[0] = "Block not found!";
                ChatUtility.h(objectArray);
                return 0;
            }
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = rd_.a(new Object[]{n_.x.y});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>";
        literalArgumentBuilder.then(fA.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).then(fA.a(objectArray3).executes(commandContext -> {
            long l;
            long l10 = l = g ^ 0x3BEE714CD75CL;
            long l11 = l10 ^ 0x6553BFC93EC7L;
            long l12 = l10 ^ 0x66505C26E91DL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "block";
                objectArray[0] = commandContext;
                Block block = rd_.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l11;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Removed " + block.getName().getString();
                this.d(objectArray2);
                n_.x.y.i(new Object[]{block.getName().getString()});
                n_.x.y.a();
                fA.l.levelExtractor.allChanged();
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l12;
                objectArray[1] = new Object[0];
                objectArray[0] = "Block not found!";
                this.f(objectArray);
                return 0;
            }
        })));
        literalArgumentBuilder.then(fA.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).executes(commandContext -> {
            long l;
            long l10 = l = g ^ 0x23FF3DF76BF2L;
            long l11 = l10 ^ 0x7D42F3728269L;
            long l12 = l10 ^ 0x7CC2F85EDFCL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = new Object[0];
            objectArray[0] = "Blocks: " + n_.x.y.a(new Object[0]).size();
            this.d(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = n_.x.y.a(new Object[0]).stream().map(block -> {
                long l = g ^ 0x6857AAD47032L;
                return block.getName().getString();
            }).toList();
            ChatUtility.l(objectArray2);
            return 1;
        }));
        literalArgumentBuilder.then(fA.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).executes(commandContext -> {
            long l = g ^ 0x330B6A91D8F2L;
            long l10 = l ^ 0x6DB6A4143169L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all blocks...";
            this.d(objectArray);
            n_.x.y.b(new Object[0]);
            fA.l.levelExtractor.allChanged();
            return 1;
        }));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringArgumentType.word();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>";
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = StringArgumentType.word();
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>";
        literalArgumentBuilder.then(((LiteralArgumentBuilder)fA.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).then(fA.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).then(fA.a(objectArray4).suggests(fA::a).executes(commandContext -> {
            long l = g ^ 0x35D3172376A8L;
            long l10 = l ^ 0x15B853794383L;
            Object[] objectArray = new Object[3];
            objectArray[2] = true;
            objectArray[1] = l10;
            objectArray[0] = StringArgumentType.getString(commandContext, "name");
            return this.a(objectArray);
        })))).then(fA.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).then(fA.a(objectArray5).suggests(fA::a).executes(commandContext -> {
            long l = g ^ 0x7A7A1CDB0F3FL;
            long l10 = l ^ 0x5A1158813A14L;
            Object[] objectArray = new Object[3];
            objectArray[2] = false;
            objectArray[1] = l10;
            objectArray[0] = StringArgumentType.getString(commandContext, "name");
            return this.a(objectArray);
        }))));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        String string2 = (String)objectArray[0];
        long l11 = (Long)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        long l = l11 = g ^ l11;
        long l13 = l ^ 0x472660C421D5L;
        long l10 = l ^ 0x4425832BF60FL;
        long l12 = l ^ 0x1610013F718DL;
        Block[] blockArray = (Block[])f.get(string2.toLowerCase(Locale.ROOT));
        CallSite callSite = StringDecryptor.a("r", (long)3542980450095662914L, (long)l11);
        if (blockArray == null) {
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l13;
            objectArray2[1] = new Object[0];
            objectArray2[0] = "Unknown category: " + string2 + " (try " + String.join((CharSequence)", ", f.keySet()) + ")";
            this.f(objectArray2);
            return 0;
        }
        int n = 0;
        for (Block block : blockArray) {
            block14: {
                callSite = StringDecryptor.a("\u00fd", (Object)block.getName(), (long)3945264190224874867L, (long)l11);
                try {
                    if (!bl) break block14;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = callSite;
                if (!n_.x.y.h(objectArray3)) continue;
            }
            if (!n_.x.y.i(new Object[]{callSite})) continue;
            ++n;
        }
        n_.x.y.a();
        fA.l.levelExtractor.allChanged();
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l10;
        objectArray4[1] = new Object[0];
        objectArray4[0] = (bl ? "Added " : "Removed ") + n + " block(s) from category " + string2.toLowerCase(Locale.ROOT);
        this.d(objectArray4);
        return 1;
    }

    private static CompletableFuture a(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest(f.keySet(), suggestionsBuilder);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                fA.g = 64815518460607L;
                var20 = fA.g ^ 78206256938673L;
                var1_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                byte[] v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var20 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    v2 = v2;
                    v2[var2_2] = (byte)(var20 << var2_2 * 8 >>> 56);
                }
                var1_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                long[] var0_3 = new long[17];
                var4_4 = 0;
                var5_5 = "\u00c4n\u00be\u00d2\u00ac\u008b\u009b\u00cd\u00df*\u00d3\u001d\u00bbR\u00bd7Z\u008d9\u00fe@Z\u0098\u00b5uX7rr\u00d2\\k\"\u0083\u00cf@\u0096\u00f1F\u00042:Z6xZ\u00ba9\u000fYM\u00e8qH\u00e2\u008dKf\u00fa\u0000Hm\u0094\u0004\u00b6Np\u007f\u00b9\u0012\u00ff\u00dc,\u00d3\n\u00ecf2\u00e52I\u000e\u00c4<\u001ei\u0018A\u00a1/\u009a\u00a7k\u00d6\u00f3Q\u00d9\u00ad\u00180\u0014\u0005\t\u00c1*\u0002\u0015X\u00a80\u001e\u00d4?\u00c0\u00176\u00d8b\u00ea\u00df";
                var6_6 = "\u00c4n\u00be\u00d2\u00ac\u008b\u009b\u00cd\u00df*\u00d3\u001d\u00bbR\u00bd7Z\u008d9\u00fe@Z\u0098\u00b5uX7rr\u00d2\\k\"\u0083\u00cf@\u0096\u00f1F\u00042:Z6xZ\u00ba9\u000fYM\u00e8qH\u00e2\u008dKf\u00fa\u0000Hm\u0094\u0004\u00b6Np\u007f\u00b9\u0012\u00ff\u00dc,\u00d3\n\u00ecf2\u00e52I\u000e\u00c4<\u001ei\u0018A\u00a1/\u009a\u00a7k\u00d6\u00f3Q\u00d9\u00ad\u00180\u0014\u0005\t\u00c1*\u0002\u0015X\u00a80\u001e\u00d4?\u00c0\u00176\u00d8b\u00ea\u00df".length();
                var3_7 = 0;
                while (true) {
                    var7_8 = var5_5.substring(var3_7, var3_7 += 8).getBytes("ISO-8859-1");
                    v3 = var0_3;
                    v4 = var4_4++;
                    v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var3_7 < var6_6) { /* pseudo: continue */ }
                    var5_5 = "\u00bb\u00f3Q<\u00dd\u001e!\u001a\u00e8\u0089t\u00eeC.Q\u0005";
                    var6_6 = "\u00bb\u00f3Q<\u00dd\u001e!\u001a\u00e8\u0089t\u00eeC.Q\u0005".length();
                    var3_7 = 0;
                    while (true) {
                        var7_8 = var5_5.substring(var3_7, var3_7 += 8).getBytes("ISO-8859-1");
                        v3 = var0_3;
                        v4 = var4_4++;
                        v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl38:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var3_7 < var6_6) { /* pseudo: continue */ }
                    break block9;
                    break;
                }
            }
            var8_9 = v5;
            var10_10 = var1_1.doFinal(new byte[]{(byte)(var8_9 >>> 56), (byte)(var8_9 >>> 48), (byte)(var8_9 >>> 40), (byte)(var8_9 >>> 32), (byte)(var8_9 >>> 24), (byte)(var8_9 >>> 16), (byte)(var8_9 >>> 8), (byte)var8_9});
            v7 = ((long)var10_10[0] & 255L) << 56 | ((long)var10_10[1] & 255L) << 48 | ((long)var10_10[2] & 255L) << 40 | ((long)var10_10[3] & 255L) << 32 | ((long)var10_10[4] & 255L) << 24 | ((long)var10_10[5] & 255L) << 16 | ((long)var10_10[6] & 255L) << 8 | (long)var10_10[7] & 255L;
            switch (v6) {
                default: {
                    // pseudo: continue;
                }
                // pseudo: case 0:
lbl51:
                // 1 sources

                // pseudo: continue;
        fA.f = new LinkedHashMap<K, V>();
        v8 = new Block[(int)var0_3[5]];
        v8[0] = Blocks.COAL_ORE;
        v8[1] = Blocks.DEEPSLATE_COAL_ORE;
        v8[2] = Blocks.COPPER_ORE;
        v8[3] = Blocks.DEEPSLATE_COPPER_ORE;
        v8[4] = Blocks.IRON_ORE;
        v8[5] = Blocks.DEEPSLATE_IRON_ORE;
        v8[(int)var0_3[3]] = Blocks.GOLD_ORE;
        v8[(int)var0_3[16]] = Blocks.DEEPSLATE_GOLD_ORE;
        v8[(int)var0_3[8]] = Blocks.REDSTONE_ORE;
        v8[(int)var0_3[1]] = Blocks.DEEPSLATE_REDSTONE_ORE;
        v8[(int)var0_3[11]] = Blocks.LAPIS_ORE;
        v8[(int)var0_3[6]] = Blocks.DEEPSLATE_LAPIS_ORE;
        v8[(int)var0_3[10]] = Blocks.DIAMOND_ORE;
        v8[(int)var0_3[12]] = Blocks.DEEPSLATE_DIAMOND_ORE;
        v8[(int)var0_3[7]] = Blocks.EMERALD_ORE;
        v8[(int)var0_3[0]] = Blocks.DEEPSLATE_EMERALD_ORE;
        v8[(int)var0_3[9]] = Blocks.NETHER_GOLD_ORE;
        v8[(int)var0_3[4]] = Blocks.NETHER_QUARTZ_ORE;
        v8[(int)var0_3[14]] = Blocks.ANCIENT_DEBRIS;
        fA.f.put("ores", v8);
        v9 = new Block[(int)var0_3[15]];
        v9[0] = Blocks.DIAMOND_ORE;
        v9[1] = Blocks.DEEPSLATE_DIAMOND_ORE;
        v9[2] = Blocks.EMERALD_ORE;
        v9[3] = Blocks.DEEPSLATE_EMERALD_ORE;
        v9[4] = Blocks.GOLD_ORE;
        v9[5] = Blocks.DEEPSLATE_GOLD_ORE;
        v9[(int)var0_3[2]] = Blocks.NETHER_GOLD_ORE;
        v9[(int)var0_3[13]] = Blocks.ANCIENT_DEBRIS;
        fA.f.put("valuables", v9);
    }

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

