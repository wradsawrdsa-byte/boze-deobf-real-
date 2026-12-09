/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.kt_;
import dev.boze.client.oO;
import dev.boze.client.vc_;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;

public class kv_
extends kt_ {
    public static final kv_ Q;
    private final BooleanOption R;
    private int S;
    private static final long T;
    private static final Map ab;

    public kv_() {
        long l = T ^ 0x127D509C2818L;
        long l10 = l ^ 0x787FEF933CC0L;
        long l11 = l10 >>> 16;
        int n = (int)(l10 << 48 >>> 48);
        super(l11, "ChestCount", "Shows chest count in visual range", (char)n);
        this.R = new BooleanOption("DubsOnly", false, "Only count double chests");
    }

    @Override
    public String d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return Integer.toString(this.S);
    }

    @Override
    public String e(Object[] objectArray) {
        String string;
        block4: {
            block2: {
                int n;
                block3: {
                    long l = (Long)objectArray[0];
                    n = this.S;
                    if (l <= 0L) break block2;
                    if (n != 1) break block3;
                    string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kv_.e>";
                    break block4;
                }
                n = 21225;
            }
            string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kv_.e>";
        }
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        long l = T ^ 0x8FFFE557837L;
        String string = oO.b();
        if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
            return;
        }
        this.S = 0;
        Iterator iterator = vc_.a(new Object[0]).iterator();
        while (iterator.hasNext()) {
            BlockEntity blockEntity = (BlockEntity)iterator.next();
            try {
                if (!(blockEntity instanceof ChestBlockEntity)) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            kv_ kv_2 = this;
            if (kv_2.R.a().booleanValue()) {
                BlockState blockState;
                block27: {
                    blockState = kv_.l.level.getBlockState(blockEntity.getBlockPos());
                    try {
                        if (blockState.getBlock() == Blocks.CHEST) break block27;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    BlockState blockState2 = blockState;
                    if (blockState2.getBlock() != Blocks.TRAPPED_CHEST) continue;
                }
                if (blockState.getValue(ChestBlock.TYPE) != ChestType.LEFT) continue;
                ++this.S;
                continue;
            }
            ++this.S;
        }
        return;
    }

    static {
        T = 118009603046417L;
        ab = new HashMap(13);
        Q = new kv_();
    }

    private static String d(byte[] byArray) {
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

