/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.cX;
import dev.boze.client.cY;
import dev.boze.client.fV;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.nz_;
import dev.boze.client.pq_;
import dev.boze.client.sH;
import dev.boze.client.s_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class px_
extends pq_ {
    private double c = 0.0;
    private boolean d = false;
    private float e = 0.0f;
    private final Timer f = new Timer();
    private boolean g = false;
    private static final long h = 94821836296124L;
    private static final Map k = new HashMap(13);

    public px_(nz_ nz_2) {
        super(nz_2);
    }

    @Override
    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.c = 0.0;
        this.d = false;
        this.g = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        int n;
        boolean bl;
        long l = (Long)objectArray[0];
        long l10 = l = h ^ l;
        long l11 = l10 ^ 0x2213E754EB92L;
        long l12 = l10 ^ 0x6A962766160EL;
        long l13 = l10 ^ 0x623289E26904L;
        CallSite callSite = StringDecryptor.a("r", (long)4965169392620890497L, (long)l);
        boolean bl2 = this.a.D.a();
        if (callSite != false) {
            block43: {
                try {
                    if (bl2) break block43;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.g = false;
                return false;
            }
            bl2 = this.d;
        }
        if (callSite == false) return bl2;
        try {
            if (bl2) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.a.L.a(new Object[0]) * 1000.0;
        objectArray2[0] = l12;
        boolean bl3 = this.f.a(objectArray2);
        if (!bl3) return false;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l13;
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)4946727679360955535L, (long)l);
        if (callSite2 == false) {
            return false;
        }
        if (px_.l.player.isFallFlying()) {
            px_.l.player.stopFallFlying();
        }
        if (px_.l.player.isInWater()) return false;
        try {
            bl = px_.l.player.onClimbable();
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (bl) {
            return false;
        }
        this.g = true;
        if (!px_.l.player.onGround()) {
            return false;
        }
        if (!nz_.ax) return true;
        try {
            n = px_.l.player.noJumpDelay;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (n != 0) return true;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        StringDecryptor.a("r", "Packet takeoff: jump from " + (String)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)5010563905029199261L, (long)l)), (long)4922938627436211247L, (long)l);
        return true;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = h ^ l) ^ 0x64377AA5422DL;
        CallSite callSite = StringDecryptor.a("r", (long)7913881395663454317L, (long)l);
        boolean bl = this.a.D.a();
        if (callSite == false) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.g;
        }
        if (callSite != false) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8038723679223406502L, (long)l);
        if (callSite2 == false) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = h ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-6898684252227105284L, (long)l);
        boolean bl = px_.l.player.onGround();
        if (callSite != false) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = px_.l.level.noCollision(px_.l.player.getBoundingBox().move(0.0, -0.01, 0.0));
        if (!bl2) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        gf_ gf_2 = (gf_)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l;
        long l11 = l10 ^ 0x66B18E33FDD8L;
        long l12 = l10 ^ 0x5C1F37CC4F43L;
        CallSite callSite = StringDecryptor.a("r", (long)-5822627213469908393L, (long)l);
        px_ px_2 = this;
        if (callSite != false) {
            try {
                if (px_2.a.y.a() != cX.Packet) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            px_2 = this;
        }
        Object object = px_2.d;
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 != false) {
                try {
                    if (object) {
                        return true;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = this.a.L.a(new Object[0]) * 1000.0;
                objectArray2[0] = l11;
                object = this.f.a(objectArray2);
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 != false) {
                try {
                    if (!object) {
                        return true;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5801811869952190646L, (long)l);
            }
            callSite2 = callSite;
        }
        if (callSite2 == false) return object;
        try {
            if (object) {
                return true;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        px_.l.player.connection.send(new ServerboundPlayerCommandPacket(px_.l.player, ServerboundPlayerCommandPacket.Action.START_FALL_FLYING));
        return true;
    }

    @Override
    public boolean c(Object[] objectArray) {
        return this.d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void i(Object[] objectArray) {
        fV fV2 = (fV)objectArray[0];
        long l = (Long)objectArray[1];
        Packet packet = fV2.c;
        CallSite callSite = StringDecryptor.a("r", (long)-74680600505265336L, (long)l);
        Packet packet2 = packet;
        if (callSite == false) {
            try {
                if (!(packet2 instanceof ClientboundSetEntityDataPacket)) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            packet2 = packet;
        }
        ClientboundSetEntityDataPacket clientboundSetEntityDataPacket = (ClientboundSetEntityDataPacket)packet2;
        if (px_.l.player == null) return;
        try {
            if (StringDecryptor.a("\u00fd", (Object)clientboundSetEntityDataPacket, (long)-55775057159554774L, (long)l) != px_.l.player.getId()) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        fV2.a(new Object[0]);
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

