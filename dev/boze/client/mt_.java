/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.b8;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.mixin.BrandCustomPayloadAccessor;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket;
import net.minecraft.network.protocol.common.custom.BrandPayload;

public class mt_
extends Module {
    public static final mt_ x;
    private final BooleanOption y;
    private final BooleanOption z;
    public final BooleanOption A;
    public boolean B;
    private static final long C;
    private static final Map F;

    private mt_() {
        long l = C ^ 0x42643FEF525BL;
        long l10 = l ^ 0x6958C57F76A4L;
        super("ClientSpoof", "Spoofs client info to the server", ModuleCategory.Misc, l10);
        this.y = new BooleanOption("BrandExploit", false, "Sends a line break as the client brand to break some server anticheats into exempting you");
        this.z = new BooleanOption("FakeVanilla", true, "Pretends to be a vanilla client", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = C ^ 0x728188A1655BL;
                    String string = b8.b();
                    try {
                        if (this.y.a().booleanValue()) break block2;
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
        this.A = new BooleanOption("NoRequired", false, "Prevent servers from forcing a resource pack");
        this.B = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fW fW2) {
        block24: {
            String string;
            Object object;
            ServerboundCustomPayloadPacket serverboundCustomPayloadPacket;
            Object object2;
            block25: {
                boolean bl;
                long l = C ^ 0x7A06006AD115L;
                object2 = fW2.c;
                String string2 = b8.b();
                try {
                    if (!(object2 instanceof ServerboundCustomPayloadPacket)) break block24;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                serverboundCustomPayloadPacket = (ServerboundCustomPayloadPacket)object2;
                try {
                    bl = serverboundCustomPayloadPacket.payload() instanceof BrandPayload;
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
                            try {
                                throw new RuntimeException(matchException3);
                            }
                            catch (MatchException matchException4) {
                                throw new RuntimeException(matchException4);
                            }
                        }
                    }
                }
                {
                    if (!bl) break block24;
                    if (this.y.a().booleanValue()) break block25;
                }
                try {
                    if (!this.z.a().booleanValue()) break block24;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            object2 = (BrandCustomPayloadAccessor)((Object)serverboundCustomPayloadPacket.payload());
            try {
                object = object2;
                string = this.y.a() != false ? "\n" : "vanilla";
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            object.setBrand(string);
            return;
        }
        try {
            try {
                if (!this.B) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException5) {
                throw new RuntimeException(matchException5);
            }
        }
        {
            if (!(fW2.c instanceof ServerboundResourcePackPacket)) return;
        }
        fW2.a(new Object[0]);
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
            long l = C ^ 0x75F260A26649L;
            String string = b8.b();
            try {
                if (this.A.a() == false) return;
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
                if (mt_.l.getConnection() != null) break block12;
                return;
            }
        }
        Packet packet2 = fV2.c;
        try {
            packet = packet2;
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
            if (!(packet instanceof ClientboundResourcePackPushPacket)) return;
        }
        ClientboundResourcePackPushPacket clientboundResourcePackPushPacket = (ClientboundResourcePackPushPacket)packet2;
        try {
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        fV2.a(new Object[0]);
        l.getConnection().send(new ServerboundResourcePackPacket(clientboundResourcePackPushPacket.id(), ServerboundResourcePackPacket.Action.ACCEPTED));
        l.getConnection().send(new ServerboundResourcePackPacket(clientboundResourcePackPushPacket.id(), ServerboundResourcePackPacket.Action.DOWNLOADED));
        l.getConnection().send(new ServerboundResourcePackPacket(clientboundResourcePackPushPacket.id(), ServerboundResourcePackPacket.Action.SUCCESSFULLY_LOADED));
    }

    static {
        C = 102235927995699L;
        F = new HashMap(13);
        x = new mt_();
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

