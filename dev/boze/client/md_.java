/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a__;
import dev.boze.client.b8;
import dev.boze.client.gH;
import dev.boze.client.lg_;
import dev.boze.client.lt_;
import dev.boze.client.uf_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class md_
extends Module {
    public static final md_ x;
    private final BooleanOption y;
    private int z;
    public final List A;
    private static final long B;
    private static final Map E;

    public md_() {
        long l;
        long l10 = l = B ^ 0x6A092C80245L;
        long l11 = l10 ^ 0x3EB81F76C483L;
        long l12 = l10 ^ 0x1807466E01BFL;
        super("AirPlace", "Place blocks in the air", ModuleCategory.Misc, l12);
        this.y = new BooleanOption("LiquidPlace", false, "Also place in water and lava");
        this.z = 0;
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        this.A = md_.c(objectArray);
    }

    private static List c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        Block[] blockArray = new Block[]{};
        blockArray[0] = Blocks.AIR;
        blockArray[1] = Blocks.REDSTONE_WIRE;
        blockArray[2] = Blocks.CARROTS;
        blockArray[3] = Blocks.POTATOES;
        blockArray[4] = Blocks.NETHER_WART;
        blockArray[5] = Blocks.REDSTONE_TORCH;
        blockArray[0] = Blocks.TORCH;
        blockArray[0] = Blocks.ACACIA_BUTTON;
        blockArray[0] = Blocks.BAMBOO_BUTTON;
        blockArray[0] = Blocks.BIRCH_BUTTON;
        blockArray[0] = Blocks.CHERRY_BUTTON;
        blockArray[0] = Blocks.CRIMSON_BUTTON;
        blockArray[0] = Blocks.DARK_OAK_BUTTON;
        blockArray[0] = Blocks.JUNGLE_BUTTON;
        blockArray[0] = Blocks.MANGROVE_BUTTON;
        blockArray[0] = Blocks.OAK_BUTTON;
        blockArray[0] = Blocks.PALE_OAK_BUTTON;
        blockArray[0] = Blocks.POLISHED_BLACKSTONE_BUTTON;
        blockArray[0] = Blocks.SPRUCE_BUTTON;
        blockArray[0] = Blocks.STONE_BUTTON;
        blockArray[0] = Blocks.WARPED_BUTTON;
        blockArray[0] = Blocks.DANDELION;
        blockArray[0] = Blocks.POPPY;
        blockArray[0] = Blocks.BLUE_ORCHID;
        blockArray[0] = Blocks.ALLIUM;
        blockArray[0] = Blocks.AZURE_BLUET;
        blockArray[0] = Blocks.RED_TULIP;
        blockArray[0] = Blocks.ORANGE_TULIP;
        blockArray[0] = Blocks.WHITE_TULIP;
        blockArray[0] = Blocks.PINK_TULIP;
        blockArray[0] = Blocks.OXEYE_DAISY;
        blockArray[0] = Blocks.CORNFLOWER;
        blockArray[0] = Blocks.LILY_OF_THE_VALLEY;
        blockArray[0] = Blocks.WITHER_ROSE;
        blockArray[0] = Blocks.SUNFLOWER;
        blockArray[0] = Blocks.LILAC;
        blockArray[0] = Blocks.ROSE_BUSH;
        blockArray[0] = Blocks.PEONY;
        blockArray[0] = Blocks.TORCHFLOWER;
        blockArray[0] = Blocks.PITCHER_PLANT;
        blockArray[0] = Blocks.PINK_PETALS;
        blockArray[0] = Blocks.FLOWERING_AZALEA;
        blockArray[0] = Blocks.AZALEA;
        blockArray[0] = Blocks.FERN;
        blockArray[0] = Blocks.LARGE_FERN;
        blockArray[0] = Blocks.DEAD_BUSH;
        blockArray[0] = Blocks.SEAGRASS;
        blockArray[0] = Blocks.TALL_SEAGRASS;
        blockArray[0] = Blocks.CRIMSON_ROOTS;
        blockArray[0] = Blocks.WARPED_ROOTS;
        blockArray[0] = Blocks.NETHER_SPROUTS;
        blockArray[0] = Blocks.CRIMSON_FUNGUS;
        blockArray[0] = Blocks.WARPED_FUNGUS;
        blockArray[0] = Blocks.BAMBOO_SAPLING;
        blockArray[0] = Blocks.MANGROVE_PROPAGULE;
        blockArray[0] = Blocks.CHERRY_SAPLING;
        blockArray[0] = Blocks.SPORE_BLOSSOM;
        blockArray[0] = Blocks.HANGING_ROOTS;
        blockArray[0] = Blocks.BIG_DRIPLEAF;
        blockArray[0] = Blocks.BIG_DRIPLEAF_STEM;
        blockArray[0] = Blocks.SMALL_DRIPLEAF;
        blockArray[0] = Blocks.SWEET_BERRY_BUSH;
        blockArray[0] = Blocks.CAVE_VINES;
        blockArray[0] = Blocks.CAVE_VINES_PLANT;
        blockArray[0] = Blocks.TWISTING_VINES;
        blockArray[0] = Blocks.TWISTING_VINES_PLANT;
        blockArray[0] = Blocks.WEEPING_VINES;
        blockArray[0] = Blocks.WEEPING_VINES_PLANT;
        blockArray[0] = Blocks.GLOW_LICHEN;
        blockArray[0] = Blocks.SCULK_VEIN;
        blockArray[0] = Blocks.TALL_GRASS;
        blockArray[0] = Blocks.SHORT_GRASS;
        blockArray[0] = Blocks.OAK_SAPLING;
        blockArray[0] = Blocks.SPRUCE_SAPLING;
        blockArray[0] = Blocks.BIRCH_SAPLING;
        blockArray[0] = Blocks.JUNGLE_SAPLING;
        blockArray[0] = Blocks.ACACIA_SAPLING;
        blockArray[0] = Blocks.DARK_OAK_SAPLING;
        blockArray[0] = Blocks.OAK_DOOR;
        blockArray[0] = Blocks.IRON_DOOR;
        blockArray[0] = Blocks.SPRUCE_DOOR;
        blockArray[0] = Blocks.BIRCH_DOOR;
        blockArray[0] = Blocks.JUNGLE_DOOR;
        blockArray[0] = Blocks.ACACIA_DOOR;
        blockArray[0] = Blocks.CHERRY_DOOR;
        blockArray[0] = Blocks.DARK_OAK_DOOR;
        blockArray[0] = Blocks.PALE_OAK_DOOR;
        blockArray[0] = Blocks.MANGROVE_DOOR;
        blockArray[0] = Blocks.BAMBOO_DOOR;
        blockArray[0] = Blocks.CRIMSON_DOOR;
        blockArray[0] = Blocks.WARPED_DOOR;
        blockArray[0] = Blocks.STONE_PRESSURE_PLATE;
        blockArray[0] = Blocks.OAK_PRESSURE_PLATE;
        blockArray[0] = Blocks.SPRUCE_PRESSURE_PLATE;
        blockArray[0] = Blocks.BIRCH_PRESSURE_PLATE;
        blockArray[0] = Blocks.JUNGLE_PRESSURE_PLATE;
        blockArray[0] = Blocks.ACACIA_PRESSURE_PLATE;
        blockArray[0] = Blocks.CHERRY_PRESSURE_PLATE;
        blockArray[0] = Blocks.DARK_OAK_PRESSURE_PLATE;
        blockArray[0] = Blocks.PALE_OAK_PRESSURE_PLATE;
        blockArray[0] = Blocks.MANGROVE_PRESSURE_PLATE;
        blockArray[0] = Blocks.BAMBOO_PRESSURE_PLATE;
        blockArray[0] = Blocks.LIGHT_WEIGHTED_PRESSURE_PLATE;
        blockArray[0] = Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE;
        blockArray[0] = Blocks.CRIMSON_PRESSURE_PLATE;
        blockArray[0] = Blocks.WARPED_PRESSURE_PLATE;
        blockArray[0] = Blocks.POLISHED_BLACKSTONE_PRESSURE_PLATE;
        blockArray[0] = Blocks.MOSS_CARPET;
        blockArray[0] = Blocks.PALE_MOSS_CARPET;
        blockArray[0] = Blocks.SOUL_TORCH;
        blockArray[0] = Blocks.COPPER_TORCH;
        blockArray[0] = Blocks.WHEAT;
        blockArray[0] = Blocks.BEETROOTS;
        blockArray[0] = Blocks.MELON_STEM;
        blockArray[0] = Blocks.PUMPKIN_STEM;
        blockArray[0] = Blocks.TORCHFLOWER_CROP;
        blockArray[0] = Blocks.PITCHER_CROP;
        blockArray[0] = Blocks.OAK_SIGN;
        blockArray[0] = Blocks.SPRUCE_SIGN;
        blockArray[0] = Blocks.BIRCH_SIGN;
        blockArray[0] = Blocks.ACACIA_SIGN;
        blockArray[0] = Blocks.CHERRY_SIGN;
        blockArray[0] = Blocks.JUNGLE_SIGN;
        blockArray[0] = Blocks.DARK_OAK_SIGN;
        blockArray[0] = Blocks.PALE_OAK_SIGN;
        blockArray[0] = Blocks.MANGROVE_SIGN;
        blockArray[0] = Blocks.BAMBOO_SIGN;
        blockArray[0] = Blocks.CRIMSON_SIGN;
        blockArray[0] = Blocks.WARPED_SIGN;
        blockArray[0] = Blocks.OAK_HANGING_SIGN;
        blockArray[0] = Blocks.SPRUCE_HANGING_SIGN;
        blockArray[0] = Blocks.BIRCH_HANGING_SIGN;
        blockArray[0] = Blocks.ACACIA_HANGING_SIGN;
        blockArray[0] = Blocks.CHERRY_HANGING_SIGN;
        blockArray[0] = Blocks.JUNGLE_HANGING_SIGN;
        blockArray[0] = Blocks.DARK_OAK_HANGING_SIGN;
        blockArray[0] = Blocks.PALE_OAK_HANGING_SIGN;
        blockArray[0] = Blocks.CRIMSON_HANGING_SIGN;
        blockArray[0] = Blocks.WARPED_HANGING_SIGN;
        blockArray[0] = Blocks.MANGROVE_HANGING_SIGN;
        blockArray[0] = Blocks.BAMBOO_HANGING_SIGN;
        blockArray[0] = Blocks.CANDLE;
        blockArray[0] = Blocks.AMETHYST_CLUSTER;
        blockArray[0] = Blocks.SMALL_AMETHYST_BUD;
        blockArray[0] = Blocks.MEDIUM_AMETHYST_BUD;
        blockArray[0] = Blocks.LARGE_AMETHYST_BUD;
        blockArray[0] = Blocks.TUBE_CORAL;
        blockArray[0] = Blocks.BRAIN_CORAL;
        blockArray[0] = Blocks.BUBBLE_CORAL;
        blockArray[0] = Blocks.FIRE_CORAL;
        blockArray[0] = Blocks.HORN_CORAL;
        blockArray[0] = Blocks.DEAD_TUBE_CORAL;
        blockArray[0] = Blocks.DEAD_BRAIN_CORAL;
        blockArray[0] = Blocks.DEAD_BUBBLE_CORAL;
        blockArray[0] = Blocks.DEAD_FIRE_CORAL;
        blockArray[0] = Blocks.DEAD_HORN_CORAL;
        blockArray[0] = Blocks.TUBE_CORAL_FAN;
        blockArray[0] = Blocks.BRAIN_CORAL_FAN;
        blockArray[0] = Blocks.BUBBLE_CORAL_FAN;
        blockArray[0] = Blocks.FIRE_CORAL_FAN;
        blockArray[0] = Blocks.HORN_CORAL_FAN;
        blockArray[0] = Blocks.DEAD_TUBE_CORAL_FAN;
        blockArray[0] = Blocks.DEAD_BRAIN_CORAL_FAN;
        blockArray[0] = Blocks.DEAD_BUBBLE_CORAL_FAN;
        blockArray[0] = Blocks.DEAD_FIRE_CORAL_FAN;
        blockArray[0] = Blocks.DEAD_HORN_CORAL_FAN;
        blockArray[0] = Blocks.RAIL;
        blockArray[0] = Blocks.POWERED_RAIL;
        blockArray[0] = Blocks.DETECTOR_RAIL;
        blockArray[0] = Blocks.ACTIVATOR_RAIL;
        blockArray[0] = Blocks.REPEATER;
        blockArray[0] = Blocks.COMPARATOR;
        blockArray[0] = Blocks.OPEN_EYEBLOSSOM;
        blockArray[0] = Blocks.CLOSED_EYEBLOSSOM;
        blockArray[0] = Blocks.SCAFFOLDING;
        blockArray[0] = Blocks.BELL;
        blockArray[0] = Blocks.CAKE;
        blockArray[0] = Blocks.TRIPWIRE_HOOK;
        blockArray[0] = Blocks.VINE;
        blockArray[0] = Blocks.POINTED_DRIPSTONE;
        blockArray[0] = Blocks.LEAF_LITTER;
        blockArray[0] = Blocks.CACTUS;
        blockArray[0] = Blocks.CACTUS_FLOWER;
        blockArray[0] = Blocks.BAMBOO;
        blockArray[0] = Blocks.SEA_PICKLE;
        blockArray[0] = Blocks.SUGAR_CANE;
        ArrayList<Block> arrayList = new ArrayList<Block>(Arrays.asList(blockArray));
        arrayList.addAll(Blocks.CARPET.asList());
        arrayList.addAll(Blocks.BANNER.asList());
        arrayList.addAll(Blocks.DYED_CANDLE.asList());
        arrayList.addAll(Blocks.COPPER_DOOR.asList());
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH gH2) {
        boolean bl;
        Object object;
        long l;
        block70: {
            block67: {
                boolean bl2;
                Object object2;
                Object object3;
                boolean bl3;
                Object object4;
                long l10;
                long l11;
                block66: {
                    boolean bl4;
                    boolean bl5;
                    block69: {
                        block65: {
                            Item item;
                            boolean bl6;
                            block68: {
                                block64: {
                                    Item item2;
                                    block63: {
                                        int n;
                                        long l12;
                                        long l13 = l12 = B ^ 0x6DB979FB9D0BL;
                                        l11 = l13 ^ 0x3AB815D91335L;
                                        l = l13 ^ 0x2D6B669B7650L;
                                        l10 = l13 ^ 0x54F6D38CFEEBL;
                                        String string = b8.b();
                                        try {
                                            if (gH2.b == a__.Vanilla) {
                                                return;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
                                        try {
                                            n = this.z--;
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
                                            if (n <= 0) break block63;
                                        }
                                        try {
                                            if (md_.l.options.keyUse.isDown()) {
                                                return;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
                                        this.z = 0;
                                    }
                                    object4 = md_.l.player.getMainHandItem().getItem();
                                    try {
                                        item2 = object4;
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
                                        if (!(item2 instanceof BlockItem)) break block64;
                                    }
                                    BlockItem blockItem = (BlockItem)object4;
                                    try {
                                        if (this.A.contains(blockItem.getBlock())) break block64;
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    bl6 = true;
                                    break block68;
                                }
                                bl6 = false;
                            }
                            bl3 = bl6;
                            object3 = md_.l.player.getOffhandItem().getItem();
                            try {
                                item = object3;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException4) {
                                    throw new RuntimeException(matchException4);
                                }
                            }
                            {
                                if (!(item instanceof BlockItem)) break block65;
                            }
                            object4 = (BlockItem)object3;
                            try {
                                if (this.A.contains(((BlockItem)object4).getBlock())) break block65;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            bl5 = true;
                            break block69;
                        }
                        bl5 = false;
                    }
                    boolean bl7 = bl5;
                    try {
                        bl4 = bl3;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException5) {
                            try {
                                throw new RuntimeException(matchException5);
                            }
                            catch (MatchException matchException6) {
                                throw new RuntimeException(matchException6);
                            }
                        }
                    }
                    {
                        if (bl4 || bl7) break block66;
                    }
                    return;
                }
                if (!lg_.x.H.a().booleanValue()) {
                    InteractionHand interactionHand;
                    LocalPlayer localPlayer;
                    InteractionHand interactionHand2;
                    boolean bl8;
                    Object object5;
                    object3 = md_.l.hitResult;
                    try {
                        object5 = object3;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException7) {
                            throw new RuntimeException(matchException7);
                        }
                    }
                    {
                        if (!(object5 instanceof BlockHitResult)) return;
                    }
                    object4 = (BlockHitResult)object3;
                    try {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l11;
                        objectArray[0] = object4;
                        bl8 = this.a(objectArray);
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException8) {
                            throw new RuntimeException(matchException8);
                        }
                    }
                    {
                        if (!bl8) return;
                    }
                    if (!md_.l.options.keyUse.isDown()) return;
                    object3 = new BlockHitResult(((HitResult)object4).getLocation(), ((BlockHitResult)object4).getDirection(), ((BlockHitResult)object4).getBlockPos(), ((BlockHitResult)object4).isInside());
                    try {
                        interactionHand2 = bl3 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = object3;
                        objectArray[1] = interactionHand2;
                        objectArray[0] = l10;
                        uf_.a(objectArray);
                        localPlayer = md_.l.player;
                        interactionHand = bl3 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    localPlayer.swing(interactionHand);
                    this.z = 4;
                    return;
                }
                object3 = md_.l.hitResult;
                try {
                    object2 = object3;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException9) {
                        throw new RuntimeException(matchException9);
                    }
                }
                {
                    if (!(object2 instanceof BlockHitResult)) return;
                }
                object4 = (BlockHitResult)object3;
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l11;
                    objectArray[0] = object4;
                    bl2 = this.a(objectArray);
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException10) {
                        throw new RuntimeException(matchException10);
                    }
                }
                {
                    if (!bl2) return;
                }
                try {
                    if (!md_.l.options.keyUse.isDown()) return;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException11) {
                        throw new RuntimeException(matchException11);
                    }
                }
                {
                    object = object4;
                    if (bl3) break block67;
                }
                bl = true;
                break block70;
            }
            bl = false;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = bl;
        objectArray[1] = l;
        objectArray[0] = object;
        md_.b(objectArray);
        this.z = 4;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        BlockHitResult blockHitResult = (BlockHitResult)objectArray[0];
        long l = (Long)objectArray[1];
        l = B ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-8570442891379291360L, (long)l);
        boolean bl = md_.l.level.getBlockState(blockHitResult.getBlockPos()).isAir();
        if (callSite != null) {
            try {
                if (bl) {
                    return true;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.y.a();
        }
        if (callSite == null) return bl;
        try {
            if (!bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = md_.l.level.getBlockState(blockHitResult.getBlockPos()).getFluidState().isEmpty();
        if (bl2) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static void b(Object[] objectArray) {
        Object object;
        long l;
        long l10;
        long l11;
        boolean bl;
        long l12;
        BlockHitResult blockHitResult;
        block12: {
            long l13;
            block13: {
                blockHitResult = (BlockHitResult)objectArray[0];
                l12 = (Long)objectArray[1];
                bl = (Boolean)objectArray[2];
                long l14 = l12 = B ^ l12;
                long l15 = l14 ^ 0x123A7547CFFAL;
                l11 = l14 ^ 0x29DE6F8E4D8CL;
                l10 = l14 ^ 0x16C6017BA967L;
                l13 = l14 ^ 0x3646DA1D0C62L;
                l = l14 ^ 0x10FD330A4A8DL;
                CallSite callSite = StringDecryptor.a("r", (long)-1411108506126078395L, (long)l12);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l15;
                object = StringDecryptor.a("r", (Object)objectArray2, (long)-1331876430902159859L, (long)l12);
                if (callSite == null) break block12;
                if (object == false) break block13;
                return;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l13;
            StringDecryptor.a("\u00fd", (Object)lt_.x, (Object)objectArray3, (long)-1213634878735409353L, (long)l12);
            object = bl;
        }
        InteractionHand interactionHand = object != false ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        if (l12 > 0L) {
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l10;
            objectArray4[0] = interactionHand;
            uf_.a(objectArray4);
            md_.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
            interactionHand = bl ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
        }
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = blockHitResult;
        objectArray5[1] = interactionHand;
        objectArray5[0] = l;
        uf_.a(objectArray5);
        LocalPlayer localPlayer = md_.l.player;
        InteractionHand interactionHand2 = bl ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
        if (l12 >= 0L) {
            localPlayer.swing(interactionHand2);
            md_.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
            localPlayer = md_.l.player;
            interactionHand2 = bl ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        }
        localPlayer.swing(interactionHand2);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l11;
        StringDecryptor.a("\u00fd", (Object)lt_.x, (Object)objectArray6, (long)-1227380047629843579L, (long)l12);
    }

    static {
        B = 115863287874102L;
        E = new HashMap(13);
        x = new md_();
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

