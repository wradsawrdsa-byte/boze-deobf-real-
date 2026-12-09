/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.am_;
import dev.boze.client.dJ;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.f8;
import dev.boze.client.gx_;
import dev.boze.client.rI;
import dev.boze.client.tl_;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.Entity;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lI
extends Module {
    public static final lI x;
    private final ModeOption y;
    private final BooleanOption z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final DoubleOption C;
    private final rI D;
    private Entity E;
    private boolean F;
    private static final long G;
    private static final Map J;

    private lI() {
        long l;
        long l10 = l = G ^ 0x410A08472A3AL;
        long l11 = l10 ^ 0x2252D154CB9EL;
        long l12 = l10 ^ 0x609DA78DE431L;
        super("StickyTargets", "Only attack the last entity you manually attacked", ModuleCategory.Combat, l12);
        this.y = new ModeOption("Mode", am_.Hit, "How the sticky target is set\n - Hit: The latest entity you manually attack\n - Command: Set with '.stickytargets <player>' (alias '.stickytarget')\n - Both: Either a manual attack or the command\n");
        this.z = new BooleanOption("CmdEnable", false, "Enable the module when the command sets a target while it is disabled\n", () -> {
            boolean bl;
            long l = G ^ 0x3B7DDE5B628FL;
            try {
                bl = this.y.a() != am_.Hit;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A = new BooleanOption("VisualDisable", false, "Disable when the target leaves visual range\nOnly applies while the module was turned on by the command, not when you turned it on yourself\n", () -> {
            boolean bl;
            lI lI2;
            long l = G ^ 0x5B4D192BA659L;
            int[] nArray = v__.b();
            try {
                lI2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            try {
                bl = lI2.y.a() != am_.Hit;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new BooleanOption("RangeDisable", false, "Disable when the target moves further away than Range\nOnly applies while the module was turned on by the command, not when you turned it on yourself\n", () -> {
            boolean bl;
            lI lI2;
            long l = G ^ 0x6D926070A2L;
            int[] nArray = v__.b();
            try {
                lI2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            try {
                bl = lI2.y.a() != am_.Hit;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.C = new DoubleOption("Range", 12.0, 1.0, 64.0, 0.5, "Distance the target can move away before disabling", l11, this.B);
        this.D = new rI("Reset", tl_.a(new Object[0]), "Bind to reset target");
        this.E = null;
        this.F = false;
        this.p = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        lI lI2;
        long l;
        block5: {
            block6: {
                long l10 = (Long)objectArray[0];
                l = l10 ^ 0L;
                CallSite callSite = StringDecryptor.a("r", (long)-5069386805042572299L, (long)l10);
                lI2 = this;
                if (callSite != null) break block5;
                if (lI2.E == null) break block6;
                return StringDecryptor.a("\u00fd", (Object)this.E.getName(), (long)-5157826982340674212L, (long)l10);
            }
            lI2 = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return super.b(objectArray2);
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.E = null;
        this.F = false;
    }

    @Override
    public void l() {
        this.F = false;
    }

    @EventHandler
    public void a(f8 f82) {
        long l = G ^ 0x116BC7EFDE8L;
        int[] nArray = v__.b();
        try {
            lI lI2 = this;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        lI2.E = f82.c;
    }

    @EventHandler
    private void a(gx_ gx_2) {
        boolean bl;
        gx_ gx_3;
        long l;
        long l10 = l = G ^ 0x74035E7A4C7EL;
        long l11 = l10 ^ 0x67A5C33D31D6L;
        long l12 = l10 ^ 0x505B0BB3EC65L;
        int[] nArray = v__.b();
        try {
            gx_3 = gx_2;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        try {
            if (gx_3.b != this.E) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            bl = this.a(objectArray);
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                try {
                    throw new RuntimeException(matchException3);
                }
                catch (MatchException matchException4) {
                    throw new RuntimeException(matchException4);
                }
            }
        }
        if (bl) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l11;
            objectArray[0] = "left visual range";
            this.a(objectArray);
        }
    }

    @EventHandler
    private void a(PostPlayerTickEvent postPlayerTickEvent) {
        int n;
        lI lI2;
        long l;
        long l10 = l = G ^ 0x1BC4BEC98F59L;
        long l11 = l10 ^ 0x862238EF2F1L;
        long l12 = l10 ^ 0x3F9CEB002F42L;
        int[] nArray = v__.b();
        try {
            lI2 = this;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            n = lI2.a(objectArray);
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        try {
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException4) {
                throw new RuntimeException(matchException4);
            }
        }
        try {
            if (n > 0) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l11;
                objectArray[0] = "moved out of range";
                this.a(objectArray);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f0 f02) {
        long l = G ^ 0x3E78FE282549L;
        long l10 = l ^ 0x2E1791F45CD2L;
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = f02.d;
            objectArray[1] = true;
            objectArray[0] = l10;
            if (!this.D.a(new Object[0]).b(objectArray)) return;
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
        {
            if (f02.g != dJ.Press) return;
            if (lI.l.gui.screen() != null) return;
        }
        this.c(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f1 f12) {
        long l = G ^ 0x30917744C2B9L;
        long l10 = l ^ 0x20FE1898BB22L;
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = f12.d;
            objectArray[1] = false;
            objectArray[0] = l10;
            if (!this.D.a(new Object[0]).b(objectArray)) return;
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
        {
            if (f12.f != dJ.Press) return;
            if (lI.l.gui.screen() != null) return;
        }
        this.c(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = G ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-6523564113687638233L, (long)l);
        boolean bl = this.F;
        if (callSite == null) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.z.a();
        }
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean c(Object[] objectArray) {
        block12: {
            Object object;
            CallSite callSite;
            block10: {
                long l;
                long l10;
                block11: {
                    l10 = (Long)objectArray[0];
                    l = (l10 = G ^ l10) ^ 0x72042F27D63EL;
                    callSite = StringDecryptor.a("r", (long)-3352649215866176728L, (long)l10);
                    object = this.z.a();
                    if (callSite != null) break block10;
                    if (object) break block11;
                    return false;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = true;
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3343260677857614850L, (long)l10);
            }
            if (callSite != null) return object;
            if (object) break block12;
            return false;
        }
        this.F = true;
        return true;
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean d(Object[] objectArray) {
        lI lI2;
        Entity entity;
        block7: {
            block8: {
                long l = (Long)objectArray[0];
                entity = (Entity)objectArray[1];
                l = G ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)6075571022157938176L, (long)l);
                lI2 = x;
                if (callSite != null) break block7;
                if (StringDecryptor.a("\u00fd", (Object)lI2, (Object)new Object[0], (long)6315075660518620734L, (long)l) != false) break block8;
                return true;
            }
            lI2 = x;
        }
        if (lI2.E != entity) return false;
        return true;
    }

    static {
        G = 94905849417671L;
        J = new HashMap(13);
        x = new lI();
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

