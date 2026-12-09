/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.b8;
import dev.boze.client.fW;
import dev.boze.client.mixin.CloseHandledScreenC2SPacketAccessor;
import dev.boze.client.r1;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;

public class m1
extends Module {
    public static final m1 x;
    private final BooleanOption y;
    private boolean z;
    private static final long A;
    private static final Map D;

    public m1() {
        long l = A ^ 0x2B5D66FD3261L;
        long l10 = l ^ 0x52CEA9F55078L;
        super("XCarry", "Lets you keep items in your crafting grid", ModuleCategory.Misc, l10);
        this.y = new BooleanOption("All", false, "Cancel close packets for all screens, not just player inventory");
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.z = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        boolean bl;
        long l = A ^ 0x7AD5B8C3A255L;
        long l10 = l ^ 0x28CC25FECD98L;
        String string = b8.b();
        try {
            bl = this.z;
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
            if (!bl) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        try {
            if (!r1.a(objectArray)) return;
            m1.l.player.connection.send(new ServerboundContainerClosePacket(m1.l.player.inventoryMenu.containerId));
            return;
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
    public void a(fW fW2) {
        block16: {
            block17: {
                boolean bl;
                boolean bl2;
                long l = A ^ 0x6036B41282A2L;
                String string = b8.b();
                try {
                    bl2 = fW2.c instanceof ServerboundContainerClosePacket;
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
                    if (!bl2) break block16;
                    bl = this.y.a();
                }
                try {
                    if (bl) break block17;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException4) {
                        try {
                            throw new RuntimeException(matchException4);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                }
                {
                    if (((CloseHandledScreenC2SPacketAccessor)((Object)fW2.c)).getSyncId() != m1.l.player.inventoryMenu.containerId) break block16;
                }
            }
            this.z = true;
            fW2.a(new Object[0]);
        }
    }

    static {
        A = 15756585837525L;
        D = new HashMap(13);
        x = new m1();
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

