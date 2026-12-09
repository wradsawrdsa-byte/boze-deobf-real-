/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.IntOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.aY;
import dev.boze.client.j3;
import dev.boze.client.lL;
import dev.boze.client.oG;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oJ
implements MinecraftAccess,
j3 {
    public final LinkedList a;
    public final IntOption b;
    public final ModeOption c;
    public final BooleanOption d;
    public final IntOption e;
    private final Option[] f;
    private static final long g = 49247083307201L;
    private static final Map j = new HashMap(13);
    private static final long k;

    public oJ() {
        long l;
        long l10 = l = g ^ 0x10D515D7545CL;
        long l11 = l10 ^ 0x796952BE207EL;
        long l12 = l10 ^ 0x99D5FB76E41L;
        this.a = new LinkedList();
        this.b = new IntOption("Queue", 0, 0, (int)k, 1, "The max queue size\nIf 0, forces instant mining of manually selected blocks");
        this.c = new ModeOption("ManualPriority", aY.Off, "Prioritize manually selected blocks\n - Off: Don't prioritise\n - On: Prioritise\n - Force: LIFO instead of FIFO queue\nLIFO = Last in, first out\nFIFO = First in, first out\n", l11, (Option)this.b);
        this.d = new BooleanOption("Repetitive", false, l12, "Add blocks repetitively when holding down left click\nLets you mine several blocks without clicking several times\n", (Option)this.b);
        this.e = new IntOption("Repeat", 0, 0, 4, 1, "Repeat mining in same direction this many times\nIf set to 1, will mine 2 blocks in a row when you click a block\nLikewise for higher values\n");
        this.f = new Option[]{this.b, this.c, this.d, this.e};
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        String string;
        block6: {
            string = (String)objectArray[0];
            long l10 = (Long)objectArray[1];
            l = (l10 = g ^ l10) ^ 0x52752910B703L;
            CallSite callSite = StringDecryptor.a("r", (long)5830689584688499596L, (long)l10);
            if (!lL.y) return;
            try {
                localPlayer = oJ.l.player;
                if (callSite == null) break block6;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (localPlayer == null) {
                return;
            }
            localPlayer = oJ.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[AutoMine.Queue @" + localPlayer.tickCount + "] " + string;
        ChatUtility.c(objectArray2);
    }

    @Override
    // removed duplicate method

    public void b(Object[] objectArray) {
        this.a.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    public void c(Object[] objectArray) {
        this.a.clear();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = g ^ 0x5C4AFA1C4E03L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 371502090806044745L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                k = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

