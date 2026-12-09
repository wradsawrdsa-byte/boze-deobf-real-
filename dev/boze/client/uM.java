/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.Timer;
import dev.boze.client.fV;
import dev.boze.client.g1;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;

public class uM
implements MinecraftAccess {
    public ServerData a;
    public int b;
    private final Timer c;
    private final Timer d;
    private static final long f = 123882042825885L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public uM() {
        block5: {
            boolean bl;
            block7: {
                block6: {
                    long l = f ^ 0x79B3C49BA901L;
                    this.b = -1;
                    this.c = new Timer();
                    Module[] moduleArray = uM.b();
                    try {
                        this.d = new Timer();
                        if (moduleArray != null) break block5;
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
                        if (!Module.t()) break block6;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            Module.r((boolean)bl);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fV fV2) {
        Packet packet;
        block12: {
            Packet packet2;
            long l = f ^ 0x7DFC08EF8D1L;
            Module[] moduleArray = uM.b();
            try {
                packet2 = fV2.c;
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
                if (!(packet2 instanceof ClientboundLoginPacket)) break block12;
            }
            this.d.a(new Object[0]);
            this.b = -1;
            return;
        }
        Packet packet3 = fV2.c;
        try {
            packet = packet3;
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
            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
        }
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet3;
        this.b = Math.max(this.b, clientboundPlayerPositionPacket.id());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(g1 g12) {
        ServerData serverData;
        block7: {
            Minecraft minecraft;
            block5: {
                block6: {
                    long l = f ^ 0x2BC58E96B0F6L;
                    Module[] moduleArray = uM.b();
                    try {
                        uM uM2 = this;
                        minecraft = uM.l;
                        if (moduleArray == null) break block5;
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
                        if (!minecraft.isLocalServer()) break block6;
                    }
                    serverData = null;
                    break block7;
                }
                minecraft = l;
            }
            serverData = minecraft.getCurrentServer();
        }
        uM2.a = serverData;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PostPlayerTickEvent postPlayerTickEvent) {
        block13: {
            boolean bl;
            boolean bl2;
            long l = f ^ 0x3B5B947D38ABL;
            long l10 = l ^ 0x54208ECA7253L;
            Module[] moduleArray = uM.b();
            try {
                bl2 = uM.l.gui.screen() instanceof LevelLoadingScreen;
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
                if (!bl2) break block13;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = 1000.0;
            objectArray[0] = l10;
            try {
                try {
                    if (!this.c.a(objectArray)) return;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = 20000.0;
                objectArray2[0] = l10;
                bl = this.d.a(objectArray2);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (bl) return;
                uM.l.gui.setScreen(null);
                return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
        }
        this.c.a(new Object[0]);
    }

    static {
        long l = f ^ 0x5184861B228BL;
        if (uM.b() == null) {
            uM.b((Module[])new Module[4]);
        }
    }
}

