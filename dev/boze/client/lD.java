/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.aj_;
import dev.boze.client.gr_;
import dev.boze.client.rv_;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class lD
extends Module {
    public static final lD x;
    private final ModeOption y;
    private final DoubleOption z;
    private final rv_ A;
    private final ModeOption B;
    private final FloatOption C;
    private final rv_ D;
    private static final long E;
    private static final Map H;

    public lD() {
        long l = E ^ 0x6CF8A9984A45L;
        long l10 = l ^ 0x6E3F125186A2L;
        super("Reach", "Reach further", ModuleCategory.Combat, l10);
        this.y = new ModeOption("AttackMode", aj_.Constant, "How attack reach is determined\n - Constant: Fixed attack reach value\n - Random: Random attack reach within a range (re-rolled each tick)\n");
        this.z = new DoubleOption("AtkReach", 3.1, 0.0, 6.0, 0.1, "Attack reach length", () -> {
            boolean bl;
            long l = E ^ 0x40B36E56FD3AL;
            try {
                bl = this.y.a() == aj_.Constant;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A = new rv_("AtkReachRange", new double[]{3.0, 3.5}, 0.0, 6.0, 0.1, "Random attack reach range", () -> {
            boolean bl;
            long l = E ^ 0x44856BEC224BL;
            try {
                bl = this.y.a() == aj_.Random;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new ModeOption("PlaceMode", aj_.Constant, "How block reach is determined\n - Constant: Fixed block reach value\n - Random: Random block reach within a range (re-rolled each tick)\n");
        this.C = new FloatOption("BlkReach", 5.0f, 0.0f, 10.0f, 0.1f, "Block reach length", () -> {
            boolean bl;
            long l = E ^ 0x551A974A2827L;
            try {
                bl = this.B.a() == aj_.Constant;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new rv_("BlkReachRange", new double[]{4.75, 5.0}, 0.0, 10.0, 0.1, "Random block reach range", () -> {
            boolean bl;
            long l = E ^ 0x256C6B73635FL;
            try {
                bl = this.B.a() == aj_.Random;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double a(Object[] objectArray) {
        double d;
        double d9;
        block14: {
            lD lD2;
            block13: {
                block12: {
                    long l = (Long)objectArray[0];
                    l = E ^ l;
                    d9 = lD.l.player.getAttributeValue(Attributes.ENTITY_INTERACTION_RANGE);
                    CallSite callSite = StringDecryptor.a("r", (long)-6753506547657766890L, (long)l);
                    lD2 = x;
                    if (callSite == null) {
                        try {
                            if (StringDecryptor.a("\u00fd", (Object)lD2, (Object)new Object[0], (long)-6794280444468033496L, (long)l) == false) {
                                return d9;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        lD2 = x;
                    }
                    if (callSite != null) break block13;
                    try {
                        if (lD2.y.a() != aj_.Random) break block12;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    d = lD.x.A.d(new Object[0]);
                    break block14;
                }
                lD2 = x;
            }
            d = lD2.z.a(new Object[0]);
        }
        double d10 = d;
        return Math.max(d10, d9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double b(Object[] objectArray) {
        double d;
        double d9;
        block14: {
            lD lD2;
            block13: {
                block12: {
                    long l = (Long)objectArray[0];
                    l = E ^ l;
                    d9 = lD.l.player.getAttributeValue(Attributes.BLOCK_INTERACTION_RANGE);
                    CallSite callSite = StringDecryptor.a("r", (long)1813990169173439356L, (long)l);
                    lD2 = x;
                    if (callSite == null) {
                        try {
                            if (StringDecryptor.a("\u00fd", (Object)lD2, (Object)new Object[0], (long)1936532514490168130L, (long)l) == false) {
                                return d9;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        lD2 = x;
                    }
                    if (callSite != null) break block13;
                    try {
                        if (lD2.B.a() != aj_.Random) break block12;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    d = lD.x.D.d(new Object[0]);
                    break block14;
                }
                lD2 = x;
            }
            d = lD2.C.a(new Object[0]).floatValue();
        }
        double d10 = d;
        return Math.max(d10, d9);
    }

    @EventHandler
    private void a(gr_ gr_2) {
        aj_ aj_2;
        Enum enum_;
        long l = E ^ 0x33FD901BACE6L;
        int[] nArray = v__.b();
        try {
            enum_ = this.y.a();
            aj_2 = aj_.Random;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        if (enum_ == aj_2) {
            this.D.e(new Object[0]);
        }
    }

    static {
        E = 128646777015595L;
        H = new HashMap(13);
        x = new lD();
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

