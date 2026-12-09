/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.co_;
import dev.boze.client.lg_;
import dev.boze.client.r2;
import dev.boze.client.rP;
import dev.boze.client.tO;
import dev.boze.client.uY;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mZ
extends Module {
    public static final mZ x;
    private final ModeOption y;
    private final FloatOption z;
    private final BooleanOption A;
    private final IntOption B;
    private final IntOption C;
    private final FloatOption D;
    public final rP E;
    private final BooleanOption F;
    private final BooleanOption G;
    private float H;
    private int I;
    private double J;
    private static final long K;
    private static final Map N;

    public mZ() {
        long l;
        long l10 = l = K ^ 0x5B36B43CF2F1L;
        long l11 = l10 ^ 0x514EB4BA77C7L;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x73849DB2AB8CL;
        long l13 = l10 ^ 0x31C1BF81709CL;
        long l14 = l10 ^ 0x1AF3677F7191L;
        int n12 = (int)(l14 >>> 32);
        int n13 = (int)(l14 << 32 >>> 48);
        int n14 = (int)(l14 << 48 >>> 48);
        super("Timer", "Changes game speed", ModuleCategory.Misc, l13);
        this.y = new ModeOption("TPSSync", co_.Off, "Sync speed to tick rate");
        this.z = new FloatOption("Speed", 1.1f, 0.2f, 50.0f, 0.1f, "Timer speed", () -> {
            boolean bl;
            long l = K ^ 0x20C8827720ACL;
            try {
                bl = this.y.a() == co_.Off;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A = new BooleanOption("Switch", false, "Timer Switch", () -> {
            boolean bl;
            long l = K ^ 0x283912B9CED9L;
            try {
                bl = this.y.a() == co_.Off;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new IntOption(n12, (short)n13, "Active", 5, (char)n14, 1, 20, 1, "Active ticks", this.A);
        this.C = new IntOption(n12, (short)n13, "Inactive", 5, (char)n14, 1, 20, 1, "Inactive ticks", this.A);
        this.D = new FloatOption("InactiveSpeed", 0.9f, 0.2f, 50.0f, n, 0.1f, "Inactive speed", (short)n10, this.A, n11);
        this.E = new rP("Pause", "Choose when to pause Timer");
        this.F = new BooleanOption("WhileEating", false, l12, "Pause while eating", (Option)this.E);
        this.G = new BooleanOption("WhileMining", false, l12, "Pause while mining", (Option)this.E);
        this.H = 1.0f;
        this.I = 0;
        this.J = 0.0;
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        DecimalFormat decimalFormat = new DecimalFormat("<UNRESOLVED_ZKM_STRING:dev/boze/client/mZ.b>");
        return decimalFormat.format(this.H);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = K ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)7666996704130115657L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)7766665762686255701L, (long)l);
            if (callSite != null) {
                try {
                    if (object == false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = lg_.x.T.a();
            }
            if (callSite == null) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        boolean bl;
        long l;
        long l10;
        block42: {
            long l11;
            block44: {
                long l12;
                block43: {
                    block41: {
                        boolean bl2;
                        boolean bl3;
                        long l13;
                        long l14 = l13 = K ^ 0x2FB9966DF63DL;
                        l11 = l14 ^ 0x59291D176D98L;
                        l10 = l14 ^ 0x47A18DB7EA1AL;
                        l = l14 ^ 0x2D1A40A441F6L;
                        l12 = l14 ^ 0x1875E705450AL;
                        this.H = 1.0f;
                        String string = b8.b();
                        try {
                            bl3 = this.G.a();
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
                            if (!bl3) break block41;
                            bl2 = mZ.l.gameMode.isDestroying();
                        }
                        if (bl2) {
                            Object[] objectArray = new Object[2];
                            objectArray[1] = this;
                            objectArray[0] = l11;
                            uZ.b(objectArray);
                            return;
                        }
                    }
                    try {
                        try {
                            if (!this.F.a().booleanValue()) break block42;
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
                            try {
                                throw new RuntimeException(matchException5);
                            }
                            catch (MatchException matchException6) {
                                try {
                                    throw new RuntimeException(matchException6);
                                }
                                catch (MatchException matchException7) {
                                    try {
                                        throw new RuntimeException(matchException7);
                                    }
                                    catch (MatchException matchException8) {
                                        throw new RuntimeException(matchException8);
                                    }
                                }
                            }
                        }
                    }
                    {
                        boolean bl4 = mZ.l.player.isUsingItem();
                        if (!bl4) break block43;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = mZ.l.player.getUseItem();
                    objectArray[0] = l12;
                    if (tO.a(objectArray)) break block44;
                }
                boolean bl5 = mZ.l.options.keyUse.isDown();
                try {
                    try {
                        if (!bl5) break block42;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException9) {
                        try {
                            throw new RuntimeException(matchException9);
                        }
                        catch (MatchException matchException10) {
                            throw new RuntimeException(matchException10);
                        }
                    }
                }
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = mZ.l.player.getInventory().getSelectedItem();
                    objectArray[0] = l12;
                    boolean bl6 = tO.a(objectArray);
                    if (!bl6) break block42;
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = this;
            objectArray[0] = l11;
            uZ.b(objectArray);
            return;
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.H = this.a(objectArray);
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l;
            objectArray2[2] = (double)this.H;
            objectArray2[1] = 5;
            objectArray2[0] = this;
            uZ.a(objectArray2);
            bl = this.A.a();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (bl) {
            ++this.I;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @Override
    public void l() {
        long l = K ^ 0x69B17C764221L;
        long l10 = l ^ 0x1F21F70CD984L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l10;
        uZ.b(objectArray);
        this.I = 0;
        this.J = 0.0;
        r2.s = false;
    }

    static {
        K = 32093489218465L;
        N = new HashMap(13);
        x = new mZ();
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

