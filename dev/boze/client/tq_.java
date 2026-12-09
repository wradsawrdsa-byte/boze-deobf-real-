/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fW;
import dev.boze.client.lg_;
import dev.boze.client.r1;
import dev.boze.client.tr_;
import dev.boze.client.v9;
import dev.boze.client.w_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tq_
implements MinecraftAccess {
    public static final tq_ a;
    public static boolean b;
    private final float[] c = new float[5];
    private long d = 0L;
    private long e = 0L;
    private int f = 0;
    private final Queue g = new ConcurrentLinkedQueue();
    private static final long h;
    private static final Map k;

    private tq_() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        block18: {
            l11 = (Long)objectArray[0];
            long l12 = (Long)objectArray[1];
            l10 = (l12 = h ^ l12) ^ 0x6D0AD77083A9L;
            l = l11 - this.d;
            CallSite callSite = StringDecryptor.a("r", (long)-3648241219015490370L, (long)l12);
            try {
                if (l11 >= this.e) break block18;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = l11;
            this.b(objectArray2);
            return;
        }
        if (l >= 1000L) {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l10;
            objectArray3[0] = l11;
            this.b(objectArray3);
            return;
        }
        if (l >= 200L) {
            int n;
            int n10 = (int)((float)l / 200.0f);
            for (n = 0; n < 5 - n10; ++n) {
                this.c[5 - (n + 1)] = this.c[5 - (n + 1 + n10)];
            }
            for (n = 0; n < n10; ++n) {
                try {
                    this.c[n] = 0.0f;
                    continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
            }
            this.d += 200L * (long)n10;
        }
        this.e = l11;
    }

    private void b(Object[] objectArray) {
        block4: {
            long l = (Long)objectArray[0];
            long l10 = (Long)objectArray[1];
            l10 = h ^ l10;
            CallSite callSite = StringDecryptor.a("r", (long)-7549174083426738469L, (long)l10);
            for (int i = 0; i < 5; ++i) {
                this.c[i] = 0.0f;
                if (callSite != null) {
                    continue;
                }
                break block4;
            }
            this.d = this.e = l;
        }
    }

    // removed duplicate method

    // removed duplicate method

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        long l10 = (l = h ^ l) ^ 0x7BB91D245D9DL;
        CallSite callSite = StringDecryptor.a("r", (long)5264677834455466223L, (long)l);
        long l11 = System.currentTimeMillis();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = l11;
        this.a(objectArray2);
        this.c[0] = this.c[0] + f;
        CallSite callSite2 = callSite;
        this.f += (int)Math.ceil(f);
        if (StringDecryptor.a("r", (long)5365593351104532990L, (long)l) != false) {
            StringDecryptor.a("r", (Object)new int[1], (long)5190680867459086758L, (long)l);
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=-200)
    public void a(fW fW2) {
        boolean bl;
        boolean bl2;
        long l;
        long l10 = l = h ^ 0x7052A709BF34L;
        long l11 = l10 ^ 0x3BAA77E284ACL;
        long l12 = l10 ^ 0x57E134B1F141L;
        long l13 = l10 ^ 0x293E7F355BE9L;
        int[] nArray = tr_.b();
        try {
            bl2 = fW2.c instanceof ServerboundContainerClickPacket;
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
            if (!bl2) return;
        }
        try {
            try {
                if (fW2.a(new Object[0])) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(1.0f);
            objectArray[0] = l12;
            this.c(objectArray);
            bl = b;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!bl) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        {
            if (tq_.l.player == null) return;
        }
        Object[] objectArray = new Object[3];
        objectArray[0] = tq_.l.player.tickCount;
        objectArray[1] = Float.valueOf(this.a(new Object[]{0}));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        objectArray[2] = Float.valueOf(this.b(objectArray2));
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l11;
        objectArray3[1] = new Object[0];
        objectArray3[0] = "[FastClickBudget @%d] click recorded | bucket[0]=%.1f | total=%.1f".formatted(objectArray);
        ChatUtility.c(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=200)
    public void a(PrePlayerTickEvent var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        boolean v7 = false;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var15_11 = null;
        Object var16_9 = null;
        Object var17_10 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        v0 = var2_2 = tq_.h ^ 4062438411962L;
        var4_3 = v0 ^ 25485659331438L;
        var6_4 = v0 ^ 25745539269790L;
        var8_5 = v0 ^ 79478585423138L;
        var10_6 = v0 ^ 126091890011981L;
        var12_7 = tr_.b();
        try {
            try {
                v1 = new Object[1];
                v1[0] = var4_3;
                if (!r1.a(v1)) {
                    return;
                }
            }
            catch (MatchException v2) {
                throw new RuntimeException(v2);
            }
        }
        catch (MatchException v3) {
            throw new RuntimeException(v3);
        }
        this.f = 0;
        var13_8 = System.currentTimeMillis();
        v4 = new Object[2];
        v4[1] = var6_4;
        v4[0] = var13_8;
        this.a(v4);
        while (this.g.isEmpty() == false) {
            block34: {
                block35: {
                    block33: {
                        var15_11 = (v9)this.g.peek();
                        try {
                            if (var15_11 == null) {
                                return;
                            }
                        }
                        catch (MatchException v5) {
                            throw new RuntimeException(v5);
                        }
                        try {
                            if (var13_8 - var15_11.b < 1000L) break block33;
                        }
                        catch (MatchException v6) {
                            throw new RuntimeException(v6);
                        }
                        v7 = true;
                        break block35;
                    }
                    v7 = false;
                }
                var16_9 = v7;
                try {
                    v8 = var16_9;
                }
                catch (MatchException v9) {
                    try {
                        throw new RuntimeException(v9);
                    }
                    catch (MatchException v10) {
                        try {
                            throw new RuntimeException(v10);
                        }
                        catch (MatchException v11) {
                            throw new RuntimeException(v11);
                        }
                    }
                }
                {
                    if (v8) { /* pseudo: GOTO lbl83 */ }
                    v12 = this;
                }
                v13 = new Object[2];
                v13[1] = Float.valueOf(1.0f);
                v13[0] = var10_6;
                try {
                    if (v12.a(v13) == false) return;
lbl83:
                    // 2 sources

                    v14 = this.g.poll();
                }
                catch (MatchException v15) {
                    throw new RuntimeException(v15);
                }
                var17_10 = (v9)v14;
                try {
                    if (var17_10 == null) continue;
                }
                catch (MatchException v16) {
                    try {
                        throw new RuntimeException(v16);
                    }
                    catch (MatchException v17) {
                        try {
                            throw new RuntimeException(v17);
                        }
                        catch (MatchException v18) {
                            try {
                                throw new RuntimeException(v18);
                            }
                            catch (MatchException v19) {
                                throw new RuntimeException(v19);
                            }
                        }
                    }
                }
                {
                    if (!tq_.b || tq_.l.player == null) break block34;
                }
                v20 = new Object[3];
                v20[2] = var8_5;
                v20[1] = new Object[0];
                v20[0] = "[FastClickBudget @%d] executing deferred click%s".formatted(new Object[]{tq_.l.player.tickCount, var16_9 != false ? " (TIMEOUT)" : ""});
                ChatUtility.c(v20);
            }
            var17_10.a.run();
        }
    }

    static {
        h = 80062671477196L;
        k = new HashMap(13);
        a = new tq_();
        b = false;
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

