/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dx_;
import dev.boze.client.g1;
import dev.boze.client.gT;
import dev.boze.client.gr_;
import dev.boze.client.mixin.MobSpawnerLogicAccessor;
import dev.boze.client.qX;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rU;
import dev.boze.client.rt_;
import dev.boze.client.sQ;
import dev.boze.client.sR;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.FloatControl;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;

public class nZ
extends Module {
    public static final nZ x;
    private final qX y;
    private final rt_ z;
    private final rt_ A;
    private final ModeOption B;
    private final rU C;
    private final Set D;
    private final Set E;
    private final Set F;
    private static final long G;
    private static final Map J;

    public nZ() {
        long l = G ^ 0x32322966E312L;
        long l10 = l ^ 0x72F2AB5C89ABL;
        super("Spawners", "Shows activated and deactivated spawners", ModuleCategory.Render, l10);
        this.y = new qX();
        this.z = new rt_("Activated", qx_.l, "Color for activated spawners");
        this.A = new rt_("Deactivated", qx_.n, "Color for deactivated spawners");
        this.B = new ModeOption("Shape Mode", dx_.Full, "How the boxes are rendered");
        this.C = new rU("Activated Sound", "", "Sound to play when an activated spawner is first detected");
        this.D = Collections.newSetFromMap(new ConcurrentHashMap());
        this.E = Collections.newSetFromMap(new ConcurrentHashMap());
        this.F = Collections.newSetFromMap(new ConcurrentHashMap());
    }

    @EventHandler
    private void a(g1 g12) {
        long l = G ^ 0x1C32770761BBL;
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3501717227602868629L, (long)l);
        this.F.clear();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gr_ gr_2) {
        long l = G ^ 0x2DFBA8B5B4EFL;
        long l10 = l ^ 0x46B178BAD382L;
        int n = di_.b();
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        int n10 = r1.a(objectArray);
        if (n == 0) {
            if (n10 == 0) {
                return;
            }
            this.D.clear();
            this.E.clear();
            n10 = nZ.l.options.renderDistance().get();
        }
        int n11 = n10;
        int n12 = -n11;
        while (n12 <= n11) {
            block11: {
                for (int i = -n11; i <= n11; ++i) {
                    LevelChunk levelChunk = nZ.l.level.getChunkSource().getChunkNow((int)nZ.l.player.getX() / 16 + n12, (int)nZ.l.player.getZ() / 16 + i);
                    if (n != 0) break block11;
                    try {
                        if (levelChunk == null) continue;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    levelChunk.getBlockEntities().values().forEach(blockEntity -> {
                        BlockPos blockPos;
                        long l;
                        long l10;
                        long l11;
                        block15: {
                            long l12 = l11 = G ^ 0x529BC9455B86L;
                            l10 = l12 ^ 0x711E857E9FE1L;
                            l = l12 ^ 0x28214AADF09EL;
                            int n = di_.c();
                            try {
                                if (!(blockEntity instanceof SpawnerBlockEntity)) return;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            SpawnerBlockEntity spawnerBlockEntity = (SpawnerBlockEntity)blockEntity;
                            blockPos = spawnerBlockEntity.getBlockPos();
                            try {
                                if (((MobSpawnerLogicAccessor)((Object)spawnerBlockEntity.getSpawner())).getSpawnDelay() != 20) break block15;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            this.E.add(blockPos);
                            return;
                        }
                        this.D.add(blockPos);
                        if (this.C.b(new Object[0]).isEmpty()) return;
                        if (this.F.contains(blockPos)) return;
                        Object[] objectArray = new Object[4];
                        objectArray[3] = l;
                        objectArray[2] = ".wav";
                        objectArray[1] = this.C.b(new Object[0]);
                        objectArray[0] = sQ.d;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l10;
                        objectArray2[0] = sR.a(objectArray);
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-812426879484700094L, (long)l11);
                        this.F.add(blockPos);
                    });
                }
                ++n12;
            }
            if (n == 0) continue;
        }
    }

    @EventHandler
    private void a(gT gT2) {
        AABB aABB;
        BlockPos blockPos;
        int n;
        Iterator iterator;
        long l;
        block5: {
            long l10 = G ^ 0x5F15D7CF9008L;
            l = l10 ^ 0x6F9E11CE6DCEL;
            iterator = this.D.iterator();
            n = di_.c();
            while (iterator.hasNext()) {
                blockPos = (BlockPos)iterator.next();
                aABB = new AABB(blockPos.getX(), blockPos.getY(), blockPos.getZ(), blockPos.getX() + 1, blockPos.getY() + 1, blockPos.getZ() + 1);
                Object[] objectArray = new Object[5];
                objectArray[4] = (dx_)this.B.a();
                objectArray[3] = this.z.a(new Object[0]);
                objectArray[2] = aABB;
                objectArray[1] = gT2;
                objectArray[0] = l;
                this.y.h(objectArray);
                if (n != 0) {
                    continue;
                }
                break block5;
            }
            iterator = this.E.iterator();
        }
        while (iterator.hasNext()) {
            blockPos = (BlockPos)iterator.next();
            aABB = new AABB(blockPos.getX(), blockPos.getY(), blockPos.getZ(), blockPos.getX() + 1, blockPos.getY() + 1, blockPos.getZ() + 1);
            Object[] objectArray = new Object[5];
            objectArray[4] = (dx_)this.B.a();
            objectArray[3] = this.A.a(new Object[0]);
            objectArray[2] = aABB;
            objectArray[1] = gT2;
            objectArray[0] = l;
            this.y.h(objectArray);
            if (n != 0) continue;
        }
    }

    private void a(Object[] objectArray) {
        this.D.clear();
        this.E.clear();
        this.F.clear();
    }

    /*
     * Unable to fully structure code
     */
    private void b(Object[] var1_1) {
        Object v0 = null;
        Object v2 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        Object var5_4 = null;
        Object var6_5 = null;
        Object var6_6 = null;
        Object var7_7 = null;
        Object var8_8 = null;
        block10: {
            block8: {
                block9: {
                    var4_2 = (File)var1_1[0];
                    var2_3 = (Long)var1_1[1];
                    var2_3 = nZ.G ^ var2_3;
                    var5_4 = StringDecryptor.a("r", (long)-4405804773666207424L, (long)var2_3);
                    v0 = var4_2;
                    if (var5_4 == false) break block8;
                    if (v0 != null) break block9;
                    return;
                }
                v0 = var4_2;
            }
            if (var5_4 == false) { /* pseudo: GOTO lbl30 */ }
            {
                if (true) { // pseudo catch (Exception v2)
                    throw v2;
                }
            }
            if (v0.exists()) break block10;
            return;
        }
        try {
            v0 = var4_2;
lbl30:
            // 2 sources

            var6_5 = AudioSystem.getAudioInputStream(v0);
            var7_7 = AudioSystem.getClip();
            var7_7.open(var6_5);
            var8_8 = (FloatControl)var7_7.getControl(FloatControl.Type.MASTER_GAIN);
            var8_8.setValue(-25.0f);
            var7_7.start();
        }
        catch (Exception var6_6) {
            // empty catch block
        }
    }

    static {
        G = 60506702457717L;
        J = new HashMap(13);
        x = new nZ();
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

