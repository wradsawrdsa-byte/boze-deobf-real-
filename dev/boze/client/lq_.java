/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gK;
import dev.boze.client.gr_;
import dev.boze.client.r1;
import dev.boze.client.rI;
import dev.boze.client.tl_;
import dev.boze.client.v__;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lq_
extends Module {
    public static final lq_ x;
    private final rI y;
    private final BooleanOption z;
    private final BooleanOption A;
    private int B;
    private volatile boolean C;
    private boolean D;
    private volatile boolean E;
    private final Queue F;
    private ww G;
    private static final long H;
    private static final Map K;
    private static final long L;

    public lq_() {
        long l = H ^ 0x50677FA2712L;
        long l10 = l ^ 0x3A0F42E3DBACL;
        super("ChorusPostpone", "Delay chorus teleports", ModuleCategory.Combat, l10);
        this.y = new rI("Bind", tl_.b(new Object[]{(int)L}), "Bind to teleport");
        this.z = new BooleanOption("ItemSwap", false, "Teleport when you swap items");
        this.A = new BooleanOption("Render", true, "Render server-side position");
        this.F = new LinkedList();
    }

    @Override
    public String b(Object[] objectArray) {
        String string;
        block4: {
            block3: {
                long l = (Long)objectArray[0];
                int n = this.C;
                if (l > 0L) {
                    if (n == 0) break block3;
                    n = 19267;
                }
                string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lq_.b>";
                break block4;
            }
            string = "";
        }
        return string;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.C = false;
        this.E = false;
        this.F.clear();
        this.G = null;
    }

    @Override
    public void l() {
        int[] nArray = v__.b();
        try {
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
    }

    @EventHandler
    private void a(fW fW2) {
        Packet packet;
        long l = H ^ 0x6D5F149972E8L;
        Packet packet2 = fW2.c;
        int[] nArray = v__.b();
        try {
            packet = packet2;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        ServerboundAcceptTeleportationPacket serverboundAcceptTeleportationPacket = (ServerboundAcceptTeleportationPacket)packet;
        try {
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
        fW2.a(new Object[0]);
    }

    @EventHandler
    private void a(fV fV2) {
        long l = H ^ 0x6AE7464446B2L;
        int[] nArray = v__.b();
        try {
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
        this.E = true;
    }

    @EventHandler
    private void a(f0 f02) {
        lq_ lq_2;
        long l = H ^ 0x4BDF12A1D399L;
        long l10 = l ^ 0x1142D895226BL;
        int[] nArray = v__.b();
        try {
            lq_2 = this;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        lq_2.a(objectArray);
    }

    @EventHandler
    private void a(f1 f12) {
        lq_ lq_2;
        long l = H ^ 0x287A04AAB540L;
        long l10 = l ^ 0x72E7CE9E44B2L;
        int[] nArray = v__.b();
        try {
            lq_2 = this;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        lq_2.a(objectArray);
    }

    @EventHandler
    private void a(gr_ gr_2) {
        block18: {
            lq_ lq_2;
            int n;
            long l;
            long l10 = l = H ^ 0x4A549A62CAEDL;
            long l11 = l10 ^ 0x10C950563B1FL;
            long l12 = l10 ^ 0x5ED7FD4E3B87L;
            int[] nArray = v__.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                n = r1.a(objectArray);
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
            try {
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
                    try {
                        throw new RuntimeException(matchException4);
                    }
                    catch (MatchException matchException5) {
                        throw new RuntimeException(matchException5);
                    }
                }
            }
            try {
                if (n == lq_.l.player.getInventory().getSelectedSlot()) break block18;
                lq_2 = this;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            lq_2.a(objectArray);
        }
    }

    @EventHandler
    private void a(gK gK2) {
        lq_ lq_2;
        long l = H ^ 0x1B3106331433L;
        long l10 = l ^ 0x81114138B73L;
        int[] nArray = v__.b();
        try {
            gK2.b.getItem().equals(Items.CHORUS_FRUIT);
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
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            this.C = true;
            lq_2 = this;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        lq_2.c(objectArray);
    }

    private void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = (l = H ^ l) ^ 0x77F9E94A4EDAL;
            this.D = true;
            CallSite callSite = StringDecryptor.a("r", (long)-819976439190987058L, (long)l);
            block2: while (!this.F.isEmpty()) {
                lq_.l.getConnection().send((Packet)this.F.poll());
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 != null) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 == null) continue block2;
                } while (l <= 0L);
                break;
            }
            this.C = false;
            this.D = false;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-785010334950388624L, (long)l);
        }
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        block7: {
            long l = (Long)objectArray[0];
            long l10 = l = H ^ l;
            long l11 = l10 ^ 0x4F6D12AE5358L;
            long l12 = l10 ^ 0x77F6E43E9E9DL;
            int n = (int)(l12 >>> 32);
            int n10 = (int)(l12 << 32 >>> 48);
            int n11 = (int)(l12 << 48 >>> 48);
            long l13 = l10 ^ 0x3E44315E2068L;
            CallSite callSite = StringDecryptor.a("r", (long)-7337328647830720388L, (long)l);
            boolean bl = this.A.a();
            if (callSite == null) {
                try {
                    if (!bl) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                bl = r1.a(objectArray2);
            }
            if (bl) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l13;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-7230145473656266046L, (long)l);
                this.G = new ww(n, lq_.l.player, n10, lq_.l.player.getGameProfile().name(), 20.0f, (char)n11, true);
                this.G.c(new Object[0]);
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            l = H ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-8703517499947438746L, (long)l);
            ww ww2 = this.G;
            if (callSite == null) {
                try {
                    if (ww2 == null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                ww2 = this.G;
            }
            ww2.d();
            this.G = null;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        H = 80051339148658L;
        K = new HashMap(13);
        long l = H ^ 0x68BDA23F79D9L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 1923845163405076857L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                L = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new lq_();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

