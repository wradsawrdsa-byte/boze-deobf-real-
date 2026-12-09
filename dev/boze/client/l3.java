/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.bo_;
import dev.boze.client.d6;
import dev.boze.client.nL;
import dev.boze.client.rH;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorStandItem;
import net.minecraft.world.item.BedItem;
import net.minecraft.world.item.EmptyMapItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class l3
extends Module {
    public static final l3 x;
    private final ModeOption y;
    private final rH z;
    private final IntOption A;
    private final BooleanOption B;
    private Player C;
    private final HashSet D;
    private final HashSet E;
    private static final long F;
    private static final Map I;

    private l3() {
        long l = F ^ 0x534A2AB6F6B2L;
        long l10 = l ^ 0x6AB30E24BA7L;
        super("MurderMystery", "Detects murderer based on the item they're holding\n", ModuleCategory.Legit, l10);
        this.y = new ModeOption("Weapon", bo_.Sword, "Weapon to detect\n - Sword: Detects any sword\n - Custom: Detects custom item\n - Hypixel: WIP advanced mode for Hypixel\nCommand to specify custom mode item:\n.set murdermystery item <item>\n");
        this.z = new rH("Item", "Murderer's weapon");
        this.A = new IntOption("Range", 100, 10, 250, 5, "Range within to check for weapon");
        this.B = new BooleanOption("BowWarning", true, "If you're the murderer, warns you when others have bows", () -> {
            boolean bl;
            long l = F ^ 0x373CAD9855B8L;
            try {
                bl = this.y.a() == bo_.Hypixel;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.C = null;
        this.D = new HashSet();
        this.E = new HashSet();
    }

    private void a(Object[] objectArray) {
        this.C = null;
        this.D.clear();
        this.E.clear();
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-465987256283931265L, (long)l);
    }

    @EventHandler
    public void a(RotationEvent rotationEvent) {
        long l;
        long l10 = l = F ^ 0x2CFEB6F4233CL;
        long l11 = l10 ^ 0x550DFE288510L;
        long l12 = l10 ^ 0x658F63D0B127L;
        try {
            if (rotationEvent.a(new Object[0]) == RotationMode.NCP) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            if (d6.a(objectArray).a(new Object[0]).m(objectArray2)) {
                this.a(new Object[0]);
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        l3.l.level.players().forEach(this::lambda$onRotate$0);
    }

    /*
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
    private boolean b(Object[] objectArray) {
        ItemStack itemStack = (ItemStack)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = F ^ l) ^ 0x6FF237C7B959L;
        Item item = itemStack.getItem();
        CallSite callSite = StringDecryptor.a("r", (long)-7321073175291729802L, (long)l);
        boolean bl = itemStack.isEmpty();
        if (callSite == false) return bl;
        if (bl) {
            return false;
        }
        Enum enum_ = this.y.a();
        bo_ bo_2 = bo_.Hypixel;
        if (l > 0L) {
            block37: {
                try {
                    if (enum_ != bo_2) break block37;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl2 = item instanceof EmptyMapItem;
                if (bl2) return false;
                boolean bl3 = item instanceof MapItem;
                if (bl3) return false;
                boolean bl4 = item instanceof ArmorStandItem;
                if (bl4) return false;
                boolean bl5 = item instanceof BedItem;
                if (bl5) return false;
                boolean bl6 = itemStack.is(ItemTags.SWORDS);
                if (!bl6) return true;
                return false;
            }
            enum_ = this.y.a();
            bo_2 = bo_.Sword;
        }
        if (enum_ == bo_2) {
            return itemStack.is(ItemTags.SWORDS);
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return item.equals(this.z.b(objectArray2));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRotate$0(AbstractClientPlayer var1_1) {
        block60: {
            block59: {
                v0 = var2_2 = l3.F ^ 38825649983053L;
                var4_3 = v0 ^ 129682569613665L;
                var6_4 = v0 ^ 76612826547544L;
                var8_5 = v0 ^ 8580172118060L;
                var10_6 = nL.l();
                try {
                    cfr_temp_0 = var1_1.distanceTo(l3.l.player) - (float)this.A.a(new Object[0]).intValue();
                    v1 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                }
                catch (MatchException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (MatchException v3) {
                        throw new RuntimeException(v3);
                    }
                }
                {
                    if (v1 > 0) return;
                }
                v4 = new Object[2];
                v4[1] = var4_3;
                v4[0] = var1_1.getMainHandItem();
                try {
                    try {
                        if (this.b(v4)) break block59;
                    }
                    catch (MatchException v5) {
                        throw new RuntimeException(v5);
                    }
                }
                catch (MatchException v6) {
                    try {
                        throw new RuntimeException(v6);
                    }
                    catch (MatchException v7) {
                        try {
                            throw new RuntimeException(v7);
                        }
                        catch (MatchException v8) {
                            throw new RuntimeException(v8);
                        }
                    }
                }
                {
                    v9 = new Object[2];
                    v9[1] = var4_3;
                    v9[0] = var1_1.getOffhandItem();
                    v10 = this.b(v9);
                    if (!v10) { /* pseudo: GOTO lbl115 */ }
                }
            }
            v11 = new Object[2];
            v11[1] = var6_4;
            v11[0] = var1_1;
            v12 = this.a(v11);
            if (v12) {
                return;
            }
            try {
                if (var1_1 != l3.l.player) {
                    v13 = new Object[1];
                    v13[0] = var1_1.getName().getString();
                    v14 = new Object[4];
                    v14[3] = v13;
                    v14[2] = "(highlight)%s(default) is the murderer";
                    v14[1] = this.a();
                    v14[0] = var8_5;
                    ChatUtility.g(v14);
                }
            }
            catch (MatchException v15) {
                throw new RuntimeException(v15);
            }
            try {
                v16 = this;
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
            {
                if (v16.y.a() != bo_.Hypixel) break block60;
            }
            this.D.add(var1_1);
            return;
        }
        try {
            this.C = var1_1;
            return;
lbl115:
            // 1 sources

            v20 = var1_1.equals(this.C);
        }
        catch (MatchException v21) {
            throw new RuntimeException(v21);
        }
        try {
            if (v20) {
            }
            // pseudo: GOTO lbl_1000
        }
        catch (MatchException v22) {
            try {
                throw new RuntimeException(v22);
            }
            catch (MatchException v23) {
                try {
                    throw new RuntimeException(v23);
                }
                catch (MatchException v24) {
                    try {
                        throw new RuntimeException(v24);
                    }
                    catch (MatchException v25) {
                        try {
                            throw new RuntimeException(v25);
                        }
                        catch (MatchException v26) {
                            throw new RuntimeException(v26);
                        }
                    }
                }
            }
        }
        {
            if (this.y.a() == bo_.Hypixel) { /* pseudo: GOTO lbl_1000 */ }
        }
        this.C = null;
        return;
lbl_1000:
        // 2 sources

        {
            v27 = this.y.a();
        }
        if (v27 != bo_.Hypixel) return;
        try {
            if (this.B.a() == false) return;
        }
        catch (MatchException v28) {
            try {
                throw new RuntimeException(v28);
            }
            catch (MatchException v29) {
                try {
                    throw new RuntimeException(v29);
                }
                catch (MatchException v30) {
                    try {
                        throw new RuntimeException(v30);
                    }
                    catch (MatchException v31) {
                        try {
                            throw new RuntimeException(v31);
                        }
                        catch (MatchException v32) {
                            try {
                                throw new RuntimeException(v32);
                            }
                            catch (MatchException v33) {
                                throw new RuntimeException(v33);
                            }
                        }
                    }
                }
            }
        }
        {
            if (var1_1 == l3.l.player) return;
            v34 = new Object[2];
            v34[1] = var6_4;
            v34[0] = l3.l.player;
            if (this.a(v34) == false) return;
        }
        if (var1_1.getMainHandItem().getItem() != Items.BOW) return;
        if (this.E.add(var1_1) == false) return;
        v35 = new Object[1];
        v35[0] = var1_1.getName().getString();
        v36 = new Object[4];
        v36[3] = v35;
        v36[2] = "(highlight)%s(default) has a bow";
        v36[1] = this.a();
        v36[0] = var8_5;
        ChatUtility.g(v36);
    }

    static {
        F = 37547827756249L;
        I = new HashMap(13);
        x = new l3();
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

