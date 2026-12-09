/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.tr_;
import dev.boze.client.uP;
import java.lang.invoke.CallSite;
import java.util.Iterator;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.StainedGlassPaneBlock;

public class uO
implements uP,
MinecraftAccess {
    private static final String[] a;
    private static final long b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean o(Object[] objectArray) {
        boolean bl;
        block14: {
            boolean bl2;
            long l;
            block15: {
                block12: {
                    CallSite callSite;
                    block13: {
                        l = (Long)objectArray[0];
                        long l10 = l ^ 0x25F270842449L;
                        int n = (int)(l10 >>> 32);
                        int n10 = (int)(l10 << 32 >>> 48);
                        int n11 = (int)(l10 << 48 >>> 48);
                        Object[] objectArray2 = new Object[4];
                        objectArray2[3] = (int)((char)n11);
                        objectArray2[2] = n10;
                        objectArray2[1] = n;
                        objectArray2[0] = itemStack -> {
                            boolean bl;
                            long l = b ^ 0x789DCE7E6181L;
                            try {
                                bl = itemStack.getItem() == Items.NETHER_STAR;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            return bl;
                        };
                        boolean bl3 = tr_.c(objectArray2);
                        callSite = StringDecryptor.a("r", (long)-4071050746860432678L, (long)l);
                        bl = bl3;
                        if (callSite == false) {
                            block11: {
                                try {
                                    if (bl) break block11;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl = true;
                                break block13;
                            }
                            bl = false;
                        }
                    }
                    if (StringDecryptor.a("r", (long)-4253273224575443087L, (long)l) == false) break block14;
                    try {
                        if (callSite == false) break block12;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl2 = false;
                    break block15;
                }
                bl2 = true;
            }
            StringDecryptor.a("r", (boolean)bl2, (long)-4266277841707196318L, (long)l);
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean p(Object[] objectArray) {
        boolean bl;
        block14: {
            boolean bl2;
            long l;
            block15: {
                block12: {
                    CallSite callSite;
                    block13: {
                        l = (Long)objectArray[0];
                        long l10 = l ^ 0x1F52E2929FF7L;
                        int n = (int)(l10 >>> 32);
                        int n10 = (int)(l10 << 32 >>> 48);
                        int n11 = (int)(l10 << 48 >>> 48);
                        Object[] objectArray2 = new Object[4];
                        objectArray2[3] = (int)((char)n11);
                        objectArray2[2] = n10;
                        objectArray2[1] = n;
                        objectArray2[0] = itemStack -> {
                            boolean bl;
                            long l = b ^ 0x7EEBBE9CE4D9L;
                            try {
                                bl = itemStack.getItem() == Items.PAPER;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            return bl;
                        };
                        boolean bl3 = tr_.c(objectArray2);
                        callSite = StringDecryptor.a("r", (long)8952736367102470500L, (long)l);
                        bl = bl3;
                        if (callSite == false) {
                            block11: {
                                try {
                                    if (bl) break block11;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl = true;
                                break block13;
                            }
                            bl = false;
                        }
                    }
                    if (callSite == false) break block14;
                    try {
                        if (StringDecryptor.a("r", (long)9113257999825407180L, (long)l) == false) break block12;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl2 = false;
                    break block15;
                }
                bl2 = true;
            }
            StringDecryptor.a("r", (boolean)bl2, (long)9194329059399531801L, (long)l);
        }
        return bl;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x610D97E20AEAL;
        CallSite callSite = StringDecryptor.a("r", (long)-3212192910941583823L, (long)l);
        try {
            if (!(uO.l.gui.screen() instanceof ContainerScreen)) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        ContainerScreen containerScreen = (ContainerScreen)uO.l.gui.screen();
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)containerScreen.getTitle(), (long)-3408238103643695740L, (long)l);
        for (String string : a) {
            if (!((String)((Object)callSite2)).toLowerCase().contains(string)) continue;
            return true;
        }
        Iterator iterator = ((ChestMenu)containerScreen.getMenu()).slots.iterator();
        while (iterator.hasNext()) {
            Slot slot = (Slot)iterator.next();
            if (!slot.hasItem()) continue;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = slot.getItem().getItem();
            if (uO.a(objectArray2)) return true;
        }
        return false;
        if (true) { // pseudo catch (MatchException matchException)
            throw matchException;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(Object[] objectArray) {
        Item item = (Item)objectArray[0];
        long l = (Long)objectArray[1];
        l = b ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-508625977898324566L, (long)l);
        Item item2 = item;
        Item item3 = Items.GLASS_PANE;
        if (callSite == false) {
            try {
                if (item2 == item3) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            item2 = item;
            item3 = Items.BARRIER;
        }
        if (item2 == item3) {
            return true;
        }
        boolean bl = item instanceof BlockItem;
        if (callSite != false) return bl;
        if (!bl) return false;
        BlockItem blockItem = (BlockItem)item;
        try {
            if (!(blockItem.getBlock() instanceof StainedGlassPaneBlock)) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
    }

    static {
        b = 107488963404145L;
        a = new String[]{"collectibles", "menu", "selector", "shop", "buy"};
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

