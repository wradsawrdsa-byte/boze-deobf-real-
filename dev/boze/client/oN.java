/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dS;
import dev.boze.client.gH;
import dev.boze.client.jY;
import dev.boze.client.lO;
import dev.boze.client.tE;
import dev.boze.client.tr_;
import dev.boze.client.uD;
import dev.boze.client.uf_;
import dev.boze.client.uh_;
import dev.boze.client.uz_;
import dev.boze.client.vd_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oN
implements MinecraftAccess {
    private final uD a;
    private final tE b;
    private final HashSet c = new HashSet();
    private BlockHitResult d = null;
    private boolean e = false;
    private int f = 0;
    private int g = (int)n;
    private String h = null;
    private static final long i = 9437213209301L;
    private static final Map m = new HashMap(13);
    private static final long n;

    public oN(uD uD2, tE tE2, long l) {
        this.a = uD2;
        this.b = tE2;
    }

    public void a(Object[] objectArray) {
        block7: {
            boolean bl;
            long l;
            String string;
            long l10;
            block5: {
                block6: {
                    l10 = (Long)objectArray[0];
                    string = (String)objectArray[1];
                    l = (l10 = i ^ l10) ^ 0x74029849DC4L;
                    CallSite callSite = StringDecryptor.a("r", (long)5551317685019316850L, (long)l10);
                    bl = lO.y;
                    if (callSite == null) break block5;
                    if (bl) break block6;
                    return;
                }
                if (l10 <= 0L) break block7;
                bl = string.equals(this.h);
            }
            if (bl) {
                return;
            }
            this.h = string;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oN.a>" + string;
            objectArray2[0] = l;
            StringDecryptor.a("r", (Object)objectArray2, (long)5596270788720154020L, (long)l10);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        dS dS2;
        AABB aABB;
        long l15;
        block56: {
            long l16;
            long l17;
            block55: {
                long l18;
                block54: {
                    l15 = (Long)objectArray[0];
                    aABB = (AABB)objectArray[1];
                    dS2 = (dS)((Object)objectArray[2]);
                    long l19 = l15 = i ^ l15;
                    l14 = l19 ^ 0x1311AAAE23C4L;
                    l17 = l19 ^ 0x5B5BFDC8D8A8L;
                    l18 = l19 ^ 0x51653C60C15BL;
                    l13 = l19 ^ 0x17BDB277C7A8L;
                    l12 = l19 ^ 0x5ECEFCD9C440L;
                    l11 = l19 ^ 0xCD4BD64F3FDL;
                    l10 = l19 ^ 0x74CF173A009DL;
                    l16 = l19 ^ 0x758AEF5B0185L;
                    l = l19 ^ 0x28A17F2965FL;
                    CallSite callSite = StringDecryptor.a("r", (long)7602133461178300152L, (long)l15);
                    this.c.clear();
                    CallSite callSite2 = callSite;
                    this.d = null;
                    this.e = false;
                    ++this.f;
                    try {
                        if (lO.x.D.a().booleanValue()) break block54;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = "setting off";
                    objectArray2[0] = l;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7509777986945383602L, (long)l15);
                    return;
                }
                if (this.a.b()) {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = "ghost mode";
                    objectArray3[0] = l;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)7509777986945383602L, (long)l15);
                    return;
                }
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l18;
                objectArray4[0] = this.a.c.a() != false && this.a.a();
                try {
                    if (StringDecryptor.a("r", (Object)objectArray4, (long)7708669388665059198L, (long)l15) == false) break block55;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "skipTask: using an item, or StrictMultiTask while mining, with MultiTask off";
                objectArray5[0] = l;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)7509777986945383602L, (long)l15);
                return;
            }
            if (oN.l.player.isFallFlying()) {
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = "fall flying, useOn would PASS";
                objectArray6[0] = l;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)7509777986945383602L, (long)l15);
                return;
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l16;
            try {
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)7698228215286544042L, (long)l15) != -1) break block56;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l17;
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = "no plain rocket found, swap=" + String.valueOf((Object)this.a.a(objectArray8)) + " (rockets with explosions are ignored)";
            objectArray9[0] = l;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)7509777986945383602L, (long)l15);
            return;
        }
        boolean bl = this.f - this.g >= lO.x.E.a(new Object[0]);
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = l11;
        objectArray10[1] = dS2;
        objectArray10[0] = aABB;
        BlockPos[] blockPosArray = uz_.a(objectArray10);
        int n = 0;
        BlockPos[] blockPosArray2 = blockPosArray;
        int n10 = blockPosArray2.length;
        int n11 = 0;
        while (true) {
            block58: {
                if (n11 >= n10) {
                    if (n != 0) return;
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l13;
                    Object[] objectArray12 = new Object[2];
                    objectArray12[1] = blockPosArray;
                    objectArray12[0] = l10;
                    Object[] objectArray13 = new Object[2];
                    objectArray13[1] = "no ring block is being mined. breaking=" + (String)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)7676289793857318743L, (long)l15)) + " ring=" + (String)((Object)StringDecryptor.a("r", (Object)objectArray12, (long)7743245538710319517L, (long)l15));
                    objectArray13[0] = l;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)7509777986945383602L, (long)l15);
                    return;
                }
                BlockPos blockPos = blockPosArray2[n11];
                Object[] objectArray14 = new Object[2];
                objectArray14[1] = l14;
                objectArray14[0] = blockPos;
                if (uz_.a(objectArray14)) {
                    CallSite callSite;
                    BlockPos blockPos2;
                    block57: {
                        ++n;
                        if (oN.l.level.getBlockState(blockPos).isAir()) {
                            Object[] objectArray15 = new Object[2];
                            objectArray15[1] = "mined block " + blockPos.toShortString() + " is already air";
                            objectArray15[0] = l;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray15, (long)7509777986945383602L, (long)l15);
                        } else {
                            blockPos2 = blockPos.above();
                            if (!oN.l.level.getBlockState(blockPos2).isAir()) {
                                Object[] objectArray16 = new Object[2];
                                objectArray16[1] = "cell above " + blockPos.toShortString() + " holds " + (String)((Object)StringDecryptor.a("\u00fd", (Object)oN.l.level.getBlockState(blockPos2).getBlock().getName(), (long)7946109336704935413L, (long)l15)) + ", no room for a rocket";
                                objectArray16[0] = l;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)7509777986945383602L, (long)l15);
                            } else {
                                Object[] objectArray17 = new Object[2];
                                objectArray17[1] = blockPos;
                                objectArray17[0] = l12;
                                callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray17, (long)7679597354209476973L, (long)l15);
                                try {
                                    if (callSite != null) break block57;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray18 = new Object[2];
                                objectArray18[1] = "no UP hit result on " + blockPos.toShortString() + ", blocked by reach, StrictDirection or line of sight";
                                objectArray18[0] = l;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray18, (long)7509777986945383602L, (long)l15);
                            }
                        }
                        break block58;
                    }
                    try {
                        this.c.add(blockPos2);
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (this.d == null) {
                        if (!bl) {
                            Object[] objectArray19 = new Object[2];
                            objectArray19[1] = "waiting out Delay";
                            objectArray19[0] = l;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray19, (long)7509777986945383602L, (long)l15);
                        } else {
                            this.d = callSite;
                            Object[] objectArray20 = new Object[2];
                            objectArray20[1] = "target " + blockPos.toShortString() + ", clicking its UP face";
                            objectArray20[0] = l;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray20, (long)7509777986945383602L, (long)l15);
                        }
                    }
                }
            }
            ++n11;
        }
    }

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
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        RotationEvent rotationEvent = (RotationEvent)objectArray[1];
        long l10 = (l = i ^ l) ^ 0x68B11C8B8938L;
        CallSite callSite = StringDecryptor.a("r", (long)-5926911356870167865L, (long)l);
        oN oN2 = this;
        if (callSite != null) {
            try {
                if (oN2.d == null) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            oN2 = this;
        }
        if (callSite != null) {
            try {
                if (!oN2.a.d(new Object[0])) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = this.d.getLocation();
            objectArray2[0] = l10;
            rotationEvent.c(objectArray2);
            oN2 = this;
        }
        oN2.e = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean a(ItemStack itemStack) {
        Fireworks fireworks;
        Module[] moduleArray;
        block11: {
            Object object;
            block9: {
                block10: {
                    long l = i ^ 0x61223C0FFCFBL;
                    moduleArray = wo.b();
                    try {
                        object = itemStack.getItem();
                        if (moduleArray == null) break block9;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            throw new RuntimeException(matchException2);
                        }
                    }
                    if (object == Items.FIREWORK_ROCKET) break block10;
                    return false;
                }
                object = itemStack.get(DataComponents.FIREWORKS);
            }
            Fireworks fireworks2 = (Fireworks)object;
            try {
                fireworks = fireworks2;
                if (moduleArray == null) break block11;
                if (fireworks == null) return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            fireworks = fireworks2;
        }
        try {
            boolean bl = fireworks.explosions().isEmpty();
            if (moduleArray == null) return bl;
            if (!bl) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = i ^ 0x868E368607DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 5656454792534698705L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                oN.n = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

