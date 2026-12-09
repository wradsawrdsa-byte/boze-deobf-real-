/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.TravelEvent;
import dev.boze.client.c1;
import dev.boze.client.c2;
import dev.boze.client.c3;
import dev.boze.client.fV;
import dev.boze.client.gF;
import dev.boze.client.gG;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.hb_;
import dev.boze.client.lc_;
import dev.boze.client.rv_;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nA
extends Module {
    public static final nA x;
    public static boolean y;
    private final ModeOption z;
    public final FloatOption A;
    public final BooleanOption B;
    public final DoubleOption C;
    public final BooleanOption D;
    public final BooleanOption E;
    public final BooleanOption F;
    public final ModeOption G;
    public boolean H;
    public final DoubleOption I;
    public final BooleanOption J;
    public final IntOption K;
    public final BooleanOption L;
    public final FloatOption M;
    public final IntOption N;
    public final BooleanOption O;
    public final DoubleOption P;
    public final BooleanOption Q;
    public final ModeOption R;
    public final DoubleOption S;
    public final rv_ T;
    private static final long U;
    private static final Map X;
    private static final long Y;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = U ^ l;
            if (!y) return;
            if (nA.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/nA.a>" + nA.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/nA.a>" + string);
    }

    public nA() {
        long l;
        long l10 = l = U ^ 0x5137EFDA99EL;
        long l11 = l10 ^ 0x5E1E891C625DL;
        long l12 = l10 ^ 0x4104AD4EFA11L;
        long l13 = l10 ^ 0x3CBDB97D5BEL;
        super("Speed", "Makes you move faster\nGhost only works with GhostRotations -> Silent on\n", ModuleCategory.Movement, l13);
        this.z = new ModeOption("Mode", c3.Grim, "Mode for speed\n - Vanilla: Vanilla speed\n - Grim: Grim Strafe\n - NCP: NCP Strafe\n - Ghost: Ghost Strafe\n - BHop: Generic BHop, customizable speed\n - OnGround: OnGround (packet) speed\nGhost only works with GhostRotations -> Silent on\n", () -> {
            boolean bl;
            long l = U ^ 0x40EDC3D149F2L;
            long l10 = l ^ 0x6B222B6D121FL;
            String string = c2.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = lc_.x.b(objectArray);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A = new FloatOption("Speed", 1.0f, 0.1f, 50.0f, 0.02f, "Speed multiplier");
        this.B = new BooleanOption("UseTimer", true, "Use timer to go slightly faster", () -> {
            boolean bl;
            c3 c32;
            c3 c33;
            long l = U ^ 0x5FD270BFE8C9L;
            long l10 = l ^ 0x744C77981A8BL;
            String string = c2.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                c33 = this.a(objectArray);
                c32 = c3.Grim;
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
                bl = c33 != c32;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.C = new DoubleOption("TimerSpeed", 1.087, 1.0, 1.5, 0.001, "Timer speed\nDefault is 1.087\n", () -> {
            boolean bl;
            c3 c32;
            c3 c33;
            long l = U ^ 0x176BD7520146L;
            long l10 = l ^ 0x3CF5D075F304L;
            String string = c2.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                c33 = this.a(objectArray);
                c32 = c3.Grim;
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
            if (c33 != c32) {
                try {
                    bl = this.B.a();
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            } else {
                bl = false;
            }
            return bl;
        });
        this.D = new BooleanOption("WhileSneaking", false, "Speed while sneaking", () -> {
            boolean bl;
            c3 c32;
            c3 c33;
            long l = U ^ 0x380091C499FEL;
            long l10 = l ^ 0x139E96E36BBCL;
            String string = c2.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                c33 = this.a(objectArray);
                c32 = c3.Grim;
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
                bl = c33 != c32;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.E = new BooleanOption("InLiquid", true, "Speed in liquids");
        this.F = new BooleanOption("InWebs", true, "Speed in webs");
        this.G = new ModeOption("WhileFlying", c2.Off, "Speed while flying (elytra)\n - On: Speed while flying\n - Off: No speed while flying\n - Strict: No speed while flying, wait until on ground\n");
        this.H = false;
        this.I = new DoubleOption("AccelSpeed", 1.0, 0.05, 1.0, 0.05, "Acceleration speed", () -> {
            boolean bl;
            long l = U ^ 0x6AB6DC17B0FDL;
            long l10 = l ^ 0x4128DB3042BFL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == c3.Vanilla;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.J = new BooleanOption("AvoidUnloaded", true, "Avoid flying into unloaded chunks", () -> {
            boolean bl;
            long l = U ^ 0x40BBBDC87384L;
            long l10 = l ^ 0x6B25BAEF81C6L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == c3.Vanilla;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.K = new IntOption("Ticks", 5, 1, (int)Y, 1, "Amount of ticks to simulate\nHigher value = less chance of rubber-banding", () -> {
            boolean bl;
            long l = U ^ 0x868BE9BED42L;
            long l10 = l ^ 0x23F6B9BC1F00L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == c3.Vanilla;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.J, l11);
        this.L = new BooleanOption("Strict", true, "Makes speed work better on stricter servers", () -> {
            boolean bl;
            c3 c32;
            c3 c33;
            long l = U ^ 0x9B501DB4FBDL;
            long l10 = l ^ 0x222B06FCBDFFL;
            String string = c2.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                c33 = this.a(objectArray);
                c32 = c3.BHop;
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
                bl = c33 == c32;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.M = new FloatOption("HopReduction", 0.0f, 0.0f, 1.0f, 0.05f, "Hop reduction", () -> {
            boolean bl;
            long l = U ^ 0x3579C1F18FFBL;
            long l10 = l ^ 0x1EE7C6D67DB9L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == c3.BHop;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.N = new IntOption("HopPulse", 0, 0, 5, 1, "Hop pulse", () -> {
            boolean bl;
            long l = U ^ 0x1D3436C32F21L;
            long l10 = l ^ 0x36AA31E4DD63L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == c3.BHop;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.O = new BooleanOption("CrystalBoost", false, "Use crystal explosions to go faster momentarily", () -> {
            boolean bl;
            c3 c32;
            c3 c33;
            long l = U ^ 0x1A0884089D90L;
            long l10 = l ^ 0x3196832F6FD2L;
            String string = c2.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                c33 = this.a(objectArray);
                c32 = c3.Ghost;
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
                bl = c33 != c32;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.P = new DoubleOption("Factor", 1.0, 0.1, 2.0, 0.05, "Boost factor", l12, this.O);
        this.Q = new BooleanOption("NoJump", false, "Don't jump", () -> {
            boolean bl;
            long l = U ^ 0x79465E307998L;
            long l10 = l ^ 0x52D859178BDAL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == c3.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.R = new ModeOption("Boost", c1.Semi, "Slightly boost sprint jumping speed\n - Off: Disabled\n - Semi: Boost diagonal input\n - Full: Boost all input\nNote: Full won't let you walk fully straight\n", () -> {
            boolean bl;
            long l = U ^ 0x5F681CA23CB7L;
            long l10 = l ^ 0x74F61B85CEF5L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == c3.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.S = new DoubleOption("EntityBoost", 0.0, 0.0, 0.5, 0.05, "Boost when passing by entities", () -> {
            boolean bl;
            long l = U ^ 0xD5ADAB74CC5L;
            long l10 = l ^ 0x26C4DD90BE87L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == c3.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.T = new rv_("AimSpeed", new double[]{4.0, 6.0}, 2.0, 10.0, 0.1, "Aim speed", () -> {
            boolean bl;
            long l = U ^ 0x18293DECA273L;
            long l10 = l ^ 0x33B73ACB5031L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == c3.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A.d(new Object[]{() -> {
            boolean bl;
            c3 c32;
            c3 c33;
            long l = U ^ 0x642C5114EF88L;
            long l10 = l ^ 0x4FB256331DCAL;
            String string = c2.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                c33 = this.a(objectArray);
                c32 = c3.Ghost;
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
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
            }
            if (c33 == c32) {
                try {
                    bl = this.L.a();
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            } else {
                bl = true;
            }
            return bl;
        }});
        this.p = true;
    }

    // removed duplicate method

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x2908F4D1EBEEL;
        long l12 = l10 ^ 0x1947D6014A14L;
        long l13 = l10 ^ 0x6B099E8EB078L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l11;
        objectArray3[0] = this;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l12;
        StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-354824893846223163L, (long)l), (Object)objectArray3, (long)-490019321284304988L, (long)l), (Object)objectArray4, (long)-271762253377713117L, (long)l);
    }

    @Override
    public void l() {
        long l;
        long l10 = l = U ^ 0x59ED2A1BC6CL;
        long l11 = l10 ^ 0x6C01BFD915B8L;
        long l12 = l10 ^ 0x21D039D933BFL;
        long l13 = l10 ^ 0x2E00D5864E2EL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l13;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = this;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        this.a(objectArray).a(objectArray2).b(objectArray3);
    }

    @EventHandler
    private void a(fV fV2) {
        long l;
        long l10 = l = U ^ 0x466AC68E772AL;
        long l11 = l10 ^ 0x2FF5ABF6DEFEL;
        long l12 = l10 ^ 0x6DF4C1A98568L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = this;
        this.a(objectArray).a(objectArray2).e(new Object[]{fV2});
    }

    @EventHandler
    private void a(gc_ gc_2) {
        long l;
        long l10 = l = U ^ 0x6967D4C62718L;
        long l11 = l10 ^ 0xF8B9BE8ECCL;
        long l12 = l10 ^ 0x22B98E14B247L;
        long l13 = l10 ^ 0x42F9D3E1D55AL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l13;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = this;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l12;
        objectArray3[0] = gc_2;
        this.a(objectArray).a(objectArray2).c(objectArray3);
    }

    @EventHandler
    private void a(gf_ gf_2) {
        long l;
        long l10 = l = U ^ 0x525C210D6BAAL;
        long l11 = l10 ^ 0x3BC34C75C27EL;
        long l12 = l10 ^ 0x79C2262A99E8L;
        long l13 = l10 ^ 0x6FB58BDBA3A2L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = this;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = gf_2;
        objectArray3[0] = l13;
        this.a(objectArray).a(objectArray2).d(objectArray3);
    }

    @EventHandler
    private void a(TravelEvent travelEvent) {
        long l;
        long l10 = l = U ^ 0x220C0316B7B7L;
        long l11 = l10 ^ 0x4B936E6E1E63L;
        long l12 = l10 ^ 0x992043145F5L;
        long l13 = l10 ^ 0x3E8A7A818365L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = this;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = travelEvent;
        objectArray3[0] = l13;
        this.a(objectArray).a(objectArray2).f(objectArray3);
    }

    @EventHandler
    private void a(gF gF2) {
        long l;
        long l10 = l = U ^ 0x4B30488F7FCEL;
        long l11 = l10 ^ 0x22AF25F7D61AL;
        long l12 = l10 ^ 0x54F3EF5316C7L;
        long l13 = l10 ^ 0x60AE4FA88D8CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l13;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = this;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l12;
        objectArray3[0] = gF2;
        this.a(objectArray).a(objectArray2).h(objectArray3);
    }

    @EventHandler(priority=2)
    private void a(hb_ hb_2) {
        long l;
        long l10 = l = U ^ 0x13BBE7160FF7L;
        long l11 = l10 ^ 0x7A248A6EA623L;
        long l12 = l10 ^ 0x3825E031FDB5L;
        long l13 = l10 ^ 0x7774AD0729FFL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = this;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l13;
        objectArray3[0] = hb_2;
        this.a(objectArray).a(objectArray2).g(objectArray3);
    }

    @EventHandler
    private void a(gG gG2) {
        block6: {
            gG gG3;
            long l = U ^ 0x15A2E107F485L;
            long l10 = l ^ 0x3E3CE62006C7L;
            String string = c2.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (this.a(objectArray) != c3.Ghost) break block6;
                gG3 = gG2;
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
            gG3.a(new Object[]{true});
        }
    }

    @Override
    public String b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x30569B74F367L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return ((Enum)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5184711911149746726L, (long)l))).name();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        U = 124382115642860L;
        X = new HashMap(13);
        long l = U ^ 0x7CBD9B72B328L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 7662682874997006834L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                Y = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new nA();
                y = false;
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

