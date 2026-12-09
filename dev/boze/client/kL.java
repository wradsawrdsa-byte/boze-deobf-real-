/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a7;
import dev.boze.client.gr_;
import dev.boze.client.kf_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.nM;
import dev.boze.client.oO;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class kL
extends kf_ {
    private final ModeOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final rt_ N;
    private final rt_ O;
    private final rt_ P;
    private final BooleanOption Q;
    private final BooleanOption R;
    public static final kL S;
    private final int[] T;
    private int U;
    private long V;
    private double W;
    private static final long X;
    private static final Map ab;
    private static final long cb;

    public kL() {
        long l;
        long l10 = l = X ^ 0x3B80C9BC6BC7L;
        long l11 = l10 ^ 0x6CE192A197F7L;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x54613C3B00B5L;
        long l13 = l10 ^ 0x14AB8C168396L;
        super((short)n, n10, n11, "CPS", "Shows your attack clicks per second", 40.0, 40.0);
        this.K = new ModeOption("Mode", a7.Average, "How CPS is measured\n - Average: clicks over the last second\n - Latest: based on the time since the last click\n");
        this.L = new BooleanOption("ShowPrefix", false, "Show prefix");
        this.M = new BooleanOption("Custom", false, "Use custom theme settings");
        this.N = new rt_(l12, "Prefix", qx_.O, "Prefix color", (Option)this.M);
        this.O = new rt_(l12, "Number", qx_.a, "Number color", (Option)this.M);
        this.P = new rt_(l12, "Suffix", qx_.j, "Suffix color", (Option)this.M);
        this.Q = new BooleanOption("Shadow", false, l13, "Text shadow", (Option)this.M);
        this.R = new BooleanOption("FlipOrder", false, l13, "Flip prefix and suffix order", (Option)this.M);
        this.T = new int[(int)cb];
        this.U = 0;
        this.V = 0L;
        this.W = 0.0;
    }

    @Override
    public void k(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            int n = 0;
            CallSite callSite = StringDecryptor.a("r", (long)-409139694471651241L, (long)l);
            block2: while (n < this.T.length) {
                this.T[n] = 0;
                ++n;
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 == null) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block2;
                } while (l <= 0L);
                break;
            }
            this.U = 0;
            this.V = 0L;
            this.W = 0.0;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gr_ gr_2) {
        int n;
        block16: {
            long l = X ^ 0x1932C70BD5C3L;
            n = 0;
            String string = oO.b();
            if (kL.l.options != null) {
                Minecraft minecraft;
                try {
                    minecraft = kL.l;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (minecraft.gui.screen() != null) break block16;
                n = ((KeyBindingAccessor)((Object)kL.l.options.keyAttack)).getClickCount();
            }
        }
        this.T[this.U % this.T.length] = n;
        ++this.U;
        if (n > 0) {
            long l;
            block17: {
                l = System.currentTimeMillis();
                try {
                    if (this.V == 0L) break block17;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.W = Math.max(1.0, (double)(l - this.V) / (double)n);
            }
            this.V = l;
        }
    }

    private int b(Object[] objectArray) {
        int n;
        block3: {
            long l = (Long)objectArray[0];
            l = X ^ l;
            int n10 = 0;
            CallSite callSite = StringDecryptor.a("r", (long)-3404954282158044486L, (long)l);
            int[] nArray = this.T;
            int n11 = nArray.length;
            int n12 = 0;
            while (n12 < n11) {
                int n13 = nArray[n12];
                if (l > 0L) {
                    n = n10 + n13;
                    if (callSite == null) break block3;
                    n10 = n;
                    ++n12;
                }
                if (callSite != null) continue;
            }
            n = n10;
        }
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int c(Object[] objectArray) {
        block17: {
            long l;
            block16: {
                long l10 = (Long)objectArray[0];
                l10 = X ^ l10;
                CallSite callSite = StringDecryptor.a("r", (long)2484964067394107513L, (long)l10);
                long l11 = this.V - 0L;
                l = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (callSite == null) return (int)l;
                try {
                    if (l == false) break block16;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d = this.W;
                if (!(d <= 0.0)) break block17;
            }
            l = 0;
            return (int)l;
        }
        double d = System.currentTimeMillis() - this.V;
        try {
            if (!(d > this.W * 2.0)) return (int)Math.round(1000.0 / Math.max(this.W, d));
            return 0;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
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
     */
    static {
        X = 29314043277965L;
        ab = new HashMap(13);
        long l = X ^ 0x5B00C5628874L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -863901394658555700L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                cb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                S = new kL();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String c(byte[] byArray) {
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

