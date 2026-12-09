/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.cX;
import dev.boze.client.cf_;
import dev.boze.client.n7;
import dev.boze.client.ne_;
import dev.boze.client.nz_;
import dev.boze.client.rX;
import dev.boze.client.vb_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.util.Mth;

public class mS
extends Module {
    public static final mS x;
    private final ModeOption y;
    private final BooleanOption z;
    private final FloatOption A;
    private final FloatOption B;
    public final rX C;
    private final Random D;
    private static final long E;
    private static final Map H;

    public mS() {
        long l = E ^ 0x7D28499805D9L;
        long l10 = l ^ 0x418DFD9DB6F0L;
        super("RotationLock", "Locks your rotation", ModuleCategory.Misc, l10);
        this.y = new ModeOption("LockYaw", cf_.Angle, "Yaw lock mode\n - Off: No yaw lock\n - Angle: Locks yaw to specified angle\n - Cardinal: Locks yaw to nearest cardinal (90) direction on activation\n - InterCardinal: Locks yaw to nearest inter-cardinal (45) direction on activation\n - Waypoint: Locks yaw to face the waypoint selected using the command\n.rotationlock <waypoint name>\n");
        this.z = new BooleanOption("LockPitch", false, "Lock pitch");
        this.A = new FloatOption("Yaw", 0.0f, -180.0f, 180.0f, 0.1f, "Yaw", () -> {
            boolean bl;
            long l = E ^ 0x5B3DEC89F8F2L;
            try {
                bl = this.y.a() == cf_.Angle;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new FloatOption("Pitch", 0.0f, -90.0f, 90.0f, 0.1f, "Pitch", () -> this.z.a());
        this.C = new rX("WaypointName", "", "Waypoint to face", () -> {
            boolean bl;
            long l = E ^ 0x4F7587B48615L;
            try {
                bl = this.y.a() == cf_.Waypoint;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new Random();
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
        Object[] v34 = new Object[0];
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
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object v50 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        double var10_7 = 0.0;
        double var12_8 = 0.0;
        Object var14_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block61: {
            block67: {
                block65: {
                    block66: {
                        block64: {
                            block62: {
                                block63: {
                                    block60: {
                                        block58: {
                                            block59: {
                                                block57: {
                                                    v0 = var2_2 = mS.E ^ 125639402280502L;
                                                    var4_3 = v0 ^ 97653859458024L;
                                                    var6_4 = v0 ^ 22428575861070L;
                                                    var8_5 = b8.b();
                                                    try {
                                                        v1 = this.y.a();
                                                        v2 = cf_.Angle;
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
                                                        if (v1 != v2) break block57;
                                                    }
                                                    mS.l.player.setYRot(this.A.a(new Object[0]).floatValue());
                                                    break block61;
                                                }
                                                try {
                                                    try {
                                                        if (this.y.a() != cf_.Cardinal) { /* pseudo: GOTO lbl76 */ }
                                                    }
                                                    catch (MatchException v6) {
                                                        throw new RuntimeException(v6);
                                                    }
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
                                                {
                                                    v10 = mS.l.player;
                                                    v11 = Math.round(mS.l.player.getYRot() / 90.0f) * 90;
                                                    v12 = ne_.x.m(new Object[0]);
                                                    if (!v12) break block58;
                                                }
                                                v13 = this.D.nextBoolean();
                                                try {
                                                    if (!v13) break block59;
                                                    v14 = 0.1f;
                                                    break block60;
                                                }
                                                catch (MatchException v15) {
                                                    throw new RuntimeException(v15);
                                                }
                                            }
                                            v14 = -0.1f;
                                            break block60;
                                        }
                                        v14 = 0.0f;
                                    }
                                    try {
                                        v10.setYRot(v11 + v14);
                                        break block61;
lbl76:
                                        // 1 sources

                                        v16 = this.y.a();
                                        v17 = cf_.InterCardinal;
                                    }
                                    catch (MatchException v18) {
                                        throw new RuntimeException(v18);
                                    }
                                    try {
                                        try {
                                            if (v16 != v17) { /* pseudo: GOTO lbl_1000 */ }
                                        }
                                        catch (MatchException v19) {
                                            throw new RuntimeException(v19);
                                        }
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
                                    {
                                        v23 = mS.l.player;
                                        v24 = Math.round(mS.l.player.getYRot() / 45.0f) * 45;
                                        v25 = ne_.x.m(new Object[0]);
                                        if (!v25) break block62;
                                    }
                                    v26 = this.D.nextBoolean();
                                    try {
                                        if (!v26) break block63;
                                        v27 = 0.1f;
                                        break block64;
                                    }
                                    catch (MatchException v28) {
                                        throw new RuntimeException(v28);
                                    }
                                }
                                v27 = -0.1f;
                                break block64;
                            }
                            v27 = 0.0f;
                        }
                        try {
                            v23.setYRot(v24 + v27);
                        }
                        catch (MatchException v29) {
                            try {
                                throw new RuntimeException(v29);
                            }
                            catch (MatchException v30) {
                                throw new RuntimeException(v30);
                            }
                        }
lbl_1000:
                        // 1 sources

                        {
                            v31 = this.y.a();
                        }
                        try {
                            if (v31 != cf_.Waypoint) break block61;
                            v32 = this;
                        }
                        catch (MatchException v33) {
                            throw new RuntimeException(v33);
                        }
                        v34 = new Object[1];
                        v34[0] = var4_3;
                        var9_6 = v32.a(v34);
                        if (var9_6 == null) break block61;
                        var10_7 = (double)var9_6.b + 0.5 - mS.l.player.getX();
                        var12_8 = (double)var9_6.d + 0.5 - mS.l.player.getZ();
                        var14_9 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(var12_8, var10_7)) - 90.0);
                        try {
                            v35 = mS.l.player;
                            v36 = var14_9;
                            v37 = ne_.x.m(new Object[0]);
                        }
                        catch (MatchException v38) {
                            try {
                                throw new RuntimeException(v38);
                            }
                            catch (MatchException v39) {
                                throw new RuntimeException(v39);
                            }
                        }
                        {
                            if (!v37) break block65;
                        }
                        v40 = this.D.nextBoolean();
                        try {
                            if (!v40) break block66;
                            v41 = 0.1f;
                            break block67;
                        }
                        catch (MatchException v42) {
                            throw new RuntimeException(v42);
                        }
                    }
                    v41 = -0.1f;
                    break block67;
                }
                v41 = 0.0f;
            }
            v35.setYRot(v36 + v41);
        }
        try {
            v43 = this.z.a();
        }
        catch (MatchException v44) {
            try {
                throw new RuntimeException(v44);
            }
            catch (MatchException v45) {
                try {
                    throw new RuntimeException(v45);
                }
                catch (MatchException v46) {
                    throw new RuntimeException(v46);
                }
            }
        }
        {
            if (v43 == false) return;
            v47 = nz_.x;
        }
        v48 = v47.m(new Object[0]);
        if (!v48) { /* pseudo: GOTO lbl221 */ }
        try {
            v49 = new Object[1];
            v49[0] = var6_4;
            if (nz_.x.a(v49) == cX.Recast) return;
lbl221:
            // 2 sources

            mS.l.player.setXRot(this.B.a(new Object[0]).floatValue());
            return;
        }
        catch (MatchException v50) {
            throw new RuntimeException(v50);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private vb_ a(Object[] objectArray) {
        vb_ vb_2;
        block35: {
            block33: {
                Minecraft minecraft;
                block34: {
                    long l = (Long)objectArray[0];
                    l = E ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)-3823602210984851264L, (long)l);
                    if (this.C.b(new Object[0]).isEmpty()) {
                        return null;
                    }
                    ServerData serverData = mS.l.getCurrentServer();
                    if (l >= 0L) {
                        try {
                            if (serverData == null) break block33;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        serverData = mS.l.getCurrentServer();
                    }
                    String string = serverData.ip;
                    if (l > 0L) {
                        try {
                            if (string == null) break block33;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        minecraft = mS.l;
                        if (l < 0L) break block34;
                        string = minecraft.getCurrentServer().ip;
                    }
                    if (string.isEmpty()) break block33;
                    minecraft = mS.l;
                }
                if (minecraft.level != null) break block35;
            }
            return null;
        }
        String string = this.C.b(new Object[0]);
        String string2 = mS.l.getCurrentServer().ip;
        Iterator iterator = n7.x.y.a(new Object[0]).iterator();
        while (true) {
            if (!iterator.hasNext()) {
                return null;
            }
            vb_2 = (vb_)iterator.next();
            try {
                if (!vb_2.a.equalsIgnoreCase(string)) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            vb_ vb_3 = vb_2;
            if (vb_3.f.equalsIgnoreCase(string2)) break;
        }
        return vb_2;
    }

    static {
        E = 82888150119141L;
        H = new HashMap(13);
        x = new mS();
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

