/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.ck_;
import dev.boze.client.cl_;
import dev.boze.client.cm_;
import dev.boze.client.cn_;
import dev.boze.client.fW;
import dev.boze.client.lc_;
import dev.boze.client.mixin.HandSwingC2SPacketAccessor;
import dev.boze.client.r1;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;

public class mY
extends Module {
    public static final mY x;
    private final ModeOption y;
    private final BooleanOption z;
    private final ModeOption A;
    private final ModeOption B;
    private final ModeOption C;
    public static long D;
    private boolean E;
    private static final long F;
    private static final Map I;
    private static final long J;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        Object object;
        block9: {
            block8: {
                long l = (Long)objectArray[0];
                long l10 = (l = F ^ l) ^ 0x1419CDCC6855L;
                CallSite callSite = StringDecryptor.a("r", (long)-8546228654536668342L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)-8614453494414074510L, (long)l);
                if (callSite == null) return (boolean)object;
                try {
                    if (object != false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (this.y.a() != cl_.Ghost) break block9;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    private boolean b() {
        boolean bl;
        block3: {
            block2: {
                long l = F ^ 0x74141CA61895L;
                long l10 = l ^ 0x3ADDCE0796C1L;
                String string = b8.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    if (this.a(objectArray)) break block2;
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
    }

    public mY() {
        long l;
        long l10 = l = F ^ 0x4DE56E97DDFL;
        long l11 = l10 ^ 0x61634091F024L;
        long l12 = l10 ^ 0x53D26FAB650BL;
        super("Swing", "Modifies swinging", ModuleCategory.Misc, l12);
        this.y = new ModeOption("Mode", cl_.Anarchy, "Mode for Swing", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = F ^ 0x172750ACEDB2L;
                    long l10 = l ^ 0x6D3C2438D2ABL;
                    String string = b8.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (lc_.x.b(objectArray)) break block2;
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
        this.z = new BooleanOption("Render", true, "Render swinging");
        this.A = new ModeOption("OnlyCrystal", cm_.Off, "Only apply swing changes for AutoCrystal\n - Full: Only render crystal swings\n - Semi: Render all swings, only apply Type to crystal\n", l11, (Option)this.z);
        this.B = new ModeOption("Type", cn_.Shuffle, "Swing type");
        this.C = new ModeOption("Cancel", ck_.Off, "Cancel swing packets", this::b);
        this.E = false;
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW var1_1) {
        Object[] v0 = new Object[0];
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        boolean v16 = false;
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
        boolean v42 = false;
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
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var8_6 = null;
        Object var9_7 = null;
        block89: {
            block88: {
                block86: {
                    block91: {
                        block87: {
                            block85: {
                                block90: {
                                    block84: {
                                        block83: {
                                            var2_2 = mY.F ^ 124489000854077L;
                                            var4_3 = var2_2 ^ 15112678913853L;
                                            var6_4 = b8.b();
                                            try {
                                                v0 = new Object[1];
                                                v0[0] = var4_3;
                                                if (!r1.a(v0)) {
                                                    return;
                                                }
                                            }
                                            catch (MatchException v1) {
                                                throw new RuntimeException(v1);
                                            }
                                            try {
                                                v2 = var1_1.c instanceof ServerboundSwingPacket;
                                            }
                                            catch (MatchException v3) {
                                                throw new RuntimeException(v3);
                                            }
                                            try {
                                                if (v2 == false) return;
                                                v4 = var1_1.c;
                                            }
                                            catch (MatchException v5) {
                                                throw new RuntimeException(v5);
                                            }
                                            var7_5 = (ServerboundSwingPacket)v4;
                                            try {
                                                v6 = this;
                                            }
                                            catch (MatchException v7) {
                                                try {
                                                    throw new RuntimeException(v7);
                                                }
                                                catch (MatchException v8) {
                                                    throw new RuntimeException(v8);
                                                }
                                            }
                                            {
                                                if (v6.C.a() == ck_.Off) break block83;
                                            }
                                            try {
                                                v9 = this.b();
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
                                            if (v9 && (this.C.a() == ck_.Normal || mY.l.gameMode.isDestroying())) {
                                                var1_1.a(new Object[0]);
                                            }
                                        }
                                        try {
                                            if (System.currentTimeMillis() - mY.D >= mY.J) break block84;
                                        }
                                        catch (MatchException v15) {
                                            throw new RuntimeException(v15);
                                        }
                                        v16 = true;
                                        break block90;
                                    }
                                    v16 = false;
                                }
                                var8_6 = v16;
                                var9_7 = var7_5.getHand();
                                try {
                                    v17 = this.A.a();
                                }
                                catch (MatchException v18) {
                                    try {
                                        throw new RuntimeException(v18);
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
                                                throw new RuntimeException(v21);
                                            }
                                        }
                                    }
                                }
                                {
                                    if (v17 != cm_.Semi) break block85;
                                    v22 = var8_6;
                                }
                                if (!v22) break block86;
                            }
                            try {
                                if (this.B.a() == cn_.Offhand) {
                                }
                                // pseudo: GOTO lbl132
                            }
                            catch (MatchException v23) {
                                throw new RuntimeException(v23);
                            }
                            var9_7 = InteractionHand.OFF_HAND;
                            try {
                                break block86;
lbl132:
                                // 1 sources

                                v24 = this.B.a();
                                v25 = cn_.Mainhand;
                            }
                            catch (MatchException v26) {
                                throw new RuntimeException(v26);
                            }
                            try {
                                if (v24 == v25) {
                                }
                                // pseudo: GOTO lbl150
                            }
                            catch (MatchException v27) {
                                throw new RuntimeException(v27);
                            }
                            var9_7 = InteractionHand.MAIN_HAND;
                            try {
                                break block86;
lbl150:
                                // 1 sources

                                v28 = this.B.a();
                                v29 = cn_.Opposite;
                            }
                            catch (MatchException v30) {
                                throw new RuntimeException(v30);
                            }
                            try {
                                try {
                                    if (v28 != v29) { /* pseudo: GOTO lbl_1000 */ }
                                }
                                catch (MatchException v31) {
                                    throw new RuntimeException(v31);
                                }
                            }
                            catch (MatchException v32) {
                                try {
                                    throw new RuntimeException(v32);
                                }
                                catch (MatchException v33) {
                                    try {
                                        throw new RuntimeException(v33);
                                    }
                                    catch (MatchException v34) {
                                        throw new RuntimeException(v34);
                                    }
                                }
                            }
                            {
                                var9_7 = var7_5.getHand() == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                            }
                            try {
                                break block86;
                            }
                            catch (MatchException v35) {
                                try {
                                    throw new RuntimeException(v35);
                                }
                                catch (MatchException v36) {
                                    throw new RuntimeException(v36);
                                }
                            }
lbl_1000:
                            // 1 sources

                            {
                                v37 = this.B.a();
                            }
                            try {
                                if (v37 != cn_.Shuffle) break block86;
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
                                var9_7 = this.E != false ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                            }
                            try {
                                v40 = this;
                                if (this.E) break block87;
                            }
                            catch (MatchException v41) {
                                throw new RuntimeException(v41);
                            }
                            v42 = true;
                            break block91;
                        }
                        v42 = false;
                    }
                    v40.E = v42;
                }
                try {
                    try {
                        if (!this.b()) break block88;
                    }
                    catch (MatchException v43) {
                        throw new RuntimeException(v43);
                    }
                    ((HandSwingC2SPacketAccessor)var7_5).setHand(var9_7);
                }
                catch (MatchException v44) {
                    throw new RuntimeException(v44);
                }
            }
            try {
                v45 = this.z.a();
            }
            catch (MatchException v46) {
                throw new RuntimeException(v46);
            }
            if (v45 == false) return;
            try {
                if (this.A.a() != cm_.Full) break block89;
            }
            catch (MatchException v47) {
                try {
                    throw new RuntimeException(v47);
                }
                catch (MatchException v48) {
                    throw new RuntimeException(v48);
                }
            }
            {
                if (var8_6 == false) return;
            }
        }
        mY.l.player.swing(var9_7, false);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        F = 36058061986072L;
        I = new HashMap(13);
        long l = F ^ 0x6A1046A334C1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -3201636677103706221L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                J = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new mY();
                D = 0L;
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

