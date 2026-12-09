/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.g1;
import dev.boze.client.sQ;
import dev.boze.client.t__;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.stats.Stats;
import net.minecraft.stats.StatsCounter;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ld_
extends Module {
    public static final ld_ x;
    public final HashMap y;
    private boolean z;
    private static final long A;
    private static final Map D;

    public ld_() {
        long l;
        long l10 = l = A ^ 0x785C8F5A71C0L;
        long l11 = l10 ^ 0x6EC10AB91168L;
        long l12 = l10 ^ 0x15174308D28EL;
        super("Playtime", "Keeps track of server playtimes", ModuleCategory.Client, l12);
        this.y = new HashMap();
        this.z = true;
        Object[] objectArray = new Object[2];
        objectArray[1] = l11;
        objectArray[0] = true;
        this.n(objectArray);
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.z = true;
    }

    @EventHandler
    public void a(g1 g12) {
        this.z = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        long l = A ^ 0x422056C476E6L;
        boolean bl = t__.c();
        if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
            return;
        }
        int n = ld_.l.player.tickCount % 20;
        if (bl) {
            try {
                if (n != 0) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            ld_ ld_2 = this;
            n = ld_2.z ? 1 : 0;
        }
        if (n != 0) {
            ld_.l.getConnection().send(new ServerboundClientCommandPacket(ServerboundClientCommandPacket.Action.REQUEST_STATS));
            this.z = false;
        }
        ServerData serverData = ld_.l.getCurrentServer();
        if (bl) {
            try {
                if (serverData == null) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            serverData = ld_.l.getCurrentServer();
        }
        String string = serverData.ip;
        if (bl) {
            try {
                if (string == null) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            string = ld_.l.getCurrentServer().ip;
        }
        String string2 = string;
        Object object = ld_.l.player.getStats();
        if (bl) {
            try {
                if (object == null) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = ld_.l.player.getStats();
        }
        if (!bl) return;
        try {
            if (((StatsCounter)object).getValue(Stats.CUSTOM.get(Stats.PLAY_TIME)) / 20 <= 20) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        object = this.y.put(string2, Long.valueOf(ld_.l.player.getStats().getValue(Stats.CUSTOM.get(Stats.PLAY_TIME)) / 20));
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0L;
        long l12 = l10 ^ 0x1C71E14D9D4CL;
        try {
            JsonObject jsonObject = new JsonObject();
            this.y.forEach(jsonObject::addProperty);
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = jsonObject;
            objectArray2[2] = "playtime";
            objectArray2[1] = Boze.c;
            objectArray2[0] = l12;
            sQ.e(objectArray2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        return super.e(objectArray3);
    }

    @Override
    public Module a(CompoundTag compoundTag) {
        long l = A ^ 0x133D40F6DFEFL;
        long l10 = l ^ 0x4DC2776B1BF5L;
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = "playtime";
            objectArray[0] = Boze.c;
            JsonObject jsonObject = sQ.a(objectArray);
            jsonObject.entrySet().forEach(entry -> this.y.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsLong()));
        }
        catch (Exception exception) {
            // empty catch block
        }
        return super.a(compoundTag);
    }

    // removed duplicate method

    static {
        A = 29191263838850L;
        D = new HashMap(13);
        x = new ld_();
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

