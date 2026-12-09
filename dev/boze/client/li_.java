/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.A;
import dev.boze.client.B;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.f8;
import dev.boze.client.gE;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.tr_;
import dev.boze.client.uX;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class li_
extends Module {
    public static final li_ x;
    private final ModeOption y;
    private final IntOption z;
    private final ModeOption A;
    private final IntOption B;
    private final uX C;
    private int D;
    private int E;
    private static final long F;
    private static final Map I;

    private li_() {
        long l = F ^ 0xEDF4A38D986L;
        long l10 = l ^ 0x5E12C3C05D2BL;
        super("AttributeSwap", "Swap on attack to another item, to swap their two attributes", ModuleCategory.Combat, l10);
        this.y = new ModeOption("Mode", dev.boze.client.A.Slot, "Swap mode: by slot or weapon type");
        this.z = new IntOption("Slot", 0, 0, 8, 1, "The hotbar slot to swap to", () -> {
            boolean bl;
            long l = F ^ 0x6BA0917D94EDL;
            try {
                bl = this.y.a() == dev.boze.client.A.Slot;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A = new ModeOption("Type", dev.boze.client.B.Sword, "Weapon type to swap to", () -> {
            boolean bl;
            long l = F ^ 0x5239F9065F97L;
            try {
                bl = this.y.a() == dev.boze.client.A.Type;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new IntOption("SwapBack", 0, 0, 10, 1, "Swap back after this many ticks\nSet to 0 to disable swap back\n");
        this.C = new uX();
        this.D = -1;
        this.E = 0;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.D = -1;
    }

    @EventHandler
    public void a(gE gE2) {
        boolean bl;
        long l;
        long l10 = l = F ^ 0x59B296D01B27L;
        long l11 = l10 ^ 0x4A02FD1BAC91L;
        long l12 = l10 ^ 0x361287EBED99L;
        int[] nArray = v__.b();
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            bl = this.a(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (!bl) {
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        this.a(objectArray);
    }

    @EventHandler
    public void a(f8 f82) {
        boolean bl;
        long l;
        long l10 = l = F ^ 0x7F357B758AA3L;
        long l11 = l10 ^ 0x6C8510BE3D15L;
        long l12 = l10 ^ 0x10956A4E7C1DL;
        int[] nArray = v__.b();
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            bl = this.a(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (!bl) {
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        this.a(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(Object[] objectArray) {
        CallSite callSite;
        block11: {
            Object object;
            block9: {
                block10: {
                    long l = (Long)objectArray[0];
                    long l10 = (l = F ^ l) ^ 0x332823729FBDL;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-926373428708567437L, (long)l);
                    CallSite callSite2 = StringDecryptor.a("r", (long)-877376227477038718L, (long)l);
                    object = callSite;
                    if (callSite2 != null) break block9;
                    if (object != -1) break block10;
                    return;
                }
                object = this.B.a(new Object[0]);
            }
            if (object <= 0) break block11;
            this.D = li_.l.player.getInventory().getSelectedSlot();
            li_ li_2 = this;
            li_2.E = this.B.a(new Object[0]);
        }
        li_.l.player.getInventory().setSelectedSlot((int)callSite);
        ((ClientPlayerInteractionManagerAccessor)((Object)li_.l.gameMode)).callEnsureHasSentCarriedItem();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @EventHandler
    public void a(RotationEvent rotationEvent) {
        int n;
        long l = F ^ 0x2D3CB89F6C30L;
        int[] nArray = v__.b();
        try {
            if (rotationEvent.a(new Object[0]) == RotationMode.NCP) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            n = this.D;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                try {
                    throw new RuntimeException(matchException2);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
        }
        if (n > 0) {
            return;
        }
        li_.l.player.getInventory().setSelectedSlot(this.D);
        ((ClientPlayerInteractionManagerAccessor)((Object)li_.l.gameMode)).callEnsureHasSentCarriedItem();
        this.D = -1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        F = 42927581775201L;
        I = new HashMap(13);
        x = new li_();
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

