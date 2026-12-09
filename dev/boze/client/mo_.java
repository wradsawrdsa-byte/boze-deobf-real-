/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.FloatOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.Timer;
import dev.boze.client.b8;
import dev.boze.client.fY;
import dev.boze.client.rL;
import dev.boze.client.tS;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;

public class mo_
extends Module {
    public static final mo_ x;
    private final rL y;
    private final FloatOption z;
    private final Timer A;
    private tS B;
    private static final long C;
    private static final Map F;

    public mo_() {
        long l = C ^ 0x5AAEEE0F4A47L;
        long l10 = l ^ 0x63CDEBA2332CL;
        super("AutoRespawn", "Automatically respawn", ModuleCategory.Misc, l10);
        this.y = new rL("Macro", "The macro to run when auto respawning");
        this.z = new FloatOption("MacroDelay", 0.0f, 0.0f, 10.0f, 1.0f, "Delay in seconds before running macro", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = C ^ 0x5A2D1672DF0FL;
                    long l10 = l ^ 0x1B02CC7A95CAL;
                    String string = b8.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (this.y.b(objectArray).isEmpty()) break block2;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.A = new Timer();
        this.B = null;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.B = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        block12: {
            mo_ mo_2;
            long l;
            long l10 = l = C ^ 0x71FCD4FF14CAL;
            long l11 = l10 ^ 0x20881076FA08L;
            long l12 = l10 ^ 0x1F80833EF58FL;
            String string = b8.b();
            try {
                if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                mo_2 = this;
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
                if (mo_2.B == null) break block12;
            }
            mo_ mo_3 = this;
            try {
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = (double)(this.z.a(new Object[0]).floatValue() * 1000.0f);
                    objectArray[0] = l11;
                    if (!mo_3.A.a(objectArray)) break block12;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                this.B.a(objectArray);
                mo_ mo_4 = this;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            mo_4.B = null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fY var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object[] v2 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        v0 = var2_2 = mo_.C ^ 136435538857736L;
        var4_3 = v0 ^ 67317268235725L;
        var6_4 = v0 ^ 74950536966759L;
        var8_5 = v0 ^ 20246611488333L;
        var10_6 = b8.b();
        try {
            if (!(var1_1.d instanceof DeathScreen)) {
                return;
            }
        }
        catch (MatchException v1) {
            throw new RuntimeException(v1);
        }
        try {
            mo_.l.player.respawn();
            var1_1.a(new Object[0]);
            v2 = new Object[1];
            v2[0] = var4_3;
            v3 = this.y.b(v2).isEmpty();
        }
        catch (MatchException v4) {
            throw new RuntimeException(v4);
        }
        try {
            if (v3 != false) return;
            v5 = this.y;
        }
        catch (MatchException v6) {
            throw new RuntimeException(v6);
        }
        v7 = new Object[1];
        v7[0] = var6_4;
        var11_7 = v5.a(v7);
        try {
            if (var11_7 == null) return;
        }
        catch (MatchException v8) {
            try {
                throw new RuntimeException(v8);
            }
            catch (MatchException v9) {
                try {
                    throw new RuntimeException(v9);
                }
                catch (MatchException v10) {
                    throw new RuntimeException(v10);
                }
            }
        }
        {
            v11 = this;
            if (!(v11.z.a(new Object[0]).floatValue() > 0.0f)) { /* pseudo: GOTO lbl64 */ }
        }
        this.A.a(new Object[0]);
        try {
            this.B = var11_7;
            return;
lbl64:
            // 1 sources

            v12 = new Object[1];
            v12[0] = var8_5;
            var11_7.a(v12);
            return;
        }
        catch (MatchException v13) {
            throw new RuntimeException(v13);
        }
    }

    static {
        C = 86467742709927L;
        F = new HashMap(13);
        x = new mo_();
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

