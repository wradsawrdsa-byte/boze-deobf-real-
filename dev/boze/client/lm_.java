/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.E;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.f7;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gr_;
import dev.boze.client.lD;
import dev.boze.client.r1;
import dev.boze.client.t4;
import dev.boze.client.v__;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lm_
extends Module {
    public static final lm_ x;
    private final ModeOption y;
    private final IntOption z;
    private final IntOption A;
    private final BooleanOption B;
    private final Queue C;
    private final Queue D;
    private final AtomicBoolean E;
    public int F;
    private static final long G;
    private static final Map J;

    public lm_() {
        long l = G ^ 0x1A62B871F58AL;
        long l10 = l ^ 0x17C1DC986763L;
        super("BackTrack", "Simulates lag spike to let you hit players' past positions", ModuleCategory.Combat, l10);
        this.y = new ModeOption("Mode", dev.boze.client.E.Once, "Mode for BackTrack\n - Once: BackTrack on enable\n - Smart: BackTrack when chasing\nOnce is recommended, smart guesses your next moves\nWith once you can enable when you know it's the best time\n");
        this.z = new IntOption("Ticks", 10, 1, 100, 1, "Max ticks for backtracking\nHigh ticks can get you kicked\n");
        this.A = new IntOption("Cooldown", 100, 1, 1000, 1, "Cooldown in ticks for smart mode", () -> {
            boolean bl;
            long l = G ^ 0x45781A2569EAL;
            try {
                bl = this.y.a() == dev.boze.client.E.Smart;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new BooleanOption("Friends", false, "Target friends");
        this.C = new LinkedList();
        this.D = new LinkedList();
        this.E = new AtomicBoolean(false);
        this.F = 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        lm_ lm_2;
        long l;
        block5: {
            block6: {
                long l10 = (Long)objectArray[0];
                l = l10 ^ 0L;
                CallSite callSite = StringDecryptor.a("r", (long)-5069386805042572299L, (long)l10);
                lm_2 = this;
                if (callSite != null) break block5;
                if (lm_2.F < 0) break block6;
                return this.C.size() + "," + this.D.size();
            }
            lm_2 = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return super.b(objectArray2);
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        lm_ lm_2 = this;
        int n = this.y.a() == dev.boze.client.E.Once ? 0 : -1;
        lm_2.F = n;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        lm_ lm_2;
        boolean bl;
        long l;
        long l10 = l = G ^ 0xEE5132252A5L;
        long l11 = l10 ^ 0x28CC25FECD98L;
        long l12 = l10 ^ 0x43FE35D7D1FDL;
        int[] nArray = v__.b();
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            bl = r1.a(objectArray);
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
        try {
            lm_2 = bl ? this : this;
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
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        lm_2.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        block15: {
            long l = (Long)objectArray[0];
            long l10 = (l = G ^ l) ^ 0x541E6B0A823DL;
            CallSite callSite = StringDecryptor.a("r", (long)-8776165185483854748L, (long)l);
            lm_ lm_2 = this;
            if (callSite == null) {
                block14: {
                    try {
                        if (lm_2.y.a() != dev.boze.client.E.Once) break block14;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8751208685268462281L, (long)l);
                }
                lm_2 = this;
            }
            lm_2.E.set(true);
            block7: while (!this.C.isEmpty()) {
                lm_.l.player.connection.send((Packet)this.C.poll());
                do {
                    CallSite callSite2 = callSite;
                    if (l > 0L) {
                        if (callSite2 != null) break block15;
                        callSite2 = callSite;
                    }
                    if (callSite2 == null) continue block7;
                } while (l < 0L);
            }
            block9: while (!this.D.isEmpty()) {
                Packet packet = (Packet)this.D.poll();
                StringDecryptor.a("\u00fd", (Object)packet, (Object)lm_.l.player.connection, (long)-8808418806245434272L, (long)l);
                do {
                    CallSite callSite3 = callSite;
                    if (l >= 0L) {
                        if (callSite3 != null) break block15;
                        callSite3 = callSite;
                    }
                    if (callSite3 == null) continue block9;
                } while (l < 0L);
            }
            this.E.set(false);
            this.F = -this.A.a(new Object[0]).intValue();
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
    private void a(gr_ var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        Object var16_9 = null;
        boolean var17_10 = false;
        Object var18_11 = null;
        Object var19_12 = null;
        Object var19_13 = null;
        Object var21_15 = null;
        Object var22_16 = null;
        Object var23_17 = null;
        Object var24_18 = null;
        Object var25_19 = null;
        Object var26_20 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block85: {
            block84: {
                v0 = var2_2 = lm_.G ^ 32064319144345L;
                var4_3 = v0 ^ 138851829355481L;
                var6_4 = v0 ^ 64874281885348L;
                var8_5 = v0 ^ 88178508677825L;
                var10_6 = v0 ^ 75912710340494L;
                var12_7 = v0 ^ 46758974437565L;
                var14_8 = v0 ^ 118748587314994L;
                var16_9 = v__.b();
                try {
                    v1 = new Object[1];
                    v1[0] = var6_4;
                    v2 = r1.a(v1);
                }
                catch (MatchException v3) {
                    try {
                        throw new RuntimeException(v3);
                    }
                    catch (MatchException v4) {
                        try {
                            throw new RuntimeException(v4);
                        }
                        catch (MatchException v5) {
                            try {
                                throw new RuntimeException(v5);
                            }
                            catch (MatchException v6) {
                                try {
                                    throw new RuntimeException(v6);
                                }
                                catch (MatchException v7) {
                                    throw new RuntimeException(v7);
                                }
                            }
                        }
                    }
                }
                {
                    if (v2) break block84;
                    // pseudo: if (this.y.a() != dev.boze.client.E.Smart) goto lbl46
                }
lbl_1000:
                // 1 sources

                {
                    this.F = -1;
                    return;
                }
lbl46:
                // 1 sources

                v8 = new Object[1];
                v8[0] = var4_3;
                this.m(v8);
                return;
            }
            try {
                v9 = -1;
            }
            catch (MatchException v10) {
                try {
                    throw new RuntimeException(v10);
                }
                catch (MatchException v11) {
                    try {
                        throw new RuntimeException(v11);
                    }
                    catch (MatchException v12) {
                        try {
                            throw new RuntimeException(v12);
                        }
                        catch (MatchException v13) {
                            try {
                                throw new RuntimeException(v13);
                            }
                            catch (MatchException v14) {
                                throw new RuntimeException(v14);
                            }
                        }
                    }
                }
            }
            {
                if (this.F >= v9) { /* pseudo: GOTO lbl88 */ }
                // pseudo: if (this.y.a() != dev.boze.client.E.Smart) goto lbl85
            }
lbl_1000:
            // 1 sources

            {
                ++this.F;
                return;
            }
lbl85:
            // 1 sources

            try {
                this.F = 0;
                return;
lbl88:
                // 1 sources

                v15 = this.F;
                v16 = -1;
            }
            catch (MatchException v17) {
                throw new RuntimeException(v17);
            }
            try {
                try {
                    if (v15 != v16) { /* pseudo: GOTO lbl_1000 */ }
                }
                catch (MatchException v18) {
                    throw new RuntimeException(v18);
                }
            }
            catch (MatchException v19) {
                try {
                    throw new RuntimeException(v19);
                }
                catch (MatchException v20) {
                    throw new RuntimeException(v20);
                }
            }
            {
                if (this.y.a() != dev.boze.client.E.Smart) { /* pseudo: GOTO lbl265 */ }
            }
            var17_10 = false;
            for (Player var19_12 : lm_.l.level.players()) {
                try {
                    try {
                        v21 = new Object[2];
                        v21[1] = var19_12;
                        v21[0] = var10_6;
                        v22 = this.a(v21);
                    }
                    catch (MatchException v23) {
                        throw new RuntimeException(v23);
                    }
                    if (!v22) {
                        continue;
                    }
                }
                catch (MatchException v24) {
                    throw new RuntimeException(v24);
                }
                v25 = new Object[1];
                v25[0] = var12_7;
                try {
                    if (!((double)lm_.l.player.distanceTo(var19_12) <= lD.a(v25))) continue;
                }
                catch (MatchException v26) {
                    throw new RuntimeException(v26);
                }
                var17_10 = true;
                try {
                    break;
                }
                catch (MatchException v27) {
                    throw new RuntimeException(v27);
                }
            }
            try {
                try {
                    if (var17_10) break block85;
                }
                catch (MatchException v28) {
                    throw new RuntimeException(v28);
                }
                v29 = this.z.a(new Object[0]);
            }
            catch (MatchException v30) {
                throw new RuntimeException(v30);
            }
            v31 = new Object[3];
            v31[2] = var14_8;
            v31[1] = lm_.l.player;
            v31[0] = v29;
            var18_11 = t4.a(v31);
            var19_13 = (ArrayList)var18_11.getSecond();
            for (Player var21_15 : lm_.l.level.players()) {
                try {
                    try {
                        v32 = new Object[2];
                        v32[1] = var21_15;
                        v32[0] = var10_6;
                        if (!this.a(v32)) {
                            continue;
                        }
                    }
                    catch (MatchException v33) {
                        throw new RuntimeException(v33);
                    }
                }
                catch (MatchException v34) {
                    throw new RuntimeException(v34);
                }
                var22_16 = var21_15.position();
                try {
                    if (var22_16.distanceToSqr(var21_15.xo, var21_15.yo, var21_15.zo) < 1.0E-4) {
                        continue;
                    }
                }
                catch (MatchException v35) {
                    throw new RuntimeException(v35);
                }
                var23_17 = null;
                for (var24_18 = 0; var24_18 < var19_13.size(); ++var24_18) {
                    var25_19 = (Vec3)var19_13.get(var24_18);
                    try {
                        v36 = new Object[1];
                        v36[0] = var12_7;
                        cfr_temp_0 = var25_19.distanceTo(var22_16) - lD.a(v36);
                        v37 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    }
                    catch (MatchException v38) {
                        throw new RuntimeException(v38);
                    }
                    try {
                        if (v37 > 0) continue;
                    }
                    catch (MatchException v39) {
                        throw new RuntimeException(v39);
                    }
                    v40 = new Object[3];
                    v40[2] = var14_8;
                    v40[1] = var21_15;
                    v40[0] = (int)this.z.a(new Object[0]);
                    var23_17 = t4.a(v40);
                    var26_20 = 0;
                    while (true) {
                        if (var26_20 >= this.z.a(new Object[0])) {
                            this.F = 0;
                            return;
                        }
                        try {
                            try {
                                v41 = new Object[1];
                                v41[0] = var12_7;
                                if (((Vec3)var19_13.get(var26_20)).distanceTo((Vec3)((ArrayList)var23_17.getSecond()).get(var26_20)) <= lD.a(v41)) {
                                    return;
                                }
                            }
                            catch (MatchException v42) {
                                throw new RuntimeException(v42);
                            }
                        }
                        catch (MatchException v43) {
                            throw new RuntimeException(v43);
                        }
                        ++var26_20;
                    }
                }
            }
        }
        try {
            return;
lbl265:
            // 1 sources

            v44 = this;
        }
        catch (MatchException v45) {
            throw new RuntimeException(v45);
        }
        try {
            v44.F = 0;
            return;
        }
        catch (MatchException v46) {
            try {
                throw new RuntimeException(v46);
            }
            catch (MatchException v47) {
                throw new RuntimeException(v47);
            }
        }
lbl_1000:
        // 1 sources

        {
            v48 = this.F;
        }
        try {
            if (v48 >= this.z.a(new Object[0])) {
                v49 = new Object[1];
                v49[0] = var8_5;
                this.a(v49);
                return;
            }
        }
        catch (MatchException v50) {
            try {
                throw new RuntimeException(v50);
            }
            catch (MatchException v51) {
                throw new RuntimeException(v51);
            }
        }
        ++this.F;
    }

    @EventHandler
    public void a(f7 f72) {
        int n;
        long l = G ^ 0x25A6237C30D8L;
        long l10 = l ^ 0x68BD0589B380L;
        int[] nArray = v__.b();
        try {
            n = this.F;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (n != 0) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                this.a(objectArray);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler
    public void a(fV fV2) {
        int[] nArray = v__.b();
        try {
            this.E.get();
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
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler
    public void a(fW fW2) {
        boolean bl;
        long l = G ^ 0x8B5B187ED81L;
        long l10 = l ^ 0x45AE97726ED9L;
        int[] nArray = v__.b();
        try {
            bl = this.E.get();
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
            throw new RuntimeException(matchException);
        }
        if (bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.a(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        G = 134570826683173L;
        J = new HashMap(13);
        x = new lm_();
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

