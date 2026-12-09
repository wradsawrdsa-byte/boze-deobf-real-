/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.platform.NativeImage;
import dev.boze.api.utility.cape.CapeLoadResult;
import dev.boze.api.utility.cape.CapeSource;
import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.k9;
import dev.boze.client.sQ;
import dev.boze.client.tH;
import dev.boze.client.tL;
import dev.boze.client.ub_;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class tF {
    private static final Pattern a;
    private static final Map b;
    private static final Set c;
    private static final Set d;
    public static final Map e;
    public static final List f;
    private static final Map g;
    private static final Map h;
    private static final Set i;
    private static final Queue j;
    private static final Queue k;
    private static ScheduledExecutorService l;
    private static final long n;
    private static final Map q;

    public static void a(Object[] objectArray) {
        ScheduledExecutorService scheduledExecutorService;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = n ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-7288959929658784805L, (long)l);
                try {
                    scheduledExecutorService = tF.l;
                    if (callSite == null) break block2;
                    if (scheduledExecutorService == null) break block3;
                }
                catch (MatchException matchException) {
                    throw StringDecryptor.a("r", (Object)matchException, (long)-7449160994683705472L, (long)l);
                }
                return;
            }
            l = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryBuilder().setDaemon(true).setNameFormat("<UNRESOLVED_ZKM_STRING:dev/boze/client/tF.a>").build());
            l.scheduleAtFixedRate(tF::g, 0L, 0L, TimeUnit.SECONDS);
            scheduledExecutorService = l;
        }
        scheduledExecutorService.scheduleAtFixedRate(tF::f, 0L, 0L, TimeUnit.SECONDS);
    }

    public static void b(Object[] objectArray) {
        block4: {
            Runnable runnable;
            long l = (Long)objectArray[0];
            long l10 = (l = n ^ l) ^ 0x18A20B06D7E3L;
            CallSite callSite = StringDecryptor.a("r", (long)646579183982694906L, (long)l);
            while ((runnable = (Runnable)k.poll()) != null) {
                try {
                    runnable.run();
                    if (callSite != null) {
                        continue;
                    }
                    break block4;
                }
                catch (MatchException matchException) {
                    throw StringDecryptor.a("r", (Object)matchException, (long)774115892374812065L, (long)l);
                }
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            tF.e(objectArray2);
        }
    }

    public static boolean a() {
        long l = n ^ 0x1B277EE5AB56L;
        return k9.x.m(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        boolean bl;
        String string;
        PlayerInfo playerInfo;
        ClientPacketListener clientPacketListener;
        long l;
        String string2;
        block28: {
            ClientPacketListener clientPacketListener2;
            string2 = (String)objectArray[0];
            l = (Long)objectArray[1];
            l = n ^ l;
            clientPacketListener = Minecraft.getInstance().getConnection();
            CallSite callSite = StringDecryptor.a("r", (long)-8672121313308123483L, (long)l);
            try {
                clientPacketListener2 = clientPacketListener;
            }
            catch (MatchException matchException) {
                try {
                    throw StringDecryptor.a("r", (Object)matchException, (long)-8799675754395485442L, (long)l);
                }
                catch (MatchException matchException2) {
                    throw StringDecryptor.a("r", (Object)matchException2, (long)-8799675754395485442L, (long)l);
                }
            }
            {
                if (clientPacketListener2 != null) break block28;
                return false;
            }
        }
        Iterator<PlayerInfo> iterator = clientPacketListener.getOnlinePlayers().iterator();
        while (iterator.hasNext()) {
            String string3;
            GameProfile gameProfile;
            playerInfo = iterator.next();
            try {
                gameProfile = playerInfo.getProfile();
            }
            catch (MatchException matchException) {
                try {
                    throw StringDecryptor.a("r", (Object)matchException, (long)-8799675754395485442L, (long)l);
                }
                catch (MatchException matchException3) {
                    throw StringDecryptor.a("r", (Object)matchException3, (long)-8799675754395485442L, (long)l);
                }
            }
            {
                if (gameProfile == null) continue;
            }
            try {
                string3 = playerInfo.getProfile().name();
            }
            catch (MatchException matchException) {
                try {
                    throw StringDecryptor.a("r", (Object)matchException, (long)-8799675754395485442L, (long)l);
                }
                catch (MatchException matchException4) {
                    throw StringDecryptor.a("r", (Object)matchException4, (long)-8799675754395485442L, (long)l);
                }
            }
            {
                if (string3 == null) continue;
            }
            if (!playerInfo.getProfile().name().equalsIgnoreCase(string2)) {
                continue;
            }
            break block29;
        }
        return false;
        {
            block29: {
                if (true) { // pseudo catch (MatchException matchException)
                    throw StringDecryptor.a("r", (Object)matchException, (long)-8799675754395485442L, (long)l);
                }
            }
            string = playerInfo.getProfile().id().toString();
        }
        if (true) { // pseudo catch (MatchException matchException)
            throw StringDecryptor.a("r", (Object)matchException, (long)-8799675754395485442L, (long)l);
        }
        String string4 = string;
        try {
            bl = g.containsKey(string4);
        }
        catch (MatchException matchException) {
            try {
                throw StringDecryptor.a("r", (Object)matchException, (long)-8799675754395485442L, (long)l);
            }
            catch (MatchException matchException5) {
                throw StringDecryptor.a("r", (Object)matchException5, (long)-8799675754395485442L, (long)l);
            }
        }
        {
            if (!bl) return false;
        }
        try {
            if (tH.a.a(new Object[]{string4})) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw StringDecryptor.a("r", (Object)matchException, (long)-8799675754395485442L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void d(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        long var10_12 = 0L;
        Object var10_13 = null;
        Object var12_14 = null;
        long var1_1 = 0L;
        Object var3_3 = null;
        String var4_2 = null;
        Object var5_5 = null;
        Object var6_4 = null;
        Object var7_6 = null;
        Object var8_7 = null;
        Object var8_8 = null;
        Object var9_10 = null;
        Object var9_9 = null;
        var1_1 = (Long)var0[0];
        var4_2 = (String)var0[1];
        var3_3 = (File)var0[2];
        var1_1 = tF.n ^ var1_1;
        var6_4 = (HttpsURLConnection)StringDecryptor.a("\u00fd", (Object)new URL(var4_2), (Object)Minecraft.getInstance().getProxy(), (long)-1392340428399775570L, (long)var1_1);
        var5_5 = StringDecryptor.a("r", (long)-1235571117542688807L, (long)var1_1);
        try {
            StringDecryptor.a("\u00fd", (Object)var6_4, (Object)"User-Agent", (Object)"Mozilla/4.0", (long)-1405333352479297495L, (long)var1_1);
            StringDecryptor.a("\u00fd", (Object)var6_4, (long)-1352389055054539673L, (long)var1_1);
            if (StringDecryptor.a("\u00fd", (Object)var6_4, (long)-1280296542972839624L, (long)var1_1) != 200) {
                throw new Exception("HTTP " + (int)StringDecryptor.a("\u00fd", (Object)var6_4, (long)-1280296542972839624L, (long)var1_1));
            }
        }
        catch (Throwable v0) {
            throw StringDecryptor.a("r", (Object)v0, (long)-1396832184036371582L, (long)var1_1);
        }
        var7_6 = new BufferedInputStream((InputStream)StringDecryptor.a("\u00fd", (Object)var6_4, (long)-1347442323921361008L, (long)var1_1));
        var8_7 = new FileOutputStream(var3_3);
        {
            if (true) { // pseudo catch (Throwable var8_8)
                throw var8_8;
            }
        }
        var9_9 = new byte[4096];
        var10_12 = 0L;
        while ((var12_14 = var7_6.read(var9_9)) != -1) {
            var10_12 += (long)var12_14;
        }
        // pseudo: GOTO lbl45
        {
            try {
                if (var5_5 == null) return;
            }
            catch (Throwable v1) {
                throw StringDecryptor.a("r", (Object)v1, (long)-1396832184036371582L, (long)var1_1);
            }
            {
                if (true) { // pseudo catch (Throwable v2)
                    throw StringDecryptor.a("r", (Object)v2, (long)-1396832184036371582L, (long)var1_1);
                }
            }
            try {
                if (var10_12 > 0x100000L) {
                    throw new Exception("Cape too large");
                }
                // pseudo: GOTO lbl43
            }
            catch (Throwable v3) {
                throw StringDecryptor.a("r", (Object)v3, (long)-1396832184036371582L, (long)var1_1);
lbl43:
                // 1 sources

                var8_7.write(var9_9, 0, var12_14);
                continue;
lbl45:
                // 1 sources

                // pseudo: try [egrp 7[TRYBLOCK] [19 : 292->322)] {
lbl46:
                // 1 sources

                var8_7.close();
                return;
                if (true) { // pseudo catch (Throwable var9_10)
                    try {
                        var8_7.close();
                        throw var9_10;
                    }
                    catch (Throwable var10_13) {
                        var9_10.addSuppressed(var10_13);
                    }
                    throw var9_10;
                    break;
                }
            }
        }
lbl56:
        // 1 sources

        if (true) { // pseudo finally
            var7_6.close();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void e(Object[] objectArray) {
        ClientPacketListener clientPacketListener;
        long l;
        block23: {
            l = (Long)objectArray[0];
            l = n ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)831805007350878856L, (long)l);
            try {
                if (!tF.a()) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw StringDecryptor.a("r", (Object)matchException, (long)705939403423692499L, (long)l);
            }
            clientPacketListener = Minecraft.getInstance().getConnection();
            try {
                try {
                    if (clientPacketListener != null) break block23;
                }
                catch (MatchException matchException) {
                    throw StringDecryptor.a("r", (Object)matchException, (long)705939403423692499L, (long)l);
                }
                g.clear();
                i.clear();
                j.clear();
                return;
            }
            catch (MatchException matchException) {
                throw StringDecryptor.a("r", (Object)matchException, (long)705939403423692499L, (long)l);
            }
        }
        HashSet<String> hashSet = new HashSet<String>();
        for (PlayerInfo playerInfo : clientPacketListener.getOnlinePlayers()) {
            GameProfile gameProfile;
            try {
                gameProfile = playerInfo.getProfile();
            }
            catch (MatchException matchException) {
                try {
                    throw StringDecryptor.a("r", (Object)matchException, (long)705939403423692499L, (long)l);
                }
                catch (MatchException matchException2) {
                    throw StringDecryptor.a("r", (Object)matchException2, (long)705939403423692499L, (long)l);
                }
            }
            {
                if (gameProfile == null) continue;
            }
            hashSet.add(playerInfo.getProfile().id().toString());
        }
        g.keySet().retainAll(hashSet);
        i.retainAll(hashSet);
        Iterator<PlayerInfo> iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            boolean bl;
            String string = (String)((Object)iterator.next());
            try {
                bl = tH.a.a(new Object[]{string});
            }
            catch (MatchException matchException) {
                try {
                    throw StringDecryptor.a("r", (Object)matchException, (long)705939403423692499L, (long)l);
                }
                catch (MatchException matchException3) {
                    throw StringDecryptor.a("r", (Object)matchException3, (long)705939403423692499L, (long)l);
                }
            }
            {
                if (bl) continue;
            }
            try {
                try {
                    if (!i.add(string)) continue;
                }
                catch (MatchException matchException) {
                    throw StringDecryptor.a("r", (Object)matchException, (long)705939403423692499L, (long)l);
                }
                j.add(string);
            }
            catch (MatchException matchException) {
                throw StringDecryptor.a("r", (Object)matchException, (long)705939403423692499L, (long)l);
            }
        }
    }

    /*
     * Exception decompiling
     */
    private static void f() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[TRYBLOCK]], but top level block is 33[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void f(Object[] objectArray) {
        boolean bl;
        String string;
        String string2;
        block19: {
            CallSite callSite;
            long l;
            block18: {
                block17: {
                    l = (Long)objectArray[0];
                    string2 = (String)objectArray[1];
                    l = n ^ l;
                    string = "legacy/" + string2;
                    callSite = StringDecryptor.a("r", (long)8576643962832563717L, (long)l);
                    try {
                        if (string2 == null) return;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw StringDecryptor.a("r", (Object)matchException, (long)8449164275836865118L, (long)l);
                        }
                        catch (MatchException matchException2) {
                            try {
                                throw StringDecryptor.a("r", (Object)matchException2, (long)8449164275836865118L, (long)l);
                            }
                            catch (MatchException matchException3) {
                                throw StringDecryptor.a("r", (Object)matchException3, (long)8449164275836865118L, (long)l);
                            }
                        }
                    }
                    {
                        bl = h.containsKey(string2);
                        if (callSite == null) break block17;
                        if (bl) return;
                    }
                    bl = c.contains(string);
                }
                try {
                    if (callSite == null) break block18;
                }
                catch (MatchException matchException) {
                    try {
                        throw StringDecryptor.a("r", (Object)matchException, (long)8449164275836865118L, (long)l);
                    }
                    catch (MatchException matchException4) {
                        throw StringDecryptor.a("r", (Object)matchException4, (long)8449164275836865118L, (long)l);
                    }
                }
                {
                    if (bl) return;
                }
                bl = a.matcher(string2).matches();
            }
            try {
                if (callSite == null) break block19;
                if (!bl) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw StringDecryptor.a("r", (Object)matchException, (long)8449164275836865118L, (long)l);
            }
            bl = d.add(string);
        }
        if (!bl) {
            return;
        }
        String string3 = string;
        String string4 = string2;
        ub_.b(new Object[]{() -> {
            long l = n ^ 0x28198CD24E78L;
            long l10 = l ^ 0x2F4CD982A411L;
            try {
                File file = new File(sQ.f, "legacy_" + string4 + ".png");
                try {
                    if (!file.exists()) {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = file;
                        objectArray[1] = "https://boze.dev/webfiles/downloads/capes/" + string4 + ".png";
                        objectArray[0] = l10;
                        tF.d(objectArray);
                    }
                }
                catch (Exception exception) {
                    throw tF.a((Throwable)exception);
                }
                NativeImage nativeImage = NativeImage.read(new FileInputStream(file));
                Identifier identifier = Identifier.fromNamespaceAndPath("boze", "capes/legacy/" + string4);
                String string3 = string4;
                NativeImage nativeImage2 = nativeImage;
                Identifier identifier2 = identifier;
                k.add(() -> {
                    Minecraft.getInstance().getTextureManager().register(identifier2, new DynamicTexture(null, nativeImage2));
                    h.put(string3, identifier2);
                });
            }
            catch (Exception exception) {
                c.add(string3);
                Boze.a.warn("[Boze] [IRC] Could not load legacy cape '{}': {}", (Object)string4, (Object)exception.toString());
            }
            finally {
                d.remove(string3);
            }
        }});
    }

    /*
     * Exception decompiling
     */
    private static void g() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static void g(Object[] objectArray) {
        String string = (String)objectArray[0];
        e.remove(string);
    }

    private static /* synthetic */ void lambda$fetchAddonCapes$0(Identifier identifier, NativeImage nativeImage, GameProfile gameProfile, CapeSource capeSource) {
        Minecraft.getInstance().getTextureManager().register(identifier, new DynamicTexture(null, nativeImage));
        e.put(gameProfile.id().toString(), identifier);
        capeSource.callback(gameProfile, CapeLoadResult.Success, identifier);
    }

    static {
        n = 51448859579537L;
        long l = n ^ 0x60916B92D250L;
        q = new HashMap(13);
        tF.b((Module[])new Module[2]);
        a = Pattern.compile("^[a-z0-9_]{1,32}$");
        b = new ConcurrentHashMap();
        c = ConcurrentHashMap.newKeySet();
        d = ConcurrentHashMap.newKeySet();
        e = new HashMap();
        f = new CopyOnWriteArrayList();
        g = new ConcurrentHashMap();
        h = new ConcurrentHashMap();
        i = ConcurrentHashMap.newKeySet();
        j = new ConcurrentLinkedQueue();
        k = new ConcurrentLinkedQueue();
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

