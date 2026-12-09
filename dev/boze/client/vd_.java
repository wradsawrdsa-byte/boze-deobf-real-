/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dN;
import dev.boze.client.fV;
import dev.boze.client.lg_;
import dev.boze.client.mixin.WorldRendererAccessor;
import dev.boze.client.tW;
import dev.boze.client.tx_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket;
import net.minecraft.server.level.BlockDestructionProgress;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class vd_
implements MinecraftAccess {
    public static final vd_ a;
    private final HashMap b = new HashMap();
    private final ConcurrentHashMap c = new ConcurrentHashMap();
    private final ConcurrentHashMap d = new ConcurrentHashMap();
    private final ConcurrentHashMap e = new ConcurrentHashMap();
    private final ConcurrentHashMap f = new ConcurrentHashMap();
    private final HashMap g = new HashMap();
    private final HashMap h = new HashMap();
    private static final long j;
    private static final long k;

    private vd_() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public HashMap a(Object[] objectArray) {
        boolean bl;
        long l;
        block22: {
            block21: {
                l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = j ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)7248748904954794206L, (long)l);
                boolean bl3 = bl2;
                if (callSite != false) {
                    block20: {
                        try {
                            if (!bl3) break block20;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        HashMap hashMap = this.h;
                        if (!hashMap.isEmpty()) return this.h;
                        this.h.putAll(this.d);
                        return this.h;
                    }
                    bl3 = this.g.isEmpty();
                }
                if (bl3) {
                    this.g.putAll(this.b);
                }
                if (StringDecryptor.a("r", (long)7209618755234338489L, (long)l) != false) return this.g;
                try {
                    if (callSite == false) break block21;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = false;
                break block22;
            }
            bl = true;
        }
        StringDecryptor.a("r", (boolean)bl, (long)7118406812082263487L, (long)l);
        return this.g;
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fV var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        Object var4_4 = null;
        Object var5_5 = null;
        Object var6_3 = null;
        Object var7_6 = null;
        block33: {
            block32: {
                var2_2 = vd_.j ^ 63841056114105L;
                var6_3 = var1_1.c;
                var4_4 = vd_.b();
                try {
                    v0 = var6_3;
                }
                catch (MatchException v1) {
                    try {
                        throw new RuntimeException(v1);
                    }
                    catch (MatchException v2) {
                        throw new RuntimeException(v2);
                    }
                }
                {
                    if (v0 instanceof ClientboundBlockDestructionPacket == false) return;
                }
                var5_5 = (ClientboundBlockDestructionPacket)var6_3;
                try {
                    if (vd_.l.player == null) break block32;
                }
                catch (MatchException v3) {
                    try {
                        throw new RuntimeException(v3);
                    }
                    catch (MatchException v4) {
                        try {
                            throw new RuntimeException(v4);
                        }
                        catch (MatchException v5) {
                            throw new RuntimeException(v5);
                        }
                    }
                }
                {
                    if (var5_5.getId() != vd_.l.player.getId()) break block32;
                    return;
                }
            }
            try {
                v6 = this.e.containsKey(var5_5.getId());
            }
            catch (MatchException v7) {
                throw new RuntimeException(v7);
            }
            if (!v6) break block33;
            var6_3 = (BlockPos)this.e.get(var5_5.getId());
            try {
                v8 = var6_3;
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
                        try {
                            throw new RuntimeException(v11);
                        }
                        catch (MatchException v12) {
                            try {
                                throw new RuntimeException(v12);
                            }
                            catch (MatchException v13) {
                                throw new RuntimeException(v13);
                            }
                        }
                    }
                }
            }
            {
                if (v8.equals(var5_5.getPos())) break block33;
                v14 = lg_.x.S.a();
            }
            if (!v14.booleanValue()) { /* pseudo: GOTO lbl101 */ }
            v15 = this.f;
            v16 = var5_5.getId();
            if (v15.containsKey(v16)) {
                var7_6 = (BlockPos)this.f.get(var5_5.getId());
                this.c.remove(var7_6);
                this.d.remove(var7_6);
            }
            try {
                this.f.put(var5_5.getId(), var6_3);
                break block33;
lbl101:
                // 1 sources

                this.c.remove(var6_3);
                this.d.remove(var6_3);
            }
            catch (MatchException v17) {
                throw new RuntimeException(v17);
            }
        }
        this.c.put(var5_5.getPos(), System.currentTimeMillis());
        this.d.put(var5_5.getPos(), this.d.getOrDefault(var5_5.getPos(), Float.valueOf(0.0f)));
        this.e.put(var5_5.getId(), var5_5.getPos());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        block5: {
            long l = j ^ 0x39000D0817F7L;
            boolean bl = vd_.c();
            try {
                if (!bl) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (rotationEvent.a(new Object[0]) != RotationMode.Grim) break block5;
            return;
        }
        this.g.clear();
        this.h.clear();
        this.b.clear();
        ((WorldRendererAccessor)((Object)vd_.l.level)).getBlockBreakingInfos().values().forEach(blockDestructionProgress -> {
            block2: {
                Comparable<BlockDestructionProgress> comparable;
                float f;
                block3: {
                    long l = j ^ 0xB3B7ED0A19L;
                    f = Math.min(1.0f, Math.max((float)blockDestructionProgress.getProgress() / 8.0f, 0.125f));
                    boolean bl = vd_.c();
                    try {
                        comparable = blockDestructionProgress;
                        if (!bl) break block2;
                        if (comparable.getId() != vd_.l.player.getId()) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    f = Mth.clamp((float)vd_.l.gameMode.getDestroyStage() * 0.1f, 0.0f, 1.0f);
                }
                this.b.put(blockDestructionProgress.getPos(), Float.valueOf(f));
                this.c.put(blockDestructionProgress.getPos(), System.currentTimeMillis());
                this.d.put(blockDestructionProgress.getPos(), Float.valueOf(f));
                comparable = this.e.put(blockDestructionProgress.getId(), blockDestructionProgress.getPos());
            }
        });
        this.c.entrySet().forEach(this::lambda$onRotate$1);
        this.d.replaceAll(this::a);
    }

    private float a(BlockPos blockPos, float f) {
        long l;
        long l10 = l = j ^ 0x7F1001FC0F89L;
        long l11 = l10 ^ 0x3CEABC42D4E5L;
        long l12 = l10 ^ 0x1A281534DF7EL;
        try {
            if (this.b.containsKey(blockPos)) {
                return f;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        BlockState blockState = vd_.l.level.getBlockState(blockPos);
        Object[] objectArray = new Object[3];
        objectArray[2] = l12;
        objectArray[1] = dN.Alt;
        objectArray[0] = blockState;
        int n = tx_.d(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = vd_.l.player.getInventory().getItem(n);
        objectArray2[1] = l11;
        objectArray2[0] = blockPos;
        float f5 = tW.a(objectArray2);
        return Math.min(1.0f, f + f5 * (1.0f / lg_.x.R.a(new Object[0]).floatValue()));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRotate$1(Map.Entry var1_1) {
        var2_2 = vd_.j ^ 113412846848525L;
        var4_3 = var2_2 ^ 97689517295567L;
        var6_4 = vd_.b();
        try {
            v0 = vd_.l.level.getBlockState((BlockPos)var1_1.getKey()).isAir();
            if (var6_4 != false) return;
        }
        catch (MatchException v1) {
            try {
                throw new RuntimeException(v1);
            }
            catch (MatchException v2) {
                try {
                    throw new RuntimeException(v2);
                }
                catch (MatchException v3) {
                    try {
                        throw new RuntimeException(v3);
                    }
                    catch (MatchException v4) {
                        try {
                            throw new RuntimeException(v4);
                        }
                        catch (MatchException v5) {
                            try {
                                throw new RuntimeException(v5);
                            }
                            catch (MatchException v6) {
                                throw new RuntimeException(v6);
                            }
                        }
                    }
                }
            }
        }
        {
            if (v0) { /* pseudo: GOTO lbl56 */ }
            cfr_temp_0 = System.currentTimeMillis() - (Long)var1_1.getValue() - vd_.k;
            if ((cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1)) > 0) { /* pseudo: GOTO lbl56 */ }
        }
        v7 = new Object[2];
        v7[1] = var4_3;
        v7[0] = (BlockPos)var1_1.getKey();
        if (this.a(v7) != vd_.l.player.getId()) return;
        try {
            try {
                if (vd_.l.gameMode.isDestroying() != false) return;
            }
            catch (MatchException v8) {
                throw new RuntimeException(v8);
            }
lbl56:
            // 3 sources

            this.c.remove(var1_1.getKey());
            this.d.remove(var1_1.getKey());
            var7_5 = var1_1;
            // pseudo: v0 = this.f.entrySet().removeIf((Predicate<Map.Entry>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRotate$2(java.util.Map$Entry java.util.Map$Entry ), (Ljava/util/Map$Entry;)Z)((Map.Entry)var7_5));
            return;
        }
        catch (MatchException v9) {
            throw new RuntimeException(v9);
        }
    }

    private static /* synthetic */ boolean lambda$onRotate$2(Map.Entry entry, Map.Entry entry2) {
        return ((BlockPos)entry2.getValue()).equals(entry.getKey());
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        j = 8006479671483L;
        long l = j ^ 0x65395D74CDF1L;
        if (vd_.b()) {
            vd_.b((boolean)true);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -7794413209745561260L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                k = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new vd_();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

