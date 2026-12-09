/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.dP;
import dev.boze.client.j3;
import dev.boze.client.lK;
import dev.boze.client.lL;
import dev.boze.client.lN;
import dev.boze.client.my_;
import dev.boze.client.oB;
import dev.boze.client.oE;
import dev.boze.client.oh_;
import dev.boze.client.rP;
import dev.boze.client.tB;
import dev.boze.client.tD;
import dev.boze.client.tr_;
import dev.boze.client.uf_;
import dev.boze.client.vj_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ov_
implements MinecraftAccess,
j3 {
    private final rP a;
    public final FloatOption b;
    public final FloatOption c;
    public final FloatOption d;
    public final BooleanOption e;
    private final Option[] f;
    private final lK g;
    private final Timer h;
    public boolean i;
    public Pair j;
    private static final long k = 58521051619845L;
    private static final Map o = new HashMap(13);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = k ^ l;
            if (!lK.z) return;
            if (ov_.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/ov_.a>" + ov_.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/ov_.a>" + string);
    }

    public ov_(long l, lK lK2) {
        long l10 = l = k ^ l;
        long l11 = l10 ^ 0x3F5B8F3E187CL;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x1D91A636C437L;
        this.a = new rP("Place", "Place settings\n");
        this.b = new FloatOption("Range", 4.5f, 1.0f, 6.0f, n, 0.1f, "Range for placing\n4.5 is vanilla\n5-6 may work on some servers\n", (short)n10, this.a, n11);
        this.c = new FloatOption("WallsRange", 3.0f, 0.0f, 6.0f, n, 0.1f, "Place range for placing through walls", (short)n10, this.a, n11);
        this.d = new FloatOption("Delay", 0.0f, 0.0f, 10.0f, n, 0.05f, "Place delay (in ticks)", (short)n10, this.a, n11);
        this.e = new BooleanOption("Await", true, l12, "Await\nImproves consistency, but reduces speed\n", (Option)this.a);
        this.h = new Timer();
        this.j = null;
        this.g = lK2;
        lK lK3 = lK2;
        this.c.d(new Object[]{() -> {
            boolean bl;
            long l = k ^ 0x8124850021FL;
            try {
                bl = lK2.C.a(new Object[0]) == RotationMode.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }});
        this.f = new Option[]{this.a, this.b, this.c, this.d, this.e};
    }

    @Override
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void b(Object[] objectArray) {
        block5: {
            ov_ ov_2;
            block6: {
                long l = (Long)objectArray[0];
                l = k ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)171306904852120630L, (long)l);
                ov_2 = this;
                if (callSite == false) break block5;
                if (ov_2.e.a().booleanValue()) break block6;
                return;
            }
            ov_2 = this;
        }
        ov_2.i = true;
    }

    public void c(Object[] objectArray) {
        this.i = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        ov_ ov_2;
        CallSite callSite;
        long l;
        long l10;
        block27: {
            CallSite callSite2;
            float f;
            long l11;
            block26: {
                l10 = (Long)objectArray[0];
                long l12 = l10 = k ^ l10;
                long l13 = l12 ^ 0x38BA3D7D756BL;
                l = l12 ^ 0x650B9CE24CC3L;
                l11 = l12 ^ 0x37E20EDD47A1L;
                callSite = StringDecryptor.a("r", (long)1726278943042075837L, (long)l10);
                Object object = this.i;
                if (callSite == false) {
                    block25: {
                        try {
                            if (!object) break block25;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        this.i = false;
                        return;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l13;
                    object = StringDecryptor.a("\u00fd", (Object)this.g.C, (Object)objectArray2, (long)1720274923868307958L, (long)l10);
                }
                if (object) {
                    return;
                }
                f = this.d.a(new Object[0]).floatValue() * 50.0f;
                ov_2 = this;
                callSite2 = callSite;
                if (l10 < 0L) break block26;
                if (callSite2 == false) {
                    try {
                        if (ov_2.g.ah.k == null) return;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    ov_2 = this;
                }
                if (l10 < 0L) break block27;
                callSite2 = callSite;
            }
            if (callSite2 == false) {
                try {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = (double)f;
                    objectArray3[0] = l11;
                    if (!ov_2.h.a(objectArray3)) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                ov_2 = this;
            }
        }
        CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this.g.ah.k, (long)1526055549226745342L, (long)l10);
        boolean bl = this.g.ah.m;
        if (callSite == false) {
            bl = !bl;
        }
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = bl;
        objectArray4[1] = l;
        objectArray4[0] = callSite3;
        if (StringDecryptor.a("\u00fd", (Object)ov_2, (Object)objectArray4, (long)1463192844566834718L, (long)l10) == false) return;
        this.h.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Exception decompiling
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

