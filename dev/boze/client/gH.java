/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a__;
import dev.boze.client.d2;
import dev.boze.client.dN;
import dev.boze.client.jY;
import dev.boze.client.jZ;
import dev.boze.client.k__;
import dev.boze.client.tB;
import dev.boze.client.uE;
import dev.boze.client.uf_;
import dev.boze.client.uh_;
import dev.boze.client.ui_;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class gH
implements MinecraftAccess {
    private static final gH a;
    public a__ b;
    private float c;
    private float d;
    private Vec3 e;
    private boolean f;
    private boolean g;
    private static final long h;

    public static gH a(Object[] objectArray) {
        a__ a__2 = (a__)((Object)objectArray[0]);
        float f = ((Float)objectArray[1]).floatValue();
        float f5 = ((Float)objectArray[2]).floatValue();
        Vec3 vec3 = (Vec3)objectArray[3];
        boolean bl = (Boolean)objectArray[4];
        gH.a.b = a__2;
        gH.a.c = f;
        gH.a.d = f5;
        gH.a.e = vec3;
        gH.a.f = bl;
        gH.a.g = false;
        return a;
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
    public boolean b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        a__ a__2 = (a__)((Object)objectArray[1]);
        ((Boolean)objectArray[2]).booleanValue();
        l = h ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-3779790927427798338L, (long)l);
        if (a__2 != this.b) return true;
        try {
            bl = this.f(new Object[0]);
            if (callSite != null) return bl;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (bl) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        ui_ ui_2;
        long l;
        long l10;
        block70: {
            BlockPos blockPos;
            long l11;
            long l12;
            long l13;
            InteractionHand interactionHand;
            BlockHitResult blockHitResult;
            int n;
            Module module;
            block69: {
                l10 = (Long)objectArray[0];
                module = (Module)objectArray[1];
                k__ k__2 = (k__)((Object)objectArray[2]);
                dN dN2 = (dN)((Object)objectArray[3]);
                int n10 = (Integer)objectArray[4];
                n = (Integer)objectArray[5];
                blockHitResult = (BlockHitResult)objectArray[6];
                interactionHand = (InteractionHand)((Object)objectArray[7]);
                long l14 = l10 = h ^ l10;
                long l15 = l14 ^ 0x56E2CDAFE322L;
                long l16 = l14 ^ 0x22630562A49DL;
                long l17 = l14 ^ 0x746DB5A3D3BAL;
                l13 = l14 ^ 0x3A68FE6C8FBCL;
                l12 = l14 ^ 0x6A35166EC559L;
                l11 = l14 ^ 0x703E9E470554L;
                l = l14 ^ 0x58EA42DBCCCEL;
                ItemStack itemStack = gH.l.player.getItemInHand(interactionHand);
                ui_2 = null;
                blockPos = blockHitResult.getBlockPos();
                CallSite callSite = StringDecryptor.a("r", (long)3166673027267959495L, (long)l10);
                boolean bl = gH.l.level.getBlockState(blockPos).isAir();
                if (!bl) {
                    blockPos.relative(blockHitResult.getDirection());
                }
                if (k__2 == k__.Vanilla) {
                    int n11;
                    block67: {
                        HitResult hitResult;
                        block68: {
                            block66: {
                                block65: {
                                    int n12;
                                    block64: {
                                        try {
                                            n12 = n;
                                            if (callSite != null) break block64;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (n12 == -1) break block65;
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l15;
                                        n12 = tB.c(objectArray2) ? 1 : 0;
                                    }
                                    if (callSite == null) {
                                        try {
                                            if (n12 == 0) break block65;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        Object[] objectArray3 = new Object[1];
                                        objectArray3[0] = l16;
                                        n12 = tB.a(objectArray3);
                                    }
                                    if (callSite != null) return n12 != 0;
                                    try {
                                        if (n12 <= n10) break block65;
                                        return 0 != 0;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                }
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = l12;
                                objectArray4[0] = blockHitResult.getBlockPos();
                                ui_2 = uh_.a(objectArray4);
                                n11 = -1;
                                try {
                                    if (n < 0) break block66;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                n11 = gH.l.player.getInventory().getSelectedSlot();
                                gH.l.player.getInventory().setSelectedSlot(n);
                            }
                            hitResult = gH.l.hitResult;
                            gH.l.hitResult = blockHitResult;
                            int n13 = itemStack.getCount();
                            InteractionResult interactionResult = gH.l.gameMode.useItemOn(gH.l.player, interactionHand, blockHitResult);
                            try {
                                if (!interactionResult.consumesAction()) break block67;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            gH.l.player.swing(interactionHand);
                            boolean bl2 = itemStack.isEmpty();
                            if (bl2) break block68;
                            int n14 = itemStack.getCount();
                            int n15 = n13;
                            if (n14 == n15) break block68;
                            gH.l.gameRenderer.itemInHandRenderer.itemUsed(interactionHand);
                        }
                        if (n11 != -1) {
                            gH.l.player.getInventory().setSelectedSlot(n11);
                        }
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = l;
                        objectArray5[0] = ui_2;
                        uh_.a(objectArray5);
                        gH.l.hitResult = hitResult;
                        return true;
                    }
                    if (n11 != -1) {
                        gH.l.player.getInventory().setSelectedSlot(n11);
                    }
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = l;
                    objectArray6[0] = ui_2;
                    uh_.a(objectArray6);
                    return false;
                }
                int n16 = n;
                if (callSite == null) {
                    try {
                        if (n16 == -1) break block69;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray7 = new Object[5];
                    objectArray7[4] = n;
                    objectArray7[3] = l17;
                    objectArray7[2] = dN2;
                    objectArray7[1] = n10;
                    objectArray7[0] = module;
                    n16 = tB.f(objectArray7) ? 1 : 0;
                }
                if (callSite != null) return n16 != 0;
                if (n16 == 0) {
                    return 0 != 0;
                }
            }
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = l12;
            objectArray8[0] = blockHitResult.getBlockPos();
            ui_2 = uh_.a(objectArray8);
            jZ.a.put(blockPos, System.currentTimeMillis());
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = blockHitResult;
            objectArray9[1] = interactionHand;
            objectArray9[0] = l13;
            uf_.a(objectArray9);
            gH.l.player.swing(interactionHand);
            try {
                if (n == -1) break block70;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = l11;
            objectArray10[0] = module;
            tB.i(objectArray10);
        }
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l;
        objectArray11[0] = ui_2;
        uh_.a(objectArray11);
        gH.a.g = true;
        if (StringDecryptor.a("r", (long)3122824927056812514L, (long)l10) != false) return true;
        StringDecryptor.a("r", (Object)new String[2], (long)3286217382494727000L, (long)l10);
        return true;
    }

    public boolean d(Object[] objectArray) {
        Module module = (Module)objectArray[0];
        d2 d22 = (d2)((Object)objectArray[1]);
        BlockHitResult blockHitResult = (BlockHitResult)objectArray[2];
        long l = (Long)objectArray[3];
        InteractionHand interactionHand = (InteractionHand)((Object)objectArray[4]);
        long l10 = (l = h ^ l) ^ 0x43B71266F67L;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = interactionHand;
        objectArray2[5] = blockHitResult;
        objectArray2[4] = false;
        objectArray2[3] = false;
        objectArray2[2] = l10;
        objectArray2[1] = d22;
        objectArray2[0] = module;
        return this.e(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] objectArray) {
        ui_ ui_2;
        long l;
        block33: {
            HitResult hitResult;
            block34: {
                BlockPos blockPos;
                ItemStack itemStack;
                long l10;
                InteractionHand interactionHand;
                BlockHitResult blockHitResult;
                block35: {
                    ui_ ui_3;
                    block36: {
                        long l11;
                        block32: {
                            Module module = (Module)objectArray[0];
                            d2 d22 = (d2)((Object)objectArray[1]);
                            long l12 = (Long)objectArray[2];
                            boolean bl = (Boolean)objectArray[3];
                            boolean bl2 = (Boolean)objectArray[4];
                            blockHitResult = (BlockHitResult)objectArray[5];
                            interactionHand = (InteractionHand)((Object)objectArray[6]);
                            long l13 = l12 = h ^ l12;
                            l11 = l13 ^ 0x4A0CA352BBE6L;
                            l10 = l13 ^ 0x1A514B50F103L;
                            l = l13 ^ 0x288E1FE5F894L;
                            itemStack = gH.l.player.getItemInHand(interactionHand);
                            blockPos = blockHitResult.getBlockPos();
                            boolean bl3 = gH.l.level.getBlockState(blockPos).isAir();
                            CallSite callSite = StringDecryptor.a("r", (long)2281135004889132701L, (long)l12);
                            if (!bl3) {
                                blockPos.relative(blockHitResult.getDirection());
                            }
                            if (d22 != d2.Packet) break block35;
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l10;
                            objectArray2[0] = blockHitResult.getBlockPos();
                            ui_3 = uh_.a(objectArray2);
                            uE.a.put(blockPos, System.currentTimeMillis());
                            try {
                                if (!bl) break block32;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            jY.m = true;
                            if (bl2) {
                                jY.b = true;
                            }
                            gH.l.gameMode.useItemOn(gH.l.player, interactionHand, blockHitResult);
                            jY.m = false;
                            if (bl2) {
                                jY.b = false;
                            }
                            break block36;
                        }
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = blockHitResult;
                        objectArray3[1] = interactionHand;
                        objectArray3[0] = l11;
                        uf_.a(objectArray3);
                    }
                    gH.l.player.swing(interactionHand);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l;
                    objectArray4[0] = ui_3;
                    uh_.a(objectArray4);
                    gH.a.g = true;
                    return true;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l10;
                objectArray5[0] = blockHitResult.getBlockPos();
                ui_2 = uh_.a(objectArray5);
                hitResult = gH.l.hitResult;
                gH.l.hitResult = blockHitResult;
                int n = itemStack.getCount();
                InteractionResult interactionResult = gH.l.gameMode.useItemOn(gH.l.player, interactionHand, blockHitResult);
                try {
                    if (!interactionResult.consumesAction()) break block33;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                uE.a.put(blockPos, System.currentTimeMillis());
                gH.l.player.swing(interactionHand);
                boolean bl = itemStack.isEmpty();
                if (bl) break block34;
                int n10 = itemStack.getCount();
                if (n10 == n) break block34;
                gH.l.gameRenderer.itemInHandRenderer.itemUsed(interactionHand);
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l;
            objectArray6[0] = ui_2;
            uh_.a(objectArray6);
            gH.l.hitResult = hitResult;
            return true;
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = ui_2;
        uh_.a(objectArray7);
        return false;
    }

    // removed duplicate method

    public boolean f(Object[] objectArray) {
        return this.g;
    }

    static {
        h = 65938532700475L;
        a = new gH();
    }
}

