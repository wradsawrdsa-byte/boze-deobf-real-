/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.ChatUtility;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fN;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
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
public class rN
extends Option {
    private HashMap n = new HashMap();
    private static final long o = 83291052453577L;
    private static final Map r = new HashMap(13);
    private static final long s;

    public rN(String string, String string2) {
        super(string, string2);
    }

    @Override
    public HashMap a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public HashMap b(Object[] objectArray) {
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
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rN.g>";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringArgumentType.word();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rN.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rN.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rN.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rN.g>"})).then(((ArgumentBuilder)rN.a(objectArray3)).then(((ArgumentBuilder)rN.a(objectArray4)).executes(commandContext -> {
            long l = o ^ 0x1FD3511CA10FL;
            long l10 = l ^ 0x719587ABA852L;
            Object[] objectArray = new Object[2];
            objectArray[1] = commandContext;
            objectArray[0] = l10;
            GameProfile gameProfile = fN.a(objectArray).getProfile();
            this.n.put(gameProfile.name().toLowerCase(Locale.ROOT), StringArgumentType.getString(commandContext, "name"));
            return 1;
        })))));
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l10;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = StringArgumentType.string();
        objectArray6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rN.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rN.a(new Object[]{((String)this.a(objectArray5)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rN.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rN.g>"})).then(((ArgumentBuilder)rN.a(objectArray6)).executes(commandContext -> {
            this.n.remove(StringArgumentType.getString(commandContext, "player").toLowerCase(Locale.ROOT));
            return 1;
        }))));
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rN.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rN.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rN.g>"})).executes(commandContext -> {
            long l = o ^ 0x12E2E0724580L;
            long l10 = l ^ 0x5A0B8E16891DL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Protected Names: " + this.n.size();
            ChatUtility.c(objectArray);
            this.n.forEach((string, string2) -> {
                long l = o ^ 0x34824EC7F975L;
                long l10 = l ^ 0x44E3A0AE337EL;
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[]{string, string2};
                objectArray[2] = " - (highlight)%s(default) - %s";
                objectArray[1] = "Media";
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
    public HashMap c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        l = o ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-2856595621283700061L, (long)l);
        try {
            if (!compoundTag.getList("Names").isPresent()) return this.n;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        ListTag listTag = compoundTag.getList("Names").get();
        this.n.clear();
        Iterator iterator = listTag.iterator();
        while (iterator.hasNext()) {
            Optional<String> optional;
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
            try {
                optional = tag.asString();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!optional.isPresent()) continue;
            String[] stringArray = tag.asString().get().split(":");
            try {
                if (stringArray.length != 2) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.n.put(stringArray[0], stringArray[1]);
        }
        return this.n;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = o ^ 0xC9E671B62D5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -7634150360228329868L;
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

