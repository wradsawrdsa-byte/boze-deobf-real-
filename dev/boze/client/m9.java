/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ct_;
import dev.boze.client.cw_;
import dev.boze.client.dJ;
import dev.boze.client.dx_;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.gT;
import dev.boze.client.gt_;
import dev.boze.client.pi_;
import dev.boze.client.qk_;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rI;
import dev.boze.client.rt_;
import dev.boze.client.te_;
import dev.boze.client.tl_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class m9
extends Module {
    public static final m9 x;
    private final BooleanOption y;
    private final rt_ z;
    private final BooleanOption A;
    private final ModeOption B;
    private final rI C;
    private HitResult D;
    private static final long E;
    private static final Map H;
    private static final long I;

    private m9() {
        long l;
        long l10 = l = E ^ 0x2599899E12D7L;
        long l11 = l10 ^ 0x4EBC737B88C8L;
        long l12 = l10 ^ 0x4C33E165D0FBL;
        super("ClickTP", "Teleports you to the block you're looking at\nThis won't work on most servers with anti-cheats\nCredits: youtube.com/@LiveOverflow\n", ModuleCategory.Movement, l12);
        this.y = new BooleanOption("Render", true, "Render the block you're looking at");
        this.z = new rt_(l11, "Color", qx_.i, "Color for blocks", (Option)this.y);
        this.A = new BooleanOption("AlwaysTop", false, "Always teleport to the top of the block");
        this.B = new ModeOption("Mode", cw_.RightClick, "Mode to use for ClickTP\n - Once: Teleports you to the block you're looking at on enable\n - RightClick: Teleports you to the block you're looking at when you right click\n - Bind: Teleports you to the block you're looking at when you press the bind key\n");
        this.C = new rI("Bind", tl_.b(new Object[]{(int)I}), "Bind for ClickTP", () -> {
            boolean bl;
            long l = E ^ 0x2FCFB48308E5L;
            try {
                bl = this.B.a() == cw_.Bind;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = null;
        this.j(new Object[]{new Option[]{this.y}});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gT gT2) {
        block15: {
            m9 m92;
            HitResult hitResult;
            HitResult hitResult2;
            long l;
            long l10 = l = E ^ 0xF35CFBA64ECL;
            long l11 = l10 ^ 0x6DC24B94F2FAL;
            long l12 = l10 ^ 0x3F206ED4D942L;
            String string = ct_.b();
            try {
                hitResult2 = this.D;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            {
                if (hitResult2 == null) break block15;
            }
            HitResult hitResult3 = this.D;
            try {
                hitResult = hitResult3;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
            {
                if (!(hitResult instanceof BlockHitResult)) break block15;
            }
            BlockHitResult blockHitResult = (BlockHitResult)hitResult3;
            try {
                m92 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException4) {
                    throw new RuntimeException(matchException4);
                }
            }
            {
                if (!m92.y.a().booleanValue()) break block15;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = blockHitResult;
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = gT2.d;
            objectArray2[2] = this.a(objectArray);
            objectArray2[1] = l11;
            objectArray2[0] = new AABB(blockHitResult.getBlockPos());
            this.c(objectArray2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x6DC56EF633CEL;
        long l12 = l10 ^ 0x3D997572FDFCL;
        long l13 = l10 ^ 0x360E37B66D50L;
        long l14 = l10 ^ 0xFA8BEB002BFL;
        CallSite callSite = StringDecryptor.a("r", (long)-452416080885410232L, (long)l);
        if (callSite != null) {
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                if (!r1.a(objectArray2)) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.D = null;
        }
        m9 m92 = this;
        if (callSite != null) {
            try {
                if (m92.B.a() != cw_.Once) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l13;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-493449446325461713L, (long)l);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l14;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-401377936069280067L, (long)l);
            m92 = this;
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l12;
        objectArray5[0] = false;
        StringDecryptor.a("\u00fd", (Object)m92, (Object)objectArray5, (long)-407551864203720644L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gt_ gt_2) {
        boolean bl;
        long l;
        long l10 = l = E ^ 0x217D1EBE5DCFL;
        long l11 = l10 ^ 0x635D24709237L;
        long l12 = l10 ^ 0x38967D30CCA9L;
        long l13 = l10 ^ 0x130F436A346L;
        String string = ct_.b();
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            if (!r1.a(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            this.b(objectArray);
            bl = m9.l.player.isUsingItem();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (bl) {
            return;
        }
        try {
            if (this.B.a() != cw_.RightClick) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        {
            if (!m9.l.options.keyUse.isDown()) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l13;
        this.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f0 f02) {
        m9 m92;
        m9 m93;
        long l;
        long l10;
        block17: {
            long l11;
            long l12 = l11 = E ^ 0x5B07E6D20D97L;
            long l13 = l12 ^ 0x1927DC1CC26FL;
            l10 = l12 ^ 0x3554E3F782BL;
            l = l12 ^ 0x7B4A0C5AF31EL;
            String string = ct_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                if (!r1.a(objectArray)) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (f02.g != dJ.Press) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            {
                if (m9.l.gui.screen() == null) break block17;
                return;
            }
        }
        try {
            m93 = this;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        {
            if (m93.B.a() != cw_.Bind) return;
        }
        try {
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = f02.d;
                objectArray[1] = true;
                objectArray[0] = l10;
                if (!this.C.a(new Object[0]).b(objectArray)) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            m92 = this;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        m92.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f1 f12) {
        m9 m92;
        m9 m93;
        long l;
        long l10;
        block17: {
            long l11;
            long l12 = l11 = E ^ 0x538DAB28EDCAL;
            long l13 = l12 ^ 0x11AD91E62232L;
            l10 = l12 ^ 0xBDF03C59876L;
            l = l12 ^ 0x73C041A01343L;
            String string = ct_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                if (!r1.a(objectArray)) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (f12.f != dJ.Press) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            {
                if (m9.l.gui.screen() == null) break block17;
                return;
            }
        }
        try {
            m93 = this;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        {
            if (m93.B.a() != cw_.Bind) return;
        }
        try {
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = f12.d;
                objectArray[1] = false;
                objectArray[0] = l10;
                if (!this.C.a(new Object[0]).b(objectArray)) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            m92 = this;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        m92.a(objectArray);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private Direction a(Object[] var1_1) {
        Object v0 = null;
        Object v2 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        Object var5_4 = null;
        Object var6_5 = null;
        block7: {
            var4_2 = (BlockHitResult)var1_1[0];
            var2_3 = (Long)var1_1[1];
            var2_3 = m9.E ^ var2_3;
            var5_4 = StringDecryptor.a("r", (long)-4917736843116489680L, (long)var2_3);
            if (!this.A.a().booleanValue()) break block7;
            v0 = var4_2;
            if (var5_4 == null) return v0.getDirection();
            var6_5 = v0.getBlockPos();
            v2 = m9.l.level.getBlockState(var6_5.above(1)).getCollisionShape(m9.l.level, var6_5.above(1)).isEmpty();
            if (var2_3 < 0L) { /* pseudo: GOTO lbl25 */ }
            if (!v2) break block7;
            v2 = m9.l.level.getBlockState(var6_5.above(2)).getCollisionShape(m9.l.level, var6_5.above(2)).isEmpty();
lbl25:
            // 2 sources

            if (!v2) break block7;
            return Direction.UP;
        }
        v0 = var4_2;
        return v0.getDirection();
    }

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
    private void b(Object[] objectArray) {
        Minecraft minecraft;
        block10: {
            long l = (Long)objectArray[0];
            l = E ^ l;
            HitResult hitResult = m9.l.player.pick(6.0, 0.05f, false);
            CallSite callSite = StringDecryptor.a("r", (long)-7563626679985178376L, (long)l);
            if (hitResult.getType() == HitResult.Type.ENTITY) {
                try {
                    minecraft = m9.l;
                    if (callSite == null) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (minecraft.player.interactOn(((EntityHitResult)hitResult).getEntity(), InteractionHand.MAIN_HAND, ((EntityHitResult)hitResult).getLocation()) != InteractionResult.PASS) {
                    return;
                }
            }
            minecraft = m9.l;
        }
        Camera camera = minecraft.gameRenderer.mainCamera();
        Vec3 vec3 = camera.position();
        Vec3 vec32 = Vec3.directionFromRotation(camera.xRot(), camera.yRot()).scale(210.0);
        Vec3 vec33 = vec3.add(vec32);
        ClipContext clipContext = new ClipContext(vec3, vec33, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, m9.l.player);
        this.D = m9.l.level.clip(clipContext);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        long l;
        qk_ qk_2;
        AABB aABB;
        block20: {
            aABB = (AABB)objectArray[0];
            long l10 = (Long)objectArray[1];
            Direction direction = (Direction)objectArray[2];
            qk_2 = (qk_)objectArray[3];
            l = (l10 = E ^ l10) ^ 0x4A384E4EFA1FL;
            CallSite callSite = StringDecryptor.a("r", (long)-8036424464076832888L, (long)l10);
            if (callSite == null) return;
            try {
                if (direction == null) break block20;
            }
            catch (MatchException matchException) {
                try {
                    throw matchException;
                }
                catch (MatchException matchException2) {
                    throw StringDecryptor.a("r", (Object)matchException2, (long)-7804578505682829340L, (long)l10);
                }
            }
            if (l10 < 0L) return;
            switch (pi_.a[direction.ordinal()]) {
                case 1: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.minZ, aABB.maxX, aABB.minY, aABB.maxZ);
                    if (l10 <= 0L) return;
                    break;
                }
                case 2: {
                    aABB = new AABB(aABB.minX, aABB.maxY, aABB.minZ, aABB.maxX, aABB.maxY, aABB.maxZ);
                    if (l10 < 0L) return;
                    break;
                }
                case 3: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.minZ, aABB.maxX, aABB.maxY, aABB.minZ);
                    if (l10 < 0L) return;
                    break;
                }
                case 4: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.maxZ, aABB.maxX, aABB.maxY, aABB.maxZ);
                    if (l10 <= 0L) return;
                    break;
                }
                case 5: {
                    aABB = new AABB(aABB.maxX, aABB.minY, aABB.minZ, aABB.maxX, aABB.maxY, aABB.maxZ);
                    if (l10 < 0L) return;
                    break;
                }
                case 6: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.minZ, aABB.minX, aABB.maxY, aABB.maxZ);
                }
            }
        }
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = 0;
        objectArray2[3] = dx_.Full;
        objectArray2[2] = l;
        objectArray2[1] = this.z.a(new Object[0]);
        objectArray2[0] = aABB;
        qk_2.f(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        E = 33454477542368L;
        H = new HashMap(13);
        long l = E ^ 0x34D67323FC81L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -8341731520011485810L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                I = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new m9();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

