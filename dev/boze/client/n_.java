/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.gY;
import dev.boze.client.gn_;
import dev.boze.client.r1;
import dev.boze.client.rq_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;

public class n_
extends Module {
    public static final n_ x;
    public final rq_ y;
    private final BooleanOption z;
    private static final long A;
    private static final Map D;

    public n_() {
        long l = A ^ 0x52A71361F683L;
        long l10 = l ^ 0x1DB94DA56B6EL;
        super("XRay", "See through blocks\nTo control which blocks to keep opaque:\n - Add block: .xray add <block name>\n - Remove block: .xray del <block name>\n - Add category: .xray category add <ores|valuables>\n - Remove category: .xray category del <ores|valuables>\n - List blocks: .xray list\n - Clear blocks: .xray clear\n", ModuleCategory.Render, l10);
        this.y = new rq_("Blocks", "Blocks to keep opaque");
        this.z = new BooleanOption("Inverse", false, "Inverse block selection");
        this.y.f(new Object[]{list -> {
            long l = A ^ 0x4CC4FBDE2699L;
            long l10 = l ^ 0x2850F72FB6A0L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (r1.a(objectArray)) {
                    n_.l.levelExtractor.allChanged();
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }});
    }

    @EventHandler
    private void a(gn_ gn_2) {
        gn_2.a(new Object[0]);
    }

    @EventHandler
    private void a(gY gY2) {
        gY2.b = 1.0f;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            CallSite callSite = StringDecryptor.a("r", (long)-301812366344149101L, (long)l);
            Minecraft minecraft = n_.l;
            if (callSite == false) {
                try {
                    if (minecraft.levelRenderer == null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                minecraft = n_.l;
            }
            minecraft.levelExtractor.allChanged();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block6: {
            Minecraft minecraft;
            block5: {
                long l = A ^ 0x4C58290F5DA1L;
                int n = di_.b();
                try {
                    minecraft = n_.l;
                    if (n != 0) break block5;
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
                    if (minecraft.levelRenderer == null) break block6;
                }
                minecraft = n_.l;
            }
            minecraft.levelExtractor.allChanged();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        block26: {
            BlockState blockState;
            block29: {
                CallSite callSite;
                BlockState blockState2;
                BlockState blockState3;
                block27: {
                    CallSite callSite2;
                    long l;
                    block28: {
                        blockState3 = (BlockState)objectArray[0];
                        blockState2 = (BlockState)objectArray[1];
                        Direction direction = (Direction)objectArray[2];
                        l = (Long)objectArray[3];
                        bl2 = (Boolean)objectArray[4];
                        long l10 = (l = A ^ l) ^ 0x4E4B378A2275L;
                        callSite2 = StringDecryptor.a("r", (long)-729165092155097478L, (long)l);
                        bl = bl2;
                        if (callSite2 == false) return bl;
                        try {
                            if (bl) break block26;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = blockState3.getBlock();
                        objectArray2[0] = l10;
                        CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-618749411026019551L, (long)l);
                        if (callSite3 == false) break block26;
                        blockState = blockState2;
                        callSite = callSite2;
                        if (l < 0L) break block27;
                        if (callSite == false) break block28;
                        if (blockState.getFaceOcclusionShape(direction.getOpposite()) != Shapes.block()) return true;
                        blockState = blockState2;
                    }
                    if (l < 0L) break block29;
                    callSite = callSite2;
                }
                if (callSite != false) {
                    try {
                        if (blockState.getBlock() != blockState3.getBlock()) return true;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    blockState = blockState2;
                }
            }
            if (!blockState.canOcclude()) return true;
            return false;
        }
        bl = bl2;
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        boolean bl;
        Block block;
        block8: {
            long l = (Long)objectArray[0];
            block = (Block)objectArray[1];
            l = A ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-8379779830139355090L, (long)l);
            bl = this.z.a();
            if (callSite == false) return bl;
            try {
                if (!bl) break block8;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl2 = this.y.a(new Object[0]).contains(block);
            if (bl2) return false;
            return true;
        }
        bl = this.y.a(new Object[0]).contains(block);
        return bl;
    }

    static {
        A = 62504868731937L;
        D = new HashMap(13);
        x = new n_();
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

