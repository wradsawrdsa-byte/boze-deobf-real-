/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.P;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.r1;
import dev.boze.client.sL;
import dev.boze.client.v__;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.network.protocol.game.ServerboundCommandSuggestionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;

public class lu_
extends Module {
    public static final lu_ x;
    private final BooleanOption y;
    private final ModeOption z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final FloatOption C;
    private final BooleanOption D;
    private final Queue E;
    private final Queue F;
    private final AtomicBoolean G;
    private float H;
    private ww I;
    private boolean J;
    private static final long K;
    private static final Map N;

    public lu_() {
        long l;
        long l10 = l = K ^ 0x55B9F34BA012L;
        long l11 = l10 ^ 0x55590E28C141L;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x779327201D0AL;
        long l13 = l10 ^ 0x35D60513C61AL;
        super("FakeLag", "Fakes lag and high latency", ModuleCategory.Combat, l13);
        this.y = new BooleanOption("Render", true, "Render server position");
        this.z = new ModeOption("Mode", P.Normal, "Mode for FakeLag\n - Normal: No interactions allowed\n - Interact: Allow interactions\n - Strict: Like BackTrack - fully cancels everything then sends/handles everything after\n");
        this.A = new BooleanOption("Pulse", false, "Only blink periodically");
        this.B = new BooleanOption("ReduceExposure", false, l12, "Send packets when least exposed", (Option)this.A);
        this.C = new FloatOption("Factor", 0.5f, 0.1f, 10.0f, n, 0.1f, "Seconds to blink for", (short)n10, this.A, n11);
        this.D = new BooleanOption("Strict", false, l12, "Always send packets when in the air", (Option)this.A);
        this.E = new LinkedList();
        this.F = new LinkedList();
        this.G = new AtomicBoolean(false);
        this.H = 999.0f;
        this.J = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        lu_ lu_2;
        block5: {
            long l = (Long)objectArray[0];
            CallSite callSite = StringDecryptor.a("r", (long)-5069386805042572299L, (long)l);
            lu_2 = this;
            if (callSite != null) return Integer.toString(lu_2.E.size());
            if (lu_2.z.a() != P.Strict) break block5;
            return this.E.size() + "," + this.F.size();
        }
        lu_2 = this;
        return Integer.toString(lu_2.E.size());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(fV fV2) {
        block9: {
            lu_ lu_2;
            long l = K ^ 0x7ECF62681FD4L;
            long l10 = l ^ 0x352AC6057408L;
            int[] nArray = v__.b();
            try {
                lu_2 = this;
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
                if (lu_2.z.a() != P.Strict) return;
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
            if (r1.a(objectArray)) break block9;
            return;
        }
        fV2.a(new Object[0]);
        Packet packet = fV2.c;
        this.F.add(packet);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fW var1_1) {
        Object v0 = null;
        Object v1 = null;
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
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        Object var4_4 = null;
        Object var5_3 = null;
        Object var6_5 = null;
        block92: {
            block91: {
                block90: {
                    var2_2 = lu_.K ^ 106031968015981L;
                    var5_3 = var1_1.c;
                    var4_4 = v__.b();
                    try {
                        if (this.G.get()) {
                            return;
                        }
                    }
                    catch (MatchException v0) {
                        throw new RuntimeException(v0);
                    }
                    try {
                        v1 = this.A.a();
                    }
                    catch (MatchException v2) {
                        throw new RuntimeException(v2);
                    }
                    try {
                        if (v1) {
                        }
                        // pseudo: GOTO lbl116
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
                                throw new RuntimeException(v5);
                            }
                        }
                    }
                    {
                        if (var1_1.c instanceof ServerboundMovePlayerPacket == false) return;
                    }
                    v6 = this.D.a();
                    try {
                        try {
                            if (!v6) { /* pseudo: GOTO lbl106 */ }
                        }
                        catch (MatchException v7) {
                            throw new RuntimeException(v7);
                        }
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
                        if (((ServerboundMovePlayerPacket)var1_1.c).isOnGround()) { /* pseudo: GOTO lbl106 */ }
                    }
                    this.G.set(true);
                    while (!this.E.isEmpty()) {
                        var6_5 = (Packet)this.E.poll();
                        try {
                            lu_.l.player.connection.send(var6_5);
                        }
                        catch (MatchException v11) {
                            throw new RuntimeException(v11);
                        }
                    }
                    this.G.set(false);
                    this.E.clear();
                    try {
                        v12 = this;
                    }
                    catch (MatchException v13) {
                        try {
                            throw new RuntimeException(v13);
                        }
                        catch (MatchException v14) {
                            throw new RuntimeException(v14);
                        }
                    }
                    {
                        if (v12.y.a() == false) return;
                    }
                    try {
                        try {
                            if (this.I == null) return;
                        }
                        catch (MatchException v15) {
                            throw new RuntimeException(v15);
                        }
                        v16 = this;
                    }
                    catch (MatchException v17) {
                        throw new RuntimeException(v17);
                    }
                    try {
                        v16.J = true;
                        return;
lbl106:
                        // 2 sources

                        var1_1.a(new Object[0]);
                        this.E.add(var1_1.c);
                    }
                    catch (MatchException v18) {
                        throw new RuntimeException(v18);
                    }
                    try {
                        return;
lbl116:
                        // 1 sources

                        v19 = this;
                    }
                    catch (MatchException v20) {
                        throw new RuntimeException(v20);
                    }
                    try {
                        try {
                            if (v19.z.a() == P.Strict) {
                            }
                            // pseudo: GOTO lbl_1000
                        }
                        catch (MatchException v21) {
                            throw new RuntimeException(v21);
                        }
                        var1_1.a(new Object[0]);
                        v22 = this;
                    }
                    catch (MatchException v23) {
                        throw new RuntimeException(v23);
                    }
                    try {
                        v22.E.add(var1_1.c);
                        return;
                    }
                    catch (MatchException v24) {
                        try {
                            throw new RuntimeException(v24);
                        }
                        catch (MatchException v25) {
                            try {
                                throw new RuntimeException(v25);
                            }
                            catch (MatchException v26) {
                                throw new RuntimeException(v26);
                            }
                        }
                    }
lbl_1000:
                    // 1 sources

                    {
                        if (var5_3 instanceof ServerboundChatPacket != false) return;
                    }
                    try {
                        try {
                            if (var5_3 instanceof ServerboundAcceptTeleportationPacket != false) return;
                        }
                        catch (MatchException v27) {
                            throw new RuntimeException(v27);
                        }
                        v28 = var5_3 instanceof ServerboundSwingPacket;
                    }
                    catch (MatchException v29) {
                        throw new RuntimeException(v29);
                    }
                    try {
                        try {
                            if (!v28) break block90;
                        }
                        catch (MatchException v30) {
                            throw new RuntimeException(v30);
                        }
                    }
                    catch (MatchException v31) {
                        try {
                            throw new RuntimeException(v31);
                        }
                        catch (MatchException v32) {
                            throw new RuntimeException(v32);
                        }
                    }
                    {
                        if (this.z.a() == P.Interact) return;
                    }
                }
                v33 = var5_3 instanceof ServerboundUseItemOnPacket;
                try {
                    try {
                        if (!v33) break block91;
                    }
                    catch (MatchException v34) {
                        throw new RuntimeException(v34);
                    }
                }
                catch (MatchException v35) {
                    try {
                        throw new RuntimeException(v35);
                    }
                    catch (MatchException v36) {
                        throw new RuntimeException(v36);
                    }
                }
                {
                    if (this.z.a() == P.Interact) return;
                }
            }
            v37 = var5_3 instanceof ServerboundUseItemPacket;
            try {
                try {
                    if (!v37) break block92;
                }
                catch (MatchException v38) {
                    throw new RuntimeException(v38);
                }
            }
            catch (MatchException v39) {
                try {
                    throw new RuntimeException(v39);
                }
                catch (MatchException v40) {
                    throw new RuntimeException(v40);
                }
            }
            {
                if (this.z.a() == P.Interact) return;
            }
        }
        try {
            try {
                if (var5_3 instanceof ServerboundKeepAlivePacket != false) return;
            }
            catch (MatchException v41) {
                throw new RuntimeException(v41);
            }
            v42 = var5_3 instanceof ServerboundCommandSuggestionPacket;
        }
        catch (MatchException v43) {
            throw new RuntimeException(v43);
        }
        try {
            try {
                if (v42 != false) return;
            }
            catch (MatchException v44) {
                throw new RuntimeException(v44);
            }
            v45 = var5_3 instanceof ServerboundClientCommandPacket;
        }
        catch (MatchException v46) {
            throw new RuntimeException(v46);
        }
        try {
            try {
                if (v45 != false) return;
            }
            catch (MatchException v47) {
                throw new RuntimeException(v47);
            }
            var1_1.a(new Object[0]);
            this.E.add(var1_1.c);
            return;
        }
        catch (MatchException v48) {
            throw new RuntimeException(v48);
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
    private void a(PostPlayerTickEvent var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object v40 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block86: {
            block88: {
                block87: {
                    block85: {
                        v0 = var2_2 = lu_.K ^ 32867423425175L;
                        var4_3 = v0 ^ 94563091118411L;
                        var6_4 = v0 ^ 83036496491976L;
                        var8_5 = v__.b();
                        try {
                            v1 = this.J;
                        }
                        catch (MatchException v2) {
                            try {
                                throw new RuntimeException(v2);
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
                                                try {
                                                    throw new RuntimeException(v7);
                                                }
                                                catch (MatchException v8) {
                                                    try {
                                                        throw new RuntimeException(v8);
                                                    }
                                                    catch (MatchException v9) {
                                                        throw new RuntimeException(v9);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        {
                            if (!v1) break block85;
                            this.J = false;
                            // pseudo: if (this.I == null) goto lbl60
                        }
lbl_1000:
                        // 1 sources

                        {
                            v10 = new Object[1];
                            v10[0] = var4_3;
                            if (r1.a(v10)) {
                                if (this.I.isRemoved()) {
                                    this.I.c(new Object[0]);
                                }
                                this.I.a(new Object[]{lu_.l.player});
                            }
                        }
                    }
                    try {
                        try {
                            if (!this.A.a().booleanValue()) break block86;
                        }
                        catch (MatchException v11) {
                            throw new RuntimeException(v11);
                        }
                        v12 = new Object[1];
                        v12[0] = var4_3;
                        v13 = r1.a(v12);
                    }
                    catch (MatchException v14) {
                        throw new RuntimeException(v14);
                    }
                    try {
                        try {
                            if (!v13) break block86;
                        }
                        catch (MatchException v15) {
                            throw new RuntimeException(v15);
                        }
                    }
                    catch (MatchException v16) {
                        try {
                            throw new RuntimeException(v16);
                        }
                        catch (MatchException v17) {
                            throw new RuntimeException(v17);
                        }
                    }
                    {
                        cfr_temp_0 = (float)this.E.size() - this.C.a(new Object[0]).floatValue() * 10.0f;
                        v18 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                    }
                    try {
                        if (v18 < 0) {
                        }
                        // pseudo: GOTO lbl128
                    }
                    catch (MatchException v19) {
                        try {
                            throw new RuntimeException(v19);
                        }
                        catch (MatchException v20) {
                            try {
                                throw new RuntimeException(v20);
                            }
                            catch (MatchException v21) {
                                try {
                                    throw new RuntimeException(v21);
                                }
                                catch (MatchException v22) {
                                    throw new RuntimeException(v22);
                                }
                            }
                        }
                    }
                    {
                        if (!this.B.a().booleanValue()) break block86;
                    }
                    v23 = new Object[1];
                    v23[0] = var6_4;
                    try {
                        if (!(this.a(v23) <= this.H)) break block86;
lbl128:
                        // 2 sources

                        v24 = new Object[1];
                        v24[0] = var6_4;
                        this.H = this.a(v24);
                        v25 = this;
                    }
                    catch (MatchException v26) {
                        throw new RuntimeException(v26);
                    }
                    v25.G.set(true);
                    while (!this.E.isEmpty()) {
                        var9_6 = (Packet)this.E.poll();
                        try {
                            lu_.l.player.connection.send(var9_6);
                        }
                        catch (MatchException v27) {
                            throw new RuntimeException(v27);
                        }
                    }
                    try {
                        v28 = this;
                    }
                    catch (MatchException v29) {
                        try {
                            throw new RuntimeException(v29);
                        }
                        catch (MatchException v30) {
                            throw new RuntimeException(v30);
                        }
                    }
                    {
                        if (v28.z.a() != P.Strict) break block87;
                    }
                    while (!this.F.isEmpty()) {
                        var9_6 = (Packet)this.F.poll();
                        try {
                            var9_6.handle(lu_.l.player.connection);
                        }
                        catch (MatchException v31) {
                            throw new RuntimeException(v31);
                        }
                    }
                }
                try {
                    try {
                        if (!this.y.a().booleanValue()) break block88;
                    }
                    catch (MatchException v32) {
                        throw new RuntimeException(v32);
                    }
                }
                catch (MatchException v33) {
                    try {
                        throw new RuntimeException(v33);
                    }
                    catch (MatchException v34) {
                        try {
                            throw new RuntimeException(v34);
                        }
                        catch (MatchException v35) {
                            try {
                                throw new RuntimeException(v35);
                            }
                            catch (MatchException v36) {
                                try {
                                    throw new RuntimeException(v36);
                                }
                                catch (MatchException v37) {
                                    try {
                                        throw new RuntimeException(v37);
                                    }
                                    catch (MatchException v38) {
                                        throw new RuntimeException(v38);
                                    }
                                }
                            }
                        }
                    }
                }
                {
                    if (this.I == null) break block88;
                }
                v39 = new Object[1];
                v39[0] = var4_3;
                if (r1.a(v39)) {
                    try {
                        if (this.I.isRemoved()) {
                            this.I.c(new Object[0]);
                        }
                    }
                    catch (MatchException v40) {
                        throw new RuntimeException(v40);
                    }
                    this.I.a(new Object[]{lu_.l.player});
                }
            }
            this.G.set(false);
            this.E.clear();
            this.F.clear();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        int n;
        int n10;
        int n11;
        long l;
        block14: {
            long l10;
            block13: {
                l = (Long)objectArray[0];
                long l11 = l;
                l10 = l11 ^ 0x288D2387FEB3L;
                long l12 = l11 ^ 0x6DC56EF633CEL;
                long l13 = l11 ^ 0x555E9866FE0BL;
                n11 = (int)(l13 >>> 32);
                n10 = (int)(l13 << 32 >>> 48);
                n = (int)(l13 << 48 >>> 48);
                CallSite callSite = StringDecryptor.a("r", (long)-379796809992056598L, (long)l);
                if (callSite != null) return;
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l12;
                    if (!r1.a(objectArray2)) break block13;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl = lu_.l.hasSingleplayerServer();
                if (!bl) break block14;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-431489584630601287L, (long)l);
            return;
        }
        this.G.set(false);
        this.E.clear();
        this.F.clear();
        this.H = 999.0f;
        ww ww2 = this.I = new ww(n11, lu_.l.player, n10, lu_.l.player.getGameProfile().name(), 20.0f, (char)n, true);
        int n12 = 1;
        if (l > 0L) {
            ww2.a = n12;
            if (this.y.a() == false) return;
            ww2 = this.I;
            n12 = 0;
        }
        ww2.c(new Object[n12]);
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
                throw new RuntimeException(matchException2);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = K ^ l) ^ 0x35539FDE55EFL;
        float f = 0.0f;
        Iterator<Entity> iterator = lu_.l.level.entitiesForRendering().iterator();
        CallSite callSite = StringDecryptor.a("r", (long)7076236082833606755L, (long)l);
        while (true) {
            float f5;
            block12: {
                if (!iterator.hasNext()) {
                    return f;
                }
                Entity entity = iterator.next();
                int n = entity instanceof EndCrystal;
                if (l > 0L) {
                    try {
                        if (n == 0) continue;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    f5 = entity.distanceTo(lu_.l.player);
                    if (l <= 0L) break block12;
                    float f10 = 6.0f;
                    float f11 = f5 - f10;
                    n = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                }
                if (n >= 0) continue;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = entity.position();
                objectArray2[1] = l10;
                objectArray2[0] = lu_.l.player;
                f5 = f + sL.c(objectArray2);
            }
            f = f5;
        }
    }

    static {
        K = 26013088327620L;
        N = new HashMap(13);
        x = new lu_();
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

