/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 */
package dev.boze.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dF;
import dev.boze.client.fH;
import dev.boze.client.r0;
import dev.boze.client.r8;
import dev.boze.client.sK;
import dev.boze.client.sT;
import dev.boze.client.sU;
import dev.boze.client.sY;
import dev.boze.client.tT;
import dev.boze.client.uF;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.invoke.CallSite;
import java.net.URL;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtException;
import net.minecraft.nbt.NbtIo;
import org.apache.commons.io.IOUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sQ {
    public static final File a;
    public static final File b;
    public static final File c;
    public static final File d;
    public static final File e;
    public static final File f;
    public static final File g;
    public static final File h;
    public static final File i;
    public static String j;
    public static boolean k;
    private static final long m;
    private static final Map p;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = m ^ l) ^ 0x1DA664D43D8EL;
        CallSite callSite = StringDecryptor.a("r", (long)-4824217329578823672L, (long)l);
        try {
            String string;
            File file;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            File file2 = file = new File(r0.a(objectArray2), "at");
            if (callSite != false) {
                if (!file2.exists()) return;
                file2 = file;
            }
            String string2 = string = Files.readString(file2.toPath());
            if (callSite != false) {
                if (string2.length() <= 1) return;
                string2 = string;
            }
            j = string2;
            return;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static void b(Object[] objectArray) {
        Boze.c.mkdir();
        a.mkdir();
        b.mkdir();
        c.mkdir();
        d.mkdir();
        e.mkdir();
        f.mkdir();
        g.mkdir();
        h.mkdir();
        i.mkdir();
    }

    public static void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x213AC2A1715DL;
        long l12 = l10 ^ 0x5C06DE44F9DBL;
        long l13 = l10 ^ 0x52FA773212B2L;
        long l14 = l10 ^ 0x5C06DE44F9DBL;
        long l15 = l10 ^ 0x32546D21976L;
        long l16 = l10 ^ 0x5C06DE44F9DBL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = false;
        sY.e(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l16;
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = ((r8)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-5650958431887070060L, (long)l))).a(objectArray3);
        objectArray4[2] = "accounts";
        objectArray4[1] = Boze.c;
        objectArray4[0] = l13;
        sQ.e(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l12;
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = ((tT)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-5689111967811452476L, (long)l))).a(objectArray5);
        objectArray6[2] = "macros";
        objectArray6[1] = Boze.c;
        objectArray6[0] = l13;
        sQ.e(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l14;
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = ((uF)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-5680882408455575098L, (long)l))).a(objectArray7);
        objectArray8[2] = "proxies";
        objectArray8[1] = Boze.c;
        objectArray8[0] = l13;
        sQ.e(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l15;
        Object[] objectArray10 = new Object[4];
        objectArray10[3] = sU.a.b(objectArray9);
        objectArray10[2] = "local-storage";
        objectArray10[1] = Boze.c;
        objectArray10[0] = l13;
        sQ.e(objectArray10);
    }

    public static void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x17BD56AA77A6L;
        long l12 = l10 ^ 0x1AD093C8A497L;
        long l13 = l10 ^ 0x30A58011BFD3L;
        long l14 = l10 ^ 0x633CE836034AL;
        long l15 = l10 ^ 0x4021F181BCA6L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l13;
        objectArray2[1] = "accounts";
        objectArray2[0] = Boze.c;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l12;
        objectArray3[0] = sQ.a(objectArray2);
        ((r8)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)2058102367340249480L, (long)l))).a(objectArray3);
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l13;
        objectArray4[1] = "macros";
        objectArray4[0] = Boze.c;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l14;
        objectArray5[0] = sQ.a(objectArray4);
        ((tT)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)2022165450217450712L, (long)l))).a(objectArray5);
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l13;
        objectArray6[1] = "proxies";
        objectArray6[0] = Boze.c;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = sQ.a(objectArray6);
        objectArray7[0] = l11;
        ((uF)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)2032646812809479386L, (long)l))).a(objectArray7);
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = l13;
        objectArray8[1] = "local-storage";
        objectArray8[0] = Boze.c;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = sQ.a(objectArray8);
        objectArray9[0] = l15;
        sU.a.a(objectArray9);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void e(Object[] objectArray) {
        FileWriter fileWriter;
        long l = (Long)objectArray[0];
        File file = (File)objectArray[1];
        String string = (String)objectArray[2];
        JsonObject jsonObject = (JsonObject)objectArray[3];
        l = m ^ l;
        try {
            if (jsonObject == null) {
                return;
            }
        }
        catch (IOException iOException) {
            throw StringDecryptor.a("r", (Object)iOException, (long)-7192129933484971753L, (long)l);
        }
        GsonBuilder gsonBuilder = new GsonBuilder();
        Gson gson = gsonBuilder.setPrettyPrinting().create();
        try {
            fileWriter = new FileWriter(new File(file, string + ".json"));
        }
        catch (IOException iOException) {
            return;
        }
        try {
            JsonParser jsonParser = new JsonParser();
            JsonElement jsonElement = jsonParser.parse(jsonObject.toString());
            String string2 = gson.toJson(jsonElement);
            fileWriter.write(string2);
        }
        catch (IOException iOException) {
        }
        finally {
            try {
                fileWriter.flush();
                fileWriter.close();
            }
            catch (IOException iOException) {}
        }
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void f(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        CompoundTag compoundTag = (CompoundTag)objectArray[2];
        dF dF2 = (dF)((Object)objectArray[3]);
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x21108AD3EF2FL;
        long l12 = l10 ^ 0x75CB12C585E0L;
        long l13 = l10 ^ 0x545A8C6DE10BL;
        long l14 = l10 ^ 0x3B09B04788CFL;
        CallSite callSite = StringDecryptor.a("r", (long)-6998623297410133029L, (long)l);
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l11;
            objectArray2[0] = string;
            if (sT.a.b(objectArray2)) {
                return;
            }
        }
        catch (IOException iOException) {
            throw StringDecryptor.a("r", (Object)iOException, (long)-7069756989668153148L, (long)l);
        }
        try {
            block19: {
                dF dF3;
                dF dF4;
                block17: {
                    block18: {
                        block15: {
                            URL uRL = new URL("https://config.boze.dev/upload_" + dF2.name().toLowerCase(Locale.ROOT));
                            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)((Object)StringDecryptor.a("\u00fd", (Object)uRL, (long)-7176507478500658920L, (long)l));
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (Object)"POST", (long)-7166745423955170562L, (long)l);
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (boolean)true, (long)-7100822213954758816L, (long)l);
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (boolean)false, (long)-6931698031976189857L, (long)l);
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (Object)"Content-Type", (Object)"application/octet-stream", (long)-7264638828130671934L, (long)l);
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (Object)"User-Agent", (Object)"Boze", (long)-7264638828130671934L, (long)l);
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (Object)"Token", (Object)j, (long)-7264638828130671934L, (long)l);
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (Object)"Name", (Object)string, (long)-7264638828130671934L, (long)l);
                            CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (long)-7018596606811719877L, (long)l);
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = l13;
                            objectArray3[1] = compoundTag;
                            objectArray3[0] = string;
                            ((OutputStream)((Object)callSite2)).write(sQ.a(objectArray3));
                            ((OutputStream)((Object)callSite2)).flush();
                            ((OutputStream)((Object)callSite2)).close();
                            CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (long)-7165769227833308275L, (long)l);
                            if (callSite == false) break block15;
                            {
                                if (true) { // pseudo catch (IOException iOException)
                                    throw StringDecryptor.a("r", (Object)iOException, (long)-7069756989668153148L, (long)l);
                                }
                            }
                            try {
                                if (callSite3 != 200) {
                                    Boze.a.warn("Unable to save " + string + ", this might result in some settings being reset/reverted");
                                }
                            }
                            catch (IOException iOException) {
                                throw StringDecryptor.a("r", (Object)iOException, (long)-7069756989668153148L, (long)l);
                            }
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (long)-7143212985800039566L, (long)l);
                        }
                        try {
                            dF4 = dF2;
                            dF3 = dF.PROFILE;
                            if (callSite == false) break block17;
                            if (dF4 != dF3) break block18;
                            break block19;
                        }
                        catch (IOException iOException) {
                            throw StringDecryptor.a("r", (Object)iOException, (long)-7069756989668153148L, (long)l);
                        }
                    }
                    dF4 = dF2;
                    dF3 = dF.CONFIG;
                }
                try {
                    if (dF4 == dF3) {
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = string;
                        objectArray4[0] = l12;
                        fH.a(objectArray4);
                    }
                }
                catch (IOException iOException) {
                    throw StringDecryptor.a("r", (Object)iOException, (long)-7069756989668153148L, (long)l);
                }
            }
            Boze.a.info("Saved " + string + " to " + dF2.name().toLowerCase(Locale.ROOT) + "s");
            return;
        }
        catch (IOException iOException) {
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l14;
            objectArray5[0] = iOException;
            sK.a(objectArray5);
            Boze.a.warn("Error saving " + string + ", this might result in some settings being reset/reverted");
        }
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        dF dF2 = (dF)((Object)objectArray[2]);
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x581EEC69361EL;
        long l12 = l10 ^ 0x37568849D11AL;
        CallSite callSite = StringDecryptor.a("r", (long)-4104211444204647922L, (long)l);
        try {
            block16: {
                dF dF3;
                dF dF4;
                block14: {
                    block15: {
                        block12: {
                            URL uRL = new URL("https://config.boze.dev/delete_" + dF2.name().toLowerCase(Locale.ROOT));
                            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)((Object)StringDecryptor.a("\u00fd", (Object)uRL, (long)-4201049041590097715L, (long)l));
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (Object)"POST", (long)-4224491498933013717L, (long)l);
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (boolean)true, (long)-4277923155096875339L, (long)l);
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (boolean)false, (long)-4172403624036095606L, (long)l);
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (Object)"User-Agent", (Object)"Boze", (long)-4396677453707429097L, (long)l);
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (Object)"Token", (Object)j, (long)-4396677453707429097L, (long)l);
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (Object)"Name", (Object)string, (long)-4396677453707429097L, (long)l);
                            CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (long)-4225750267425172904L, (long)l);
                            if (callSite == false) break block12;
                            {
                                if (true) { // pseudo catch (IOException iOException)
                                    throw StringDecryptor.a("r", (Object)iOException, (long)-4308219543648407279L, (long)l);
                                }
                            }
                            try {
                                if (callSite2 != 200) {
                                    Boze.a.warn("Unable to delete " + string);
                                }
                            }
                            catch (IOException iOException) {
                                throw StringDecryptor.a("r", (Object)iOException, (long)-4308219543648407279L, (long)l);
                            }
                            StringDecryptor.a("\u00fd", (Object)httpsURLConnection, (long)-4248238060503811417L, (long)l);
                        }
                        try {
                            dF4 = dF2;
                            dF3 = dF.PROFILE;
                            if (callSite == false) break block14;
                            if (dF4 != dF3) break block15;
                            break block16;
                        }
                        catch (IOException iOException) {
                            throw StringDecryptor.a("r", (Object)iOException, (long)-4308219543648407279L, (long)l);
                        }
                    }
                    dF4 = dF2;
                    dF3 = dF.CONFIG;
                }
                try {
                    if (dF4 == dF3) {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = string;
                        objectArray2[0] = l11;
                        fH.b(objectArray2);
                    }
                }
                catch (IOException iOException) {
                    throw StringDecryptor.a("r", (Object)iOException, (long)-4308219543648407279L, (long)l);
                }
            }
            Boze.a.info("Deleted " + string + " from " + dF2.name().toLowerCase(Locale.ROOT) + "s");
            return;
        }
        catch (IOException iOException) {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l12;
            objectArray3[0] = iOException;
            sK.a(objectArray3);
            Boze.a.warn("Error deleting " + string);
        }
    }

    public static void e() {
        long l = m ^ 0x217FE597539L;
        long l10 = l ^ 0x43A838705AC0L;
        try {
            URL uRL = new URL("https://boze.dev/api/discordlinked");
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)uRL.openConnection();
            httpsURLConnection.setRequestMethod("GET");
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setRequestProperty("User-Agent", "Boze");
            httpsURLConnection.setRequestProperty("Token", j);
            String string = IOUtils.toString((InputStream)httpsURLConnection.getInputStream());
            httpsURLConnection.disconnect();
            k = string.contains("true");
        }
        catch (IOException iOException) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = iOException;
            sK.a(objectArray);
        }
    }

    static {
        m = 24372318126058L;
        long l = m ^ 0x1CF321A283D0L;
        p = new HashMap(13);
        sQ.b((boolean)false);
        a = new File(Boze.c, "fonts");
        b = new File(Boze.c, "images");
        c = new File(Boze.c, "spammer");
        d = new File(Boze.c, "sounds");
        e = new File(Boze.c, "kits");
        f = new File(Boze.c, "capes");
        g = new File(Boze.c, "addons");
        h = new File(Boze.c, "news");
        i = new File(Boze.c, "maps");
        j = "";
        k = false;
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

