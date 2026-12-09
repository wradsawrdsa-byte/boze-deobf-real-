/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.aH;
import dev.boze.client.az_;
import dev.boze.client.lK;
import dev.boze.client.lL;
import dev.boze.client.lN;
import dev.boze.client.sL;
import dev.boze.client.tD;
import dev.boze.client.vj_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oy_
implements MinecraftAccess {
    private final lK a;
    public boolean b = false;
    public boolean c = false;
    public float d = Float.MAX_VALUE;
    public boolean e = false;
    private static final long f = 101150811685261L;
    private static final Map i = new HashMap(13);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = f ^ l;
            if (!lK.z) return;
            if (oy_.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/oy_.a>" + oy_.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oy_.a>" + string);
    }

    public oy_(lK lK2) {
        this.a = lK2;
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
        boolean bl;
        block7: {
            block6: {
                bl = (Boolean)objectArray[0];
                l12 = (Long)objectArray[1];
                long l13 = l12 = f ^ l12;
                l11 = l13 ^ 0xC39E9039C68L;
                l10 = l13 ^ 0x45BD0EDB19DBL;
                l = l13 ^ 0x75FA89D80BCCL;
                CallSite callSite = StringDecryptor.a("r", (long)6512130129470828822L, (long)l12);
                oy_ oy_2 = this;
                if (callSite != false) break block6;
                if (oy_2.a.ah.k != null) break block7;
                oy_2 = this;
            }
            oy_2.b = false;
            return;
        }
        Vec3 vec3 = new Vec3((double)((Vec3i)((Object)StringDecryptor.a("\u00fd", (Object)this.a.ah.k, (long)6465141376676042874L, (long)l12))).getX() + 0.5, (double)((Vec3i)((Object)StringDecryptor.a("\u00fd", (Object)this.a.ah.k, (long)6465141376676042874L, (long)l12))).getY() + 1.0, (double)((Vec3i)((Object)StringDecryptor.a("\u00fd", (Object)this.a.ah.k, (long)6465141376676042874L, (long)l12))).getZ() + 0.5);
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = vec3;
            this.c = StringDecryptor.a("\u00fd", (Object)this.a.C, (Object)objectArray2, (long)6576033605642678601L, (long)l12);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l10;
            objectArray3[1] = aH.Break;
            objectArray3[0] = oy_.l.player;
            Object[] objectArray4 = new Object[5];
            objectArray4[4] = sL.b;
            objectArray4[3] = l11;
            objectArray4[2] = vec3;
            objectArray4[1] = StringDecryptor.a("\u00fd", (Object)this.a.af, (Object)objectArray3, (long)6542545327680801352L, (long)l12);
            objectArray4[0] = oy_.l.player;
            this.d = sL.a(objectArray4);
        }
        catch (Exception exception) {
            this.c = false;
            this.d = Float.MAX_VALUE;
        }
        this.e = bl;
        this.b = true;
    }

    public void c(Object[] objectArray) {
        this.b = false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        int n = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        long l10 = l = f ^ l;
        long l11 = l10 ^ 0x266A06528D7EL;
        long l12 = l10 ^ 0x18B35FD1D05L;
        long l13 = l10 ^ 0x1259E73A0E92L;
        long l14 = l10 ^ 0x2E63FE6539E1L;
        long l15 = l10 ^ 0x44E10720A05CL;
        long l16 = l10 ^ 0x2E0504EDC1E2L;
        long l17 = l10 ^ 0x4F5201ECC9E4L;
        long l18 = l10 ^ 0x642151A35E3CL;
        long l19 = l10 ^ 0x7D04B01F77E5L;
        long l20 = l10 ^ 0x46AB7C6B36BFL;
        long l21 = l10 ^ 0x238647EED68CL;
        long l22 = l10 ^ 0x27C3AEFC9A7CL;
        long l23 = l10 ^ 0x6783AFB2171L;
        long l24 = l10 ^ 0x4A05C65884A8L;
        long l25 = l10 ^ 0x1D104F7C71C1L;
        CallSite callSite = StringDecryptor.a("r", (long)-5474975392453758382L, (long)l);
        if (tD.a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = "AC.handleSpawn(react=" + String.valueOf(this.a.C.i.a()) + ")";
            objectArray2[0] = l18;
            tD.b(objectArray2);
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "handleSpawn called for " + blockPos.toShortString() + " thread=" + Thread.currentThread().getName();
        objectArray3[0] = l11;
        StringDecryptor.a("r", (Object)objectArray3, (long)-5444423720663054474L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l23;
        if (StringDecryptor.a("\u00fd", (Object)lN.x, (Object)objectArray4, (long)-5318538392109809608L, (long)l) != false) {
            return;
        }
        if (StringDecryptor.a("\u00fd", (Object)lL.x, (Object)new Object[0], (long)-5423224368241205983L, (long)l) != false) {
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l25;
            if (StringDecryptor.a("\u00fd", (Object)lL.x.C, (Object)objectArray5, (long)-5236577566749056084L, (long)l) != false) {
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l14;
                if (blockPos.equals(StringDecryptor.a("\u00fd", (Object)lL.x.C, (Object)objectArray6, (long)-5230663794885873541L, (long)l))) {
                    Object[] objectArray7 = new Object[2];
                    objectArray7[1] = n;
                    objectArray7[0] = l17;
                    StringDecryptor.a("\u00fd", (Object)lL.x.C, (Object)objectArray7, (long)-5306505779266769070L, (long)l);
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = "Crystal spawned at preplace position, notifying CrystalHandler";
                    objectArray8[0] = l11;
                    StringDecryptor.a("r", (Object)objectArray8, (long)-5444423720663054474L, (long)l);
                    return;
                }
            }
        }
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l22;
        objectArray9[0] = blockPos;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-5377889792285546964L, (long)l) == false) {
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = "shouldHandle returned false, skipping";
            objectArray10[0] = l11;
            StringDecryptor.a("r", (Object)objectArray10, (long)-5444423720663054474L, (long)l);
            return;
        }
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l21;
        if (StringDecryptor.a("\u00fd", (Object)this.a.C, (Object)objectArray11, (long)-5460403640802123247L, (long)l) != false) {
            return;
        }
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = l24;
        objectArray12[0] = blockPos;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)-5327100500583807196L, (long)l) != false) {
            return;
        }
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l13;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)-5234667494438501916L, (long)l) != false) {
            return;
        }
        if (this.b) {
            if (!this.c) {
                return;
            }
            if (this.d + 2.0f >= oy_.l.player.getHealth() + oy_.l.player.getAbsorptionAmount()) {
                return;
            }
        } else {
            Object[] objectArray14 = new Object[3];
            objectArray14[2] = l19;
            objectArray14[1] = blockPos;
            objectArray14[0] = vec3;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray14, (long)-5260294432295197089L, (long)l) == false) {
                return;
            }
        }
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l12;
        StringDecryptor.a("\u00fd", (Object)this.a.C, (Object)objectArray15, (long)-5189111430445989128L, (long)l);
        try {
            Object[] objectArray16 = new Object[4];
            objectArray16[3] = null;
            objectArray16[2] = n;
            objectArray16[1] = vec3;
            objectArray16[0] = l15;
            if (StringDecryptor.a("\u00fd", (Object)this.a.F, (Object)objectArray16, (long)-5274825751837772506L, (long)l) == false) return;
            this.a.F.i.a(new Object[0]);
            this.a.ah.h = true;
            StringDecryptor.a("\u00fd", (Object)this.a.ae, (Object)new Object[]{vec3}, (long)-5381190747069371089L, (long)l);
            if (this.a.C.i.a() != az_.Packet) return;
            if (this.b && this.e) {
                Object[] objectArray17 = new Object[1];
                objectArray17[0] = l16;
                StringDecryptor.a("\u00fd", (Object)this.a.G, (Object)objectArray17, (long)-5410581789193202211L, (long)l);
                return;
            }
            try {
                Object[] objectArray18 = new Object[1];
                objectArray18[0] = l20;
                if (StringDecryptor.a("\u00fd", (Object)this.a.G, (Object)objectArray18, (long)-5466959485386231744L, (long)l) == false) return;
                Object[] objectArray19 = new Object[1];
                objectArray19[0] = l16;
                StringDecryptor.a("\u00fd", (Object)this.a.G, (Object)objectArray19, (long)-5410581789193202211L, (long)l);
                return;
            }
            catch (Exception exception) {
                // empty catch block
                return;
            }
        }
        finally {
            StringDecryptor.a("\u00fd", (Object)this.a.C, (Object)new Object[0], (long)-5424372082502611576L, (long)l);
        }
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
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

