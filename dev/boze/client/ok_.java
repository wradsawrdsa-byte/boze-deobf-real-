/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.aB;
import dev.boze.client.aH;
import dev.boze.client.aK;
import dev.boze.client.d5;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.j3;
import dev.boze.client.jY;
import dev.boze.client.lK;
import dev.boze.client.on_;
import dev.boze.client.oz_;
import dev.boze.client.rI;
import dev.boze.client.sL;
import dev.boze.client.sN;
import dev.boze.client.t6;
import dev.boze.client.tl_;
import dev.boze.client.vi_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ok_
implements MinecraftAccess,
on_,
j3 {
    public final ModeOption a;
    private final rI b;
    private final BooleanOption c;
    private final Option[] d;
    private final lK e;
    private vi_ f;
    private Timer g;
    private final Timer h;
    private static final long i = 42696079134268L;
    private static final Map m = new HashMap(13);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void d(Object[] objectArray) {
        String string;
        block5: {
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = i ^ l;
            if (!lK.z) return;
            if (ok_.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/ok_.d>" + ok_.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/ok_.d>" + string);
    }

    public ok_(lK lK2, long l) {
        long l10 = l = i ^ l;
        long l11 = l10 ^ 0x70091AB9C425L;
        long l12 = l10 ^ 0xE6491D6021CL;
        this.a = new ModeOption("BasePlace", aB.Bind, "Place obsidian\nOnly works when no valid place positions found\n - Off: Don't place obsidian\n - Bind: Place Obsidian on bind press\n - Auto: Automatically place obsidian - not recommended\n");
        this.b = new rI("PlaceBind", tl_.a(new Object[0]), l12, "Bind to place obsidian", () -> {
            boolean bl;
            long l = i ^ 0x1C4906664C32L;
            try {
                bl = this.a.a() == aB.Bind;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a);
        this.c = new BooleanOption("AirPlace", false, l11, "Air place obsidian", (Option)this.a);
        this.f = null;
        this.g = new Timer();
        this.h = new Timer();
        this.e = lK2;
        this.d = new Option[]{this.a, this.b, this.c};
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        block6: {
            f1 f12 = (f1)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = l ^ 0x6CAC840B0541L;
            CallSite callSite = StringDecryptor.a("r", (long)8447314183870886764L, (long)l);
            ok_ ok_2 = this;
            if (callSite != false) {
                try {
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = f12.d;
                    objectArray2[1] = false;
                    objectArray2[0] = l10;
                    if (!ok_2.b.a(new Object[0]).b(objectArray2)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                ok_2 = this;
            }
            ok_2.h.a(new Object[0]);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] objectArray) {
        block6: {
            f0 f02 = (f0)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = l ^ 0x745360BBF76AL;
            CallSite callSite = StringDecryptor.a("r", (long)-8713907270518390457L, (long)l);
            ok_ ok_2 = this;
            if (callSite != false) {
                try {
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = f02.d;
                    objectArray2[1] = true;
                    objectArray2[0] = l10;
                    if (!ok_2.b.a(new Object[0]).b(objectArray2)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                ok_2 = this;
            }
            ok_2.h.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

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

