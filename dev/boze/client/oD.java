/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.j3;
import dev.boze.client.oG;
import dev.boze.client.rI;
import dev.boze.client.tl_;
import dev.boze.client.vn_;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oD
implements MinecraftAccess,
j3 {
    public final BooleanOption a;
    public final rI b;
    private final DoubleOption c;
    private final BooleanOption d;
    private final Option[] e;
    public vn_ f;
    private HashSet g;
    private static final long h = 76001534167896L;
    private static final Map k = new HashMap(13);
    private static final long m;

    public oD() {
        long l;
        long l10 = l = h ^ 0x4D2B6D585198L;
        long l11 = l10 ^ 0x78971E1815E4L;
        long l12 = l10 ^ 0x3DB661A2001CL;
        long l13 = l10 ^ 0x3D3C3548F4A3L;
        this.a = new BooleanOption("AntiRegear", false, "Whether or not to enable anti regear");
        this.b = new rI(l11, "Bind", tl_.a(new Object[0]), "The bind to toggle anti regear (optional)", (Option)this.a);
        this.c = new DoubleOption("Range", 4.5, 1.0, 6.0, 0.1, "The range to check for shulkers within", l13, this.a);
        this.d = new BooleanOption("VisualRange", false, l12, "Only mine shulkers when non-friend players are in visual range", (Option)this.a);
        this.e = new Option[]{this.a, this.b, this.c, this.d};
        this.f = null;
        this.g = new HashSet();
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.e;
    }

    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        l = h ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-8708023113973670848L, (long)l);
        int n = this.g.size();
        if (callSite != null) {
            block6: {
                try {
                    if (n <= (int)m) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.g.clear();
            }
            n = this.g.add(blockPos) ? 1 : 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = h ^ 0x614017E58704L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -5479740825673972216L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                m = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String a(byte[] byArray) {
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

