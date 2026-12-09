/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.r5;
import dev.boze.client.ra_;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ro_
extends Option
implements MinecraftAccess {
    private String n;
    private final String o;
    private static final long p = 23895984418489L;
    private static final Map s = new HashMap(13);

    public ro_(String string, String string2, long l, int n) {
        long l10 = (l << 32 | (long)n << 32 >>> 32) ^ p;
        super(string, string2);
        try {
            this.n = ro_.l.getUser().getName();
        }
        catch (Exception exception) {
            if (ro_.l.player != null) {
                this.n = StringDecryptor.a("\u00fd", (Object)ro_.l.player.getName(), (long)6135012077166481428L, (long)l10);
            }
        }
        this.o = this.n;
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

    public String d(Object[] objectArray) {
        String string = (String)objectArray[0];
        this.n = string;
        return string;
    }

    @Override
    public boolean g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ra_.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ro_.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)ro_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ro_.g>"})).then(((ArgumentBuilder)ro_.a(objectArray2)).executes(ro_::lambda$build$0)));
        literalArgumentBuilder.then(((ArgumentBuilder)ro_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ro_.g>"})).executes(commandContext -> {
            String string;
            long l;
            block13: {
                block14: {
                    boolean bl;
                    long l10;
                    long l11 = l10 = p ^ 0xFD6CF76BC18L;
                    long l12 = l11 ^ 0x32D0D151F919L;
                    l = l11 ^ 0x6F2FC6C80566L;
                    long l13 = l11 ^ 0x1944A323F0F5L;
                    String string2 = GLFW.glfwGetClipboardString((long)l.getWindow().handle());
                    boolean bl2 = Option.h();
                    try {
                        string = string2;
                        if (!bl2) break block13;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw ro_.a((Exception)matchException);
                        }
                        catch (MatchException matchException2) {
                            try {
                                throw ro_.a((Exception)matchException2);
                            }
                            catch (MatchException matchException3) {
                                throw ro_.a((Exception)matchException3);
                            }
                        }
                    }
                    {
                        if (string == null || string2.length() <= 0) break block14;
                    }
                    byte[] byArray = Base64.getDecoder().decode(string2);
                    String string3 = new String(byArray);
                    r5 r52 = new r5(string3);
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l12;
                        bl = r52.a(objectArray);
                    }
                    catch (MatchException matchException) {
                        try {
                            throw ro_.a((Exception)matchException);
                        }
                        catch (MatchException matchException4) {
                            throw ro_.a((Exception)matchException4);
                        }
                    }
                    {
                        if (!bl) break block14;
                    }
                    Boze.a(new Object[0]).a(new Object[]{r52});
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l13;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Added account " + r52.a() + " from clipboard";
                    ChatUtility.c(objectArray);
                    return 1;
                }
                string = "Unable to add account from clipboard";
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = new Object[0];
            objectArray[1] = l;
            objectArray[0] = string;
            ChatUtility.h(objectArray);
            return 1;
        }));
        literalArgumentBuilder.then(((ArgumentBuilder)ro_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ro_.g>"})).executes(commandContext -> {
            long l = p ^ 0x613AF8CBE6EAL;
            long l10 = l ^ 0x77A8949EAA07L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Accounts: " + Boze.a(new Object[0]).a(new Object[0]);
            ChatUtility.c(objectArray);
            Boze.a(new Object[0]).a(new Object[0]).forEach(r32 -> {
                long l = p ^ 0x5B61717684B3L;
                long l10 = l ^ 0x757B9D2ECEC8L;
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[]{r32.a()};
                objectArray[2] = " - (highlight)%s";
                objectArray[1] = "AltManager";
                objectArray[0] = l10;
                ChatUtility.d(objectArray);
            });
            return 1;
        }));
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
        return "";
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ int lambda$build$0(CommandContext var0) {
        block6: {
            block5: {
                v0 = var1_1 = ro_.p ^ 60964140231281L;
                var3_2 = v0 ^ 11494671216496L;
                var5_3 = v0 ^ 37246991951516L;
                var7_4 = v0 ^ 104956673854364L;
                v1 = new Object[2];
                v1[1] = "account";
                v1[0] = var0;
                var10_5 = ra_.b(v1);
                var9_6 = Option.h();
                try {
                    v2 = var10_5;
                    if (!var9_6) break block5;
                    if (v2 instanceof r5) {
                    }
                    // pseudo: GOTO lbl38
                }
                catch (MatchException v3) {
                    throw ro_.a((Exception)v3);
                }
                v4 = new Object[1];
                v4[0] = var3_2;
                var10_5.a(v4);
                v5 = new Object[3];
                v5[2] = var5_3;
                v5[1] = new Object[0];
                v5[0] = "Copied account token to clipboard";
                ChatUtility.c(v5);
                var11_7 = Base64.getEncoder().encodeToString(var10_5.a().getBytes());
                try {
                    GLFW.glfwSetClipboardString((long)ro_.l.getWindow().handle(), (CharSequence)var11_7);
                    break block6;
lbl38:
                    // 1 sources

                    v2 = var10_5;
                }
                catch (MatchException v6) {
                    throw ro_.a((Exception)v6);
                }
            }
            v7 = new Object[3];
            v7[2] = new Object[0];
            v7[1] = var7_4;
            v7[0] = v2.a() + " is not a microsoft account";
            ChatUtility.f(v7);
        }
        return 1;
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

