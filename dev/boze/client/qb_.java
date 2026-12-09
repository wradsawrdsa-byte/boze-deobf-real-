/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.du_;
import dev.boze.client.dw_;
import dev.boze.client.kf_;
import dev.boze.client.nL;
import dev.boze.client.nM;
import dev.boze.client.oe_;
import dev.boze.client.p_;
import dev.boze.client.q6;
import dev.boze.client.qJ;
import dev.boze.client.qM;
import dev.boze.client.qa_;
import dev.boze.client.qj_;
import dev.boze.client.qs_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.Iterator;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class qb_
implements MinecraftAccess {
    public static qj_ a;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object[] v21 = new Object[0];
        Object[] v22 = new Object[0];
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object[] v27 = new Object[0];
        Object v28 = null;
        Object v29 = null;
        boolean v3 = false;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object[] v43 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        Object var1_2 = null;
        long var20_11 = 0L;
        Object var22_12 = null;
        Object var23_13 = null;
        boolean var24_14 = false;
        boolean var25_15 = false;
        Object var26_17 = null;
        Object var27_18 = null;
        Object var28_19 = null;
        Object var29_20 = null;
        Object var29_21 = null;
        long var2_1 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block98: {
            block96: {
                var2_1 = (Long)var0[0];
                var1_2 = (GuiGraphicsExtractor)var0[1];
                v0 = var2_1 = qb_.b ^ var2_1;
                var4_3 = v0 ^ 99243567953864L;
                var6_4 = v0 ^ 50640724300114L;
                var8_5 = v0 ^ 118569548083926L;
                var10_6 = v0 ^ 51111896912114L;
                var12_7 = v0 ^ 37900301818664L;
                var14_8 = v0 ^ 119589164036157L;
                var16_9 = v0 ^ 112639083218583L;
                var18_10 = v0 ^ 105215885627644L;
                var20_11 = v0 ^ 29048637736534L;
                var22_12 = StringDecryptor.a("r", (long)5038816066686925532L, (long)var2_1);
                try {
                    if (qb_.l.gui.screen() instanceof wo) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v1) {
                    throw v1;
                }
                catch (MatchException v2) {
                    throw v2;
                }
                if (wo.j.k) {
                    v3 = true;
                } else lbl_1000:
                // 2 sources

                {
                    v3 = false;
                }
                var23_13 = v3;
                try {
                    if (qb_.l.gui.screen() instanceof wo) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v4) {
                    throw v4;
                }
                catch (MatchException v5) {
                    throw v5;
                }
                if (!wo.j.k) {
                    v6 = true;
                } else lbl_1000:
                // 2 sources

                {
                    v6 = var24_14 = false;
                }
                if (qb_.l.options == null) {
                    return;
                }
                try {
                    if (!var24_14) break block96;
                }
                catch (MatchException v7) {
                    throw v7;
                }
                catch (MatchException v8) {
                    throw v8;
                }
                v9 = nL.x.aN.a();
                if (!v9) {
                    return;
                }
                break block98;
            }
            if (qb_.l.gui.hud.isHidden()) {
                try {
                    v11 = var23_13;
                }
                catch (MatchException v12) {
                    throw v12;
                }
                catch (MatchException v13) {
                    throw v13;
                }
                if (!v11) {
                    return;
                }
            }
        }
        if (!var23_13) {
            try {
                v14 = nM.x.y.a();
            }
            catch (MatchException v15) {
                throw v15;
            }
            catch (MatchException v16) {
                throw v16;
            }
            if (!v14) {
                return;
            }
        }
        var25_15 = false;
        for (Iterator<E> var27_18 : StringDecryptor.a("r", (Object)new Object[0], (long)4982233449940602946L, (long)var2_1).a) {
            try {
                if (!(var27_18 instanceof kf_)) continue;
            }
            catch (MatchException v17) {
                throw v17;
            }
            catch (MatchException v18) {
                throw v18;
            }
            if (StringDecryptor.a("\u00fd", (Object)var27_18, (Object)new Object[0], (long)5093247457480175411L, (long)var2_1) == false) continue;
            var25_15 = true;
            break;
        }
        if (!var25_15) {
            return;
        }
        v19 = new Object[1];
        v19[0] = var4_3;
        qa_.h.a(v19);
        v20 = var26_17 = nM.x.ak.a() != false && var23_13 == false;
        if (var26_17) {
            var27_18 = RenderSystem.getModelViewStack();
            var27_18.pushMatrix();
            var27_18.translate(qa_.h.a(new Object[0]), qa_.h.b(new Object[0]), 0.0f);
            var28_19 = var1_2.pose();
            var28_19.pushMatrix();
            var28_19.translate(qa_.h.a(new Object[0]), qa_.h.b(new Object[0]));
        }
        p_.a(new Object[]{du_.HUD});
        qj_.c(new Object[0]);
        v21 = new Object[1];
        v21[0] = var16_9;
        v22 = new Object[2];
        v22[1] = var18_10;
        v22[0] = (double)nM.x.A.a(new Object[0]);
        q6.a(v21).k(v22);
        if (nM.x.ac.a().booleanValue() && (nM.x.aa.a().booleanValue() || qb_.l.gui.screen() instanceof wo)) {
            block97: {
                try {
                    v23 = qb_.a;
                }
                catch (MatchException v24) {
                    throw v24;
                }
                catch (MatchException v25) {
                    throw v25;
                }
                if (v23 != null) break block97;
                qb_.a = new qj_(dw_.RGBA);
            }
            v27 = new Object[1];
            v27[0] = var6_4;
            qb_.a.u(v27);
        }
        for (Object var28_19 : StringDecryptor.a("r", (Object)new Object[0], (long)4982233449940602946L, (long)var2_1).a) {
            try {
                if (!(var28_19 instanceof kf_)) continue;
            }
            catch (MatchException v28) {
                throw v28;
            }
            catch (MatchException v29) {
                throw v29;
            }
            if (StringDecryptor.a("\u00fd", (Object)var28_19, (Object)new Object[0], (long)5093247457480175411L, (long)var2_1) == false) continue;
            v30 = new Object[1];
            v30[0] = var16_9;
            var29_20 = q6.a(v30).c(new Object[0]);
            v31 = new Object[1];
            v31[0] = var16_9;
            v32 = new Object[1];
            v32[0] = var29_20 * ((kf_)var28_19).x.a(new Object[0]);
            q6.a(v31).m(v32);
            v33 = new Object[2];
            v33[1] = var1_2;
            v33[0] = var20_11;
            StringDecryptor.a("\u00fd", (Object)((kf_)var28_19), (Object)v33, (long)4928454384097801839L, (long)var2_1);
            v34 = new Object[1];
            v34[0] = var16_9;
            v35 = new Object[1];
            v35[0] = var29_20;
            q6.a(v34).m(v35);
        }
        if (nM.x.ac.a().booleanValue() && (nM.x.aa.a().booleanValue() || qb_.l.gui.screen() instanceof wo)) {
            v36 = new Object[1];
            v36[0] = var8_5;
            qb_.b(v36);
        }
        for (Object var28_19 : StringDecryptor.a("r", (Object)new Object[0], (long)4982233449940602946L, (long)var2_1).a) {
            try {
                v37 = var28_19 instanceof oe_;
            }
            catch (MatchException v38) {
                throw v38;
            }
            catch (MatchException v39) {
                throw v39;
            }
            if (!v37) continue;
            var29_21 = (oe_)var28_19;
            if (StringDecryptor.a("\u00fd", (Object)var28_19, (Object)new Object[0], (long)5093247457480175411L, (long)var2_1) == false) continue;
            v40 = new Object[2];
            v40[1] = var1_2;
            v40[0] = var14_8;
            StringDecryptor.a("\u00fd", (Object)var29_21, (Object)v40, (long)5100119734414620425L, (long)var2_1);
        }
        v41 = new Object[1];
        v41[0] = var10_6;
        qj_.d(v41);
        v42 = new Object[1];
        v42[0] = var16_9;
        v43 = new Object[2];
        v43[1] = var12_7;
        v43[0] = var1_2;
        q6.a(v42).o(v43);
        if (var26_17) {
            var1_2.pose().popMatrix();
            RenderSystem.getModelViewStack().popMatrix();
        }
        p_.a(new Object[]{du_.WORLD});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        block19: {
            long l = (Long)objectArray[0];
            long l10 = (l = b ^ l) ^ 0x52EA0F34406FL;
            CallSite callSite = StringDecryptor.a("r", (long)-4946613182018403221L, (long)l);
            boolean bl = nM.x.ac.a();
            if (callSite == null) {
                try {
                    if (!bl) break block19;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = nM.x.aa.a();
            }
            if (callSite == null) {
                block20: {
                    try {
                        if (bl) break block20;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    boolean bl2 = qb_.l.gui.screen() instanceof wo;
                    if (!bl2) break block19;
                }
                bl = nM.x.ad.a((Object[])new Object[0]).b instanceof qs_;
            }
            qJ qJ2 = bl ? qM.h : qM.g;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            qJ2.h(objectArray2);
        }
    }

    static {
        b = 11916322507873L;
    }
}

