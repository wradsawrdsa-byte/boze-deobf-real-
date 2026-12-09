/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fO;
import dev.boze.client.le_;
import dev.boze.client.sY;
import dev.boze.client.sZ;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.server.packs.repository.Pack;

public class fh_
extends ek_ {
    private static final SuggestionProvider f;
    private static final SuggestionProvider g;
    private static final long h;
    private static final Map m;
    private static final long n;

    public fh_() {
        super("rpvisuals", "RPVisuals", "Link resource packs to visuals configs", new String[]{"rpv"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(fh_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fh_.c>"}).executes(commandContext -> {
            block9: {
                long l = h ^ 0x7F8F6540FB8DL;
                long l10 = l ^ 0x7DC0DAA8B9B9L;
                Collection<Pack> collection = l.getResourcePackRepository().getSelectedPacks();
                Collection<Pack> collection2 = l.getResourcePackRepository().getAvailablePacks();
                int n = eU.a();
                Object[] objectArray = new Object[3];
                objectArray[2] = l10;
                objectArray[1] = new Object[]{collection.size()};
                objectArray[0] = "Enabled packs (%d):";
                this.d(objectArray);
                int n10 = 1;
                for (Pack pack : collection) {
                    Object[] objectArray2 = new Object[]{n10++, pack.getId()};
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l10;
                    objectArray3[1] = objectArray2;
                    objectArray3[0] = " %d. (highlight)%s";
                    this.d(objectArray3);
                }
                long l11 = collection2.size() - collection.size();
                try {
                    if (l11 <= 0L) break block9;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l10;
                objectArray4[1] = new Object[]{l11};
                objectArray4[0] = "Disabled packs (%d):";
                this.d(objectArray4);
                for (Pack pack : collection2) {
                    boolean bl;
                    try {
                        bl = collection.contains(pack);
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
                        if (bl) continue;
                    }
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = l10;
                    objectArray5[1] = new Object[]{pack.getId()};
                    objectArray5[0] = " - (highlight)%s";
                    this.d(objectArray5);
                }
            }
            return 1;
        }));
        literalArgumentBuilder.then(fh_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fh_.c>"}).executes(commandContext -> {
            Map map;
            int n;
            long l;
            block8: {
                Map map2;
                block9: {
                    long l10 = h ^ 0x7888E23FC009L;
                    l = l10 ^ 0x7AC75DD7823DL;
                    map2 = sZ.a.a(new Object[0]);
                    n = eU.e();
                    try {
                        map = map2;
                        if (n != 0) break block8;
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
                        if (!map.isEmpty()) break block9;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "No resource pack -> visuals links configured";
                    this.d(objectArray);
                    return 1;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[]{map2.size()};
                objectArray[0] = "Resource Pack -> Visuals links (%d):";
                this.d(objectArray);
                map = map2;
            }
            Iterator iterator = map.entrySet().iterator();
            do {
                if (!iterator.hasNext()) return 1;
                Map.Entry entry = iterator.next();
                String string = ((String)entry.getValue()).substring(((String)entry.getValue()).lastIndexOf((int)n) + 1);
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[]{entry.getKey(), string};
                objectArray[0] = " - (highlight)%s(default) -> (highlight)%s";
                this.d(objectArray);
            } while (n == 0);
            return 1;
        }));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.string();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fh_.c>";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = fO.a(new Object[]{le_.x.z});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fh_.c>";
        literalArgumentBuilder.then(fh_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fh_.c>"}).then(fh_.a(objectArray2).suggests(f).then(fh_.a(objectArray3).executes(commandContext -> {
            String string;
            String string2;
            String string3;
            long l;
            block5: {
                int n;
                long l10;
                long l11 = l10 = h ^ 0x12148067A7L;
                long l12 = l11 ^ 0x15E4887F249L;
                l = l11 ^ 0x25DAB682593L;
                string3 = StringArgumentType.getString(commandContext, "pack");
                int n10 = eU.a();
                Object[] objectArray = new Object[2];
                objectArray[1] = "config";
                objectArray[0] = commandContext;
                string2 = fO.a(objectArray);
                string = "v2.visuals." + string2;
                try {
                    n = sY.c.contains(string);
                    if (n10 == 0) return n;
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
                    if (n != 0) break block5;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l12;
                objectArray2[1] = new Object[]{string2};
                objectArray2[0] = "Visuals config (highlight)%s(default) doesn't exist";
                this.f(objectArray2);
                return 1;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = string;
            objectArray[0] = string3;
            sZ.a.a(objectArray);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l;
            objectArray3[1] = new Object[]{string3, string2};
            objectArray3[0] = "Linked (highlight)%s(default) -> (highlight)%s";
            this.d(objectArray3);
            return 1;
        }))));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringArgumentType.string();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fh_.c>";
        literalArgumentBuilder.then(fh_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fh_.c>"}).then(fh_.a(objectArray4).suggests(g).executes(commandContext -> {
            sZ sZ2;
            String string;
            long l;
            block7: {
                block8: {
                    long l10;
                    long l11 = l10 = h ^ 0x27F98F379D11L;
                    long l12 = l11 ^ 0x26B5D33008FFL;
                    l = l11 ^ 0x25B630DFDF25L;
                    string = StringArgumentType.getString(commandContext, "pack");
                    int n = eU.a();
                    try {
                        sZ2 = sZ.a;
                        if (n == 0) break block7;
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
                        if (sZ2.a(new Object[0]).containsKey(string)) break block8;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l12;
                    objectArray[1] = new Object[]{string};
                    objectArray[0] = "No link found for (highlight)%s";
                    this.f(objectArray);
                    return 1;
                }
                sZ2 = sZ.a;
            }
            sZ2.b(new Object[]{string});
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[]{string};
            objectArray[0] = "Unlinked (highlight)%s";
            this.d(objectArray);
            return 1;
        })));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = 112156504326416L;
        m = new HashMap(13);
        long l = h ^ 0x2FEB23629DB1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -1192319717741459964L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                fh_.n = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                f = (commandContext, suggestionsBuilder) -> {
                    List<String> list = l.getResourcePackRepository().getAvailablePacks().stream().map(Pack::getId).collect(Collectors.toList());
                    return SharedSuggestionProvider.suggest(list, suggestionsBuilder);
                };
                g = (commandContext, suggestionsBuilder) -> {
                    Set<String> set = sZ.a.a(new Object[0]).keySet();
                    return SharedSuggestionProvider.suggest(set, suggestionsBuilder);
                };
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

