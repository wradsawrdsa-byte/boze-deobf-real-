/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dF;
import dev.boze.client.ei_;
import dev.boze.client.fO;
import dev.boze.client.k4;
import dev.boze.client.sQ;
import dev.boze.client.sY;
import dev.boze.client.ub_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rR
extends Option
implements MinecraftAccess {
    public final HashSet n;
    public final String o;
    private String p;
    private final String q;
    private static final long r = 97220465936787L;
    private static final Map u = new HashMap(13);

    public rR(HashSet hashSet, String string, String string2, String string3, String string4) {
        super(string2, string4);
        this.p = string3;
        this.q = string3;
        this.n = hashSet;
        this.o = string;
    }

    @Override
    public String b(Object[] objectArray) {
        return this.p;
    }

    @Override
    public String c(Object[] objectArray) {
        return this.p;
    }

    public String d(Object[] objectArray) {
        String string = (String)objectArray[0];
        this.p = string;
        return this.p;
    }

    private void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = (l = r ^ l) ^ 0x75758BEF6EBCL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - " + this.a;
        objectArray2[0] = l10;
        ChatUtility.d(objectArray2);
    }

    private void i(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = r ^ l) ^ 0x57F4B8DD8525L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - " + this.a;
        objectArray2[0] = l10;
        ChatUtility.g(objectArray2);
    }

    private void j(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = r ^ l) ^ 0x3E41169EACD6L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - " + this.a;
        objectArray2[0] = l10;
        ChatUtility.i(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    l = (Long)objectArray[0];
                    LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
                    long l10 = l ^ 0x6EB618ECFFC3L;
                    CallSite callSite = StringDecryptor.a("r", (long)6845600204090467832L, (long)l);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    literalArgumentBuilder.then(((ArgumentBuilder)rR.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rR.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>"})).executes(commandContext -> {
                        long l = r ^ 0x4907290D9F05L;
                        long l10 = l ^ 0x7D3F913157BL;
                        boolean bl = Option.h();
                        Object[] objectArray = new Object[2];
                        objectArray[1] = this.a + " Configs: " + this.n.size();
                        objectArray[0] = l10;
                        this.h(objectArray);
                        boolean bl2 = bl;
                        for (String string : this.n) {
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = " - (highlight)" + string.substring(string.lastIndexOf(46) + 1);
                            objectArray2[0] = l10;
                            this.h(objectArray2);
                            if (bl2) continue;
                        }
                        return 1;
                    })));
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l10;
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = fO.a(new Object[]{this});
                    objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>";
                    literalArgumentBuilder.then(((ArgumentBuilder)rR.a(new Object[]{((String)this.a(objectArray3)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rR.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>"})).then(((ArgumentBuilder)rR.a(objectArray4)).executes(commandContext -> {
                        String string;
                        String string2;
                        long l;
                        long l10;
                        block11: {
                            boolean bl;
                            long l11;
                            long l12 = l11 = r ^ 0x60149A44721DL;
                            l10 = l12 ^ 0x2EC04A5AF863L;
                            l = l12 ^ 0x489B078F00E0L;
                            long l13 = l12 ^ 0x31441D79BD80L;
                            Object[] objectArray = new Object[2];
                            objectArray[1] = "config";
                            objectArray[0] = commandContext;
                            string2 = fO.a(objectArray);
                            boolean bl2 = Option.h();
                            string = this.o + string2;
                            try {
                                bl = string.equals(this.p);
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
                                if (!bl) break block11;
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l13;
                            objectArray2[0] = "Config (highlight)" + string2 + "(default) already loaded";
                            this.i(objectArray2);
                            return 1;
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = string;
                        objectArray[1] = this;
                        objectArray[0] = l;
                        try {
                            try {
                                if (!sY.b(objectArray)) return 1;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = "Loaded config (highlight)" + string2;
                            objectArray3[0] = l10;
                            this.h(objectArray3);
                            return 1;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }))));
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l10;
                    literalArgumentBuilder.then(((ArgumentBuilder)rR.a(new Object[]{((String)this.a(objectArray5)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rR.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>"})).executes(commandContext -> {
                        long l = r ^ 0x53C8A0E70A85L;
                        long l10 = l ^ 0x1D1C70F980FBL;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = "Current " + this.a.toLowerCase(Locale.ROOT) + " config: (highlight)" + this.p.substring(this.p.lastIndexOf(46) + 1);
                        objectArray[0] = l10;
                        this.h(objectArray);
                        return 1;
                    })));
                    CallSite callSite2 = callSite;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l10;
                    Object[] objectArray7 = new Object[2];
                    objectArray7[1] = StringArgumentType.word();
                    objectArray7[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>";
                    literalArgumentBuilder.then(((ArgumentBuilder)rR.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rR.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>"})).then(((ArgumentBuilder)rR.a(objectArray7)).executes(commandContext -> {
                        String string;
                        String string2;
                        long l;
                        long l10;
                        block13: {
                            boolean bl;
                            long l11;
                            block12: {
                                String string3;
                                long l12;
                                long l13 = l12 = r ^ 0x72DC2D68DC35L;
                                l11 = l13 ^ 0x11B549E9C3D0L;
                                l10 = l13 ^ 0x2536F1EC30B8L;
                                l = l13 ^ 0x3C08FD76564BL;
                                long l14 = l13 ^ 0x1BBC36CDF7A4L;
                                long l15 = l13 ^ 0x44209BD3E80EL;
                                string2 = StringArgumentType.getString(commandContext, "config");
                                boolean bl2 = Option.h();
                                try {
                                    string3 = string2;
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
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = l15;
                                    objectArray[0] = string3;
                                    if (sY.a(objectArray)) break block12;
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l14;
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = l11;
                                objectArray2[0] = "Invalid config name. " + sY.a(objectArray);
                                this.j(objectArray2);
                                return 1;
                            }
                            string = this.o + string2;
                            try {
                                bl = this.n.contains(string);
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
                                if (!bl) break block13;
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l11;
                            objectArray[0] = "Config (highlight)" + string2 + "(default) already exists";
                            this.j(objectArray);
                            return 1;
                        }
                        this.n.add(string);
                        this.d(new Object[]{string});
                        Object[] objectArray = new Object[4];
                        objectArray[3] = string;
                        objectArray[2] = this;
                        objectArray[1] = l10;
                        objectArray[0] = true;
                        sY.c(objectArray);
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = "Saved config (highlight)" + string2;
                        objectArray3[0] = l;
                        this.h(objectArray3);
                        return 1;
                    }))));
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l10;
                    Object[] objectArray9 = new Object[2];
                    objectArray9[1] = fO.a(new Object[]{this});
                    objectArray9[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>";
                    literalArgumentBuilder.then(((ArgumentBuilder)rR.a(new Object[]{((String)this.a(objectArray8)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rR.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>"})).then(((ArgumentBuilder)rR.a(objectArray9)).executes(this::lambda$build$4))));
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l10;
                    Object[] objectArray11 = new Object[2];
                    objectArray11[1] = fO.a(new Object[]{this});
                    objectArray11[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>";
                    literalArgumentBuilder.then(((ArgumentBuilder)rR.a(new Object[]{((String)this.a(objectArray10)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rR.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rR.g>"})).then(((ArgumentBuilder)rR.a(objectArray11)).executes(commandContext -> {
                        rR rR2;
                        String string;
                        long l;
                        block7: {
                            block8: {
                                long l10 = r ^ 0x5DB0808E79A3L;
                                l = l10 ^ 0x3ED9E40F6646L;
                                Object[] objectArray = new Object[2];
                                objectArray[1] = "config";
                                objectArray[0] = commandContext;
                                string = fO.a(objectArray);
                                boolean bl = Option.h();
                                String string2 = this.o + string;
                                try {
                                    rR2 = this;
                                    if (!bl) break block7;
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
                                    if (!rR2.n.contains(string2)) break block8;
                                }
                                String string3 = string2;
                                String string4 = string;
                                rR rR3 = this;
                                ub_.b(new Object[]{() -> rR3.lambda$build$7(string4, string3)});
                                return 1;
                            }
                            rR2 = this;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l;
                        objectArray[0] = "Config (highlight)" + string + "(default) doesn't exist";
                        rR2.j(objectArray);
                        return 1;
                    }))));
                    if (StringDecryptor.a("r", (long)6910569255279953007L, (long)l) == false) break block6;
                    try {
                        if (callSite2 == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)6858251563145202280L, (long)l);
        }
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return compoundTag;
    }

    public String e(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        return this.p;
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
    private /* synthetic */ void lambda$build$7(String var1_1, String var2_2) {
        block10: {
            v0 = var3_3 = rR.r ^ 85615480616757L;
            var5_4 = v0 ^ 86791720710465L;
            var7_5 = v0 ^ 51352991312080L;
            var9_6 = v0 ^ 3338134469963L;
            var11_7 = v0 ^ 34338377618483L;
            var14_8 = new CompoundTag();
            var14_8.putString("name", var1_1);
            v1 = Option.h();
            var14_8.putString("prefix", this.o);
            var14_8.putString("version", ei_.a);
            var14_8.putLong("timestamp", System.currentTimeMillis());
            v2 = new Object[3];
            v2[2] = dF.PROFILE;
            v2[1] = var2_2;
            v2[0] = var11_7;
            var15_9 = sQ.a(v2);
            var16_10 = new CompoundTag();
            var16_10.put("v2.info", var14_8);
            var16_10.put("v2.profile", var15_9);
            v3 = new Object[4];
            v3[3] = "CF";
            v3[2] = var16_10;
            v3[1] = var2_2;
            v3[0] = var5_4;
            var17_11 = sQ.a(v3);
            var13_12 = v1;
            try {
                if (!var13_12) break block10;
            }
            catch (MatchException v4) {
                try {
                    throw new RuntimeException(v4);
                }
                catch (MatchException v5) {
                    try {
                        throw new RuntimeException(v5);
                    }
                    catch (MatchException v6) {
                        throw new RuntimeException(v6);
                    }
                }
            }
            {
                if (var17_11 != null && !var17_11.isEmpty()) { /* pseudo: GOTO lbl62 */ }
            }
            v7 = new Object[2];
            v7[1] = var7_5;
            v7[0] = "Error sharing (highlight)" + var1_1;
            this.j(v7);
        }
        try {
            if (var13_12 != false) return;
lbl62:
            // 2 sources

            v8 = new Object[2];
            v8[1] = "Config " + var1_1 + " has been shared with code " + var17_11 + " (copied to clipboard)";
            v8[0] = var9_6;
            this.h(v8);
            v9 = new Object[2];
            v9[1] = "Load it using the command (highlight)" + k4.c(new Object[0]) + "load " + var17_11;
            v9[0] = var9_6;
            this.h(v9);
            GLFW.glfwSetClipboardString((long)rR.l.getWindow().handle(), (CharSequence)var17_11);
            return;
        }
        catch (MatchException v10) {
            throw new RuntimeException(v10);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$4(CommandContext var1_1) {
        v0 = var2_2 = rR.r ^ 7453203179985L;
        var4_3 = v0 ^ 111798821205556L;
        var6_4 = v0 ^ 79248683017135L;
        v1 = new Object[2];
        v1[1] = "config";
        v1[0] = var1_1;
        var9_5 = fO.a(v1);
        var8_6 = Option.g();
        var10_7 = this.o + var9_5;
        try {
            v2 = var10_7.equals(this.p);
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
                    try {
                        throw new RuntimeException(v5);
                    }
                    catch (MatchException v6) {
                        throw new RuntimeException(v6);
                    }
                }
            }
        }
        {
            if (!v2) { /* pseudo: GOTO lbl_1000 */ }
        }
        v7 = new Object[2];
        v7[1] = var4_3;
        v7[0] = "Config (highlight)" + var9_5 + "(default) is loaded, so it can't be deleted";
        this.j(v7);
        return 1;
lbl_1000:
        // 1 sources

        {
            v8 = this.n.contains(var10_7);
        }
        try {
            if (v8) {
                this.n.remove(var10_7);
                var11_8 = var10_7;
                // pseudo: ub_.b(new Object[]{(Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$build$5(java.lang.String ), ()V)((String)var11_8)});
                v9 = new Object[2];
                v9[1] = "Deleted config (highlight)" + var9_5;
                v9[0] = var6_4;
                this.h(v9);
                return 1;
            }
        }
        catch (MatchException v10) {
            try {
                throw new RuntimeException(v10);
            }
            catch (MatchException v11) {
                throw new RuntimeException(v11);
            }
        }
        v12 = new Object[2];
        v12[1] = var4_3;
        v12[0] = "Config (highlight)" + var9_5 + "(default) doesn't exist";
        this.j(v12);
        return 1;
    }

    private static /* synthetic */ void lambda$build$5(String string) {
        long l = r ^ 0x11F3D0618E46L;
        long l10 = l ^ 0x3F7179573936L;
        Object[] objectArray = new Object[3];
        objectArray[2] = dF.PROFILE;
        objectArray[1] = string;
        objectArray[0] = l10;
        sQ.g(objectArray);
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

