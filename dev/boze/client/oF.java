/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.IntOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.aR;
import dev.boze.client.aS;
import dev.boze.client.aT;
import dev.boze.client.j3;
import dev.boze.client.lK;
import dev.boze.client.lL;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oF
implements MinecraftAccess,
j3 {
    public final ModeOption a;
    private final IntOption b;
    private final Option[] c;
    private aS d;
    private BlockPos e;
    private BlockPos f;
    private BlockPos g;
    private int h;
    private static final long i = 25192339980614L;
    private static final Map m = new HashMap(13);
    private static final long n;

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
            l = (l10 = i ^ l10) ^ 0x3C3F547F33A4L;
            CallSite callSite = StringDecryptor.a("r", (long)-3148672536976158933L, (long)l10);
            if (!lL.y) return;
            try {
                localPlayer = oF.l.player;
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
            localPlayer = oF.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[AutoMine.Crystal @" + localPlayer.tickCount + "] " + string;
        ChatUtility.c(objectArray2);
    }

    public oF() {
        long l = i ^ 0x20105A4A98AAL;
        long l10 = l ^ 0x6A0C5C76992DL;
        int n = (int)(l10 >>> 32);
        int n10 = (int)(l10 << 32 >>> 48);
        int n11 = (int)(l10 << 48 >>> 48);
        this.a = new ModeOption("PrePlace", aR.Off, "Pre-place crystals when mining surround blocks\n - Off: Disabled\n - On: Place crystal on top of surround, break after mine completes\n - Breaker: On + place a second crystal on adjacent outward block after breaking\n - Sequence: On + place a second crystal at the surround position after breaking\nOnly works for AutoSelect surround tasks\nRequires AutoCrystal to be enabled\n");
        this.b = new IntOption(n, (short)n10, "TicksBefore", 5, (char)n11, 1, (int)oF.n, 1, "Place the crystal this many ticks before the block finishes breaking\nLower values may not work consistently on higher pings\n", this.a);
        this.c = new Option[]{this.a, this.b};
        this.d = aS.IDLE;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = -1;
        this.b.d(new Object[]{() -> {
            boolean bl;
            long l = i ^ 0x9F4E7D6AA7CL;
            try {
                bl = this.a.a() != aR.Off;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }});
    }

    @Override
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
    public boolean b(Object[] objectArray) {
        Object object;
        long l = (Long)objectArray[0];
        l = i ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)7211547635714539378L, (long)l);
        Enum enum_ = this.d;
        if (callSite != null) {
            try {
                if (enum_ != aS.BREAKING) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            enum_ = this.a.a();
        }
        if (enum_ == aR.Off) return false;
        try {
            object = StringDecryptor.a("\u00fd", (Object)lK.x, (Object)new Object[0], (long)7437379691003989675L, (long)l);
            if (callSite == null) return object;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!object) return false;
        return 1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = i ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)511630124258811007L, (long)l);
        Enum enum_ = this.d;
        if (callSite != null) {
            try {
                if (enum_ == aS.IDLE) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            enum_ = this.a.a();
        }
        if (enum_ == aR.Off) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean d(Object[] objectArray) {
        Enum enum_;
        block13: {
            aS aS2;
            block11: {
                long l;
                block12: {
                    l = (Long)objectArray[0];
                    l = i ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)313276339846176574L, (long)l);
                    enum_ = this.d;
                    aS2 = aS.PLACING;
                    if (callSite == null) break block11;
                    if (enum_ != aS2) break block12;
                    return true;
                }
                enum_ = this.d;
                if (l <= 0L) break block13;
                aS2 = aS.SEQUENCE_PLACING;
            }
            if (enum_ != aS2) return false;
            enum_ = this.a.a();
        }
        if (enum_ != aR.Sequence) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] objectArray) {
        EndCrystal endCrystal;
        block12: {
            Object object;
            block11: {
                long l = (Long)objectArray[0];
                endCrystal = (EndCrystal)objectArray[1];
                long l10 = (l = i ^ l) ^ 0x69518240672FL;
                CallSite callSite = StringDecryptor.a("r", (long)-6813713847695934954L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6792127306915072702L, (long)l);
                if (callSite == null) return (boolean)object;
                try {
                    if (object == false) break block11;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                int n = this.h;
                int n10 = -1;
                if (n != n10) break block12;
            }
            object = false;
            return (boolean)object;
        }
        if (endCrystal.getId() != this.h) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        aS aS2;
        aS aS3;
        block28: {
            long l = (Long)objectArray[0];
            BlockPos blockPos = (BlockPos)objectArray[1];
            l = i ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-114920319383362303L, (long)l);
            oF oF2 = this;
            if (callSite != null) {
                try {
                    if (oF2.a.a() == aR.Off) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                oF2 = this;
            }
            if (l > 0L && callSite != null) {
                try {
                    if (oF2.d == aS.IDLE) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                oF2 = this;
            }
            BlockPos blockPos2 = oF2.e;
            if (l >= 0L && callSite != null) {
                try {
                    if (blockPos2 == null) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                blockPos2 = blockPos;
            }
            if (!blockPos2.equals(this.e)) return false;
            try {
                aS3 = this.d;
                aS2 = aS.BREAKING;
                if (l <= 0L || callSite == null) break block28;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (aS3 == aS2) return true;
            aS3 = this.d;
            aS2 = aS.SEQUENCE_PLACING;
        }
        if (aS3 != aS2) return false;
        return true;
    }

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
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Handled duff style switch with additional control
     * Unable to fully structure code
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
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        BlockState blockState;
        BlockPos blockPos;
        block12: {
            long l = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            l = i ^ l;
            BlockState blockState2 = oF.l.level.getBlockState(blockPos);
            CallSite callSite = StringDecryptor.a("r", (long)-5836730367396579943L, (long)l);
            blockState = blockState2;
            if (callSite == null) return blockState.isAir();
            try {
                if (blockState.getBlock() == Blocks.OBSIDIAN) break block12;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            BlockState blockState3 = blockState2;
            if (blockState3.getBlock() != Blocks.BEDROCK) {
                return false;
            }
        }
        blockState = oF.l.level.getBlockState(blockPos.above());
        return blockState.isAir();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = i ^ 0x2291F82AF7B8L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -5515088482848903339L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                oF.n = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

