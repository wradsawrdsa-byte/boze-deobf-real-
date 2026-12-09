/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.sQ;
import dev.boze.client.sR;
import dev.boze.client.tQ;
import dev.boze.client.tR;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rJ
extends Option
implements MinecraftAccess {
    private String n;
    private final String o;
    private HashMap p = null;
    private static final long q = 26554800738704L;
    private static final Map t = new HashMap(13);
    private static final long u;

    public rJ(String string, String string2, String string3) {
        super(string, string3);
        this.n = string2;
        this.o = string2;
    }

    @Override
    public HashMap a(Object[] objectArray) {
        return this.p;
    }

    @Override
    public String b(Object[] objectArray) {
        return this.n;
    }

    @Override
    public String c(Object[] objectArray) {
        this.n = this.o;
        return this.n;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String a(String var1_1) {
        Object[] v0 = new Object[0];
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object var10_10 = null;
        Object var10_11 = null;
        Object var11_12 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_5 = null;
        Object var7_4 = null;
        Object var8_6 = null;
        Object var8_7 = null;
        Object var9_8 = null;
        Object var9_9 = null;
        var2_2 = rJ.q ^ 122993502492037L;
        var4_3 = var2_2 ^ 64077658883192L;
        v0 = new Object[4];
        v0[3] = var4_3;
        v0[2] = ".json";
        v0[1] = var1_1;
        v0[0] = sQ.e;
        var7_4 = sR.a(v0);
        var6_5 = Option.g();
        v1 = var7_4;
        {
            if (true) { // pseudo catch (Throwable v2)
                throw rJ.a((Throwable)v2);
            }
        }
        try {
            if (v1 == null) {
                return this.n;
            }
        }
        catch (Throwable v3) {
            throw rJ.a((Throwable)v3);
        }
        try {
            var8_6 = Files.newBufferedReader(var7_4.toPath());
            var9_8 = new JsonParser().parse(var8_6).getAsJsonObject();
            this.p = new HashMap<K, V>();
            var10_10 = var9_8.keySet().iterator();
            while (var10_10.hasNext()) {
                var11_12 = var10_10.next();
            }
            // pseudo: GOTO lbl47
            {
                try {
                    this.p.put(var11_12, var9_8.get(var11_12).getAsInt());
                    continue;
                }
                catch (Throwable v4) {
                    throw rJ.a((Throwable)v4);
lbl47:
                    // 1 sources

                    this.n = var1_1;
                    var10_10 = this.n;
                    try {
                        if (var8_6 == null) return var10_10;
                    }
                    catch (Throwable v5) {
                        throw rJ.a((Throwable)v5);
                    }
                    var8_6.close();
                    return var10_10;
                    if (true) { // pseudo catch (Throwable var9_9)
                        try {
                            if (var8_6 == null) throw var9_9;
                        }
                        catch (Throwable v6) {
                            throw rJ.a((Throwable)v6);
                        }
                        try {
                            var8_6.close();
                            throw var9_9;
                        }
                        catch (Throwable var10_11) {
                            var9_9.addSuppressed(var10_11);
                        }
                        throw var9_9;
                        break;
                    }
                }
            }
        }
        catch (Exception var8_7) {
            return this.n;
        }
    }

    @Override
    public boolean g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.string();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rJ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>"})).then(((ArgumentBuilder)rJ.a(objectArray2)).executes(commandContext -> {
            long l;
            long l10 = l = q ^ 0x4C1A86250071L;
            long l11 = l10 ^ 0x957090C2A85L;
            long l12 = l10 ^ 0x217EFD450626L;
            long l13 = l10 ^ 0x571598AEF3B5L;
            long l14 = l10 ^ 0x31D3F50B6FB6L;
            JsonObject jsonObject = new JsonObject();
            boolean bl = Option.g();
            block20: for (int i = 0; i < rJ.l.player.getInventory().getContainerSize(); ++i) {
                boolean bl2;
                ItemStack itemStack = rJ.l.player.getInventory().getItem(i);
                try {
                    if (itemStack.isEmpty()) {
                        continue;
                    }
                }
                catch (Throwable throwable) {
                    throw rJ.a((Throwable)throwable);
                }
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l14;
                    objectArray[0] = itemStack;
                    bl2 = tR.a(objectArray);
                }
                catch (Throwable throwable) {
                    throw rJ.a((Throwable)throwable);
                }
                if (bl2) continue;
                Object[] objectArray = new Object[2];
                objectArray[1] = l11;
                objectArray[0] = itemStack;
                String string = tQ.a(objectArray);
                try {
                    if (string == null) continue;
                }
                catch (Throwable throwable) {
                    throw rJ.a((Throwable)throwable);
                }
                for (int j = 0; j <= (int)u; ++j) {
                    String string2;
                    JsonObject jsonObject2;
                    boolean bl3;
                    try {
                        bl3 = jsonObject.has(string + ">" + j);
                    }
                    catch (Throwable throwable) {
                        throw rJ.a((Throwable)throwable);
                    }
                    try {
                        if (bl3) continue;
                        jsonObject2 = jsonObject;
                        string2 = string + ">" + j;
                    }
                    catch (Throwable throwable) {
                        throw rJ.a((Throwable)throwable);
                    }
                    try {
                        jsonObject2.add(string2, new JsonPrimitive(i));
                        continue block20;
                    }
                    catch (Throwable throwable) {
                        throw rJ.a((Throwable)throwable);
                    }
                }
            }
            try {
                BufferedWriter bufferedWriter = Files.newBufferedWriter(new File(sQ.e, commandContext.getArgument("title", String.class) + ".json").toPath(), new OpenOption[0]);
                try {
                    new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement)jsonObject, (Appendable)bufferedWriter);
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l13;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Saved kit " + commandContext.getArgument("title", String.class);
                    ChatUtility.c(objectArray);
                    if (bufferedWriter == null) return 1;
                }
                catch (Throwable throwable) {
                    try {
                        if (bufferedWriter == null) throw throwable;
                    }
                    catch (Throwable throwable2) {
                        throw rJ.a((Throwable)throwable2);
                    }
                    try {
                        bufferedWriter.close();
                        throw throwable;
                    }
                    catch (Throwable throwable3) {
                        throwable.addSuppressed(throwable3);
                    }
                    throw throwable;
                }
                bufferedWriter.close();
                return 1;
            }
            catch (IOException iOException) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l12;
                objectArray[0] = "Error saving kit " + commandContext.getArgument("title", String.class);
                ChatUtility.h(objectArray);
            }
            return 1;
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.string();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rJ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>"})).then(((ArgumentBuilder)rJ.a(objectArray3)).executes(this::lambda$build$1)));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringArgumentType.string();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rJ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>"})).then(((ArgumentBuilder)rJ.a(objectArray4)).executes(commandContext -> {
            Object object;
            long l;
            block7: {
                block8: {
                    long l10;
                    long l11 = l10 = q ^ 0x3E8E242E1FDDL;
                    long l12 = l11 ^ 0x25813AA5EC19L;
                    l = l11 ^ 0x5B14265F8119L;
                    File file = new File(sQ.e, commandContext.getArgument("title", String.class) + ".json");
                    boolean bl = Option.h();
                    try {
                        object = file;
                        if (!bl) break block7;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw rJ.a((Throwable)matchException);
                        }
                        catch (MatchException matchException2) {
                            try {
                                throw rJ.a((Throwable)matchException2);
                            }
                            catch (MatchException matchException3) {
                                throw rJ.a((Throwable)matchException3);
                            }
                        }
                    }
                    {
                        if (!((File)object).exists()) break block8;
                    }
                    file.delete();
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l12;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Deleted kit " + commandContext.getArgument("title", String.class);
                    ChatUtility.c(objectArray);
                    return 1;
                }
                object = commandContext.getArgument("title", String.class);
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = new Object[0];
            objectArray[1] = l;
            objectArray[0] = "Kit " + (String)object + " does not exist";
            ChatUtility.f(objectArray);
            return 1;
        })));
        literalArgumentBuilder.then(((ArgumentBuilder)rJ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rJ.g>"})).executes(commandContext -> {
            long l = q ^ 0x6C093F605FBDL;
            long l10 = l ^ 0x770621EBAC79L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Kits: " + sQ.e.listFiles().length;
            ChatUtility.c(objectArray);
            File[] fileArray = sQ.e.listFiles();
            int n = fileArray.length;
            boolean bl = Option.h();
            for (int i = 0; i < n; ++i) {
                File file = fileArray[i];
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l10;
                objectArray2[1] = new Object[0];
                objectArray2[0] = " - (highlight)" + com.google.common.io.Files.getNameWithoutExtension(file.getName());
                ChatUtility.c(objectArray2);
                if (bl) continue;
            }
            return 1;
        }));
        return true;
    }

    @Override
    // removed duplicate method

    public String d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        compoundTag.getString("Value").ifPresent(this::a);
        return this.n;
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$1(CommandContext var1_1) {
        block13: {
            block12: {
                v0 = var2_2 = rJ.q ^ 106190979119084L;
                var4_3 = v0 ^ 15328620229051L;
                var6_4 = v0 ^ 135908286088232L;
                var8_5 = v0 ^ 5559867091240L;
                var11_6 = new File(sQ.e, var1_1.getArgument("title", String.class) + ".json");
                var10_7 = Option.g();
                try {
                    if (var11_6.exists()) {
                    }
                    // pseudo: GOTO lbl54
                }
                catch (MatchException v1) {
                    throw rJ.a((Throwable)v1);
                }
                var12_8 = this.a(var1_1.getArgument("title", String.class));
                try {
                    v2 = var12_8;
                }
                catch (MatchException v3) {
                    try {
                        throw rJ.a((Throwable)v3);
                    }
                    catch (MatchException v4) {
                        try {
                            throw rJ.a((Throwable)v4);
                        }
                        catch (MatchException v5) {
                            throw rJ.a((Throwable)v5);
                        }
                    }
                }
                {
                    if (!v2.equals(var1_1.getArgument("title", String.class))) break block12;
                }
                v6 = new Object[3];
                v6[2] = var6_4;
                v6[1] = new Object[0];
                v6[0] = "Loaded kit " + var1_1.getArgument("title", String.class);
                ChatUtility.c(v6);
                break block13;
            }
            v7 = new Object[3];
            v7[2] = new Object[0];
            v7[1] = var4_3;
            v7[0] = "Error loading kit " + var1_1.getArgument("title", String.class);
            ChatUtility.h(v7);
        }
        try {
            return 1;
lbl54:
            // 1 sources

            v8 = var1_1.getArgument("title", String.class);
        }
        catch (MatchException v9) {
            throw rJ.a((Throwable)v9);
        }
        v10 = new Object[3];
        v10[2] = new Object[0];
        v10[1] = var8_5;
        v10[0] = "Kit " + v8 + " does not exist";
        ChatUtility.f(v10);
        return 1;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = q ^ 0x2B77D560DBD6L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -2958682264339459569L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                u = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

