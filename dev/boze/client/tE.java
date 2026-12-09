/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dN;
import dev.boze.client.tB;
import dev.boze.client.tD;
import dev.boze.client.uf_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.InteractionHand;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tE
implements MinecraftAccess {
    private final Module a;
    private final int b;
    private int c = -1;
    private int d = -1;
    private static final long e = 74509224090542L;
    private static final Map h = new HashMap(13);

    public tE(Module module, int n) {
        this.a = module;
        this.b = n;
    }

    public boolean a(Object[] objectArray) {
        dN dN2 = (dN)((Object)objectArray[0]);
        long l = (Long)objectArray[1];
        int n = (Integer)objectArray[2];
        long l10 = (l = e ^ l) ^ 0x51208A9AE6BEL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = n;
        objectArray2[1] = l10;
        objectArray2[0] = dN2;
        return this.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        dN dN2 = (dN)((Object)objectArray[0]);
        long l = (Long)objectArray[1];
        int n = (Integer)objectArray[2];
        boolean bl = (Boolean)objectArray[3];
        long l10 = l = e ^ l;
        long l11 = l10 ^ 0x6481030E5BF3L;
        long l12 = l10 ^ 0x564D564B90A4L;
        long l13 = l10 ^ 0x2CBF7AB0E41FL;
        long l14 = l10 ^ 0x28EC515432F1L;
        long l15 = l10 ^ 0x1A0D83AF5395L;
        CallSite callSite = StringDecryptor.a("r", (long)2054557292323796930L, (long)l);
        int n10 = n;
        int n11 = this.c;
        if (callSite != null) {
            block42: {
                try {
                    if (n10 != n11) break block42;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = "SwapHelper.begin SKIP (same slot): %s mode=%s slot=%d".formatted(new Object[]{this.a.c, dN2, n});
                objectArray2[0] = l12;
                tB.b(objectArray2);
                boolean bl2 = tD.a;
                if (!bl2) return true;
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l15;
                objectArray3[1] = "slot=" + n + " mode=" + String.valueOf((Object)dN2);
                objectArray3[0] = this.a.c + " SwapHelper.begin SKIP";
                tD.d(objectArray3);
                return true;
            }
            n10 = this.c;
            n11 = -1;
        }
        if (n10 != n11) {
            block44: {
                Object object;
                block43: {
                    try {
                        object = "SwapHelper.begin SWAPBACK (slot change): %s old=%d new=%d".formatted(this.a.c, this.c, n);
                        if (callSite == null) break block43;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = object;
                    objectArray4[0] = l12;
                    tB.b(objectArray4);
                    if (!tD.a) break block44;
                    object = this.a.c + " SwapHelper.begin SWAPBACK";
                }
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = l15;
                objectArray5[1] = "old=" + this.c + " new=" + n;
                objectArray5[0] = object;
                tD.d(objectArray5);
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l14;
            objectArray6[0] = this.a;
            tB.i(objectArray6);
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = "SwapHelper.begin SWAP: %s mode=%s slot=%d prio=%d".formatted(new Object[]{this.a.c, dN2, n, this.b});
        objectArray7[0] = l12;
        tB.b(objectArray7);
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = n;
        objectArray8[3] = l13;
        objectArray8[2] = dN2;
        objectArray8[1] = this.b;
        objectArray8[0] = this.a;
        boolean bl3 = tB.f(objectArray8);
        if (callSite != null) {
            block45: {
                block46: {
                    try {
                        if (!bl3) break block45;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    boolean bl4 = tD.a;
                    if (!bl4) break block46;
                    Object[] objectArray9 = new Object[3];
                    objectArray9[2] = l15;
                    objectArray9[1] = "slot=" + n + " mode=" + String.valueOf((Object)dN2);
                    objectArray9[0] = this.a.c + " SwapHelper.begin SWAP OK";
                    tD.d(objectArray9);
                }
                this.c = n;
                if (bl) {
                    Object[] objectArray10 = new Object[2];
                    objectArray10[1] = l11;
                    objectArray10[0] = InteractionHand.MAIN_HAND;
                    uf_.a(objectArray10);
                }
                Object[] objectArray11 = new Object[2];
                objectArray11[1] = "SwapHelper.begin OK: %s slot=%d".formatted(this.a.c, n);
                objectArray11[0] = l12;
                tB.b(objectArray11);
                return true;
            }
            this.c = -1;
            Object[] objectArray12 = new Object[2];
            objectArray12[1] = "SwapHelper.begin FAILED: %s slot=%d".formatted(this.a.c, n);
            objectArray12[0] = l12;
            tB.b(objectArray12);
            bl3 = tD.a;
        }
        if (callSite == null) return bl3;
        try {
            if (!bl3) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray13 = new Object[3];
        objectArray13[2] = l15;
        objectArray13[1] = "slot=" + n + " mode=" + String.valueOf((Object)dN2);
        objectArray13[0] = this.a.c + " SwapHelper.begin FAILED";
        tD.d(objectArray13);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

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

