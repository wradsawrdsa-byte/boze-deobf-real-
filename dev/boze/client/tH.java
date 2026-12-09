/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.StringDecryptor;
import dev.boze.client.tG;
import dev.boze.client.wa_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class tH {
    public static final tH a;
    private final Map b = new ConcurrentHashMap();
    private final Set c = ConcurrentHashMap.newKeySet();
    private final Set d = ConcurrentHashMap.newKeySet();
    private volatile long e = 0L;
    private static final long f;
    private static final Map i;
    private static final long m;

    private tH() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = f ^ l) ^ 0x6B924A214B53L;
        CallSite callSite = StringDecryptor.a("r", (long)-2241267187230459418L, (long)l);
        if (!tG.a.b(new Object[0])) {
            return;
        }
        ClientPacketListener clientPacketListener = Minecraft.getInstance().getConnection();
        if (clientPacketListener == null) {
            this.b.clear();
            this.c.clear();
            this.d.clear();
            return;
        }
        ConcurrentHashMap.KeySetView keySetView = ConcurrentHashMap.newKeySet();
        for (PlayerInfo playerInfo : clientPacketListener.getOnlinePlayers()) {
            try {
                if (playerInfo.getProfile() == null) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            keySetView.add(playerInfo.getProfile().id().toString());
        }
        this.b.keySet().retainAll(keySetView);
        this.c.retainAll(keySetView);
        this.d.retainAll(keySetView);
        Iterator<PlayerInfo> iterator = keySetView.iterator();
        while (true) {
            boolean bl;
            if (!iterator.hasNext()) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                this.b(objectArray2);
                return;
            }
            String string = (String)((Object)iterator.next());
            try {
                bl = this.c.contains(string);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (bl) continue;
            this.d.add(string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        long l;
        block18: {
            block17: {
                long l10 = (Long)objectArray[0];
                l = (l10 = f ^ l10) ^ 0x42E9FBCAB628L;
                CallSite callSite = StringDecryptor.a("r", (long)-9187490074028746372L, (long)l10);
                try {
                    if (this.d.isEmpty()) break block17;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (System.currentTimeMillis() - this.e >= m) break block18;
            }
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>(200);
        for (String string : this.d) {
            arrayList.add(string);
            try {
                if (arrayList.size() < 200) continue;
                break;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = arrayList;
        objectArray2[0] = l;
        if (!tG.a.a(objectArray2)) {
            return;
        }
        this.e = System.currentTimeMillis();
        this.d.removeAll(arrayList);
        this.c.addAll(arrayList);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void c(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        JsonObject jsonObject;
        block12: {
            jsonObject = (JsonObject)objectArray[0];
            long l12 = (Long)objectArray[1];
            long l13 = l12 = f ^ l12;
            l11 = l13 ^ 0x2EE9815A1E9EL;
            l10 = l13 ^ 0x3AA39BB168A4L;
            l = l13 ^ 0x167CDBD08401L;
            CallSite callSite = StringDecryptor.a("r", (long)-4739947674802657477L, (long)l12);
            JsonObject jsonObject2 = jsonObject;
            String string = "entries";
            if (jsonObject2.has(string)) break block12;
            return;
        }
        for (JsonElement jsonElement : jsonObject.getAsJsonArray("entries")) {
            JsonObject jsonObject3 = jsonElement.getAsJsonObject();
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = "uuid";
            objectArray2[1] = jsonObject3;
            objectArray2[0] = l10;
            String string = tH.d(objectArray2);
            String string2 = string;
            if (string2 == null) {
                continue;
            }
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = "ircUsername";
            objectArray3[1] = jsonObject3;
            objectArray3[0] = l10;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l;
            objectArray4[0] = jsonObject3;
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = "anonymous";
            objectArray5[1] = jsonObject3;
            objectArray5[0] = l11;
            this.b.put(string, new wa_(tH.d(objectArray3), tH.c(objectArray4), tH.c(objectArray5)));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        String string;
        String string2;
        long l;
        long l10;
        JsonObject jsonObject;
        block17: {
            boolean bl;
            boolean bl2;
            jsonObject = (JsonObject)objectArray[0];
            long l11 = (Long)objectArray[1];
            long l12 = l11 = f ^ l11;
            l10 = l12 ^ 0x7F2C04788711L;
            long l13 = l12 ^ 0x6B661E93F12BL;
            l = l12 ^ 0x47B95EF21D8EL;
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = "uuid";
            objectArray2[1] = jsonObject;
            objectArray2[0] = l13;
            string2 = tH.d(objectArray2);
            CallSite callSite = StringDecryptor.a("r", (long)2861759895576805044L, (long)l11);
            if (string2 == null) return;
            try {
                bl2 = this.c.contains(string2);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl2) {
                return;
            }
            boolean bl3 = bl = jsonObject.has("online") && jsonObject.get("online").getAsBoolean();
            if (!bl) {
                this.b.remove(string2);
                return;
            }
            wa_ wa_2 = (wa_)this.b.get(string2);
            string = wa_2 != null ? wa_2.bL() : null;
            try {
                if (string != null) break block17;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.c.remove(string2);
            return;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = jsonObject;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = "anonymous";
        objectArray4[1] = jsonObject;
        objectArray4[0] = l10;
        this.b.put(string2, new wa_(string, tH.c(objectArray3), tH.c(objectArray4)));
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public void e(Object[] objectArray) {
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e = 0L;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        f = 134934858836937L;
        i = new HashMap(13);
        long l = f ^ 0x3E4D5DAC17FBL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -4546756380605766739L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                m = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new tH();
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

