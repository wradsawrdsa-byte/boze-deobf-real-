/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.c4;
import dev.boze.client.di_;
import dev.boze.client.gT;
import dev.boze.client.j_;
import dev.boze.client.md_;
import dev.boze.client.pI;
import dev.boze.client.qX;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nB
extends Module
implements j_ {
    public static final nB x;
    private final ModeOption y;
    private final rt_ z;
    private final FloatOption A;
    private final qX B;
    private static final long C;
    private static final Map F;

    private nB() {
        long l = C ^ 0x3FD6047AE954L;
        long l10 = l ^ 0x1F9ED12FB7A0L;
        super("BlockHighlight", "Custom block highlight", ModuleCategory.Render, l10);
        this.y = new ModeOption("Mode", c4.Complex, "Mode for drawing highlight\n - Normal: Draw bounding box\n - Flat: Draw face being faced\n - Complex: Draw model parts\n");
        this.z = new rt_("Color", qx_.i, "Color for block highlight");
        this.A = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n");
        this.B = new qX();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gT gT2) {
        Object object;
        VoxelShape voxelShape;
        Direction direction;
        Object object2;
        long l;
        long l10;
        block35: {
            Direction direction2;
            AABB aABB;
            gT gT3;
            nB nB2;
            block37: {
                block36: {
                    AABB aABB2;
                    block34: {
                        l10 = C ^ 0x2567EB6FB73CL;
                        l = l10 ^ 0x51CF3B7D40DDL;
                        object2 = nB.l.hitResult;
                        int n = di_.c();
                        try {
                            if (!(object2 instanceof BlockHitResult)) return;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        BlockHitResult blockHitResult = (BlockHitResult)object2;
                        try {
                            if (blockHitResult.getBlockPos() == null) return;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object2 = blockHitResult.getBlockPos();
                        direction = blockHitResult.getDirection();
                        BlockState blockState = nB.l.level.getBlockState((BlockPos)object2);
                        voxelShape = blockState.getShape(nB.l.level, (BlockPos)object2);
                        aABB2 = null;
                        try {
                            if (!voxelShape.isEmpty()) break;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!(blockState.getBlock() instanceof AirBlock)) return;
                        if (!md_.x.m(new Object[0])) return;
                        Item item = nB.l.player.getMainHandItem().getItem();
                        if (!(item instanceof BlockItem) || md_.x.A.contains(((BlockItem)(object = (BlockItem)item)).getBlock())) {
                            item = nB.l.player.getOffhandItem().getItem();
                            if (!(item instanceof BlockItem)) return;
                            BlockItem blockItem = (BlockItem)item;
                            if (md_.x.A.contains(blockItem.getBlock())) return;
                        }
                        aABB2 = new AABB((BlockPos)object2);
                    }
                    if (!voxelShape.isEmpty()) break;
                    try {
                        if (aABB2 == null) break;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    nB2 = this;
                    gT3 = gT2;
                    aABB = aABB2;
                    if (this.y.a() != c4.Flat) break;
                    direction2 = direction;
                    break;
                }
                direction2 = null;
            }
            Object[] objectArray = new Object[4];
            objectArray[3] = l;
            objectArray[2] = direction2;
            objectArray[1] = aABB;
            objectArray[0] = gT3;
            StringDecryptor.a("\u00fd", (Object)nB2, (Object)objectArray, (long)3245795430395386259L, (long)l10);
            return;
        }
        if (this.y.a() == c4.Complex) {
            object = voxelShape.toAabbs().iterator();
            while (object.hasNext()) {
                AABB aABB = (AABB)object.next();
                Object[] objectArray = new Object[4];
                objectArray[3] = l;
                objectArray[2] = null;
                objectArray[1] = aABB.move((BlockPos)object2);
                objectArray[0] = gT2;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3245795430395386259L, (long)l10);
            }
            return;
        }
        object = voxelShape.bounds();
        Object[] objectArray = new Object[4];
        objectArray[3] = l;
        objectArray[2] = this.y.a() == c4.Flat ? direction : null;
        objectArray[1] = ((AABB)object).move((BlockPos)object2);
        objectArray[0] = gT2;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3245795430395386259L, (long)l10);
    }

    private void a(Object[] objectArray) {
        block2: {
            long l;
            Object object;
            gT gT2;
            block3: {
                gT2 = (gT)objectArray[0];
                object = (AABB)objectArray[1];
                Direction direction = (Direction)objectArray[2];
                long l10 = (Long)objectArray[3];
                long l11 = l10 = C ^ l10;
                l = l11 ^ 0x43714A63DB8DL;
                long l12 = l11 ^ 0x5DE85BDAC3AEL;
                CallSite callSite = StringDecryptor.a("r", (long)-866667634734223452L, (long)l10);
                if (callSite != false) break;
                if (direction == null) break;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l12;
                objectArray2[1] = direction;
                objectArray2[0] = object;
                object = StringDecryptor.a("r", (Object)objectArray2, (long)-1010190868362674601L, (long)l10);
            }
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = Float.valueOf(this.A.a(new Object[0]).floatValue());
            objectArray3[3] = this.z.a(new Object[0]);
            objectArray3[2] = l;
            objectArray3[1] = object;
            objectArray3[0] = gT2;
            this.B.j(objectArray3);
        }
    }

    /*
     * Unable to fully structure code
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        BlockHitResult blockHitResult;
        HitResult hitResult;
        long l = (Long)objectArray[0];
        long l10 = (l = C ^ l) ^ 0xB1C1B1E0363L;
        CallSite callSite = StringDecryptor.a("r", (long)-8156656524313308527L, (long)l);
        Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8337332832606706218L, (long)l);
        if (callSite == false) {
            try {
                if (object == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            object = this.B.a(objectArray2);
        }
        if (object == false) return false;
        HitResult hitResult2 = hitResult = nB.l.hitResult;
        if (callSite == false) {
            try {
                if (!(hitResult2 instanceof BlockHitResult)) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            hitResult2 = hitResult;
        }
        if ((blockHitResult = (BlockHitResult)hitResult2).getBlockPos() == null) return false;
        return true;
    }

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
    @Override
    public boolean b(Object[] objectArray) {
        boolean bl;
        BlockHitResult blockHitResult;
        HitResult hitResult;
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x159663281E8EL;
        CallSite callSite = StringDecryptor.a("r", (long)1115764619490120487L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)974434545316230327L, (long)l) == false) return false;
        HitResult hitResult2 = hitResult = nB.l.hitResult;
        if (callSite == false) {
            try {
                if (!(hitResult2 instanceof BlockHitResult)) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            hitResult2 = hitResult;
        }
        if ((blockHitResult = (BlockHitResult)hitResult2).getBlockPos() == null) return false;
        try {
            bl = this.z.a((Object[])new Object[0]).b instanceof qs_;
            if (callSite != false) return bl;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return false;
        return true;
    }

    static {
        C = 96273972502328L;
        F = new HashMap(13);
        x = new nB();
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

