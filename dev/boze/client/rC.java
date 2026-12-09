/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.ChatUtility;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fI;
import dev.boze.client.fN;
import dev.boze.client.uT;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rC
extends Option {
    private ArrayList n;
    private static final long o = 87479005477289L;
    private static final Map r = new HashMap(13);
    private static final long s;

    public rC(String string, ArrayList arrayList, String string2) {
        super(string, string2);
        this.n = arrayList;
    }

    @Override
    public ArrayList a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public ArrayList b(Object[] objectArray) {
        this.n.clear();
        return this.n;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l10 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = fN.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rC.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rC.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rC.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rC.g>"})).then(((ArgumentBuilder)rC.a(objectArray3)).executes(rC::lambda$build$0))));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = fI.a(new Object[0]);
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rC.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rC.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rC.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rC.g>"})).then(((ArgumentBuilder)rC.a(objectArray5)).executes(rC::lambda$build$1))));
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rC.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rC.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rC.g>"})).executes(commandContext -> {
            long l = o ^ 0x45281956960L;
            long l10 = l ^ 0x48F49162729DL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Friends: " + ((ArrayList)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-7727884819267812051L, (long)l))).size();
            ChatUtility.c(objectArray);
            ((ArrayList)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-7727884819267812051L, (long)l))).forEach(uT2 -> {
                long l = o ^ 0x5AEA5D4E5DD0L;
                long l10 = l ^ 0x2EC4CDB440BBL;
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[]{uT2.a()};
                objectArray[2] = " - (highlight)%s";
                objectArray[1] = "Friends";
                objectArray[0] = l10;
                ChatUtility.d(objectArray);
            });
            return 1;
        })));
        return true;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ArrayList c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        l = o ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)8654697991710162374L, (long)l);
        try {
            if (!compoundTag.getList("Friends").isPresent()) return this.n;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        ListTag listTag = compoundTag.getList("Friends").get();
        this.n.clear();
        Iterator iterator = listTag.iterator();
        while (iterator.hasNext()) {
            int n;
            Tag tag = (Tag)iterator.next();
            try {
                n = this.n.size();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (n >= (int)s) {
                return this.n;
            }
            if (!(tag instanceof StringTag)) continue;
            tag.asString().ifPresent(string -> this.n.add(new uT((String)string)));
        }
        return this.n;
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$1(CommandContext var0) {
        v0 = var1_1 = rC.o ^ 129660802943289L;
        var3_2 = v0 ^ 87000854374231L;
        var5_3 = v0 ^ 1939494655058L;
        var7_4 = Option.g();
        try {
            block9: {
                v1 = new Object[2];
                v1[1] = "player";
                v1[0] = var0;
                var8_5 = fI.a(v1);
                if (var7_4) break block9;
                {
                    if (true) { // pseudo catch (Exception v2)
                        throw rC.a((Exception)v2);
                    }
                    // pseudo: try [egrp 2[TRYBLOCK] [6 : 62->151)] {
lbl21:
                    // 1 sources

                    if (StringDecryptor.a("r", (Object)new Object[]{var8_5}, (long)3903712913175444822L, (long)var1_1) != false) {
                        v3 = new Object[4];
                        v3[3] = new Object[]{var8_5.a()};
                        v3[2] = "Unfriended (highlight)%s";
                        v3[1] = "Friends";
                        v3[0] = var5_3;
                        ChatUtility.d(v3);
                    }
                    // pseudo: GOTO lbl39
                }
lbl31:
                // 1 sources

                if (true) { // pseudo catch (Exception v4)
                    throw rC.a((Exception)v4);
                }
            }
            try {
                if (var7_4 == false) return 1;
lbl39:
                // 2 sources

                v5 = new Object[3];
                v5[2] = new Object[0];
                v5[1] = var3_2;
                v5[0] = "That person is already unfriended.";
                ChatUtility.h(v5);
                return 1;
            }
            catch (Exception v6) {
                throw rC.a((Exception)v6);
            }
        }
        catch (Exception var8_6) {
            v7 = new Object[3];
            v7[2] = new Object[0];
            v7[1] = var3_2;
            v7[0] = "That person is already unfriended.";
            ChatUtility.h(v7);
        }
        return 1;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$0(CommandContext var0) {
        v0 = var1_1 = rC.o ^ 84018359076572L;
        var3_2 = v0 ^ 101400905518562L;
        var5_3 = v0 ^ 130461668894898L;
        var7_4 = v0 ^ 42209400740065L;
        var9_5 = v0 ^ 61867335130039L;
        var11_6 = Option.h();
        try {
            block9: {
                v1 = new Object[2];
                v1[1] = var0;
                v1[0] = var7_4;
                var12_7 = fN.a(v1).getProfile();
                var13_9 = new uT(var12_7.name());
                if (!var11_6) break block9;
                {
                    if (true) { // pseudo catch (Exception v2)
                        throw rC.a((Exception)v2);
                    }
                    // pseudo: try [egrp 2[TRYBLOCK] [6 : 96->195)] {
lbl25:
                    // 1 sources

                    v3 = new Object[2];
                    v3[1] = var3_2;
                    v3[0] = var13_9;
                    if (StringDecryptor.a("r", (Object)v3, (long)8761491357637796728L, (long)var1_1) != false) {
                        v4 = new Object[4];
                        v4[3] = new Object[]{var13_9.a()};
                        v4[2] = "Friended (highlight)%s";
                        v4[1] = "Friends";
                        v4[0] = var9_5;
                        ChatUtility.d(v4);
                    }
                    // pseudo: GOTO lbl47
                }
lbl39:
                // 1 sources

                if (true) { // pseudo catch (Exception v5)
                    throw rC.a((Exception)v5);
                }
            }
            try {
                if (var11_6 != false) return 1;
lbl47:
                // 2 sources

                v6 = new Object[3];
                v6[2] = new Object[0];
                v6[1] = var5_3;
                v6[0] = "That person is already friended.";
                ChatUtility.h(v6);
                return 1;
            }
            catch (Exception v7) {
                throw rC.a((Exception)v7);
            }
        }
        catch (Exception var12_8) {
            v8 = new Object[3];
            v8[2] = new Object[0];
            v8[1] = var5_3;
            v8[0] = "Error friending player";
            ChatUtility.h(v8);
        }
        return 1;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = o ^ 0x7342A5915D91L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 4764855001878169610L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                s = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

