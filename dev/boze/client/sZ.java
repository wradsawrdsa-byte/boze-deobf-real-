/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.gr_;
import dev.boze.client.le_;
import dev.boze.client.sQ;
import dev.boze.client.sY;
import java.lang.invoke.CallSite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sZ
implements MinecraftAccess {
    public static final sZ a;
    private final Map b = new LinkedHashMap();
    private List c = null;
    private static final long d;
    private static final Map g;

    public void a(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string2 = (String)objectArray[1];
        this.b.put(string, string2);
    }

    public void b(Object[] objectArray) {
        String string = (String)objectArray[0];
        this.b.remove(string);
    }

    // removed duplicate method

    @EventHandler
    private void a(gr_ gr_2) {
        boolean bl;
        String string;
        long l;
        long l10;
        long l11;
        block18: {
            block19: {
                String string2;
                boolean bl2;
                block16: {
                    block17: {
                        boolean bl3;
                        List<String> list;
                        long l12;
                        block14: {
                            block15: {
                                PackRepository packRepository;
                                block12: {
                                    block13: {
                                        long l13;
                                        long l14 = l13 = d ^ 0x67649F9287F1L;
                                        l12 = l14 ^ 0x40A9F6A45704L;
                                        l11 = l14 ^ 0x799C48841E70L;
                                        l10 = l14 ^ 0xFDC0DF96FA6L;
                                        l = l14 ^ 0x32D969E8C1DCL;
                                        bl2 = sQ.b();
                                        try {
                                            packRepository = sZ.l.getResourcePackRepository();
                                            if (bl2) break block12;
                                            if (packRepository != null) break block13;
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
                                        return;
                                    }
                                    packRepository = sZ.l.getResourcePackRepository();
                                }
                                list = packRepository.getSelectedPacks().stream().map(Pack::getId).toList();
                                try {
                                    bl3 = list.equals(this.c);
                                    if (bl2) break block14;
                                    if (!bl3) break block15;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                return;
                            }
                            try {
                                this.c = list;
                                bl3 = this.b.isEmpty();
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                        }
                        if (bl3) {
                            return;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l12;
                        objectArray[0] = list;
                        string = this.a(objectArray);
                        try {
                            string2 = string;
                            if (bl2) break block16;
                            if (string2 != null) break block17;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        return;
                    }
                    string2 = le_.x.z.b(new Object[0]);
                }
                String string3 = string2;
                try {
                    bl = string.equals(string3);
                    if (bl2) break block18;
                    if (!bl) break block19;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            bl = sY.c.contains(string);
        }
        if (!bl) {
            String string4 = string.substring(string.lastIndexOf(46) + 1);
            Object[] objectArray = new Object[4];
            objectArray[3] = new Object[]{string4};
            objectArray[2] = "Visuals config (highlight)%s(default) not found, skipping auto-switch";
            objectArray[1] = "RPVisuals";
            objectArray[0] = l10;
            ChatUtility.g(objectArray);
            return;
        }
        String string5 = string.substring(string.lastIndexOf(46) + 1);
        Object[] objectArray = new Object[4];
        objectArray[3] = new Object[]{string5};
        objectArray[2] = "Auto-switching visuals config to (highlight)%s";
        objectArray[1] = "RPVisuals";
        objectArray[0] = l;
        ChatUtility.d(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = string;
        objectArray2[1] = le_.x.z;
        objectArray2[0] = l11;
        sY.b(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        JsonObject jsonObject = (JsonObject)objectArray[1];
        int n10 = (Integer)objectArray[2];
        int n11 = (Integer)objectArray[3];
        long l = ((long)n << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ d;
        CallSite callSite = StringDecryptor.a("r", (long)-1004731249761094567L, (long)l);
        this.b.clear();
        CallSite callSite2 = callSite;
        if (jsonObject == null) {
            return;
        }
        Iterator<Map.Entry<String, JsonElement>> iterator = jsonObject.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, JsonElement> entry = iterator.next();
            try {
                if (!entry.getValue().isJsonPrimitive()) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.b.put(entry.getKey(), entry.getValue().getAsString());
        }
        return;
    }

    static {
        d = 121069449749231L;
        g = new HashMap(13);
        a = new sZ();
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

