/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package dev.boze.client;

import com.google.common.base.Charsets;
import com.google.common.io.CharStreams;
import dev.boze.api.BozeInstance;
import dev.boze.api.addon.Addon;
import dev.boze.api.addon.AddonHudModule;
import dev.boze.api.addon.AddonModule;
import dev.boze.client.ChatUtility;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fC;
import dev.boze.client.jl_;
import dev.boze.client.jr_;
import dev.boze.client.js_;
import dev.boze.client.k7;
import dev.boze.client.kg_;
import dev.boze.client.nI;
import dev.boze.client.nJ;
import dev.boze.client.oa_;
import dev.boze.client.od_;
import dev.boze.client.of_;
import dev.boze.client.r8;
import dev.boze.client.s0;
import dev.boze.client.sQ;
import dev.boze.client.sY;
import dev.boze.client.sZ;
import dev.boze.client.sk_;
import dev.boze.client.tT;
import dev.boze.client.uF;
import dev.boze.client.uQ;
import dev.boze.client.uY;
import dev.boze.client.ub_;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventBus;
import meteordevelopment.orbit.IEventBus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.tutorial.TutorialSteps;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Boze {
    public static final Logger a;
    public static String b;
    public static File c;
    public static final IEventBus d;
    private static r8 e;
    private static od_ f;
    private static tT g;
    private static uF h;
    private static fC i;
    private static final long k;
    private static final Map n;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        Object object;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        block12: {
            l14 = (Long)objectArray[0];
            long l15 = l14 = k ^ l14;
            l13 = l15 ^ 0x28ADC58926E8L;
            l12 = l15 ^ 0x3A31FBEC84ACL;
            l11 = l15 ^ 0x43C684CCBA3DL;
            l10 = l15 ^ 0x659148AFEDABL;
            l = l15 ^ 0x66424F205679L;
            CallSite callSite = StringDecryptor.a("r", (long)499987118294192859L, (long)l14);
            a.info("Initializing Boze");
            CallSite callSite2 = callSite;
            try {
                object = Minecraft.class.getClassLoader().getResourceAsStream("beta.build");
                try {
                    b = CharStreams.toString(new InputStreamReader((InputStream)object, Charsets.UTF_8));
                    if (object == null) break block12;
                }
                catch (Throwable throwable) {
                    try {
                        if (object == null) throw throwable;
                    }
                    catch (Throwable throwable2) {
                        throw StringDecryptor.a("r", (Object)throwable2, (long)426538434527370993L, (long)l14);
                    }
                    try {
                        ((InputStream)object).close();
                        throw throwable;
                    }
                    catch (Throwable throwable3) {
                        throwable.addSuppressed(throwable3);
                    }
                    throw throwable;
                }
                ((InputStream)object).close();
            }
            catch (Exception exception) {
                b = "";
            }
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        sQ.a(objectArray2);
        ub_.a(new Object[0]);
        ub_.b(new Object[]{sQ::e});
        d.registerLambdaFactory("dev.boze.client", (method, clazz) -> (MethodHandles.Lookup)method.invoke(null, clazz, MethodHandles.lookup()));
        d.subscribe(this);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)518627285605848316L, (long)l14);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l13;
        sQ.d(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        sY.a(objectArray5);
        object = BozeInstance.INSTANCE.getAddons().iterator();
        while (true) {
            if (!object.hasNext()) {
                d.subscribe(sZ.a);
                d.subscribe(s0.b);
                d.subscribe(of_.a);
                Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                    long l = k ^ 0x690C6860F1F9L;
                    long l10 = l ^ 0x5E5273C52FA0L;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    sQ.c(objectArray);
                    k7.y.l();
                    BozeInstance.INSTANCE.getAddons().forEach(Addon::shutdown);
                    oa_.x.l();
                    nJ.x.l();
                    nI.x.l();
                }));
                Minecraft.getInstance().execute(() -> Minecraft.getInstance().getTutorial().setStep(TutorialSteps.NONE));
                a.info("Initialized Boze");
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l10;
                jl_.a(objectArray6);
                return;
            }
            Addon addon = (Addon)object.next();
            try {
                addon.load();
                addon.postInitialize();
            }
            catch (Throwable throwable) {
                throw StringDecryptor.a("r", (Object)throwable, (long)426538434527370993L, (long)l14);
            }
        }
    }

    private void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = k ^ l) ^ 0x6EBE25ACCC9CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        jr_.b(objectArray2);
        d.subscribe(js_.class);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void c(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        Object var20_11 = null;
        Object var21_12 = null;
        Object var22_13 = null;
        Object var23_14 = null;
        Object var24_15 = null;
        Object var25_16 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        var2_2 = (Long)var1_1[0];
        v0 = var2_2 = Boze.k ^ var2_2;
        var4_3 = v0 ^ 7533472497076L;
        var6_4 = v0 ^ 128034701076851L;
        var8_5 = v0 ^ 9745602683125L;
        var10_6 = v0 ^ 61123584279481L;
        var12_7 = v0 ^ 97938371804980L;
        var14_8 = v0 ^ 66841279776842L;
        var16_9 = v0 ^ 96649132891357L;
        var18_10 = v0 ^ 134057588867228L;
        v1 = StringDecryptor.a("r", (long)391081234805313862L, (long)var2_2);
        v2 = new Object[1];
        v2[0] = var8_5;
        uY.a(v2);
        sQ.b(new Object[0]);
        var20_11 = v1;
        v3 = new Object[1];
        v3[0] = var14_8;
        ChatUtility.a(v3);
        sk_.a(new Object[0]);
        Boze.e = new r8();
        Boze.f = new od_();
        v4 = new Object[1];
        v4[0] = var4_3;
        StringDecryptor.a("\u00fd", (Object)Boze.f, (Object)v4, (long)405965198243586362L, (long)var2_2);
        v5 = new Object[1];
        v5[0] = var18_10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)v5, (long)451720671130398993L, (long)var2_2);
        var21_12 = BozeInstance.INSTANCE.getAddons().iterator();
        block7: while (var21_12.hasNext()) {
            v6 /* !! */  = var21_12.next();
lbl38:
            // 2 sources

            while (true) {
                var22_13 = (Addon)v6 /* !! */ ;
                try {
                    v7 = var22_13.initialize();
                    if (var20_11 == null) { /* pseudo: GOTO lbl56 */ }
                }
                catch (RuntimeException v8) {
                    try {
                        throw StringDecryptor.a("r", (Object)v8, (long)465691137568939372L, (long)var2_2);
                    }
                    catch (RuntimeException v9) {
                        throw StringDecryptor.a("r", (Object)v9, (long)465691137568939372L, (long)var2_2);
                    }
                }
                if (v7) continue block7;
                throw new RuntimeException("<UNRESOLVED_ZKM_STRING:dev/boze/client/Boze.c>" + var22_13.id);
                break;
            }
        }
        v6 /* !! */  = BozeInstance.INSTANCE.getAddons().iterator();
        // pseudo: while (var2_2 < 0L)
lbl53:
        // 1 sources

        var21_12 = v6 /* !! */ ;
        do {
            v7 = var21_12.hasNext();
lbl56:
            // 2 sources

            if (!v7) break;
            var22_13 = (Addon)var21_12.next();
            if (var20_11 == null) return;
            var23_14 = new ArrayList<E>(var22_13.modules).iterator();
            block10: while (true) {
                v10 = var23_14.hasNext();
                block11: while (v10) {
                    v11 /* !! */  = var23_14.next();
                    while (true) {
                        var24_15 = (AddonModule)v11 /* !! */ ;
                        try {
                            v10 = var24_15 instanceof AddonHudModule;
                            if (var2_2 <= 0L) continue block11;
                        }
                        catch (RuntimeException v12) {
                            throw StringDecryptor.a("r", (Object)v12, (long)465691137568939372L, (long)var2_2);
                        }
                        if (!v10) continue block10;
                        var25_16 = (AddonHudModule)var24_15;
                        var22_13.modules.remove(var24_15);
                        Boze.f.a.add(new kg_(var16_9, var25_16));
                        continue block10;
                        break;
                    }
                    continue block10;
                }
                break;
            }
            v11 /* !! */  = var20_11;
            if (var2_2 < 0L) { /* pseudo: continue */ }
        } while (v11 /* !! */  != null);
        v13 = new Object[1];
        v13[0] = var6_4;
        ModuleRegistry.a.a(v13);
        v14 = new Object[1];
        v14[0] = var10_6;
        uQ.a(v14);
        Boze.g = new tT();
        Boze.d.subscribe(Boze.g);
        Boze.h = new uF();
        Boze.i = new fC();
        v15 = new Object[1];
        v15[0] = var12_7;
        Boze.i.a(v15);
        if (var2_2 <= 0L) return;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    static {
        k = 87614178088420L;
        long l = k ^ 0x35ABB12464C7L;
        n = new HashMap(13);
        Boze.b((String[])new String[2]);
        a = LogManager.getLogger();
        b = "";
        d = new EventBus();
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

