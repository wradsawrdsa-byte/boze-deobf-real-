/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.ct_;
import dev.boze.client.dN;
import dev.boze.client.fY;
import dev.boze.client.gH;
import dev.boze.client.gT;
import dev.boze.client.gr_;
import dev.boze.client.r1;
import dev.boze.client.rE;
import dev.boze.client.sH;
import dev.boze.client.tB;
import dev.boze.client.tb_;
import dev.boze.client.tr_;
import dev.boze.client.uf_;
import dev.boze.client.ux_;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class m4
extends Module {
    public static final m4 x;
    public final BooleanOption y;
    public final BooleanOption z;
    public final DoubleOption A;
    public final rE B;
    private final Timer C;
    private boolean D;
    private static final long E;
    private static final Map H;

    public m4() {
        long l;
        long l10 = l = E ^ 0x109C0E43C05CL;
        long l11 = l10 ^ 0x7169C8812004L;
        long l12 = l10 ^ 0xAC03383047L;
        super("AutoPilot", "Elytra auto pilot", ModuleCategory.Movement, l12);
        this.y = new BooleanOption("Predict", false, "Predict (only use in 1.12 chunks)", sH::a);
        this.z = new BooleanOption("Conserve", false, "Conserve fireworks", sH::a);
        this.A = new DoubleOption("BaritoneSpeed", 1.2, 0.001, 2.0, 0.001, "Firework speed for baritone", () -> {
            boolean bl;
            block5: {
                block4: {
                    long l = E ^ 0x2CB326D387C4L;
                    String string = ct_.b();
                    try {
                        if (!this.z.a().booleanValue()) break block4;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (!sH.a()) break block4;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block5;
                }
                bl = false;
            }
            return bl;
        }, this.z, l11);
        this.B = new rE("HeightBounds", new int[]{200, 380}, 100, 500, 10, "Y-level to stay within for overworld bound");
        this.C = new Timer();
        this.D = false;
        this.z.f(new Object[]{bl -> {
            boolean bl2;
            long l;
            long l10 = l = E ^ 0x62ED397181F3L;
            long l11 = l10 ^ 0x2DAD91D89E13L;
            long l12 = l10 ^ 0x64303FA72331L;
            String string = ct_.b();
            try {
                bl2 = sH.a();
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
                if (!bl2) return;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l11;
            sH.bf(objectArray);
            try {
                if (bl != false) return;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = 1.2;
                objectArray2[0] = l12;
                sH.ca(objectArray2);
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }});
        this.A.f(new Object[]{d -> {
            long l = E ^ 0x6E942B60FFBAL;
            long l10 = l ^ 0x68492DB65D78L;
            String string = ct_.b();
            try {
                if (!sH.a()) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (this.z.a().booleanValue()) {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = (double)d;
                    objectArray[0] = l10;
                    sH.ca(objectArray);
                    return;
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = 1.2;
            objectArray[0] = l10;
            sH.ca(objectArray);
        }});
        this.y.f(new Object[]{bl -> {
            block5: {
                boolean bl2;
                long l = E ^ 0x31BC9329A74BL;
                long l10 = l ^ 0x741290073A1L;
                String string = ct_.b();
                try {
                    bl2 = sH.a();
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
                    if (!bl2) break block5;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = (boolean)bl;
                sH.bk(objectArray);
            }
        }});
    }

    @Override
    public void l() {
        long l = E ^ 0x13767AB03057L;
        long l10 = l ^ 0x78922142BE42L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        ux_.a(objectArray);
        this.D = false;
    }

    @EventHandler
    public void a(gr_ gr_2) {
        long l;
        block3: {
            long l10;
            long l11 = l10 = E ^ 0x11C0045951ABL;
            long l12 = l11 ^ 0x2A7A5B17AC64L;
            l = l11 ^ 0x59DDDC02C54DL;
            String string = ct_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (r1.a(objectArray)) break block3;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return;
        }
        if (!m4.l.level.dimension().identifier().getPath().equals("the_nether")) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ux_.d(objectArray);
        }
    }

    @EventHandler
    public void a(gT gT2) {
        long l;
        block3: {
            long l10;
            long l11 = l10 = E ^ 0x774B8058BBE2L;
            l = l11 ^ 0x250143B77E20L;
            long l12 = l11 ^ 0x4CF1DF16462DL;
            String string = ct_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (r1.a(objectArray)) break block3;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return;
        }
        if (!m4.l.level.dimension().identifier().getPath().equals("the_nether")) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ux_.c(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var11_8 = 0L;
        long var13_9 = 0L;
        long var15_10 = 0L;
        long var17_11 = 0L;
        long var19_12 = 0L;
        Object var21_13 = null;
        Object var22_14 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var6_5 = null;
        long var7_6 = 0L;
        long var9_7 = 0L;
        block43: {
            block41: {
                block40: {
                    block42: {
                        block39: {
                            v0 = var2_2 = m4.E ^ 61853613663621L;
                            v1 = v0 ^ 107508116975841L;
                            var4_3 = (int)(v1 >>> 32);
                            var5_4 = (int)(v1 << 32 >>> 48);
                            var6_5 = (int)(v1 << 48 >>> 48);
                            var7_6 = v0 ^ 10592118167150L;
                            var9_7 = v0 ^ 91977502791288L;
                            var11_8 = v0 ^ 88182505545046L;
                            var13_9 = v0 ^ 72139659962754L;
                            var15_10 = v0 ^ 70809631900215L;
                            var17_11 = v0 ^ 97934021222122L;
                            var19_12 = v0 ^ 76757393391468L;
                            var21_13 = ct_.b();
                            try {
                                if (var1_1.b == a__.Sequential) break block39;
                            }
                            catch (MatchException v2) {
                                try {
                                    throw new RuntimeException(v2);
                                }
                                catch (MatchException v3) {
                                    try {
                                        throw new RuntimeException(v3);
                                    }
                                    catch (MatchException v4) {
                                        throw new RuntimeException(v4);
                                    }
                                }
                            }
                            {
                                v5 = this.D;
                                if (!v5) break block39;
                            }
                            v6 = new Object[1];
                            v6[0] = var11_8;
                            try {
                                try {
                                    if (tb_.b(v6)) break block39;
                                }
                                catch (MatchException v7) {
                                    throw new RuntimeException(v7);
                                }
                                v8 = new Object[2];
                                v8[1] = 500.0;
                                v8[0] = var15_10;
                                v9 = this.C.a(v8);
                            }
                            catch (MatchException v10) {
                                throw new RuntimeException(v10);
                            }
                            if (v9) break block42;
                        }
                        return;
                    }
                    try {
                        v11 = m4.l.player.getMainHandItem().getItem();
                        v12 = Items.FIREWORK_ROCKET;
                    }
                    catch (MatchException v13) {
                        try {
                            throw new RuntimeException(v13);
                        }
                        catch (MatchException v14) {
                            try {
                                throw new RuntimeException(v14);
                            }
                            catch (MatchException v15) {
                                try {
                                    throw new RuntimeException(v15);
                                }
                                catch (MatchException v16) {
                                    throw new RuntimeException(v16);
                                }
                            }
                        }
                    }
                    {
                        if (v11 != v12) { /* pseudo: GOTO lbl_1000 */ }
                    }
                    m4.l.gameMode.useItem(m4.l.player, InteractionHand.MAIN_HAND);
                    m4.l.player.swing(InteractionHand.MAIN_HAND);
                    break block43;
lbl_1000:
                    // 1 sources

                    {
                        v17 = m4.l.player.getOffhandItem().getItem();
                    }
                    try {
                        if (v17 != Items.FIREWORK_ROCKET) break block40;
                        m4.l.gameMode.useItem(m4.l.player, InteractionHand.OFF_HAND);
                        v18 = m4.l.player;
                    }
                    catch (MatchException v19) {
                        throw new RuntimeException(v19);
                    }
                    v18.swing(InteractionHand.OFF_HAND);
                    break block43;
                }
                v20 = new Object[4];
                v20[3] = (int)((char)var6_5);
                v20[2] = var5_4;
                v20[1] = var4_3;
                // pseudo: v20[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                var22_14 = tr_.c(v20);
                try {
                    v21 = var22_14;
                }
                catch (MatchException v22) {
                    try {
                        throw new RuntimeException(v22);
                    }
                    catch (MatchException v23) {
                        throw new RuntimeException(v23);
                    }
                }
                {
                    if (v21 != -1) break block41;
                }
                v24 = new Object[2];
                v24[1] = var9_7;
                v24[0] = false;
                this.n(v24);
                v25 = new Object[4];
                v25[3] = new Object[0];
                v25[2] = "No fireworks, disabling";
                v25[1] = this.a();
                v25[0] = var17_11;
                ChatUtility.g(v25);
                return;
            }
            try {
                v26 = new Object[5];
                v26[4] = var22_14;
                v26[3] = var13_9;
                v26[2] = dN.Silent;
                v26[1] = 600;
                v26[0] = this;
                v27 = tB.f(v26);
            }
            catch (MatchException v28) {
                throw new RuntimeException(v28);
            }
            try {
                if (!v27) {
                    v29 = new Object[2];
                    v29[1] = var9_7;
                    v29[0] = false;
                    this.n(v29);
                    v30 = new Object[4];
                    v30[3] = new Object[0];
                    v30[2] = "Failed to swap to fireworks, disabling";
                    v30[1] = this.a();
                    v30[0] = var17_11;
                    ChatUtility.g(v30);
                    return;
                }
            }
            catch (MatchException v31) {
                throw new RuntimeException(v31);
            }
            v32 = new Object[2];
            v32[1] = var7_6;
            v32[0] = InteractionHand.MAIN_HAND;
            uf_.a(v32);
            m4.l.player.swing(InteractionHand.MAIN_HAND);
            v33 = new Object[2];
            v33[1] = var19_12;
            v33[0] = this;
            tB.i(v33);
        }
        this.D = false;
        this.C.a(new Object[0]);
    }

    @EventHandler
    private void a(fY fY2) {
        long l;
        block4: {
            long l10 = E ^ 0x3A52E8E5AA7BL;
            l = l10 ^ 0x51B6B317246EL;
            String string = ct_.b();
            try {
                try {
                    if (fY2.d instanceof DeathScreen) break block4;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ux_.a(objectArray);
    }

    public void a(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.D = bl;
    }

    private static /* synthetic */ boolean lambda$onInteract$0(ItemStack itemStack) {
        boolean bl;
        long l = E ^ 0x392D1F7844CEL;
        try {
            bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    static {
        E = 114312161014231L;
        H = new HashMap(13);
        x = new m4();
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

