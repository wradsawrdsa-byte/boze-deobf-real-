/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.common.primitives.Shorts;
import com.google.common.primitives.SignedBytes;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dN;
import dev.boze.client.dO;
import dev.boze.client.dP;
import dev.boze.client.lB;
import dev.boze.client.lO;
import dev.boze.client.lg_;
import dev.boze.client.lt_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.r2;
import dev.boze.client.sP;
import dev.boze.client.tC;
import dev.boze.client.tz_;
import dev.boze.client.v_;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.HashedPatchMap;
import net.minecraft.network.HashedStack;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tB
implements MinecraftAccess {
    public static boolean a;
    public static boolean b;
    public static boolean c;
    private static boolean d;
    private static boolean e;
    private static boolean f;
    private static boolean g;
    private static final ArrayDeque h;
    private static Module i;
    private static int j;
    private static int k;
    public static int m;
    public static int[] n;
    private static final List o;
    private static boolean p;
    private static final long r;
    private static final Map u;
    private static final long y;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        String string;
        block6: {
            long l10 = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = (l10 = r ^ l10) ^ 0x2F6D0A4A61C8L;
            CallSite callSite = StringDecryptor.a("r", (long)-8732376147166859887L, (long)l10);
            try {
                if (!a) return;
            }
            catch (MatchException matchException) {
                try {
                    throw StringDecryptor.a("r", (Object)matchException, (long)-8673258207798310602L, (long)l10);
                }
                catch (MatchException matchException2) {
                    throw StringDecryptor.a("r", (Object)matchException2, (long)-8673258207798310602L, (long)l10);
                }
            }
            {
                localPlayer = tB.l.player;
                if (callSite == null) break block6;
            }
            if (localPlayer == null) {
                return;
            }
            localPlayer = tB.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[Swap @" + localPlayer.tickCount + "] " + string;
        ChatUtility.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        String var1_2 = null;
        long var2_1 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        block10: {
            block9: {
                var2_1 = (Long)var0[0];
                var1_2 = (String)var0[1];
                var4_3 = (var2_1 = tB.r ^ var2_1) ^ 38774992520164L;
                var6_4 = StringDecryptor.a("r", (long)2665095239666749373L, (long)var2_1);
                try {
                    v0 = tB.b;
                    if (var6_4 == null) break block9;
                    if (!v0) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v1) {
                    throw StringDecryptor.a("r", (Object)v1, (long)2706216656184371994L, (long)var2_1);
                }
                v0 = tB.c;
            }
            try {
                if (v0 == false) return;
            }
            catch (MatchException v2) {
                try {
                    throw StringDecryptor.a("r", (Object)v2, (long)2706216656184371994L, (long)var2_1);
                }
                catch (MatchException v3) {
                    throw StringDecryptor.a("r", (Object)v3, (long)2706216656184371994L, (long)var2_1);
                }
            }
lbl_1000:
            // 2 sources

            {
                v4 = tB.l.player;
                if (var6_4 == null) break block10;
            }
            if (v4 == null) {
                return;
            }
            v4 = tB.l.player;
        }
        v5 = new Object[3];
        v5[2] = var4_3;
        v5[1] = new Object[0];
        v5[0] = "[Swap.T @" + v4.tickCount + "] " + var1_2;
        ChatUtility.c(v5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void c(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        String v9 = null;
        long var1_1 = 0L;
        long var3_2 = 0L;
        Object var5_3 = null;
        block24: {
            block25: {
                block23: {
                    var1_1 = (Long)var0[0];
                    var3_2 = (var1_1 = tB.r ^ var1_1) ^ 116959122206295L;
                    var5_3 = StringDecryptor.a("r", (long)2481620740068133169L, (long)var1_1);
                    try {
                        v0 = tB.b;
                        if (var5_3 == null) break block23;
                        if (!v0) {
                        }
                        // pseudo: GOTO lbl31
                    }
                    catch (MatchException v1) {
                        throw StringDecryptor.a("r", (Object)v1, (long)2522657218234838422L, (long)var1_1);
                    }
                    v0 = tB.c;
                }
                try {
                    if (var5_3 == null) break block24;
                }
                catch (MatchException v2) {
                    try {
                        throw StringDecryptor.a("r", (Object)v2, (long)2522657218234838422L, (long)var1_1);
                    }
                    catch (MatchException v3) {
                        try {
                            throw StringDecryptor.a("r", (Object)v3, (long)2522657218234838422L, (long)var1_1);
                        }
                        catch (MatchException v4) {
                            try {
                                throw StringDecryptor.a("r", (Object)v4, (long)2522657218234838422L, (long)var1_1);
                            }
                            catch (MatchException v5) {
                                throw StringDecryptor.a("r", (Object)v5, (long)2522657218234838422L, (long)var1_1);
                            }
                        }
                    }
                }
                {
                    if (!v0) break block25;
lbl31:
                    // 2 sources

                    if (tB.l.player == null) break block25;
                }
                if (!tB.h.isEmpty()) { /* pseudo: GOTO lbl_1000 */ }
                try {
                    try {
                        if (tB.j == -1) break block25;
                    }
                    catch (MatchException v6) {
                        throw StringDecryptor.a("r", (Object)v6, (long)2522657218234838422L, (long)var1_1);
                    }
                }
                catch (MatchException v7) {
                    try {
                        throw StringDecryptor.a("r", (Object)v7, (long)2522657218234838422L, (long)var1_1);
                    }
                    catch (MatchException v8) {
                        throw StringDecryptor.a("r", (Object)v8, (long)2522657218234838422L, (long)var1_1);
                    }
                }
lbl_1000:
                // 2 sources

                {
                    v9 = "=== TICK START @%d === altStack=%d, top=%s, silent=%s";
                    v10 = new Object[4];
                    v10[0] = tB.l.player.tickCount;
                    v10[1] = tB.h.size();
                    v11 = v10;
                    v12 = v10;
                    v13 = 2;
                    v14 = tB.h.isEmpty() != false ? "empty" : "%s/s%d".formatted(new Object[]{((tC)tB.h.peek()).a.c, ((tC)tB.h.peek()).c});
                }
                try {
                    v11[v13] = v14;
                    v15 = v12;
                    v16 = v12;
                    v17 = 3;
                    v18 = tB.i != null ? "%s/s%d".formatted(new Object[]{tB.i.c, tB.k}) : "none";
                }
                catch (MatchException v19) {
                    throw StringDecryptor.a("r", (Object)v19, (long)2522657218234838422L, (long)var1_1);
                }
                v15[v17] = v18;
                v20 = new Object[2];
                v20[1] = v9.formatted(v16);
                v20[0] = var3_2;
                tB.b(v20);
            }
            tB.d = false;
            tB.e = false;
            tB.f = false;
            v0 = false;
        }
        tB.g = v0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void d(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        String v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        boolean v29 = false;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        String v33 = null;
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object[] v37 = new Object[0];
        Object v38 = null;
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object v40 = null;
        Object[] v41 = new Object[0];
        Object v42 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var11_6 = 0L;
        Object var13_7 = null;
        Object var14_8 = null;
        Object var15_9 = null;
        Object var16_10 = null;
        Object var17_11 = null;
        long var1_1 = 0L;
        long var3_2 = 0L;
        long var5_3 = 0L;
        long var7_4 = 0L;
        long var9_5 = 0L;
        block48: {
            block50: {
                block53: {
                    block49: {
                        block44: {
                            block45: {
                                block52: {
                                    block47: {
                                        block51: {
                                            block46: {
                                                var1_1 = (Long)var0[0];
                                                v0 = var1_1 = tB.r ^ var1_1;
                                                var3_2 = v0 ^ 3634029536614L;
                                                var5_3 = v0 ^ 10711932005214L;
                                                var7_4 = v0 ^ 4854040151266L;
                                                var9_5 = v0 ^ 135171708690362L;
                                                var11_6 = v0 ^ 43727523829280L;
                                                var13_7 = StringDecryptor.a("r", (long)5243618093195371396L, (long)var1_1);
                                                try {
                                                    v1 = tB.d;
                                                }
                                                catch (MatchException v2) {
                                                    try {
                                                        throw StringDecryptor.a("r", (Object)v2, (long)5311759822214792995L, (long)var1_1);
                                                    }
                                                    catch (MatchException v3) {
                                                        try {
                                                            throw StringDecryptor.a("r", (Object)v3, (long)5311759822214792995L, (long)var1_1);
                                                        }
                                                        catch (MatchException v4) {
                                                            throw StringDecryptor.a("r", (Object)v4, (long)5311759822214792995L, (long)var1_1);
                                                        }
                                                    }
                                                }
                                                {
                                                    if (!v1) { /* pseudo: GOTO lbl_1000 */ }
                                                    var14_8 = tB.e != false ? dO.PUSH : dO.CONTINUING;
                                                }
                                                try {
                                                    break block44;
                                                }
                                                catch (MatchException v5) {
                                                    try {
                                                        throw StringDecryptor.a("r", (Object)v5, (long)5311759822214792995L, (long)var1_1);
                                                    }
                                                    catch (MatchException v6) {
                                                        throw StringDecryptor.a("r", (Object)v6, (long)5311759822214792995L, (long)var1_1);
                                                    }
                                                }
lbl_1000:
                                                // 1 sources

                                                {
                                                    v7 = tB.h.isEmpty();
                                                }
                                                try {
                                                    if (v7) break block45;
                                                    v8 = tB.h.peek();
                                                }
                                                catch (MatchException v9) {
                                                    throw StringDecryptor.a("r", (Object)v9, (long)5311759822214792995L, (long)var1_1);
                                                }
                                                var15_9 /* !! */  = (tC)v8;
                                                try {
                                                    v10 = "tickEnd alt: no request, stack depth %d, top=%s/s%d";
                                                    v11 = new Object[3];
                                                    v11[0] = tB.h.size();
                                                    v12 = v11;
                                                    v13 = v11;
                                                    v14 = 1;
                                                    if (var15_9 /* !! */  == null) break block46;
                                                }
                                                catch (MatchException v15) {
                                                    throw StringDecryptor.a("r", (Object)v15, (long)5311759822214792995L, (long)var1_1);
                                                }
                                                v16 = var15_9 /* !! */ .a.c;
                                                break block51;
                                            }
                                            v16 = "?";
                                        }
                                        try {
                                            v12[v14] = v16;
                                            v17 = v13;
                                            v18 = v13;
                                            v19 = 2;
                                            if (var15_9 /* !! */  == null) break block47;
                                        }
                                        catch (MatchException v20) {
                                            throw StringDecryptor.a("r", (Object)v20, (long)5311759822214792995L, (long)var1_1);
                                        }
                                        v21 = var15_9 /* !! */ .c;
                                        break block52;
                                    }
                                    v21 = -1;
                                }
                                v17[v19] = v21;
                                v22 = new Object[2];
                                v22[1] = v10.formatted(v18);
                                v22[0] = var7_4;
                                tB.b(v22);
                                v23 = new Object[1];
                                v23[0] = var9_5;
                                tB.l(v23);
                                var14_8 = dO.SWAP_BACK;
                                break block44;
                            }
                            var14_8 = dO.IDLE;
                        }
                        var15_9 /* !! */  = dO.IDLE;
                        try {
                            v24 = tB.j;
                        }
                        catch (MatchException v25) {
                            try {
                                throw StringDecryptor.a("r", (Object)v25, (long)5311759822214792995L, (long)var1_1);
                            }
                            catch (MatchException v26) {
                                try {
                                    throw StringDecryptor.a("r", (Object)v26, (long)5311759822214792995L, (long)var1_1);
                                }
                                catch (MatchException v27) {
                                    throw StringDecryptor.a("r", (Object)v27, (long)5311759822214792995L, (long)var1_1);
                                }
                            }
                        }
                        {
                            if (v24 == -1) break block48;
                            if (tB.i == null) break block49;
                        }
                        try {
                            if (StringDecryptor.a("\u00fd", (Object)tB.i, (Object)new Object[0], (long)5410658886697116299L, (long)var1_1) != false) break block49;
                        }
                        catch (MatchException v28) {
                            throw StringDecryptor.a("r", (Object)v28, (long)5311759822214792995L, (long)var1_1);
                        }
                        v29 = true;
                        break block53;
                    }
                    v29 = false;
                }
                var16_10 = v29;
                try {
                    if (tB.f) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v30) {
                    throw StringDecryptor.a("r", (Object)v30, (long)5311759822214792995L, (long)var1_1);
                }
                if (var16_10) { /* pseudo: GOTO lbl_1000 */ }
                var15_9 /* !! */  = dO.CONTINUING;
                try {
                    break block48;
                }
                catch (MatchException v31) {
                    try {
                        throw StringDecryptor.a("r", (Object)v31, (long)5311759822214792995L, (long)var1_1);
                    }
                    catch (MatchException v32) {
                        throw StringDecryptor.a("r", (Object)v32, (long)5311759822214792995L, (long)var1_1);
                    }
                }
lbl_1000:
                // 2 sources

                {
                    v33 = "tickEnd silent: popping %s slot %d (moduleOff=%b)";
                    v34 = new Object[3];
                    v34[0] = tB.i != null ? tB.i.c : "?";
                    v34[1] = tB.k;
                    v34[2] = var16_10;
                }
                v35 = new Object[2];
                v35[1] = v33.formatted(v36);
                v35[0] = var7_4;
                tB.b(v35);
                v37 = new Object[1];
                v37[0] = var3_2;
                tB.j(v37);
                var17_11 = tB.i;
                try {
                    tB.i = null;
                    tB.j = -1;
                    tB.k = -1;
                    if (var17_11 == null) break block50;
                }
                catch (MatchException v38) {
                    throw StringDecryptor.a("r", (Object)v38, (long)5311759822214792995L, (long)var1_1);
                }
                try {
                    if (var17_11 != lt_.x) {
                        v39 = new Object[1];
                        v39[0] = var5_3;
                        StringDecryptor.a("\u00fd", (Object)lt_.x, (Object)v39, (long)5198658350999905623L, (long)var1_1);
                    }
                }
                catch (MatchException v40) {
                    throw StringDecryptor.a("r", (Object)v40, (long)5311759822214792995L, (long)var1_1);
                }
            }
            var15_9 /* !! */  = dO.SWAP_BACK;
        }
        try {
            if (tB.a == false) return;
            v41 = new Object[3];
            v41[2] = var15_9 /* !! */ ;
            v41[1] = var11_6;
            v41[0] = var14_8;
            tB.e(v41);
            return;
        }
        catch (MatchException v42) {
            throw StringDecryptor.a("r", (Object)v42, (long)5311759822214792995L, (long)var1_1);
        }
    }

    /*
     * Exception decompiling
     */
    private static void e(Object[] var0) {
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void f(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        ItemStack itemStack = (ItemStack)objectArray[2];
        ItemStack itemStack2 = (ItemStack)objectArray[3];
        String string = (String)objectArray[4];
        long l = (Long)objectArray[5];
        long l10 = (l = r ^ l) ^ 0x381201665F6CL;
        List list = o;
        synchronized (list) {
            o.add(new v_(n, itemStack2, System.currentTimeMillis(), string));
            o.add(new v_(n10, itemStack, System.currentTimeMillis(), string));
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "Expected: slot %d -> %s, slot %d -> %s [%s]".formatted(n, StringDecryptor.a("\u00fd", (Object)itemStack2.getHoverName(), (long)8109168304993564094L, (long)l), n10, StringDecryptor.a("\u00fd", (Object)itemStack.getHoverName(), (long)8109168304993564094L, (long)l), string);
        objectArray2[0] = l10;
        tB.a(objectArray2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public static void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = r ^ l;
        long l11 = l10 ^ 0x480C1DE711DL;
        long l12 = l10 ^ 0x11CD466BD50EL;
        List list = o;
        synchronized (list) {
            CallSite callSite = StringDecryptor.a("r", (long)6851696990172853335L, (long)l);
            long l13 = System.currentTimeMillis();
            Iterator iterator = o.iterator();
            while (iterator.hasNext()) {
                block14: {
                    String string;
                    boolean bl;
                    v_ v_2 = (v_)iterator.next();
                    long l14 = l13 - v_2.c - y;
                    long l15 = l14 == 0L ? (byte)0 : (l14 < 0L ? (byte)-1 : 1);
                    {
                        if (true) { // pseudo catch (MatchException matchException)
                            throw StringDecryptor.a("r", (Object)matchException, (long)6801602748072268016L, (long)l);
                        }
                    }
                    if (l15 <= 0) continue;
                    try {
                        block15: {
                            break block15;
                            if (true) { // pseudo catch (MatchException matchException)
                                throw StringDecryptor.a("r", (Object)matchException, (long)6801602748072268016L, (long)l);
                            }
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = "TIMEOUT: expected slot %d (%s) never arrived [%s]".formatted(v_2.a, StringDecryptor.a("\u00fd", (Object)v_2.b.getHoverName(), (long)6843414286845828047L, (long)l), v_2.d);
                        objectArray2[0] = l11;
                        tB.a(objectArray2);
                        bl = a;
                    }
                    catch (MatchException matchException) {
                        throw StringDecryptor.a("r", (Object)matchException, (long)6801602748072268016L, (long)l);
                    }
                    try {
                        if (bl) {
                            string = "[Swap] Timeout: slot %d update never arrived [%s]".formatted(v_2.a, v_2.d);
                        }
                        break block14;
                    }
                    catch (MatchException matchException) {
                        throw StringDecryptor.a("r", (Object)matchException, (long)6801602748072268016L, (long)l);
                    }
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = new Object[0];
                    objectArray3[1] = l12;
                    objectArray3[0] = string;
                    ChatUtility.f(objectArray3);
                }
                iterator.remove();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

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
     * Unable to fully structure code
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void h(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        Object var1_2 = null;
        long var2_1 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block23: {
            block22: {
                block20: {
                    block21: {
                        var2_1 = (Long)var0[0];
                        var1_2 = (Integer)var0[1];
                        v0 = var2_1 = tB.r ^ var2_1;
                        var4_3 = v0 ^ 52529323654398L;
                        var6_4 = v0 ^ 102758480364938L;
                        var8_5 = StringDecryptor.a("r", (long)1366056726829136308L, (long)var2_1);
                        try {
                            v1 = tB.j;
                            if (var8_5 == null) break block20;
                        }
                        catch (MatchException v2) {
                            try {
                                throw StringDecryptor.a("r", (Object)v2, (long)1407109828644986131L, (long)var2_1);
                            }
                            catch (MatchException v3) {
                                try {
                                    throw StringDecryptor.a("r", (Object)v3, (long)1407109828644986131L, (long)var2_1);
                                }
                                catch (MatchException v4) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v4, (long)1407109828644986131L, (long)var2_1);
                                    }
                                    catch (MatchException v5) {
                                        throw StringDecryptor.a("r", (Object)v5, (long)1407109828644986131L, (long)var2_1);
                                    }
                                }
                            }
                        }
                        {
                            if (v1 == -1) break block21;
                            // pseudo: if (var1_2 == tB.k) goto lbl30
                        }
lbl_1000:
                        // 1 sources

                        {
                            tB.i = null;
                            tB.j = -1;
                            tB.k = -1;
                            tB.m = -1;
                        }
                    }
                    v1 = (int)tB.h.isEmpty();
                }
                try {
                    if (var8_5 == null) break block22;
                    if (v1 != 0) break block23;
                }
                catch (MatchException v6) {
                    throw StringDecryptor.a("r", (Object)v6, (long)1407109828644986131L, (long)var2_1);
                }
                v1 = (int)tB.g;
            }
            if (v1 == 0) {
                block24: {
                    var9_6 = (tC)tB.h.peek();
                    try {
                        if (var8_5 == null) break block24;
                    }
                    catch (MatchException v7) {
                        try {
                            throw StringDecryptor.a("r", (Object)v7, (long)1407109828644986131L, (long)var2_1);
                        }
                        catch (MatchException v8) {
                            throw StringDecryptor.a("r", (Object)v8, (long)1407109828644986131L, (long)var2_1);
                        }
                    }
                    {
                        if (var1_2 == var9_6.d) break block23;
                    }
                    v9 = new Object[2];
                    v9[1] = "Slot changed to %d, force-popping alt stack (was hotbar %d)".formatted(new Object[]{var1_2, var9_6.d});
                    v9[0] = var4_3;
                    tB.a(v9);
                }
                v10 = new Object[1];
                v10[0] = var6_4;
                tB.l(v10);
            }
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void i(Object[] objectArray) {
        boolean bl;
        tC tC2;
        ArrayDeque arrayDeque;
        long l;
        long l10;
        long l11;
        long l12;
        Module module;
        block29: {
            Module module2;
            module = (Module)objectArray[0];
            l12 = (Long)objectArray[1];
            long l13 = l12 = r ^ l12;
            long l14 = l13 ^ 0x3D30A046EB0AL;
            l11 = l13 ^ 0x37C0ADAA2532L;
            l10 = l13 ^ 0x3A14961A0A8EL;
            l = l13 ^ 0x448EA0E2D1D6L;
            CallSite callSite = StringDecryptor.a("r", (long)-8743408131361182232L, (long)l12);
            try {
                if (i == null) break block29;
            }
            catch (MatchException matchException) {
                throw StringDecryptor.a("r", (Object)matchException, (long)-8657300480096810673L, (long)l12);
            }
            try {
                try {
                    if (i == module) {
                    }
                    break block29;
                }
                catch (MatchException matchException) {
                    throw StringDecryptor.a("r", (Object)matchException, (long)-8657300480096810673L, (long)l12);
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = "swapBack IMMEDIATE: %s slot %d".formatted(module.c, k);
                objectArray2[0] = l10;
                tB.b(objectArray2);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l14;
                tB.j(objectArray3);
                module2 = i;
            }
            catch (MatchException matchException) {
                throw StringDecryptor.a("r", (Object)matchException, (long)-8657300480096810673L, (long)l12);
            }
            Module module3 = module2;
            try {
                i = null;
                j = -1;
                k = -1;
                if (module3 == lt_.x) return;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l11;
                StringDecryptor.a("\u00fd", (Object)lt_.x, (Object)objectArray4, (long)-8770366343079040197L, (long)l12);
                return;
            }
            catch (MatchException matchException) {
                throw StringDecryptor.a("r", (Object)matchException, (long)-8657300480096810673L, (long)l12);
            }
        }
        try {
            arrayDeque = h;
        }
        catch (MatchException matchException) {
            try {
                throw StringDecryptor.a("r", (Object)matchException, (long)-8657300480096810673L, (long)l12);
            }
            catch (MatchException matchException2) {
                throw StringDecryptor.a("r", (Object)matchException2, (long)-8657300480096810673L, (long)l12);
            }
        }
        {
            if (arrayDeque.isEmpty()) return;
        }
        tC tC3 = (tC)h.peek();
        try {
            tC2 = tC3;
        }
        catch (MatchException matchException) {
            try {
                throw StringDecryptor.a("r", (Object)matchException, (long)-8657300480096810673L, (long)l12);
            }
            catch (MatchException matchException3) {
                throw StringDecryptor.a("r", (Object)matchException3, (long)-8657300480096810673L, (long)l12);
            }
        }
        {
            if (tC2.a != module) return;
        }
        try {
            bl = tC3.g;
        }
        catch (MatchException matchException) {
            try {
                throw StringDecryptor.a("r", (Object)matchException, (long)-8657300480096810673L, (long)l12);
            }
            catch (MatchException matchException4) {
                throw StringDecryptor.a("r", (Object)matchException4, (long)-8657300480096810673L, (long)l12);
            }
        }
        {
            if (bl) return;
        }
        try {
            if (lg_.x.O.a().booleanValue()) {
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "swapBack ALT IMMEDIATE (altSilent): %s slot %d".formatted(module.c, tC3.c);
                objectArray5[0] = l10;
                tB.b(objectArray5);
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l;
                tB.l(objectArray6);
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l11;
                StringDecryptor.a("\u00fd", (Object)lt_.x, (Object)objectArray7, (long)-8770366343079040197L, (long)l12);
                return;
            }
        }
        catch (MatchException matchException) {
            try {
                throw StringDecryptor.a("r", (Object)matchException, (long)-8657300480096810673L, (long)l12);
            }
            catch (MatchException matchException5) {
                throw StringDecryptor.a("r", (Object)matchException5, (long)-8657300480096810673L, (long)l12);
            }
        }
        tC3.g = true;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = "swapBack ALT RELEASED: %s slot %d".formatted(module.c, tC3.c);
        objectArray8[0] = l10;
        tB.b(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l11;
        StringDecryptor.a("\u00fd", (Object)lt_.x, (Object)objectArray9, (long)-8770366343079040197L, (long)l12);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static void j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = r ^ l) ^ 0x6B67B8DEECE7L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = false;
        tB.k(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void k(Object[] objectArray) {
        block19: {
            block22: {
                int n;
                block20: {
                    block21: {
                        boolean bl;
                        CallSite callSite;
                        long l;
                        block18: {
                            boolean bl2 = (Boolean)objectArray[0];
                            l = (Long)objectArray[1];
                            l = r ^ l;
                            callSite = StringDecryptor.a("r", (long)-9132038947094107643L, (long)l);
                            try {
                                n = m;
                                if (callSite == null) break block18;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw StringDecryptor.a("r", (Object)matchException, (long)-9208100628023554398L, (long)l);
                                }
                                catch (MatchException matchException2) {
                                    throw StringDecryptor.a("r", (Object)matchException2, (long)-9208100628023554398L, (long)l);
                                }
                            }
                            {
                                if (n < 0) break block19;
                            }
                            r2.a = tB.l.player.getInventory().getSelectedSlot();
                            n = bl2 ? 1 : 0;
                        }
                        try {
                            if (callSite == null) break block20;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw StringDecryptor.a("r", (Object)matchException, (long)-9208100628023554398L, (long)l);
                            }
                            catch (MatchException matchException3) {
                                try {
                                    throw StringDecryptor.a("r", (Object)matchException3, (long)-9208100628023554398L, (long)l);
                                }
                                catch (MatchException matchException4) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)matchException4, (long)-9208100628023554398L, (long)l);
                                    }
                                    catch (MatchException matchException5) {
                                        throw StringDecryptor.a("r", (Object)matchException5, (long)-9208100628023554398L, (long)l);
                                    }
                                }
                            }
                        }
                        {
                            if (n != 0) break block21;
                            bl = lg_.x.K.a();
                        }
                        if (!bl) break block22;
                    }
                    g = true;
                    ((ClientPlayerInteractionManagerAccessor)((Object)tB.l.gameMode)).callEnsureHasSentCarriedItem();
                    n = 0;
                }
                g = n;
            }
            m = -1;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void l(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object[] v17 = new Object[0];
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        String v38 = null;
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object[] v44 = new Object[0];
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        String v50 = null;
        Object[] v51 = new Object[0];
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object[] v58 = new Object[0];
        Object v59 = null;
        boolean v6 = false;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        String v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        Object var11_7 = null;
        Object var12_6 = null;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        Object var16_11 = null;
        Object var17_12 = null;
        long var1_1 = 0L;
        long var3_2 = 0L;
        long var5_3 = 0L;
        long var7_4 = 0L;
        long var9_5 = 0L;
        block60: {
            block58: {
                block57: {
                    block56: {
                        block59: {
                            block55: {
                                var1_1 = (Long)var0[0];
                                v0 = var1_1 = tB.r ^ var1_1;
                                var3_2 = v0 ^ 82056364369432L;
                                var5_3 = v0 ^ 63976356279171L;
                                var7_4 = v0 ^ 44567191725118L;
                                var9_5 = v0 ^ 96676279286490L;
                                var12_6 = (tC)tB.h.pollFirst();
                                var11_7 = StringDecryptor.a("r", (long)-25846656946465563L, (long)var1_1);
                                try {
                                    if (var12_6 == null) {
                                        return;
                                    }
                                }
                                catch (MatchException v1) {
                                    throw StringDecryptor.a("r", (Object)v1, (long)-83854048739610558L, (long)var1_1);
                                }
                                var13_8 = new int[]{var12_6.c, var12_6.d};
                                try {
                                    v2 = sP.a();
                                }
                                catch (MatchException v3) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v3, (long)-83854048739610558L, (long)var1_1);
                                    }
                                    catch (MatchException v4) {
                                        throw StringDecryptor.a("r", (Object)v4, (long)-83854048739610558L, (long)var1_1);
                                    }
                                }
                                {
                                    if (!v2) break block55;
                                }
                                try {
                                    if (!lg_.x.P.a().booleanValue()) break block55;
                                }
                                catch (MatchException v5) {
                                    throw StringDecryptor.a("r", (Object)v5, (long)-83854048739610558L, (long)var1_1);
                                }
                                v6 = true;
                                break block59;
                            }
                            v6 = false;
                        }
                        var14_9 = v6;
                        var15_10 = tB.l.player.containerMenu;
                        if (var13_8[0] > 8) {
                            var16_11 = var15_10.getSlot(var13_8[0]).getItem();
                            var17_12 = var15_10.getSlot(36 + var13_8[1]).getItem();
                        } else {
                            var16_11 = var15_10.getSlot(36 + var13_8[1]).getItem();
                            var17_12 = var15_10.getSlot(36 + var13_8[0]).getItem();
                        }
                        try {
                            v7 = "POP %s: swapped=%d, hotbar=%d, mainHand=%s, src=%s, hb=%s";
                            v8 = new Object[6];
                            v9 = v8;
                            v10 = v8;
                            v11 = 0;
                            v12 = var12_6.a;
                        }
                        catch (MatchException v13) {
                            try {
                                throw StringDecryptor.a("r", (Object)v13, (long)-83854048739610558L, (long)var1_1);
                            }
                            catch (MatchException v14) {
                                throw StringDecryptor.a("r", (Object)v14, (long)-83854048739610558L, (long)var1_1);
                            }
                        }
                        {
                            v15 = v12 != null ? var12_6.a.c : "null";
                        }
                        try {
                            v9[v11] = v15;
                            v10[1] = var12_6.c;
                            v10[2] = var12_6.d;
                            v10[3] = StringDecryptor.a("\u00fd", (Object)tB.l.player.getMainHandItem().getHoverName(), (long)-123141387992827011L, (long)var1_1);
                            v10[4] = StringDecryptor.a("\u00fd", (Object)var16_11.getHoverName(), (long)-123141387992827011L, (long)var1_1);
                            v10[5] = StringDecryptor.a("\u00fd", (Object)var17_12.getHoverName(), (long)-123141387992827011L, (long)var1_1);
                            v16 = new Object[2];
                            v16[1] = v7.formatted(v10);
                            v16[0] = var5_3;
                            tB.b(v16);
                            v17 = new Object[3];
                            v17[2] = var14_9;
                            v17[1] = var13_8;
                            v17[0] = var7_4;
                            tB.m(v17);
                            v18 = new Object[2];
                            v18[1] = "POP after clickSlot: mainHand=%s".formatted(new Object[]{StringDecryptor.a("\u00fd", (Object)tB.l.player.getMainHandItem().getHoverName(), (long)-123141387992827011L, (long)var1_1)});
                            v18[0] = var5_3;
                            tB.b(v18);
                            v19 = lg_.x.O.a();
                        }
                        catch (MatchException v20) {
                            try {
                                throw StringDecryptor.a("r", (Object)v20, (long)-83854048739610558L, (long)var1_1);
                            }
                            catch (MatchException v21) {
                                try {
                                    throw StringDecryptor.a("r", (Object)v21, (long)-83854048739610558L, (long)var1_1);
                                }
                                catch (MatchException v22) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v22, (long)-83854048739610558L, (long)var1_1);
                                    }
                                    catch (MatchException v23) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v23, (long)-83854048739610558L, (long)var1_1);
                                        }
                                        catch (MatchException v24) {
                                            throw StringDecryptor.a("r", (Object)v24, (long)-83854048739610558L, (long)var1_1);
                                        }
                                    }
                                }
                            }
                        }
                        {
                            if (!v19) { /* pseudo: GOTO lbl121 */ }
                            if (var13_8[0] <= 8) break block56;
                        }
                        v25 = new Object[3];
                        v25[2] = var13_8[1];
                        v25[1] = var13_8[0];
                        v25[0] = var9_5;
                        tz_.b(v25);
                        break block57;
                    }
                    try {
                        v26 = new Object[3];
                        v26[2] = var13_8[0];
                        v26[1] = 36 + var13_8[1];
                        v26[0] = var9_5;
                        tz_.b(v26);
                        break block57;
lbl121:
                        // 1 sources

                        v27 = var13_8[0];
                    }
                    catch (MatchException v28) {
                        throw StringDecryptor.a("r", (Object)v28, (long)-83854048739610558L, (long)var1_1);
                    }
                    try {
                        v29 = 8;
                    }
                    catch (MatchException v30) {
                        try {
                            throw StringDecryptor.a("r", (Object)v30, (long)-83854048739610558L, (long)var1_1);
                        }
                        catch (MatchException v31) {
                            try {
                                throw StringDecryptor.a("r", (Object)v31, (long)-83854048739610558L, (long)var1_1);
                            }
                            catch (MatchException v32) {
                                try {
                                    throw StringDecryptor.a("r", (Object)v32, (long)-83854048739610558L, (long)var1_1);
                                }
                                catch (MatchException v33) {
                                    throw StringDecryptor.a("r", (Object)v33, (long)-83854048739610558L, (long)var1_1);
                                }
                            }
                        }
                    }
                    {
                        if (v27 <= v29) { /* pseudo: GOTO lbl162 */ }
                        v34 = var13_8[0];
                        v35 = 36 + var13_8[1];
                        v36 = var16_11;
                        v37 = var17_12;
                        v38 = "%s pop";
                        v39 = new Object[1];
                        v40 = v39;
                        v41 = v39;
                        v42 = 0;
                        v43 = var12_6.a;
                    }
                    try {
                        v40[v42] = v43 != null ? var12_6.a.c : "unknown";
                        v44 = new Object[6];
                        v44[5] = var3_2;
                        v44[4] = v38.formatted(v41);
                        v44[3] = v37;
                        v44[2] = v36;
                        v44[1] = v35;
                        v44[0] = v34;
                        tB.f(v44);
                        break block57;
lbl162:
                        // 1 sources

                        v45 = 36 + var13_8[1];
                        v46 = 36 + var13_8[0];
                    }
                    catch (MatchException v47) {
                        throw StringDecryptor.a("r", (Object)v47, (long)-83854048739610558L, (long)var1_1);
                    }
                    try {
                        v48 = var16_11;
                        v49 = var17_12;
                        v50 = "%s pop";
                        v51 = new Object[1];
                        v52 = v51;
                        v53 = v51;
                        v54 = 0;
                        v55 = var12_6.a;
                    }
                    catch (MatchException v56) {
                        try {
                            throw StringDecryptor.a("r", (Object)v56, (long)-83854048739610558L, (long)var1_1);
                        }
                        catch (MatchException v57) {
                            throw StringDecryptor.a("r", (Object)v57, (long)-83854048739610558L, (long)var1_1);
                        }
                    }
                    {
                        v52[v54] = v55 != null ? var12_6.a.c : "unknown";
                    }
                    v58 = new Object[6];
                    v58[5] = var3_2;
                    v58[4] = v50.formatted(v53);
                    v58[3] = v49;
                    v58[2] = v48;
                    v58[1] = v46;
                    v58[0] = v45;
                    tB.f(v58);
                }
                try {
                    v59 = tB.h.isEmpty();
                }
                catch (MatchException v60) {
                    try {
                        throw StringDecryptor.a("r", (Object)v60, (long)-83854048739610558L, (long)var1_1);
                    }
                    catch (MatchException v61) {
                        throw StringDecryptor.a("r", (Object)v61, (long)-83854048739610558L, (long)var1_1);
                    }
                }
                {
                    if (!v59) break block58;
                }
                v62 = null;
                break block60;
            }
            v63 = new int[2];
            v63[0] = ((tC)tB.h.peek()).c;
            v62 = v63;
            v63[1] = ((tC)tB.h.peek()).d;
        }
        tB.n = v62;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void m(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object[] v27 = new Object[0];
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var11_7 = 0L;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        Object var15_11 = null;
        Object var16_12 = null;
        Object var1_2 = null;
        boolean var2_3 = false;
        long var3_1 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block42: {
            block40: {
                block39: {
                    block41: {
                        block38: {
                            var3_1 = (Long)var0[0];
                            var1_2 = (int[])var0[1];
                            var2_3 = (Boolean)var0[2];
                            v0 = var3_1 = tB.r ^ var3_1;
                            var5_4 = v0 ^ 30340055203914L;
                            var7_5 = v0 ^ 99212246441290L;
                            var9_6 = v0 ^ 94638217723750L;
                            var11_7 = v0 ^ 29383317224170L;
                            var13_8 = StringDecryptor.a("r", (long)-918381762185848832L, (long)var3_1);
                            try {
                                v1 = tB.l;
                            }
                            catch (MatchException v2) {
                                try {
                                    throw StringDecryptor.a("r", (Object)v2, (long)-994315771968373593L, (long)var3_1);
                                }
                                catch (MatchException v3) {
                                    throw StringDecryptor.a("r", (Object)v3, (long)-994315771968373593L, (long)var3_1);
                                }
                            }
                            {
                                if (v1.player == null) return;
                            }
                            try {
                                if (tB.l.gameMode == null) {
                                    return;
                                }
                            }
                            catch (MatchException v4) {
                                throw StringDecryptor.a("r", (Object)v4, (long)-994315771968373593L, (long)var3_1);
                            }
                            var14_9 = lg_.x.O.a();
                            try {
                                v5 = var1_2[0];
                                v6 = 8;
                            }
                            catch (MatchException v7) {
                                try {
                                    throw StringDecryptor.a("r", (Object)v7, (long)-994315771968373593L, (long)var3_1);
                                }
                                catch (MatchException v8) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v8, (long)-994315771968373593L, (long)var3_1);
                                    }
                                    catch (MatchException v9) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v9, (long)-994315771968373593L, (long)var3_1);
                                        }
                                        catch (MatchException v10) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)v10, (long)-994315771968373593L, (long)var3_1);
                                            }
                                            catch (MatchException v11) {
                                                throw StringDecryptor.a("r", (Object)v11, (long)-994315771968373593L, (long)var3_1);
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                if (v5 <= v6) { /* pseudo: GOTO lbl92 */ }
                                v12 = var14_9;
                            }
                            if (v12) {
                                v13 = new Object[3];
                                v13[2] = var1_2[1];
                                v13[1] = var5_4;
                                v13[0] = var1_2[0];
                                tB.n(v13);
                                v14 = new Object[2];
                                v14[1] = "POP RAW: clickSlot=%d, button=%d".formatted(new Object[]{var1_2[0], var1_2[1]});
                                v14[0] = var9_6;
                                tB.b(v14);
                            } else {
                                try {
                                    try {
                                        if (!var2_3) break block38;
                                    }
                                    catch (MatchException v15) {
                                        throw StringDecryptor.a("r", (Object)v15, (long)-994315771968373593L, (long)var3_1);
                                    }
                                    v16 = var1_2[0];
                                }
                                catch (MatchException v17) {
                                    throw StringDecryptor.a("r", (Object)v17, (long)-994315771968373593L, (long)var3_1);
                                }
                                v18 = new Object[3];
                                v18[2] = var1_2[1];
                                v18[1] = v16;
                                v18[0] = var11_7;
                                sP.d(v18);
                            }
                            break block41;
                        }
                        var15_10 = tB.l.player.containerMenu;
                        tB.l.gameMode.handleContainerInput(var15_10.containerId, var1_2[0], var1_2[1], ContainerInput.SWAP, tB.l.player);
                    }
                    try {
                        v19 = new Object[2];
                        v19[1] = "Alt POP packet: ClickSlot(slot=%d, button=%d, SWAP)".formatted(new Object[]{var1_2[0], var1_2[1]});
                        v19[0] = var7_5;
                        tB.a(v19);
                        return;
lbl92:
                        // 1 sources

                        // pseudo: 9142926892553013027L ^ var3_1;
                        v20 = 36;
                        v21 = var1_2[1];
                    }
                    catch (MatchException v22) {
                        throw StringDecryptor.a("r", (Object)v22, (long)-994315771968373593L, (long)var3_1);
                    }
                    var15_11 = v20 + v21;
                    try {
                        v23 = var14_9;
                    }
                    catch (MatchException v24) {
                        try {
                            throw StringDecryptor.a("r", (Object)v24, (long)-994315771968373593L, (long)var3_1);
                        }
                        catch (MatchException v25) {
                            try {
                                throw StringDecryptor.a("r", (Object)v25, (long)-994315771968373593L, (long)var3_1);
                            }
                            catch (MatchException v26) {
                                throw StringDecryptor.a("r", (Object)v26, (long)-994315771968373593L, (long)var3_1);
                            }
                        }
                    }
                    {
                        if (!v23) break block39;
                    }
                    v27 = new Object[3];
                    v27[2] = var1_2[0];
                    v27[1] = var5_4;
                    v27[0] = var15_11;
                    tB.n(v27);
                    v28 = new Object[2];
                    v28[1] = "POP RAW: clickSlot=%d, button=%d".formatted(new Object[]{var15_11, var1_2[0]});
                    v28[0] = var9_6;
                    tB.b(v28);
                    break block42;
                }
                try {
                    if (!var2_3) break block40;
                }
                catch (MatchException v29) {
                    throw StringDecryptor.a("r", (Object)v29, (long)-994315771968373593L, (long)var3_1);
                }
                v30 = new Object[3];
                v30[2] = var1_2[0];
                v30[1] = var15_11;
                v30[0] = var11_7;
                sP.d(v30);
                break block42;
            }
            var16_12 = tB.l.player.containerMenu;
            tB.l.gameMode.handleContainerInput(var16_12.containerId, var15_11, var1_2[0], ContainerInput.SWAP, tB.l.player);
        }
        v31 = new Object[2];
        v31[1] = "Alt POP packet: ClickSlot(slot=%d, button=%d, SWAP)".formatted(new Object[]{var15_11, var1_2[0]});
        v31[0] = var7_5;
        tB.a(v31);
    }

    private static void n(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n10 = (Integer)objectArray[2];
        long l10 = (l = r ^ l) ^ 0x93F246A57F7L;
        AbstractContainerMenu abstractContainerMenu = tB.l.player.containerMenu;
        ItemStack itemStack = abstractContainerMenu.getSlot(n).getItem();
        ItemStack itemStack2 = tB.l.player.getInventory().getItem(n10);
        HashedPatchMap.HashGenerator hashGenerator = tB.l.player.connection.decoratedHashOpsGenenerator();
        Int2ObjectOpenHashMap<HashedStack> int2ObjectOpenHashMap = new Int2ObjectOpenHashMap<HashedStack>();
        int2ObjectOpenHashMap.put(n, (HashedStack)((Object)StringDecryptor.a("r", (Object)itemStack2, (Object)hashGenerator, (long)-2662076666986049325L, (long)l)));
        int2ObjectOpenHashMap.put(36 + n10, (HashedStack)((Object)StringDecryptor.a("r", (Object)itemStack, (Object)hashGenerator, (long)-2662076666986049325L, (long)l)));
        CallSite callSite = StringDecryptor.a("r", (Object)abstractContainerMenu.getCarried(), (Object)hashGenerator, (long)-2662076666986049325L, (long)l);
        int n11 = abstractContainerMenu.incrementStateId();
        tB.l.getConnection().send(new ServerboundContainerClickPacket(abstractContainerMenu.containerId, n11, Shorts.checkedCast(n), SignedBytes.checkedCast(n10), ContainerInput.SWAP, int2ObjectOpenHashMap, (HashedStack)((Object)callSite)));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "sendRawClickSlotSwap: slot=%d, button=%d, rev=%d, clicked=%s, hotbar=%s".formatted(n, n10, n11, StringDecryptor.a("\u00fd", (Object)itemStack.getHoverName(), (long)-2720542924245901559L, (long)l), StringDecryptor.a("\u00fd", (Object)itemStack2.getHoverName(), (long)-2720542924245901559L, (long)l));
        objectArray2[0] = l10;
        tB.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public static void o(Object[] objectArray) {
        p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void p(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        String v14 = null;
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object[] v31 = new Object[0];
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        boolean v9 = false;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var12_8 = null;
        long var1_1 = 0L;
        long var3_2 = 0L;
        long var5_3 = 0L;
        long var7_4 = 0L;
        Object var9_5 = null;
        block54: {
            block56: {
                block53: {
                    block52: {
                        block55: {
                            block51: {
                                var1_1 = (Long)var0[0];
                                v0 = var1_1 = tB.r ^ var1_1;
                                var3_2 = v0 ^ 101607703906345L;
                                var5_3 = v0 ^ 89873678149525L;
                                var7_4 = v0 ^ 51846401096909L;
                                var9_5 = StringDecryptor.a("r", (long)-6074714844374286093L, (long)var1_1);
                                try {
                                    v1 = tB.l;
                                }
                                catch (MatchException v2) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v2, (long)-6142772739927055276L, (long)var1_1);
                                    }
                                    catch (MatchException v3) {
                                        throw StringDecryptor.a("r", (Object)v3, (long)-6142772739927055276L, (long)var1_1);
                                    }
                                }
                                {
                                    if (v1.player == null) return;
                                }
                                try {
                                    if (tB.l.getConnection() == null) {
                                        return;
                                    }
                                }
                                catch (MatchException v4) {
                                    throw StringDecryptor.a("r", (Object)v4, (long)-6142772739927055276L, (long)var1_1);
                                }
                                try {
                                    v5 = tB.j;
                                }
                                catch (MatchException v6) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v6, (long)-6142772739927055276L, (long)var1_1);
                                    }
                                    catch (MatchException v7) {
                                        throw StringDecryptor.a("r", (Object)v7, (long)-6142772739927055276L, (long)var1_1);
                                    }
                                }
                                {
                                    var10_6 = v5 != -1;
                                }
                                try {
                                    if (tB.h.isEmpty()) break block51;
                                }
                                catch (MatchException v8) {
                                    throw StringDecryptor.a("r", (Object)v8, (long)-6142772739927055276L, (long)var1_1);
                                }
                                v9 = true;
                                break block55;
                            }
                            v9 = false;
                        }
                        var11_7 = v9;
                        try {
                            v10 = var10_6;
                        }
                        catch (MatchException v11) {
                            try {
                                throw StringDecryptor.a("r", (Object)v11, (long)-6142772739927055276L, (long)var1_1);
                            }
                            catch (MatchException v12) {
                                try {
                                    throw StringDecryptor.a("r", (Object)v12, (long)-6142772739927055276L, (long)var1_1);
                                }
                                catch (MatchException v13) {
                                    throw StringDecryptor.a("r", (Object)v13, (long)-6142772739927055276L, (long)var1_1);
                                }
                            }
                        }
                        {
                            if (v10 || var11_7) break block52;
                        }
                        return;
                    }
                    try {
                        tB.p = true;
                        v14 = "playerActionSwapBack: silent=%b (mod=%s, s%d), alt=%b (depth=%d)";
                        v15 = new Object[5];
                        v15[0] = var10_6;
                        v16 = v15;
                        v17 = v15;
                        v18 = 1;
                        if (tB.i == null) break block53;
                    }
                    catch (MatchException v19) {
                        throw StringDecryptor.a("r", (Object)v19, (long)-6142772739927055276L, (long)var1_1);
                    }
                    v20 = tB.i.c;
                    break block56;
                }
                v20 = "null";
            }
            try {
                v16[v18] = v20;
                v17[2] = tB.k;
                v17[3] = var11_7;
                v17[4] = tB.h.size();
                v21 = new Object[2];
                v21[1] = v14.formatted(v17);
                v21[0] = var5_3;
                tB.b(v21);
                v22 = tB.j;
            }
            catch (MatchException v23) {
                try {
                    throw StringDecryptor.a("r", (Object)v23, (long)-6142772739927055276L, (long)var1_1);
                }
                catch (MatchException v24) {
                    try {
                        throw StringDecryptor.a("r", (Object)v24, (long)-6142772739927055276L, (long)var1_1);
                    }
                    catch (MatchException v25) {
                        try {
                            throw StringDecryptor.a("r", (Object)v25, (long)-6142772739927055276L, (long)var1_1);
                        }
                        catch (MatchException v26) {
                            throw StringDecryptor.a("r", (Object)v26, (long)-6142772739927055276L, (long)var1_1);
                        }
                    }
                }
            }
            {
                if (v22 == -1) break block54;
                // pseudo: if (tB.m < 0) goto lbl106
            }
lbl_1000:
            // 1 sources

            {
                tB.g = true;
                tB.l.getConnection().send(new ServerboundSetCarriedItemPacket(tB.l.player.getInventory().getSelectedSlot()));
                tB.g = false;
                tB.m = -1;
            }
lbl106:
            // 2 sources

            var12_8 = tB.i;
            try {
                tB.i = null;
                tB.j = -1;
                v27 = -1;
            }
            catch (MatchException v28) {
                try {
                    throw StringDecryptor.a("r", (Object)v28, (long)-6142772739927055276L, (long)var1_1);
                }
                catch (MatchException v29) {
                    try {
                        throw StringDecryptor.a("r", (Object)v29, (long)-6142772739927055276L, (long)var1_1);
                    }
                    catch (MatchException v30) {
                        throw StringDecryptor.a("r", (Object)v30, (long)-6142772739927055276L, (long)var1_1);
                    }
                }
            }
            {
                tB.k = v27;
                if (var12_8 == null || var12_8 == lt_.x) break block54;
            }
            v31 = new Object[1];
            v31[0] = var3_2;
            StringDecryptor.a("\u00fd", (Object)lt_.x, (Object)v31, (long)-6101799226930870752L, (long)var1_1);
        }
        while (true) {
            try {
                if (tB.h.isEmpty()) break;
            }
            catch (MatchException v32) {
                try {
                    throw StringDecryptor.a("r", (Object)v32, (long)-6142772739927055276L, (long)var1_1);
                }
                catch (MatchException v33) {
                    throw StringDecryptor.a("r", (Object)v33, (long)-6142772739927055276L, (long)var1_1);
                }
            }
            {
                v34 = new Object[1];
                v34[0] = var7_4;
                tB.l(v34);
                continue;
            }
            break;
        }
        tB.d = false;
        tB.e = false;
        tB.f = false;
    }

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

    private static void q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = r ^ l;
        long l11 = l10 ^ 0x5FC1B0BAE3F9L;
        long l12 = l10 ^ 0x7737AF3D4641L;
        try {
            if (i == lt_.x) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = "popDoubleHand: popping DH silent swap s%d".formatted(k);
                objectArray2[0] = l11;
                tB.b(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = true;
                tB.k(objectArray3);
                i = null;
                j = -1;
                k = -1;
            }
        }
        catch (MatchException matchException) {
            throw StringDecryptor.a("r", (Object)matchException, (long)7974875216853737528L, (long)l);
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
     * Enabled aggressive block sorting
     */
    static {
        r = 75546612836571L;
        long l = r ^ 0x5DF65AAB0C5DL;
        u = new HashMap(13);
        tB.b((String[])new String[3]);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 3544466635486134782L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                y = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = false;
                b = false;
                c = false;
                d = false;
                e = false;
                f = false;
                g = false;
                h = new ArrayDeque();
                i = null;
                j = -1;
                k = -1;
                m = -1;
                tB.n = null;
                o = Collections.synchronizedList(new ArrayList());
                p = false;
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

