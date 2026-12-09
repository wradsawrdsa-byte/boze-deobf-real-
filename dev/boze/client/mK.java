/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dJ;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.rI;
import dev.boze.client.tl_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class mK
extends Module {
    public static final mK x;
    private final BooleanOption y;
    private final BooleanOption z;
    private final rI A;
    private final rI B;
    private final rI C;
    private final rI D;
    private final rI E;
    private final rI F;
    private final rI G;
    private final rI H;
    private final rI I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final rI L;
    private final rI M;
    private final rI N;
    private final rI O;
    private final rI P;
    private final rI Q;
    private final rI R;
    private final rI S;
    private final rI T;
    private final rI[] U;
    private final rI[] V;
    private static final long W;
    private static final Map Z;

    public mK() {
        long l;
        long l10 = l = W ^ 0x55727B4EC8F9L;
        long l11 = l10 ^ 0x12DB7D30D97L;
        long l12 = l10 ^ 0x440CC869186FL;
        long l13 = l10 ^ 0x649EA5AC37FL;
        super("Octopus", "Use items from all 9 hotbar slots", ModuleCategory.Misc, l13);
        this.y = new BooleanOption("LeftClick", true, "Left click");
        this.z = new BooleanOption("MultiTask", false, l12, "Left click while using items", (Option)this.y);
        this.A = new rI(l11, "Slot0", tl_.a(new Object[0]), "Key to left click 0th slot", (Option)this.y);
        this.B = new rI(l11, "Slot1", tl_.a(new Object[0]), "Key to left click 1st slot", (Option)this.y);
        this.C = new rI(l11, "Slot2", tl_.a(new Object[0]), "Key to left click 2nd slot", (Option)this.y);
        this.D = new rI(l11, "Slot3", tl_.a(new Object[0]), "Key to left click 3rd slot", (Option)this.y);
        this.E = new rI(l11, "Slot4", tl_.a(new Object[0]), "Key to left click 4th slot", (Option)this.y);
        this.F = new rI(l11, "Slot5", tl_.a(new Object[0]), "Key to left click 5th slot", (Option)this.y);
        this.G = new rI(l11, "Slot6", tl_.a(new Object[0]), "Key to left click 6th slot", (Option)this.y);
        this.H = new rI(l11, "Slot7", tl_.a(new Object[0]), "Key to left click 7th slot", (Option)this.y);
        this.I = new rI(l11, "Slot8", tl_.a(new Object[0]), "Key to left click 8th slot", (Option)this.y);
        this.J = new BooleanOption("RightClick", true, "Right click");
        this.K = new BooleanOption("MultiTask", false, l12, "Right click while using items", (Option)this.J);
        this.L = new rI(l11, "Slot0", tl_.a(new Object[0]), "Key to right click 0th slot", (Option)this.J);
        this.M = new rI(l11, "Slot1", tl_.a(new Object[0]), "Key to right click 1st slot", (Option)this.J);
        this.N = new rI(l11, "Slot2", tl_.a(new Object[0]), "Key to right click 2nd slot", (Option)this.J);
        this.O = new rI(l11, "Slot3", tl_.a(new Object[0]), "Key to right click 3rd slot", (Option)this.J);
        this.P = new rI(l11, "Slot4", tl_.a(new Object[0]), "Key to right click 4th slot", (Option)this.J);
        this.Q = new rI(l11, "Slot5", tl_.a(new Object[0]), "Key to right click 5th slot", (Option)this.J);
        this.R = new rI(l11, "Slot6", tl_.a(new Object[0]), "Key to right click 6th slot", (Option)this.J);
        this.S = new rI(l11, "Slot7", tl_.a(new Object[0]), "Key to right click 7th slot", (Option)this.J);
        this.T = new rI(l11, "Slot8", tl_.a(new Object[0]), "Key to right click 8th slot", (Option)this.J);
        this.U = new rI[]{this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I};
        this.V = new rI[]{this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T};
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        int n;
        int n10;
        int n11 = (Integer)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l = W ^ l;
        long l11 = l10 ^ 0x1EF396B29A8EL;
        long l12 = l10 ^ 0xD75DFFF4024L;
        CallSite callSite = StringDecryptor.a("r", (long)3551571894046061414L, (long)l);
        if (mK.l.gui.screen() != null) {
            return;
        }
        if (this.y.a().booleanValue()) {
            for (n10 = 0; n10 < 9; ++n10) {
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = n11;
                objectArray2[1] = bl;
                objectArray2[0] = l12;
                try {
                    if (!this.U[n10].a(new Object[0]).b(objectArray2)) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l11;
                objectArray3[0] = (boolean)this.z.a();
                if (StringDecryptor.a("r", (Object)objectArray3, (long)3544331127829081259L, (long)l) != false) continue;
                n = mK.l.player.getInventory().getSelectedSlot();
                mK.l.player.getInventory().setSelectedSlot(n10);
                ((ClientPlayerInteractionManagerAccessor)((Object)mK.l.gameMode)).callEnsureHasSentCarriedItem();
                ((MinecraftClientAccessor)((Object)mK.l)).callStartAttack();
                mK.l.player.getInventory().setSelectedSlot(n);
            }
        }
        if (this.J.a().booleanValue()) {
            for (n10 = 0; n10 < 9; ++n10) {
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = n11;
                objectArray4[1] = bl;
                objectArray4[0] = l12;
                try {
                    if (!this.V[n10].a(new Object[0]).b(objectArray4)) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l11;
                objectArray5[0] = (boolean)this.K.a();
                if (StringDecryptor.a("r", (Object)objectArray5, (long)3544331127829081259L, (long)l) != false) continue;
                n = mK.l.player.getInventory().getSelectedSlot();
                mK.l.player.getInventory().setSelectedSlot(n10);
                ((ClientPlayerInteractionManagerAccessor)((Object)mK.l.gameMode)).callEnsureHasSentCarriedItem();
                ((MinecraftClientAccessor)((Object)mK.l)).callDoItemUse();
                mK.l.player.getInventory().setSelectedSlot(n);
            }
        }
    }

    @EventHandler
    private void a(f0 f02) {
        long l = W ^ 0x36F7B01D6EDFL;
        long l10 = l ^ 0x7DBDFD4F58A7L;
        try {
            if (f02.g == dJ.Press) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l10;
                objectArray[1] = true;
                objectArray[0] = f02.d;
                this.a(objectArray);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler
    private void a(f1 f12) {
        long l = W ^ 0x15377B6F3CE1L;
        long l10 = l ^ 0x5E7D363D0A99L;
        try {
            if (f12.f == dJ.Press) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l10;
                objectArray[1] = false;
                objectArray[0] = f12.d;
                this.a(objectArray);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    static {
        W = 40668033436234L;
        Z = new HashMap(13);
        x = new mK();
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

