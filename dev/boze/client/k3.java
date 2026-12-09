/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.gS;
import dev.boze.client.t__;
import dev.boze.client.wn;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

public class k3
extends Module {
    public static final k3 x;
    public final IntOption y;
    private long z;
    private static final long A;
    private static final Map D;

    private k3() {
        long l = A ^ 0x2DFAA88D426FL;
        long l10 = l ^ 0x501B5AC806C8L;
        super("BreakReminder", "Reminds you to take a break at set intervals", ModuleCategory.Client, l10);
        this.y = new IntOption("Interval", 120, 1, 1000, 1, "Reminder interval in minutes");
        this.z = 0L;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.z = System.currentTimeMillis();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gS gS2) {
        long l;
        block21: {
            Minecraft minecraft;
            boolean bl;
            block19: {
                block20: {
                    long l10 = A ^ 0x19095541E87EL;
                    bl = t__.c();
                    try {
                        minecraft = k3.l;
                        if (!bl) break block19;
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
                        if (minecraft.player != null) break block20;
                        return;
                    }
                }
                minecraft = k3.l;
            }
            try {
                if (minecraft.gui.screen() instanceof wn) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            long l11 = System.currentTimeMillis() - this.z;
            long l12 = (long)this.y.a(new Object[0]).intValue() * 60L * 1000L;
            try {
                l = l11 == l12 ? 0 : (l11 < l12 ? -1 : 1);
                if (!bl) break block21;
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
            {
                if (l < 0) return;
                l = k3.l.gui.screen() instanceof AbstractContainerScreen;
            }
        }
        try {
            if (l != false) {
                k3.l.player.closeContainer();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        k3.l.gui.setScreen(new wn());
        this.z = System.currentTimeMillis();
    }

    public void a(Object[] objectArray) {
        this.z = System.currentTimeMillis();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        boolean v4 = false;
        Object var11_7 = null;
        Object var13_8 = null;
        long var2_2 = 0L;
        Object var4_5 = null;
        Object var5_3 = null;
        long var7_4 = 0L;
        Object var9_6 = null;
        block6: {
            block7: {
                block5: {
                    var2_2 = (Long)var1_1[0];
                    var5_3 = System.currentTimeMillis() - this.z;
                    var7_4 = (long)this.y.a(new Object[0]).intValue() * 0L * 0L;
                    var4_5 = StringDecryptor.a("r", (long)-4913962461262277782L, (long)var2_2);
                    var9_6 = Math.max(0L, var7_4 - var5_3);
                    var11_7 = var9_6 / 0L;
                    var13_8 = var9_6 % 0L / 0L;
                    v0 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/k3.b>", new Object[]{var11_7, var13_8});
                    v1 = StringDecryptor.a("r", (long)-5131244993180966078L, (long)var2_2);
                    if (var2_2 <= 0L) { /* pseudo: GOTO lbl15 */ }
                    if (v1 == false) break block6;
                    try {
                        v1 = var4_5;
lbl15:
                        // 2 sources

                        if (v1 == false) break block5;
                    }
                    catch (MatchException v2) {
                        throw v2;
                    }
                    catch (MatchException v3) {
                        throw v3;
                    }
                    v4 = false;
                    break block7;
                }
                v4 = true;
            }
            StringDecryptor.a("r", (boolean)v4, (long)-5010160016896596749L, (long)var2_2);
        }
        return v0;
    }

    static {
        A = 11161026069867L;
        D = new HashMap(13);
        x = new k3();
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

