/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client;

import dev.boze.api.BozeInstance;
import dev.boze.api.addon.Addon;
import dev.boze.client.Boze;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.dI;
import dev.boze.client.de_;
import dev.boze.client.du_;
import dev.boze.client.dw_;
import dev.boze.client.eU;
import dev.boze.client.h4;
import dev.boze.client.h5;
import dev.boze.client.h6;
import dev.boze.client.h7;
import dev.boze.client.h8;
import dev.boze.client.hS;
import dev.boze.client.hT;
import dev.boze.client.h__;
import dev.boze.client.he_;
import dev.boze.client.iM;
import dev.boze.client.iw_;
import dev.boze.client.jp_;
import dev.boze.client.jq_;
import dev.boze.client.k1;
import dev.boze.client.kb_;
import dev.boze.client.kf_;
import dev.boze.client.lc_;
import dev.boze.client.nL;
import dev.boze.client.nM;
import dev.boze.client.p8;
import dev.boze.client.p_;
import dev.boze.client.q1;
import dev.boze.client.q6;
import dev.boze.client.qM;
import dev.boze.client.qj_;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.rY;
import dev.boze.client.sY;
import dev.boze.client.th_;
import dev.boze.client.ti_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class wo
extends Screen
implements MinecraftAccess {
    public h__ a = h__.Normal;
    public qj_ b;
    public float c = 0.5f;
    private final Timer d = new Timer();
    private long e;
    private long f;
    private boolean g;
    private boolean h;
    public static boolean i;
    public static final wo j;
    public boolean k = false;
    public double m;
    public double n;
    public dI o = dI.Normal;
    public Screen p = null;
    private final ArrayList q = new ArrayList();
    private final ArrayList r = new ArrayList();
    private final ArrayList s = new ArrayList();
    private final ArrayList t = new ArrayList();
    private String u = null;
    private double v = 0.0;
    private double w = 0.0;
    private h8 x = null;
    private h6 y = null;
    private boolean z = false;
    private static final long B;
    private static final Map E;

    public wo() {
        super(Component.literal("ClickGUI"));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public iw_ a(Object[] objectArray) {
        ArrayList arrayList;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                l = B ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-1765572362798688060L, (long)l);
                try {
                    arrayList = this.t;
                    if (callSite == null) break block5;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-1953800154783632496L, (long)l);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException2, (long)-1953800154783632496L, (long)l);
                    }
                }
                if (!arrayList.isEmpty()) break block6;
                return null;
            }
            arrayList = this.t.get(this.t.size() - 1);
        }
        iw_ iw_2 = (iw_)((Object)arrayList);
        return iw_2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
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
    public void b(Object[] objectArray) {
        long l;
        block11: {
            int n;
            iw_ iw_2;
            block12: {
                long l10 = (Long)objectArray[0];
                iw_ iw_3 = (iw_)objectArray[1];
                iw_2 = (iw_)objectArray[2];
                l = (l10 = B ^ l10) ^ 0xC1815DF5216L;
                CallSite callSite = StringDecryptor.a("r", (long)-3100417266380166334L, (long)l10);
                try {
                    if (iw_2 == null) {
                        return;
                    }
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-2925999751687340010L, (long)l10);
                }
                int n10 = this.t.indexOf(iw_3);
                try {
                    n = n10;
                    if (callSite == null) break block11;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-2925999751687340010L, (long)l10);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException2, (long)-2925999751687340010L, (long)l10);
                    }
                }
                {
                    if (n < 0) break block12;
                }
                while (this.t.size() > n10 + 1) {
                    iw_ iw_4 = (iw_)this.t.remove(this.t.size() - 1);
                    try {
                        iw_4.e(new Object[0]);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-2925999751687340010L, (long)l10);
                    }
                }
            }
            n = this.t.add(iw_2) ? 1 : 0;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        this.f(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void c(Object[] objectArray) {
        ArrayList arrayList;
        long l;
        block5: {
            block6: {
                long l10 = (Long)objectArray[0];
                l = (l10 = B ^ l10) ^ 0x7D60E63765D8L;
                CallSite callSite = StringDecryptor.a("r", (long)-2074070816927769460L, (long)l10);
                try {
                    arrayList = this.t;
                    if (callSite == null) break block5;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-2257794615083812904L, (long)l10);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException2, (long)-2257794615083812904L, (long)l10);
                    }
                }
                if (!arrayList.isEmpty()) break block6;
                return;
            }
            arrayList = this.t.remove(this.t.size() - 1);
        }
        iw_ iw_2 = (iw_)((Object)arrayList);
        iw_2.e(new Object[0]);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        this.f(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        long l;
        iw_ iw_2;
        long l10;
        block8: {
            ArrayList arrayList;
            block7: {
                l10 = (Long)objectArray[0];
                iw_2 = (iw_)objectArray[1];
                l = (l10 = B ^ l10) ^ 0x71BC11EA18D1L;
                CallSite callSite = StringDecryptor.a("r", (long)-7044079207120805499L, (long)l10);
                try {
                    arrayList = this.t;
                    if (callSite == null) break block7;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-7087611250833700143L, (long)l10);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException2, (long)-7087611250833700143L, (long)l10);
                    }
                }
                {
                    if (arrayList.isEmpty()) break block8;
                }
                arrayList = this.t.remove(this.t.size() - 1);
            }
            iw_ iw_3 = (iw_)((Object)arrayList);
            iw_3.e(new Object[0]);
        }
        try {
            if (iw_2 == null) return;
            this.t.add(iw_2);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            this.f(objectArray2);
            return;
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-7087611250833700143L, (long)l10);
        }
    }

    private void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = B ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)1865386097767933528L, (long)l);
        while (!this.t.isEmpty()) {
            iw_ iw_2 = (iw_)this.t.remove(this.t.size() - 1);
            iw_2.e(new Object[0]);
            if (callSite != null) continue;
        }
    }

    public void f(Object[] objectArray) {
        double d;
        double d9;
        double d10;
        long l;
        long l10;
        block14: {
            double d11;
            block13: {
                l10 = (Long)objectArray[0];
                l = (l10 = B ^ l10) ^ 0x1F1C2D239F3EL;
                CallSite callSite = StringDecryptor.a("r", (long)1532969435827727101L, (long)l10);
                try {
                    if (this.t.isEmpty()) {
                        return;
                    }
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)1647169308468265385L, (long)l10);
                }
                d10 = 12.0 * hS.a;
                d11 = 0.0;
                for (iw_ iw_2 : this.t) {
                    d11 += iw_2.d;
                    try {
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)1647169308468265385L, (long)l10);
                    }
                }
                try {
                    if (this.t.size() <= 1) break block13;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)1647169308468265385L, (long)l10);
                }
                d11 += d10 * (double)(this.t.size() - 1);
            }
            double d12 = wo.l.getWindow().getGuiScaledWidth();
            d9 = wo.l.getWindow().getGuiScaledHeight();
            d = d12 * 0.5 - d11 * 0.5;
            try {
                if (!(d < 0.0)) break block14;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)1647169308468265385L, (long)l10);
            }
            d = 0.0;
        }
        double d13 = d;
        for (iw_ iw_3 : this.t) {
            double d14;
            double d15;
            block15: {
                d15 = d13;
                d14 = d9 * 0.5 - iw_3.e * 0.5;
                try {
                    if (!(d14 < 0.0)) break block15;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)1647169308468265385L, (long)l10);
                }
                d14 = 0.0;
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = d14;
            objectArray2[1] = l;
            objectArray2[0] = d15;
            iw_3.b(objectArray2);
            d13 += iw_3.d + d10;
        }
    }

    public void g(Object[] objectArray) {
        String string = (String)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        this.u = string;
        this.v = d;
        this.w = d9;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    @Override
    public void extractBackground(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f) {
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n10, float f) {
        this.m = n;
        this.n = n10;
    }

    public void h(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[1];
        long l10 = (l = B ^ l) ^ 0x2D0ECB1F7A9CL;
        p_.a(new Object[]{du_.GUI});
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = Float.valueOf(f);
        objectArray2[3] = (int)this.n;
        objectArray2[2] = (int)this.m;
        objectArray2[1] = l10;
        objectArray2[0] = null;
        this.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void i(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v100 = null;
        Object v101 = null;
        Object v102 = null;
        Object v103 = null;
        Object v104 = null;
        Object[] v105 = new Object[0];
        Object[] v106 = new Object[0];
        Object[] v107 = new Object[0];
        Object[] v108 = new Object[0];
        Object v109 = null;
        Object v11 = null;
        Object v110 = null;
        Object v111 = null;
        Object v112 = null;
        Object v113 = null;
        Object[] v114 = new Object[0];
        Object[] v115 = new Object[0];
        Object[] v116 = new Object[0];
        Object[] v117 = new Object[0];
        Object[] v118 = new Object[0];
        Object[] v119 = new Object[0];
        Object v12 = null;
        Object v120 = null;
        Object v121 = null;
        Object v122 = null;
        Object v123 = null;
        Object v124 = null;
        Object[] v125 = new Object[0];
        Object[] v126 = new Object[0];
        Object[] v127 = new Object[0];
        Object v128 = null;
        Object v129 = null;
        Object[] v13 = new Object[0];
        Object v130 = null;
        Object v131 = null;
        Object v132 = null;
        Object[] v133 = new Object[0];
        Object v134 = null;
        Object v135 = null;
        Object v136 = null;
        Object[] v137 = new Object[0];
        Object v138 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object[] v27 = new Object[0];
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object[] v42 = new Object[0];
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object[] v47 = new Object[0];
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object[] v54 = new Object[0];
        Object v55 = null;
        Object v56 = null;
        Object[] v57 = new Object[0];
        Object[] v58 = new Object[0];
        Object v59 = null;
        Object v6 = null;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        Object v64 = null;
        Object v65 = null;
        Object[] v66 = new Object[0];
        Object v67 = null;
        Object v68 = null;
        Object v69 = null;
        Object v7 = null;
        Object[] v70 = new Object[0];
        Object v71 = null;
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object[] v75 = new Object[0];
        Object v76 = null;
        Object v77 = null;
        Object v78 = null;
        Object v79 = null;
        Object v8 = null;
        Object v80 = null;
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        Object v84 = null;
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object v9 = null;
        Object v90 = null;
        Object v91 = null;
        Object[] v92 = new Object[0];
        Object[] v93 = new Object[0];
        Object[] v94 = new Object[0];
        Object[] v95 = new Object[0];
        Object[] v96 = new Object[0];
        Object[] v97 = new Object[0];
        Object[] v98 = new Object[0];
        Object[] v99 = new Object[0];
        long var10_8 = 0L;
        long var12_9 = 0L;
        long var14_10 = 0L;
        long var16_11 = 0L;
        long var18_12 = 0L;
        long var20_13 = 0L;
        long var22_14 = 0L;
        long var24_15 = 0L;
        long var26_16 = 0L;
        long var28_17 = 0L;
        Object var2_2 = null;
        long var30_18 = 0L;
        long var32_19 = 0L;
        long var34_20 = 0L;
        long var36_21 = 0L;
        long var38_22 = 0L;
        Object var3_4 = null;
        long var40_23 = 0L;
        long var42_24 = 0L;
        long var44_25 = 0L;
        long var46_26 = 0L;
        long var48_27 = 0L;
        Object var4_6 = null;
        long var50_28 = 0L;
        long var52_29 = 0L;
        Object var54_30 = null;
        Object var55_31 = null;
        Object var56_32 = null;
        Object var56_33 = null;
        Object var56_34 = null;
        Object var56_35 = null;
        Object var56_36 = null;
        Object var57_40 = null;
        Object var57_41 = null;
        Object var58_37 = null;
        Object var58_38 = null;
        Object var59_39 = null;
        Object var5_5 = null;
        Object var60_42 = null;
        Object var61_43 = null;
        Object var62_44 = null;
        Object var64_45 = null;
        Object var66_46 = null;
        Object var68_47 = null;
        Object var69_48 = null;
        long var6_3 = 0L;
        Object var70_49 = null;
        Object var71_50 = null;
        Object var72_51 = null;
        Object var73_52 = null;
        long var8_7 = 0L;
        block210: {
            block217: {
                block218: {
                    block215: {
                        block214: {
                            block211: {
                                block209: {
                                    block208: {
                                        block207: {
                                            block206: {
                                                block205: {
                                                    block204: {
                                                        block202: {
                                                            block203: {
                                                                block201: {
                                                                    block219: {
                                                                        block200: {
                                                                            block199: {
                                                                                block198: {
                                                                                    var2_2 = (GuiGraphicsExtractor)var1_1[0];
                                                                                    var6_3 = (Long)var1_1[1];
                                                                                    var3_4 = (Integer)var1_1[2];
                                                                                    var5_5 = (Integer)var1_1[3];
                                                                                    var4_6 = ((Float)var1_1[4]).floatValue();
                                                                                    v0 = var6_3 = wo.B ^ var6_3;
                                                                                    var8_7 = v0 ^ 36590213408599L;
                                                                                    var10_8 = v0 ^ 48595356919898L;
                                                                                    var12_9 = v0 ^ 92995364417858L;
                                                                                    var14_10 = v0 ^ 107756626962102L;
                                                                                    var16_11 = v0 ^ 14379387605732L;
                                                                                    var18_12 = v0 ^ 92995364417858L;
                                                                                    var20_13 = v0 ^ 76423593521590L;
                                                                                    var22_14 = v0 ^ 92995364417858L;
                                                                                    var24_15 = v0 ^ 84417413964589L;
                                                                                    var26_16 = v0 ^ 26420739385789L;
                                                                                    var28_17 = v0 ^ 134540530765642L;
                                                                                    var30_18 = v0 ^ 57441097756696L;
                                                                                    var32_19 = v0 ^ 57504514814392L;
                                                                                    var34_20 = v0 ^ 67954638137626L;
                                                                                    var36_21 = v0 ^ 108851955038384L;
                                                                                    var38_22 = v0 ^ 91526433306944L;
                                                                                    var40_23 = v0 ^ 134765963904610L;
                                                                                    var42_24 = v0 ^ 61885653121634L;
                                                                                    var44_25 = v0 ^ 136620474050525L;
                                                                                    var46_26 = v0 ^ 56417335759436L;
                                                                                    var48_27 = v0 ^ 60448648580550L;
                                                                                    var50_28 = v0 ^ 123549458317980L;
                                                                                    var52_29 = v0 ^ 96199255234037L;
                                                                                    var54_30 = StringDecryptor.a("r", (long)7332522316889037433L, (long)var6_3);
                                                                                    try {
                                                                                        v1 = qj_.k;
                                                                                    }
                                                                                    catch (IndexOutOfBoundsException v2) {
                                                                                        try {
                                                                                            throw StringDecryptor.a("r", (Object)v2, (long)7376758083280449837L, (long)var6_3);
                                                                                        }
                                                                                        catch (IndexOutOfBoundsException v3) {
                                                                                            throw StringDecryptor.a("r", (Object)v3, (long)7376758083280449837L, (long)var6_3);
                                                                                        }
                                                                                    }
                                                                                    {
                                                                                        if (v1) break block198;
                                                                                    }
                                                                                    qj_.a(new Object[0]);
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (!this.h) break block199;
                                                                                    }
                                                                                    catch (IndexOutOfBoundsException v4) {
                                                                                        throw StringDecryptor.a("r", (Object)v4, (long)7376758083280449837L, (long)var6_3);
                                                                                    }
                                                                                    this.e = System.currentTimeMillis();
                                                                                    this.h = false;
                                                                                }
                                                                                catch (IndexOutOfBoundsException v5) {
                                                                                    throw StringDecryptor.a("r", (Object)v5, (long)7376758083280449837L, (long)var6_3);
                                                                                }
                                                                            }
                                                                            if ((var55_31 = nL.x.aI.a(new Object[0]).intValue()) <= 0) { /* pseudo: GOTO lbl85 */ }
                                                                            var56_32 = System.currentTimeMillis();
                                                                            try {
                                                                                v6 = this;
                                                                            }
                                                                            catch (IndexOutOfBoundsException v7) {
                                                                                try {
                                                                                    throw StringDecryptor.a("r", (Object)v7, (long)7376758083280449837L, (long)var6_3);
                                                                                }
                                                                                catch (IndexOutOfBoundsException v8) {
                                                                                    try {
                                                                                        throw StringDecryptor.a("r", (Object)v8, (long)7376758083280449837L, (long)var6_3);
                                                                                    }
                                                                                    catch (IndexOutOfBoundsException v9) {
                                                                                        try {
                                                                                            throw StringDecryptor.a("r", (Object)v9, (long)7376758083280449837L, (long)var6_3);
                                                                                        }
                                                                                        catch (IndexOutOfBoundsException v10) {
                                                                                            throw StringDecryptor.a("r", (Object)v10, (long)7376758083280449837L, (long)var6_3);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            {
                                                                                if (!v6.g) break block200;
                                                                                this.c = 1.0f - (float)Math.min(1.0, (double)(var56_32 - this.f) / (double)var55_31);
                                                                                v11 = this;
                                                                            }
                                                                            if (v11.c <= 0.0f) {
                                                                                this.c = 0.0f;
                                                                                this.onClose();
                                                                                return;
                                                                            }
                                                                            break block219;
                                                                        }
                                                                        this.c = (float)Math.min(1.0, (double)(var56_32 - this.e) / (double)var55_31);
                                                                    }
                                                                    try {
                                                                        break block201;
lbl85:
                                                                        // 1 sources

                                                                        this.c = 1.0f;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v12) {
                                                                        throw StringDecryptor.a("r", (Object)v12, (long)7376758083280449837L, (long)var6_3);
                                                                    }
                                                                }
                                                                try {
                                                                    p8.b = this.c;
                                                                    this.o = dI.Normal;
                                                                    v13 = new Object[1];
                                                                    v13[0] = var14_10;
                                                                    StringDecryptor.a("r", (Object)v13, (long)7275515017091650678L, (long)var6_3);
                                                                    v14 = this;
                                                                }
                                                                catch (IndexOutOfBoundsException v15) {
                                                                    try {
                                                                        throw StringDecryptor.a("r", (Object)v15, (long)7376758083280449837L, (long)var6_3);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v16) {
                                                                        throw StringDecryptor.a("r", (Object)v16, (long)7376758083280449837L, (long)var6_3);
                                                                    }
                                                                }
                                                                {
                                                                    if (v14.a != h__.AltManager) break block202;
                                                                }
                                                                try {
                                                                    v17 = this.t.isEmpty();
                                                                }
                                                                catch (IndexOutOfBoundsException v18) {
                                                                    try {
                                                                        throw StringDecryptor.a("r", (Object)v18, (long)7376758083280449837L, (long)var6_3);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v19) {
                                                                        try {
                                                                            throw StringDecryptor.a("r", (Object)v19, (long)7376758083280449837L, (long)var6_3);
                                                                        }
                                                                        catch (IndexOutOfBoundsException v20) {
                                                                            try {
                                                                                throw StringDecryptor.a("r", (Object)v20, (long)7376758083280449837L, (long)var6_3);
                                                                            }
                                                                            catch (IndexOutOfBoundsException v21) {
                                                                                throw StringDecryptor.a("r", (Object)v21, (long)7376758083280449837L, (long)var6_3);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                {
                                                                    if (!v17) break block202;
                                                                    if (this.p == null) break block203;
                                                                }
                                                                wo.l.gui.setScreen(this.p);
                                                                break block202;
                                                            }
                                                            wo.l.gui.setScreen(new JoinMultiplayerScreen(new TitleScreen()));
                                                        }
                                                        try {
                                                            try {
                                                                if (StringDecryptor.a("r", (Object)new Object[0], (long)7208349732175288346L, (long)var6_3) == false) break block204;
                                                            }
                                                            catch (IndexOutOfBoundsException v22) {
                                                                throw StringDecryptor.a("r", (Object)v22, (long)7376758083280449837L, (long)var6_3);
                                                            }
                                                            q1.a = true;
                                                        }
                                                        catch (IndexOutOfBoundsException v23) {
                                                            throw StringDecryptor.a("r", (Object)v23, (long)7376758083280449837L, (long)var6_3);
                                                        }
                                                    }
                                                    try {
                                                        if (this.k) {
                                                        }
                                                        // pseudo: GOTO lbl193
                                                    }
                                                    catch (IndexOutOfBoundsException v24) {
                                                        throw StringDecryptor.a("r", (Object)v24, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                    var56_33 = nM.x.B.a(new Object[0]) * (double)Math.min(wo.l.getWindow().getGuiScaledWidth(), wo.l.getWindow().getGuiScaledHeight());
                                                    qj_.c(new Object[0]);
                                                    v25 = new Object[6];
                                                    v25[5] = qx_.a;
                                                    v25[4] = (double)wo.l.getWindow().getGuiScaledHeight() - var56_33;
                                                    v25[3] = (double)wo.l.getWindow().getGuiScaledWidth() / 2.0;
                                                    v25[2] = var56_33;
                                                    v25[1] = var28_17;
                                                    v25[0] = (double)wo.l.getWindow().getGuiScaledWidth() / 2.0;
                                                    qj_.l(v25);
                                                    v26 = new Object[6];
                                                    v26[5] = qx_.a;
                                                    v26[4] = (double)wo.l.getWindow().getGuiScaledHeight() / 2.0;
                                                    v26[3] = (double)wo.l.getWindow().getGuiScaledWidth() - var56_33;
                                                    v26[2] = (double)wo.l.getWindow().getGuiScaledHeight() / 2.0;
                                                    v26[1] = var28_17;
                                                    v26[0] = var56_33;
                                                    qj_.l(v26);
                                                    v27 = new Object[1];
                                                    v27[0] = var32_19;
                                                    qj_.d(v27);
                                                    for (h4 var59_39 : this.s) {
                                                        try {
                                                            v28 = new Object[4];
                                                            v28[3] = var16_11;
                                                            v28[2] = (double)var4_6;
                                                            v28[1] = (double)var5_5;
                                                            v28[0] = (double)var3_4;
                                                            StringDecryptor.a("\u00fd", (Object)var59_39 /* !! */ , (Object)v28, (long)7326968399009156233L, (long)var6_3);
                                                        }
                                                        catch (IndexOutOfBoundsException v29) {
                                                            throw StringDecryptor.a("r", (Object)v29, (long)7376758083280449837L, (long)var6_3);
                                                        }
                                                    }
                                                    try {
                                                        break block205;
lbl193:
                                                        // 1 sources

                                                        cfr_temp_0 = StringDecryptor.a("r", (Object)new Object[0], (long)7276005203304052690L, (long)var6_3).c - 0.0f;
                                                        v30 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                    }
                                                    catch (IndexOutOfBoundsException v31) {
                                                        throw StringDecryptor.a("r", (Object)v31, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                    try {
                                                        try {
                                                            if (v30 <= 0) break block205;
                                                        }
                                                        catch (IndexOutOfBoundsException v32) {
                                                            throw StringDecryptor.a("r", (Object)v32, (long)7376758083280449837L, (long)var6_3);
                                                        }
                                                        qj_.c(new Object[0]);
                                                        v33 = new Object[6];
                                                        v33[5] = StringDecryptor.a("r", (Object)new Object[0], (long)7276005203304052690L, (long)var6_3);
                                                        v33[4] = (double)wo.l.getWindow().getGuiScaledHeight();
                                                        v33[3] = (double)wo.l.getWindow().getGuiScaledWidth();
                                                        v33[2] = 0.0;
                                                        v33[1] = var38_22;
                                                        v33[0] = 0.0;
                                                        qj_.g(v33);
                                                        v34 = new Object[1];
                                                        v34[0] = var32_19;
                                                        qj_.d(v34);
                                                    }
                                                    catch (IndexOutOfBoundsException v35) {
                                                        throw StringDecryptor.a("r", (Object)v35, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (!this.t.isEmpty()) { /* pseudo: GOTO lbl621 */ }
                                                    }
                                                    catch (IndexOutOfBoundsException v36) {
                                                        throw StringDecryptor.a("r", (Object)v36, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                }
                                                catch (IndexOutOfBoundsException v37) {
                                                    try {
                                                        throw StringDecryptor.a("r", (Object)v37, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                    catch (IndexOutOfBoundsException v38) {
                                                        try {
                                                            throw StringDecryptor.a("r", (Object)v38, (long)7376758083280449837L, (long)var6_3);
                                                        }
                                                        catch (IndexOutOfBoundsException v39) {
                                                            try {
                                                                throw StringDecryptor.a("r", (Object)v39, (long)7376758083280449837L, (long)var6_3);
                                                            }
                                                            catch (IndexOutOfBoundsException v40) {
                                                                try {
                                                                    throw StringDecryptor.a("r", (Object)v40, (long)7376758083280449837L, (long)var6_3);
                                                                }
                                                                catch (IndexOutOfBoundsException v41) {
                                                                    throw StringDecryptor.a("r", (Object)v41, (long)7376758083280449837L, (long)var6_3);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                {
                                                    if (StringDecryptor.a("r", (Object)new Object[0], (long)7316846411706012018L, (long)var6_3) == false) break block206;
                                                }
                                                if (this.b == null) {
                                                    this.b = new qj_(dw_.RGBA);
                                                }
                                                v42 = new Object[1];
                                                v42[0] = var30_18;
                                                this.b.u(v42);
                                                this.b.b = true;
                                            }
                                            wo.i = false;
                                            v43 = new Object[1];
                                            v43[0] = var8_7;
                                            for (hS var57_40 : this.a(v43)) {
                                                try {
                                                    try {
                                                        v44 = var57_40 instanceof h5;
                                                    }
                                                    catch (IndexOutOfBoundsException v45) {
                                                        throw StringDecryptor.a("r", (Object)v45, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                    if (v44) {
                                                    }
                                                    // pseudo: GOTO lbl_1000
                                                }
                                                catch (IndexOutOfBoundsException v46) {
                                                    throw StringDecryptor.a("r", (Object)v46, (long)7376758083280449837L, (long)var6_3);
                                                }
                                                var58_37 = (h5)var57_40;
                                                try {
                                                    v47 = new Object[3];
                                                    v47[2] = var48_27;
                                                    v47[1] = (double)var5_5;
                                                    v47[0] = (double)var3_4;
                                                    v48 = var58_37.g(v47);
                                                }
                                                catch (IndexOutOfBoundsException v49) {
                                                    try {
                                                        throw StringDecryptor.a("r", (Object)v49, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                    catch (IndexOutOfBoundsException v50) {
                                                        try {
                                                            throw StringDecryptor.a("r", (Object)v50, (long)7376758083280449837L, (long)var6_3);
                                                        }
                                                        catch (IndexOutOfBoundsException v51) {
                                                            try {
                                                                throw StringDecryptor.a("r", (Object)v51, (long)7376758083280449837L, (long)var6_3);
                                                            }
                                                            catch (IndexOutOfBoundsException v52) {
                                                                throw StringDecryptor.a("r", (Object)v52, (long)7376758083280449837L, (long)var6_3);
                                                            }
                                                        }
                                                    }
                                                }
                                                {
                                                    if (!v48) { /* pseudo: GOTO lbl_1000 */ }
                                                }
                                                wo.i = true;
                                                break;
lbl_1000:
                                                // 2 sources

                                                {
                                                    v53 = var57_40 instanceof h4;
                                                }
                                                if (!v53) continue;
                                                var59_39 /* !! */  = (h4)var57_40;
                                                try {
                                                    v54 = new Object[3];
                                                    v54[2] = (double)var5_5;
                                                    v54[1] = (double)var3_4;
                                                    v54[0] = var50_28;
                                                    if (!var59_39 /* !! */ .g(v54)) continue;
                                                }
                                                catch (IndexOutOfBoundsException v55) {
                                                    throw StringDecryptor.a("r", (Object)v55, (long)7376758083280449837L, (long)var6_3);
                                                }
                                                try {
                                                    wo.i = true;
                                                    break;
                                                }
                                                catch (IndexOutOfBoundsException v56) {
                                                    throw StringDecryptor.a("r", (Object)v56, (long)7376758083280449837L, (long)var6_3);
                                                }
                                            }
                                            v57 = new Object[1];
                                            v57[0] = var8_7;
                                            for (hS var57_40 : this.a(v57)) {
                                                try {
                                                    v58 = new Object[5];
                                                    v58[4] = Float.valueOf(var4_6);
                                                    v58[3] = var5_5;
                                                    v58[2] = var3_4;
                                                    v58[1] = var2_2;
                                                    v58[0] = var18_12;
                                                    var57_40.a(v58);
                                                }
                                                catch (IndexOutOfBoundsException v59) {
                                                    throw StringDecryptor.a("r", (Object)v59, (long)7376758083280449837L, (long)var6_3);
                                                }
                                            }
                                            try {
                                                v60 = this;
                                            }
                                            catch (IndexOutOfBoundsException v61) {
                                                try {
                                                    throw StringDecryptor.a("r", (Object)v61, (long)7376758083280449837L, (long)var6_3);
                                                }
                                                catch (IndexOutOfBoundsException v62) {
                                                    throw StringDecryptor.a("r", (Object)v62, (long)7376758083280449837L, (long)var6_3);
                                                }
                                            }
                                            {
                                                if (v60.y == null) break block207;
                                            }
                                            try {
                                                v63 = this.k;
                                            }
                                            catch (IndexOutOfBoundsException v64) {
                                                try {
                                                    throw StringDecryptor.a("r", (Object)v64, (long)7376758083280449837L, (long)var6_3);
                                                }
                                                catch (IndexOutOfBoundsException v65) {
                                                    throw StringDecryptor.a("r", (Object)v65, (long)7376758083280449837L, (long)var6_3);
                                                }
                                            }
                                            {
                                                if (v63) break block207;
                                            }
                                            v66 = new Object[5];
                                            v66[4] = Float.valueOf(var4_6);
                                            v66[3] = var5_5;
                                            v66[2] = var3_4;
                                            v66[1] = var2_2;
                                            v66[0] = var12_9;
                                            this.y.a(v66);
                                        }
                                        try {
                                            try {
                                                if (StringDecryptor.a("r", (Object)new Object[0], (long)7316846411706012018L, (long)var6_3) == false) break block208;
                                            }
                                            catch (IndexOutOfBoundsException v67) {
                                                throw StringDecryptor.a("r", (Object)v67, (long)7376758083280449837L, (long)var6_3);
                                            }
                                        }
                                        catch (IndexOutOfBoundsException v68) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)v68, (long)7376758083280449837L, (long)var6_3);
                                            }
                                            catch (IndexOutOfBoundsException v69) {
                                                throw StringDecryptor.a("r", (Object)v69, (long)7376758083280449837L, (long)var6_3);
                                            }
                                        }
                                        {
                                            var56_34 = StringDecryptor.a("r", (Object)new Object[0], (long)7482106236686440117L, (long)var6_3).b instanceof qs_ != false ? qM.f : qM.e;
                                        }
                                        v70 = new Object[1];
                                        v70[0] = var34_20;
                                        var56_34.h(v70);
                                    }
                                    try {
                                        try {
                                            if (!nL.x.aP.a().booleanValue()) break block209;
                                        }
                                        catch (IndexOutOfBoundsException v71) {
                                            throw StringDecryptor.a("r", (Object)v71, (long)7376758083280449837L, (long)var6_3);
                                        }
                                    }
                                    catch (IndexOutOfBoundsException v72) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v72, (long)7376758083280449837L, (long)var6_3);
                                        }
                                        catch (IndexOutOfBoundsException v73) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)v73, (long)7376758083280449837L, (long)var6_3);
                                            }
                                            catch (IndexOutOfBoundsException v74) {
                                                throw StringDecryptor.a("r", (Object)v74, (long)7376758083280449837L, (long)var6_3);
                                            }
                                        }
                                    }
                                    {
                                        if (this.x == null) break block209;
                                    }
                                    v75 = new Object[5];
                                    v75[4] = Float.valueOf(var4_6);
                                    v75[3] = var5_5;
                                    v75[2] = var3_4;
                                    v75[1] = var2_2;
                                    v75[0] = var22_14;
                                    this.x.a(v75);
                                }
                                try {
                                    try {
                                        if (!nL.x.aE.a().booleanValue()) break block210;
                                    }
                                    catch (IndexOutOfBoundsException v76) {
                                        throw StringDecryptor.a("r", (Object)v76, (long)7376758083280449837L, (long)var6_3);
                                    }
                                }
                                catch (IndexOutOfBoundsException v77) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v77, (long)7376758083280449837L, (long)var6_3);
                                    }
                                    catch (IndexOutOfBoundsException v78) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v78, (long)7376758083280449837L, (long)var6_3);
                                        }
                                        catch (IndexOutOfBoundsException v79) {
                                            throw StringDecryptor.a("r", (Object)v79, (long)7376758083280449837L, (long)var6_3);
                                        }
                                    }
                                }
                                {
                                    if (this.u == null) break block210;
                                }
                                try {
                                    if (!this.t.isEmpty()) break block210;
                                }
                                catch (IndexOutOfBoundsException v80) {
                                    throw StringDecryptor.a("r", (Object)v80, (long)7376758083280449837L, (long)var6_3);
                                }
                                qj_.c(new Object[0]);
                                var56_35 = this.w;
                                var58_38 = var5_5;
                                var60_42 = this.u.startsWith("=");
                                try {
                                    v81 = var60_42;
                                }
                                catch (IndexOutOfBoundsException v82) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)v82, (long)7376758083280449837L, (long)var6_3);
                                    }
                                    catch (IndexOutOfBoundsException v83) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v83, (long)7376758083280449837L, (long)var6_3);
                                        }
                                        catch (IndexOutOfBoundsException v84) {
                                            throw StringDecryptor.a("r", (Object)v84, (long)7376758083280449837L, (long)var6_3);
                                        }
                                    }
                                }
                                {
                                    if (!v81) break block211;
                                    v85 = this.u.length();
                                }
                                try {
                                    if (v85 > 1) {
                                        this.u = this.u.substring(1);
                                    }
                                }
                                catch (IndexOutOfBoundsException v86) {
                                    throw StringDecryptor.a("r", (Object)v86, (long)7376758083280449837L, (long)var6_3);
                                }
                            }
                            var61_43 = this.u.split("\n");
                            var62_44 = 0.0;
                            var64_45 = 0.0;
                            var66_46 = 0.6;
                            for (String var71_50 : var61_43) {
                                block213: {
                                    block212: {
                                        var72_51 = 0;
                                        try {
                                            try {
                                                v87 = var71_50.startsWith(";");
                                            }
                                            catch (IndexOutOfBoundsException v88) {
                                                throw StringDecryptor.a("r", (Object)v88, (long)7376758083280449837L, (long)var6_3);
                                            }
                                            if (v87) {
                                            }
                                            // pseudo: GOTO lbl466
                                        }
                                        catch (IndexOutOfBoundsException v89) {
                                            throw StringDecryptor.a("r", (Object)v89, (long)7376758083280449837L, (long)var6_3);
                                        }
                                        var66_46 = 0.5;
                                        var72_51 = 1;
                                        try {
                                            break block212;
lbl466:
                                            // 1 sources

                                            v90 = var71_50.startsWith(" - ");
                                        }
                                        catch (IndexOutOfBoundsException v91) {
                                            throw StringDecryptor.a("r", (Object)v91, (long)7376758083280449837L, (long)var6_3);
                                        }
                                        if (v90) {
                                            var66_46 = 0.5;
                                        }
                                    }
                                    v92 = new Object[1];
                                    v92[0] = var44_25;
                                    v93 = new Object[3];
                                    v93[2] = var52_29;
                                    v93[1] = true;
                                    v93[0] = hS.a * var66_46;
                                    q6.a(v92).j(v93);
                                    v94 = new Object[1];
                                    v94[0] = var44_25;
                                    v95 = new Object[1];
                                    v95[0] = var10_8;
                                    var62_44 += q6.a(v94).h(v95) + 2.0 * hS.a;
                                    v96 = new Object[1];
                                    v96[0] = var44_25;
                                    v97 = new Object[2];
                                    v97[1] = var71_50.substring(var72_51);
                                    v97[0] = var40_23;
                                    var73_52 = q6.a(v96).f(v97);
                                    try {
                                        v98 = new Object[1];
                                        v98[0] = var44_25;
                                        v99 = new Object[2];
                                        v99[1] = var42_24;
                                        v99[0] = var2_2;
                                        q6.a(v98).o(v99);
                                        if (!(var73_52 > var64_45)) break block213;
                                    }
                                    catch (IndexOutOfBoundsException v100) {
                                        throw StringDecryptor.a("r", (Object)v100, (long)7376758083280449837L, (long)var6_3);
                                    }
                                    var64_45 = var73_52;
                                }
                                try {
                                    v101 = var60_42 != false ? 0.6 : 0.55;
                                }
                                catch (IndexOutOfBoundsException v102) {
                                    throw StringDecryptor.a("r", (Object)v102, (long)7376758083280449837L, (long)var6_3);
                                }
                                var66_46 = v101;
                            }
                            try {
                                if (!(var56_35 + var64_45 + 4.0 * hS.a > (double)wo.l.getWindow().getGuiScaledWidth())) break block214;
                            }
                            catch (IndexOutOfBoundsException v103) {
                                throw StringDecryptor.a("r", (Object)v103, (long)7376758083280449837L, (long)var6_3);
                            }
                            var56_35 = this.v - var64_45 - 4.0 * hS.a;
                        }
                        try {
                            if (!(var58_38 + (var62_44 + 2.0 * hS.a) + 2.0 * hS.a > (double)wo.l.getWindow().getGuiScaledHeight())) break block215;
                        }
                        catch (IndexOutOfBoundsException v104) {
                            throw StringDecryptor.a("r", (Object)v104, (long)7376758083280449837L, (long)var6_3);
                        }
                        var58_38 = (double)wo.l.getWindow().getGuiScaledHeight() - (var62_44 + 2.0 * hS.a) - 2.0 * hS.a;
                    }
                    v105 = new Object[6];
                    v105[5] = nL.x.aG.a(new Object[0]);
                    v105[4] = var62_44 + 2.0 * hS.a;
                    v105[3] = var64_45 + 4.0 * hS.a;
                    v105[2] = var58_38 - 4.0 * hS.a;
                    v105[1] = var38_22;
                    v105[0] = var56_35;
                    qj_.g(v105);
                    v106 = new Object[1];
                    v106[0] = var32_19;
                    qj_.d(v106);
                    var66_46 = hS.a * 0.6;
                    var68_47 = var61_43;
                    var69_48 = var68_47.length;
                    for (var70_49 = 0; var70_49 < var69_48; var58_38 += q6.a(v107).h(v108) + 2.0 * hS.a, ++var70_49) {
                        block216: {
                            var71_50 = var68_47[var70_49];
                            var72_51 = 0;
                            try {
                                try {
                                    v109 = var71_50.startsWith(";");
                                }
                                catch (IndexOutOfBoundsException v110) {
                                    throw StringDecryptor.a("r", (Object)v110, (long)7376758083280449837L, (long)var6_3);
                                }
                                if (v109) {
                                }
                                // pseudo: GOTO lbl573
                            }
                            catch (IndexOutOfBoundsException v111) {
                                throw StringDecryptor.a("r", (Object)v111, (long)7376758083280449837L, (long)var6_3);
                            }
                            var66_46 = hS.a * 0.5;
                            var72_51 = 1;
                            try {
                                break block216;
lbl573:
                                // 1 sources

                                v112 = var71_50.startsWith(" - ");
                            }
                            catch (IndexOutOfBoundsException v113) {
                                throw StringDecryptor.a("r", (Object)v113, (long)7376758083280449837L, (long)var6_3);
                            }
                            if (v112) {
                                var66_46 = hS.a * 0.5;
                            }
                        }
                        v114 = new Object[1];
                        v114[0] = var44_25;
                        v115 = new Object[2];
                        v115[1] = var20_13;
                        v115[0] = var66_46;
                        q6.a(v114).k(v115);
                        v116 = new Object[1];
                        v116[0] = var44_25;
                        v117 = new Object[5];
                        v117[4] = var46_26;
                        v117[3] = StringDecryptor.a("r", (Object)new Object[0], (long)7321712292836413778L, (long)var6_3);
                        v117[2] = var58_38 - 2.0 * hS.a;
                        v117[1] = var56_35 + 2.0 * hS.a;
                        v117[0] = var71_50.substring(var72_51);
                        q6.a(v116).j(v117);
                        v107 = new Object[1];
                        v107[0] = var44_25;
                        v108 = new Object[1];
                        v108[0] = var10_8;
                        v118 = new Object[1];
                        v118[0] = var44_25;
                        v119 = new Object[2];
                        v119[1] = var42_24;
                        v119[0] = var2_2;
                        q6.a(v118).o(v119);
                        var66_46 = hS.a * 0.55;
                    }
                    try {
                        break block210;
lbl621:
                        // 1 sources

                        v120 = StringDecryptor.a("r", (Object)new Object[0], (long)7316846411706012018L, (long)var6_3);
                    }
                    catch (IndexOutOfBoundsException v121) {
                        throw StringDecryptor.a("r", (Object)v121, (long)7376758083280449837L, (long)var6_3);
                    }
                    try {
                        if (v120 == false) break block217;
                    }
                    catch (IndexOutOfBoundsException v122) {
                        try {
                            throw StringDecryptor.a("r", (Object)v122, (long)7376758083280449837L, (long)var6_3);
                        }
                        catch (IndexOutOfBoundsException v123) {
                            try {
                                throw StringDecryptor.a("r", (Object)v123, (long)7376758083280449837L, (long)var6_3);
                            }
                            catch (IndexOutOfBoundsException v124) {
                                throw StringDecryptor.a("r", (Object)v124, (long)7376758083280449837L, (long)var6_3);
                            }
                        }
                    }
                    {
                        if (this.b != null) break block218;
                    }
                    this.b = new qj_(dw_.RGBA);
                }
                v125 = new Object[1];
                v125[0] = var30_18;
                this.b.u(v125);
            }
            v126 = new Object[1];
            v126[0] = var24_15;
            this.f(v126);
            for (iw_ var57_41 : this.t) {
                try {
                    v127 = new Object[5];
                    v127[4] = Float.valueOf(var4_6);
                    v127[3] = var36_21;
                    v127[2] = var5_5;
                    v127[1] = var3_4;
                    v127[0] = var2_2;
                    var57_41.a(v127);
                }
                catch (IndexOutOfBoundsException v128) {
                    throw StringDecryptor.a("r", (Object)v128, (long)7376758083280449837L, (long)var6_3);
                }
            }
            try {
                v129 = StringDecryptor.a("r", (Object)new Object[0], (long)7316846411706012018L, (long)var6_3);
            }
            catch (IndexOutOfBoundsException v130) {
                try {
                    throw StringDecryptor.a("r", (Object)v130, (long)7376758083280449837L, (long)var6_3);
                }
                catch (IndexOutOfBoundsException v131) {
                    try {
                        throw StringDecryptor.a("r", (Object)v131, (long)7376758083280449837L, (long)var6_3);
                    }
                    catch (IndexOutOfBoundsException v132) {
                        throw StringDecryptor.a("r", (Object)v132, (long)7376758083280449837L, (long)var6_3);
                    }
                }
            }
            {
                if (v129 == false) break block210;
                var56_36 = StringDecryptor.a("r", (Object)new Object[0], (long)7482106236686440117L, (long)var6_3).b instanceof qs_ != false ? qM.f : qM.e;
            }
            v133 = new Object[1];
            v133[0] = var34_20;
            var56_36.h(v133);
        }
        p_.a(new Object[]{du_.WORLD});
        try {
            v134 = StringDecryptor.a("r", (Object)new Object[0], (long)7208349732175288346L, (long)var6_3);
        }
        catch (IndexOutOfBoundsException v135) {
            throw StringDecryptor.a("r", (Object)v135, (long)7376758083280449837L, (long)var6_3);
        }
        try {
            if (v134 != false) {
                q1.a = false;
            }
        }
        catch (IndexOutOfBoundsException v136) {
            throw StringDecryptor.a("r", (Object)v136, (long)7376758083280449837L, (long)var6_3);
        }
        this.u = null;
        v137 = new Object[2];
        v137[1] = var26_16;
        v137[0] = this.o;
        th_.d(v137);
        p8.b = 1.0f;
        try {
            if (StringDecryptor.a("r", (long)7225968943956137715L, (long)var6_3) != false) return;
            StringDecryptor.a("r", (Object)new int[4], (long)7295698748043751074L, (long)var6_3);
            return;
        }
        catch (IndexOutOfBoundsException v138) {
            throw StringDecryptor.a("r", (Object)v138, (long)7376758083280449837L, (long)var6_3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    public void j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = B ^ l;
        try {
            if (wo.l.gui.screen() == this) {
                this.init();
            }
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-2438537781491824294L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void init() {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v100 = null;
        Object v101 = null;
        Object v102 = null;
        Object v103 = null;
        String v104 = null;
        Object v105 = null;
        Object v106 = null;
        Object v107 = null;
        Object v108 = null;
        double v109 = 0.0;
        Object v11 = null;
        Object v110 = null;
        Object v111 = null;
        double v112 = 0.0;
        Object v113 = null;
        Object v114 = null;
        Object v115 = null;
        Object v116 = null;
        Object v117 = null;
        Object v118 = null;
        Object v119 = null;
        Object v12 = null;
        Object v120 = null;
        Object v121 = null;
        Object v122 = null;
        Object v123 = null;
        Object v124 = null;
        Object v125 = null;
        Object v126 = null;
        Object v127 = null;
        Object v128 = null;
        Object v129 = null;
        Object v13 = null;
        Object v130 = null;
        Object v131 = null;
        Object v132 = null;
        Object v133 = null;
        double v134 = 0.0;
        Object v135 = null;
        Object v136 = null;
        Object v137 = null;
        Object v138 = null;
        Object v139 = null;
        Object v14 = null;
        Object v140 = null;
        Object v141 = null;
        Object v142 = null;
        Object v143 = null;
        Object v144 = null;
        Object v145 = null;
        Object v146 = null;
        Object v147 = null;
        Object v148 = null;
        Object v149 = null;
        Object v15 = null;
        Object v150 = null;
        Object v151 = null;
        Object v152 = null;
        Object v153 = null;
        Object v154 = null;
        Object v155 = null;
        double v156 = 0.0;
        Object v157 = null;
        Object v158 = null;
        Object v159 = null;
        Object v16 = null;
        Object v160 = null;
        Object v161 = null;
        Object v162 = null;
        Object v163 = null;
        Object v164 = null;
        Object v165 = null;
        Object v166 = null;
        Object v167 = null;
        Object v168 = null;
        Object[] v169 = new Object[0];
        Object v17 = null;
        Object[] v170 = new Object[0];
        Object[] v171 = new Object[0];
        Object[] v172 = new Object[0];
        Object[] v173 = new Object[0];
        Object[] v174 = new Object[0];
        Object[] v175 = new Object[0];
        Object[] v176 = new Object[0];
        Object[] v177 = new Object[0];
        Object[] v178 = new Object[0];
        Object[] v179 = new Object[0];
        Object v18 = null;
        Object[] v180 = new Object[0];
        Object[] v181 = new Object[0];
        Object[] v182 = new Object[0];
        Object[] v183 = new Object[0];
        Object[] v184 = new Object[0];
        Object[] v185 = new Object[0];
        Object v186 = null;
        Object v187 = null;
        Object[] v188 = new Object[0];
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object v6 = null;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        double v64 = 0.0;
        Object v65 = null;
        Object v66 = null;
        Object v67 = null;
        Object v68 = null;
        Object v69 = null;
        Object v7 = null;
        Object v70 = null;
        Object v71 = null;
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object v77 = null;
        Object v78 = null;
        Object v79 = null;
        Object v8 = null;
        Object v80 = null;
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        Object v84 = null;
        Object v85 = null;
        double v86 = 0.0;
        Object v87 = null;
        Object v88 = null;
        double v89 = 0.0;
        Object v9 = null;
        Object v90 = null;
        Object v91 = null;
        Object v92 = null;
        Object v93 = null;
        Object v94 = null;
        Object v95 = null;
        Object v96 = null;
        Object v97 = null;
        Object v98 = null;
        Object v99 = null;
        long var11_6 = 0L;
        long var13_7 = 0L;
        long var15_8 = 0L;
        long var17_9 = 0L;
        long var19_10 = 0L;
        long var1_1 = 0L;
        long var21_11 = 0L;
        long var23_12 = 0L;
        long var25_13 = 0L;
        Object var27_36 = null;
        Object var29_37 = null;
        Object var31_38 = null;
        Object var33_39 = null;
        Object var35_40 = null;
        Object var37_41 = null;
        Object var39_42 = null;
        long var3_2 = 0L;
        Object var40_43 = null;
        Object var41_44 = null;
        Object var42_15 = null;
        Object var43_14 = null;
        Object var45_16 = null;
        double var47_18 = 0.0;
        Object var48_20 = null;
        Object var49_22 = null;
        Object var50_23 = null;
        Object var50_24 = null;
        Object var50_25 = null;
        double var50_26 = 0.0;
        Object var51_27 = null;
        Object var51_28 = null;
        Object var51_29 = null;
        Object var52_30 = null;
        double var52_31 = 0.0;
        Object var53_32 = null;
        Object var53_33 = null;
        Object var53_34 = null;
        Object var54_45 = null;
        Object var55_35 = null;
        Object var56_46 = null;
        double var58_47 = 0.0;
        long var5_3 = 0L;
        double var60_48 = 0.0;
        Object var62_49 = null;
        Object var64_50 = null;
        double var66_52 = 0.0;
        Object var67_53 = null;
        Object var68_54 = null;
        Object var70_55 = null;
        Object var72_56 = null;
        Object var74_57 = null;
        Object var76_58 = null;
        Object var78_59 = null;
        long var7_4 = 0L;
        long var9_5 = 0L;
        block221: {
            block220: {
                block219: {
                    block218: {
                        block217: {
                            block216: {
                                block215: {
                                    block214: {
                                        block212: {
                                            block213: {
                                                block222: {
                                                    block207: {
                                                        block204: {
                                                            block206: {
                                                                block205: {
                                                                    v0 = var1_1 = wo.B ^ 93545729934938L;
                                                                    var3_2 = v0 ^ 92871355573748L;
                                                                    var5_3 = v0 ^ 8130907069184L;
                                                                    var7_4 = v0 ^ 56650056443856L;
                                                                    var9_5 = v0 ^ 1255921597640L;
                                                                    var11_6 = v0 ^ 48807792423658L;
                                                                    var13_7 = v0 ^ 20461914995738L;
                                                                    var15_8 = v0 ^ 90790303355680L;
                                                                    var17_9 = v0 ^ 30204623488278L;
                                                                    var19_10 = v0 ^ 46949237134165L;
                                                                    var21_11 = v0 ^ 51318361272868L;
                                                                    var23_12 = v0 ^ 1702755737981L;
                                                                    var25_13 = v0 ^ 2782057301221L;
                                                                    var43_14 = hS.a;
                                                                    v1 = new Object[1];
                                                                    v1[0] = var15_8;
                                                                    hS.a = nL.d(v1);
                                                                    v2 = new Object[1];
                                                                    v2[0] = var15_8;
                                                                    he_.a = nL.d(v2);
                                                                    var42_15 = hS.b();
                                                                    try {
                                                                        if (var43_14 == -1.0) break block204;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v3) {
                                                                        throw new RuntimeException(v3);
                                                                    }
                                                                    var45_16 = hS.a / var43_14;
                                                                    for (ModuleCategory var50_23 : ModuleCategory.values()) {
                                                                        try {
                                                                            try {
                                                                                if (var50_23 == ModuleCategory.Hud) continue;
                                                                            }
                                                                            catch (IndexOutOfBoundsException v4) {
                                                                                throw new RuntimeException(v4);
                                                                            }
                                                                        }
                                                                        catch (IndexOutOfBoundsException v5) {
                                                                            try {
                                                                                throw new RuntimeException(v5);
                                                                            }
                                                                            catch (IndexOutOfBoundsException v6) {
                                                                                try {
                                                                                    throw new RuntimeException(v6);
                                                                                }
                                                                                catch (IndexOutOfBoundsException v7) {
                                                                                    throw new RuntimeException(v7);
                                                                                }
                                                                            }
                                                                        }
                                                                        {
                                                                            if (var50_23 == ModuleCategory.Graph) continue;
                                                                        }
                                                                        try {
                                                                            cfr_temp_0 = var50_23.x - 0.0;
                                                                            v8 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                        }
                                                                        catch (IndexOutOfBoundsException v9) {
                                                                            try {
                                                                                throw new RuntimeException(v9);
                                                                            }
                                                                            catch (IndexOutOfBoundsException v10) {
                                                                                try {
                                                                                    throw new RuntimeException(v10);
                                                                                }
                                                                                catch (IndexOutOfBoundsException v11) {
                                                                                    throw new RuntimeException(v11);
                                                                                }
                                                                            }
                                                                        }
                                                                        {
                                                                            if (v8 < 0) continue;
                                                                            cfr_temp_1 = var50_23.y - 0.0;
                                                                            v12 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                                        }
                                                                        try {
                                                                            if (v12 < 0) continue;
                                                                            var50_23.x *= var45_16;
                                                                            v13 = var50_23;
                                                                        }
                                                                        catch (IndexOutOfBoundsException v14) {
                                                                            throw new RuntimeException(v14);
                                                                        }
                                                                        v13.y *= var45_16;
                                                                    }
                                                                    try {
                                                                        cfr_temp_2 = jq_.a.a - 0.0;
                                                                        v15 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v16) {
                                                                        try {
                                                                            throw new RuntimeException(v16);
                                                                        }
                                                                        catch (IndexOutOfBoundsException v17) {
                                                                            try {
                                                                                throw new RuntimeException(v17);
                                                                            }
                                                                            catch (IndexOutOfBoundsException v18) {
                                                                                throw new RuntimeException(v18);
                                                                            }
                                                                        }
                                                                    }
                                                                    {
                                                                        if (v15 < 0) break block205;
                                                                        cfr_temp_3 = jq_.a.b - 0.0;
                                                                        v19 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                                                                    }
                                                                    try {
                                                                        if (v19 < 0) break block205;
                                                                        jq_.a.a *= var45_16;
                                                                        v20 = jq_.a;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v21) {
                                                                        throw new RuntimeException(v21);
                                                                    }
                                                                    v20.b *= var45_16;
                                                                }
                                                                for (jp_ var48_20 : jq_.b.values()) {
                                                                    try {
                                                                        try {
                                                                            cfr_temp_4 = var48_20.a - 0.0;
                                                                            v22 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                                                        }
                                                                        catch (IndexOutOfBoundsException v23) {
                                                                            throw new RuntimeException(v23);
                                                                        }
                                                                    }
                                                                    catch (IndexOutOfBoundsException v24) {
                                                                        try {
                                                                            throw new RuntimeException(v24);
                                                                        }
                                                                        catch (IndexOutOfBoundsException v25) {
                                                                            try {
                                                                                throw new RuntimeException(v25);
                                                                            }
                                                                            catch (IndexOutOfBoundsException v26) {
                                                                                throw new RuntimeException(v26);
                                                                            }
                                                                        }
                                                                    }
                                                                    {
                                                                        if (v22 < 0) continue;
                                                                        cfr_temp_5 = var48_20.b - 0.0;
                                                                        v27 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 > 0.0 ? 1 : -1);
                                                                    }
                                                                    try {
                                                                        if (v27 < 0) continue;
                                                                        var48_20.a *= var45_16;
                                                                        v28 = var48_20;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v29) {
                                                                        throw new RuntimeException(v29);
                                                                    }
                                                                    v28.b *= var45_16;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (!(kb_.a >= 0.0)) break block206;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v30) {
                                                                        throw new RuntimeException(v30);
                                                                    }
                                                                }
                                                                catch (IndexOutOfBoundsException v31) {
                                                                    try {
                                                                        throw new RuntimeException(v31);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v32) {
                                                                        try {
                                                                            throw new RuntimeException(v32);
                                                                        }
                                                                        catch (IndexOutOfBoundsException v33) {
                                                                            throw new RuntimeException(v33);
                                                                        }
                                                                    }
                                                                }
                                                                {
                                                                    if (!(kb_.b >= 0.0)) break block206;
                                                                }
                                                                kb_.a *= var45_16;
                                                                kb_.b *= var45_16;
                                                            }
                                                            try {
                                                                if (!kb_.d) {
                                                                    kb_.e *= var45_16;
                                                                    kb_.f *= var45_16;
                                                                }
                                                            }
                                                            catch (IndexOutOfBoundsException v34) {
                                                                throw new RuntimeException(v34);
                                                            }
                                                        }
                                                        this.g = false;
                                                        this.h = true;
                                                        this.c = 0.0f;
                                                        this.q.clear();
                                                        this.r.clear();
                                                        v35 = new Object[1];
                                                        v35[0] = var5_3;
                                                        this.e(v35);
                                                        try {
                                                            if (this.a != h__.Normal) break block207;
                                                        }
                                                        catch (IndexOutOfBoundsException v36) {
                                                            throw new RuntimeException(v36);
                                                        }
                                                        var45_16 = (double)nL.e(new Object[0]) * nL.c(new Object[0]) * hS.a;
                                                        var47_18 = (double)nL.e(new Object[0]) * nL.c(new Object[0]) * hS.a;
                                                        var49_22 = ModuleCategory.values();
                                                        var50_24 = ((ModuleCategory[])var49_22).length;
                                                        break block222;
                                                    }
                                                    try {
                                                        v37 = this;
                                                    }
                                                    catch (IndexOutOfBoundsException v38) {
                                                        try {
                                                            throw new RuntimeException(v38);
                                                        }
                                                        catch (IndexOutOfBoundsException v39) {
                                                            throw new RuntimeException(v39);
                                                        }
                                                    }
                                                }
                                                for (var51_27 = 0; var51_27 < var50_24; ++var51_27) {
                                                    block210: {
                                                        block209: {
                                                            block208: {
                                                                var52_30 /* !! */  = var49_22[var51_27];
                                                                try {
                                                                    try {
                                                                        if (var52_30 /* !! */  == ModuleCategory.Hud) continue;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v40) {
                                                                        throw new RuntimeException(v40);
                                                                    }
                                                                }
                                                                catch (IndexOutOfBoundsException v41) {
                                                                    try {
                                                                        throw new RuntimeException(v41);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v42) {
                                                                        throw new RuntimeException(v42);
                                                                    }
                                                                }
                                                                {
                                                                    if (var52_30 /* !! */  == ModuleCategory.Graph) continue;
                                                                }
                                                                try {
                                                                    v43 = new Object[2];
                                                                    v43[1] = var9_5;
                                                                    v43[0] = var52_30 /* !! */ ;
                                                                    if (!this.b(v43)) {
                                                                        continue;
                                                                    }
                                                                }
                                                                catch (IndexOutOfBoundsException v44) {
                                                                    throw new RuntimeException(v44);
                                                                }
                                                                var53_32 = var45_16;
                                                                var55_35 = var47_18;
                                                                if (nL.x.aV.a() == de_.Relative) {
                                                                    var55_35 = ((double)wo.l.getWindow().getGuiScaledHeight() * (1.0 - nL.x.aX.a(new Object[0])) - (double)nL.c(new Object[0]) * hS.a) * 0.5;
                                                                }
                                                                try {
                                                                    cfr_temp_6 = var52_30 /* !! */ .x - 0.0;
                                                                    v45 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
                                                                }
                                                                catch (IndexOutOfBoundsException v46) {
                                                                    try {
                                                                        throw new RuntimeException(v46);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v47) {
                                                                        throw new RuntimeException(v47);
                                                                    }
                                                                }
                                                                {
                                                                    if (v45 < 0) break block208;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (!(var52_30 /* !! */ .y >= 0.0)) break block208;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v48) {
                                                                        throw new RuntimeException(v48);
                                                                    }
                                                                    cfr_temp_7 = var52_30 /* !! */ .x + hS.a - (double)wo.l.getWindow().getGuiScaledWidth();
                                                                    v49 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
                                                                }
                                                                catch (IndexOutOfBoundsException v50) {
                                                                    throw new RuntimeException(v50);
                                                                }
                                                                try {
                                                                    try {
                                                                        if (v49 >= 0) break block208;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v51) {
                                                                        throw new RuntimeException(v51);
                                                                    }
                                                                }
                                                                catch (IndexOutOfBoundsException v52) {
                                                                    try {
                                                                        throw new RuntimeException(v52);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v53) {
                                                                        throw new RuntimeException(v53);
                                                                    }
                                                                }
                                                                {
                                                                    cfr_temp_8 = var52_30 /* !! */ .y + hS.a - (double)wo.l.getWindow().getGuiScaledHeight();
                                                                    // pseudo: if ((cfr_temp_8 == 0.0 ? 0 : (cfr_temp_8 < 0.0 ? -1 : 1)) >= 0) goto lbl332
                                                                }
lbl_1000:
                                                                // 1 sources

                                                                {
                                                                    var53_32 = var52_30 /* !! */ .x;
                                                                    var55_35 = var52_30 /* !! */ .y;
                                                                }
                                                            }
                                                            try {
                                                                v54 = this.q;
                                                                v55 = v56;
                                                                v57 = v56;
                                                                v58 /* !! */  = var52_30 /* !! */ ;
                                                                v59 = null;
                                                                v60 = var45_16;
                                                                v61 = var47_18;
                                                                v62 = var53_32;
                                                                v63 = var55_35;
                                                                v64 = (double)nL.e(new Object[0]) * hS.a;
                                                                if (!nL.x.aL.a().booleanValue()) break block209;
                                                                v65 = var52_30 /* !! */ .scrollOffset;
                                                                break block210;
                                                            }
                                                            catch (IndexOutOfBoundsException v66) {
                                                                throw new RuntimeException(v66);
                                                            }
                                                        }
                                                        v65 = 0.0;
                                                    }
                                                    v55(v58 /* !! */ , v59, v60, v61, v62, v63, v64, var13_7, v65);
                                                    v54.add(v57);
                                                    var45_16 += (double)nL.e(new Object[0]) * (1.0 + nL.c(new Object[0])) * hS.a;
                                                }
                                                var49_22 = new ArrayList<E>();
                                                for (Addon var51_28 : BozeInstance.INSTANCE.getAddons()) {
                                                    block211: {
                                                        var52_30 /* !! */  = var51_28.getCategory();
                                                        try {
                                                            try {
                                                                v67 /* !! */  = var52_30 /* !! */ ;
                                                            }
                                                            catch (IndexOutOfBoundsException v68) {
                                                                throw new RuntimeException(v68);
                                                            }
                                                        }
                                                        catch (IndexOutOfBoundsException v69) {
                                                            try {
                                                                throw new RuntimeException(v69);
                                                            }
                                                            catch (IndexOutOfBoundsException v70) {
                                                                try {
                                                                    throw new RuntimeException(v70);
                                                                }
                                                                catch (IndexOutOfBoundsException v71) {
                                                                    try {
                                                                        throw new RuntimeException(v71);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v72) {
                                                                        throw new RuntimeException(v72);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        {
                                                            if (v67 /* !! */  == null) { /* pseudo: GOTO lbl472 */ }
                                                            if (var51_28.modules.isEmpty()) { /* pseudo: GOTO lbl472 */ }
                                                        }
                                                        var53_34 = jq_.a(new Object[]{var51_28.id});
                                                        var54_45 = var45_16;
                                                        var56_46 = (double)nL.e(new Object[0]) * nL.c(new Object[0]) * hS.a;
                                                        try {
                                                            cfr_temp_9 = var53_34.a - 0.0;
                                                            v73 = cfr_temp_9 == 0.0 ? 0 : (cfr_temp_9 > 0.0 ? 1 : -1);
                                                        }
                                                        catch (IndexOutOfBoundsException v74) {
                                                            try {
                                                                throw new RuntimeException(v74);
                                                            }
                                                            catch (IndexOutOfBoundsException v75) {
                                                                try {
                                                                    throw new RuntimeException(v75);
                                                                }
                                                                catch (IndexOutOfBoundsException v76) {
                                                                    throw new RuntimeException(v76);
                                                                }
                                                            }
                                                        }
                                                        {
                                                            if (v73 < 0) break block211;
                                                            cfr_temp_10 = var53_34.b - 0.0;
                                                            // pseudo: if ((cfr_temp_10 == 0.0 ? 0 : (cfr_temp_10 > 0.0 ? 1 : -1)) < 0) goto lbl428
                                                        }
lbl_1000:
                                                        // 1 sources

                                                        {
                                                            var54_45 = var53_34.a;
                                                            var56_46 = var53_34.b;
                                                        }
                                                    }
                                                    try {
                                                        v77 = this.q;
                                                        v78 = v79;
                                                        v80 = v79;
                                                        v81 /* !! */  = var52_30 /* !! */ ;
                                                        v82 = var51_28.modules;
                                                        v83 = var53_34;
                                                        v84 = null;
                                                        v85 = var45_16;
                                                        v86 = (double)nL.e(new Object[0]) * nL.c(new Object[0]) * hS.a;
                                                        v87 = var54_45;
                                                        v88 = var56_46;
                                                        v89 = (double)nL.e(new Object[0]) * hS.a;
                                                        v90 = nL.x.aL.a() != false ? var53_34.d : 0.0;
                                                    }
                                                    catch (IndexOutOfBoundsException v91) {
                                                        throw new RuntimeException(v91);
                                                    }
                                                    var27_36 = v90;
                                                    var29_37 = v89;
                                                    var31_38 = v88;
                                                    var33_39 = v87;
                                                    var35_40 = v86;
                                                    var37_41 = v85;
                                                    var39_42 = v84;
                                                    var40_43 = v83;
                                                    var41_44 = v82;
                                                    v78((String)v81 /* !! */ , var3_2, (List)var41_44, var40_43, var39_42, var37_41, var35_40, var33_39, var31_38, var29_37, var27_36);
                                                    v77.add(v80);
                                                    var45_16 += (double)nL.e(new Object[0]) * (1.0 + nL.c(new Object[0])) * hS.a;
                                                    try {
                                                        continue;
lbl472:
                                                        // 2 sources

                                                        v92 /* !! */  = var52_30 /* !! */ ;
                                                    }
                                                    catch (IndexOutOfBoundsException v93) {
                                                        throw new RuntimeException(v93);
                                                    }
                                                    try {
                                                        if (v92 /* !! */  != null) continue;
                                                        var49_22.addAll(var51_28.modules);
                                                    }
                                                    catch (IndexOutOfBoundsException v94) {
                                                        throw new RuntimeException(v94);
                                                    }
                                                }
                                                try {
                                                    if (var49_22.isEmpty()) break block212;
                                                }
                                                catch (IndexOutOfBoundsException v95) {
                                                    throw new RuntimeException(v95);
                                                }
                                                var50_25 = jq_.a;
                                                var51_29 = var45_16;
                                                var53_33 = (double)nL.e(new Object[0]) * nL.c(new Object[0]) * hS.a;
                                                try {
                                                    cfr_temp_11 = var50_25.a - 0.0;
                                                    v96 = cfr_temp_11 == 0.0 ? 0 : (cfr_temp_11 > 0.0 ? 1 : -1);
                                                }
                                                catch (IndexOutOfBoundsException v97) {
                                                    try {
                                                        throw new RuntimeException(v97);
                                                    }
                                                    catch (IndexOutOfBoundsException v98) {
                                                        try {
                                                            throw new RuntimeException(v98);
                                                        }
                                                        catch (IndexOutOfBoundsException v99) {
                                                            throw new RuntimeException(v99);
                                                        }
                                                    }
                                                }
                                                {
                                                    if (v96 < 0) break block213;
                                                    cfr_temp_12 = var50_25.b - 0.0;
                                                    // pseudo: if ((cfr_temp_12 == 0.0 ? 0 : (cfr_temp_12 > 0.0 ? 1 : -1)) < 0) goto lbl524
                                                }
lbl_1000:
                                                // 1 sources

                                                {
                                                    var51_29 = var50_25.a;
                                                    var53_33 = var50_25.b;
                                                }
                                            }
                                            try {
                                                v100 = this.q;
                                                v101 = v102;
                                                v103 = v102;
                                                v104 = "Addons";
                                                v105 = var49_22;
                                                v106 = var50_25;
                                                v107 = null;
                                                v108 = var45_16;
                                                v109 = (double)nL.e(new Object[0]) * nL.c(new Object[0]) * hS.a;
                                                v110 = var51_29;
                                                v111 = var53_33;
                                                v112 = (double)nL.e(new Object[0]) * hS.a;
                                                v113 = nL.x.aL.a() != false ? var50_25.d : 0.0;
                                            }
                                            catch (IndexOutOfBoundsException v114) {
                                                throw new RuntimeException(v114);
                                            }
                                            var27_36 = v113;
                                            var29_37 = v112;
                                            var31_38 = v111;
                                            var33_39 = v110;
                                            var35_40 = v109;
                                            var37_41 = v108;
                                            var39_42 = v107;
                                            var40_43 = v106;
                                            var41_44 = v105;
                                            v101(v104, var3_2, (List)var41_44, var40_43, var39_42, var37_41, var35_40, var33_39, var31_38, var29_37, var27_36);
                                            v100.add(v103);
                                            var45_16 += (double)nL.e(new Object[0]) * (1.0 + nL.c(new Object[0])) * hS.a;
                                        }
                                        var50_26 = (double)nL.e(new Object[0]) / 4.0 * hS.a;
                                        var52_31 = (double)nL.e(new Object[0]) / 4.0 * hS.a;
                                        var54_45 = var50_26;
                                        var56_46 = var52_31;
                                        try {
                                            cfr_temp_13 = ModuleCategory.Hud.x - 0.0;
                                            v115 = cfr_temp_13 == 0.0 ? 0 : (cfr_temp_13 > 0.0 ? 1 : -1);
                                        }
                                        catch (IndexOutOfBoundsException v116) {
                                            try {
                                                throw new RuntimeException(v116);
                                            }
                                            catch (IndexOutOfBoundsException v117) {
                                                throw new RuntimeException(v117);
                                            }
                                        }
                                        {
                                            if (v115 < 0) break block214;
                                        }
                                        try {
                                            try {
                                                if (!(ModuleCategory.Hud.y >= 0.0)) break block214;
                                            }
                                            catch (IndexOutOfBoundsException v118) {
                                                throw new RuntimeException(v118);
                                            }
                                            cfr_temp_14 = ModuleCategory.Hud.x + hS.a - (double)wo.l.getWindow().getGuiScaledWidth();
                                            v119 = cfr_temp_14 == 0.0 ? 0 : (cfr_temp_14 < 0.0 ? -1 : 1);
                                        }
                                        catch (IndexOutOfBoundsException v120) {
                                            throw new RuntimeException(v120);
                                        }
                                        try {
                                            try {
                                                if (v119 >= 0) break block214;
                                            }
                                            catch (IndexOutOfBoundsException v121) {
                                                throw new RuntimeException(v121);
                                            }
                                        }
                                        catch (IndexOutOfBoundsException v122) {
                                            try {
                                                throw new RuntimeException(v122);
                                            }
                                            catch (IndexOutOfBoundsException v123) {
                                                throw new RuntimeException(v123);
                                            }
                                        }
                                        {
                                            cfr_temp_15 = ModuleCategory.Hud.y + hS.a - (double)wo.l.getWindow().getGuiScaledHeight();
                                            // pseudo: if ((cfr_temp_15 == 0.0 ? 0 : (cfr_temp_15 < 0.0 ? -1 : 1)) >= 0) goto lbl625
                                        }
lbl_1000:
                                        // 1 sources

                                        {
                                            var54_45 = ModuleCategory.Hud.x;
                                            var56_46 = ModuleCategory.Hud.y;
                                        }
                                    }
                                    try {
                                        v124 = this.r;
                                        v125 = v126;
                                        v127 = v126;
                                        v128 = ModuleCategory.Hud;
                                        v129 = null;
                                        v130 = var50_26;
                                        v131 = var52_31;
                                        v132 = var54_45;
                                        v133 = var56_46;
                                        v134 = (double)nL.e(new Object[0]) * hS.a;
                                        if (!nL.x.aL.a().booleanValue()) break block215;
                                        v135 = ModuleCategory.Hud.scrollOffset;
                                        break block216;
                                    }
                                    catch (IndexOutOfBoundsException v136) {
                                        throw new RuntimeException(v136);
                                    }
                                }
                                v135 = 0.0;
                            }
                            v125(v128, v129, v130, v131, v132, v133, v134, var13_7, v135);
                            v124.add(v127);
                            var58_47 = (double)nL.e(new Object[0]) / 4.0 * hS.a * 2.0 + (double)nL.e(new Object[0]) * hS.a;
                            var60_48 = (double)nL.e(new Object[0]) / 4.0 * hS.a;
                            var62_49 = var58_47;
                            var64_50 = var60_48;
                            try {
                                cfr_temp_16 = ModuleCategory.Graph.x - 0.0;
                                v137 = cfr_temp_16 == 0.0 ? 0 : (cfr_temp_16 > 0.0 ? 1 : -1);
                            }
                            catch (IndexOutOfBoundsException v138) {
                                try {
                                    throw new RuntimeException(v138);
                                }
                                catch (IndexOutOfBoundsException v139) {
                                    throw new RuntimeException(v139);
                                }
                            }
                            {
                                if (v137 < 0) break block217;
                            }
                            try {
                                try {
                                    if (!(ModuleCategory.Graph.y >= 0.0)) break block217;
                                }
                                catch (IndexOutOfBoundsException v140) {
                                    throw new RuntimeException(v140);
                                }
                                cfr_temp_17 = ModuleCategory.Graph.x + hS.a - (double)wo.l.getWindow().getGuiScaledWidth();
                                v141 = cfr_temp_17 == 0.0 ? 0 : (cfr_temp_17 < 0.0 ? -1 : 1);
                            }
                            catch (IndexOutOfBoundsException v142) {
                                throw new RuntimeException(v142);
                            }
                            try {
                                try {
                                    if (v141 >= 0) break block217;
                                }
                                catch (IndexOutOfBoundsException v143) {
                                    throw new RuntimeException(v143);
                                }
                            }
                            catch (IndexOutOfBoundsException v144) {
                                try {
                                    throw new RuntimeException(v144);
                                }
                                catch (IndexOutOfBoundsException v145) {
                                    throw new RuntimeException(v145);
                                }
                            }
                            {
                                cfr_temp_18 = ModuleCategory.Graph.y + hS.a - (double)wo.l.getWindow().getGuiScaledHeight();
                                // pseudo: if ((cfr_temp_18 == 0.0 ? 0 : (cfr_temp_18 < 0.0 ? -1 : 1)) >= 0) goto lbl713
                            }
lbl_1000:
                            // 1 sources

                            {
                                var62_49 = ModuleCategory.Graph.x;
                                var64_50 = ModuleCategory.Graph.y;
                            }
                        }
                        try {
                            v146 = this.r;
                            v147 = v148;
                            v149 = v148;
                            v150 = ModuleCategory.Graph;
                            v151 = null;
                            v152 = var58_47;
                            v153 = var60_48;
                            v154 = var62_49;
                            v155 = var64_50;
                            v156 = (double)nL.e(new Object[0]) * hS.a;
                            if (!nL.x.aL.a().booleanValue()) break block218;
                            v157 = ModuleCategory.Graph.scrollOffset;
                            break block219;
                        }
                        catch (IndexOutOfBoundsException v158) {
                            throw new RuntimeException(v158);
                        }
                    }
                    v157 = 0.0;
                }
                v147(v150, v151, v152, v153, v154, v155, v156, var13_7, v157);
                v146.add(v149);
                for (Module var67_53 : Boze.a((Object[])new Object[0]).a) {
                    try {
                        try {
                            v159 = var67_53 instanceof kf_;
                        }
                        catch (IndexOutOfBoundsException v160) {
                            throw new RuntimeException(v160);
                        }
                    }
                    catch (IndexOutOfBoundsException v161) {
                        try {
                            throw new RuntimeException(v161);
                        }
                        catch (IndexOutOfBoundsException v162) {
                            throw new RuntimeException(v162);
                        }
                    }
                    {
                        if (!v159) continue;
                    }
                    this.s.add((kf_)var67_53);
                }
                var66_52 = (double)wo.l.getWindow().getGuiScaledWidth() * 0.2 * hS.a;
                var68_54 = 20.0 * hS.a;
                try {
                    try {
                        if (kb_.d) { /* pseudo: GOTO lbl791 */ }
                    }
                    catch (IndexOutOfBoundsException v163) {
                        throw new RuntimeException(v163);
                    }
                }
                catch (IndexOutOfBoundsException v164) {
                    try {
                        throw new RuntimeException(v164);
                    }
                    catch (IndexOutOfBoundsException v165) {
                        try {
                            throw new RuntimeException(v165);
                        }
                        catch (IndexOutOfBoundsException v166) {
                            throw new RuntimeException(v166);
                        }
                    }
                }
                {
                    if (kb_.e < 0.0) { /* pseudo: GOTO lbl791 */ }
                }
                try {
                    if (!(kb_.f < 0.0)) { /* pseudo: GOTO lbl800 */ }
lbl791:
                    // 3 sources

                    this.x = new h8("Search", null, (double)wo.l.getWindow().getGuiScaledWidth() * 0.5 - var66_52 * 0.5, (double)wo.l.getWindow().getGuiScaledHeight() - var68_54 * 0.5 - hS.a * 24.0, var66_52, var68_54);
                }
                catch (IndexOutOfBoundsException v167) {
                    throw new RuntimeException(v167);
                }
                try {
                    break block220;
lbl800:
                    // 1 sources

                    this.x = new h8("Search", null, kb_.e, kb_.f, var66_52, var68_54);
                }
                catch (IndexOutOfBoundsException v168) {
                    throw new RuntimeException(v168);
                }
            }
            v169 = new Object[1];
            v169[0] = var19_10;
            v170 = new Object[3];
            v170[2] = var23_12;
            v170[1] = true;
            v170[0] = hS.a * 0.5;
            q6.a(v169).j(v170);
            v171 = new Object[1];
            v171[0] = var19_10;
            v172 = new Object[2];
            v172[1] = "Mode";
            v172[0] = var11_6;
            var70_55 = q6.a(v171).f(v172);
            v173 = new Object[1];
            v173[0] = var19_10;
            v174 = new Object[2];
            v174[1] = "Anarchy";
            v174[0] = var11_6;
            v175 = new Object[1];
            v175[0] = var19_10;
            v176 = new Object[2];
            v176[1] = "Ghost";
            v176[0] = var11_6;
            v177 = new Object[1];
            v177[0] = var19_10;
            v178 = new Object[2];
            v178[1] = "Both";
            v178[0] = var11_6;
            var72_56 = Math.max(q6.a(v173).f(v174), Math.max(q6.a(v175).f(v176), q6.a(v177).f(v178)));
            v179 = new Object[1];
            v179[0] = var19_10;
            v180 = new Object[2];
            v180[1] = "<";
            v180[0] = var11_6;
            v181 = new Object[1];
            v181[0] = var19_10;
            v182 = new Object[2];
            v182[1] = ">";
            v182[0] = var11_6;
            var74_57 = q6.a(v179).f(v180) + q6.a(v181).f(v182);
            var76_58 = 6.0 * hS.a + var70_55 + 12.0 * hS.a + var74_57 + var72_56 + 12.0 * hS.a;
            v183 = new Object[1];
            v183[0] = (double)nL.j(new Object[0]);
            var78_59 = hS.a(v183);
            {
                this.y = new h6((double)wo.l.getWindow().getGuiScaledWidth() - 6.0 * hS.a - var76_58, (double)wo.l.getWindow().getGuiScaledHeight() - 6.0 * hS.a - var78_59, var76_58, var21_11, var78_59);
                v184 = new Object[1];
                v184[0] = var19_10;
                v185 = new Object[1];
                v185[0] = var17_9;
                q6.a(v184).n(v185);
                return;
            }
            if (v37.a != h__.AltManager) return;
            try {
                try {
                    if (!this.k) break block221;
                }
                catch (IndexOutOfBoundsException v186) {
                    throw new RuntimeException(v186);
                }
                this.k = false;
            }
            catch (IndexOutOfBoundsException v187) {
                throw new RuntimeException(v187);
            }
        }
        v188 = new Object[2];
        v188[1] = var25_13;
        v188[0] = new iM(var7_4, k1.x.y);
        this.a(v188);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean mouseClicked(MouseButtonEvent var1_1, boolean var2_2) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v1749898 = null;
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object[] v3 = new Object[0];
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        long var17_10 = 0L;
        Object var19_13 = null;
        Object var20_11 = null;
        Object var22_12 = null;
        Object var24_14 = null;
        Object var25_15 = null;
        Object var25_16 = null;
        Object var25_17 = null;
        Object var26_18 = null;
        Object var26_19 = null;
        Object var27_20 = null;
        long var3_3 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block64: {
            block61: {
                block65: {
                    v0 = var3_3 = wo.B ^ 17103068545965L;
                    var5_4 = v0 ^ 49681140192808L;
                    var7_5 = v0 ^ 81344616453208L;
                    var9_6 = v0 ^ 27136306750499L;
                    var11_7 = v0 ^ 20791453951470L;
                    var13_8 = v0 ^ 81344616453208L;
                    var15_9 = v0 ^ 81344616453208L;
                    var17_10 = v0 ^ 76495456621490L;
                    var20_11 = var1_1.x();
                    var22_12 = var1_1.y();
                    var19_13 = hS.b();
                    var24_14 = var1_1.button();
                    try {
                        if (!this.t.isEmpty()) {
                        }
                    }
                    catch (IndexOutOfBoundsException v1) {
                        throw new RuntimeException(v1);
                    }
                    try {
                        if (!this.k) break block61;
                    }
                    catch (IndexOutOfBoundsException v2) {
                        throw new RuntimeException(v2);
                    }
                    var25_16 = this.s.iterator();
                    break block65;
                    var25_15 = this.t.size() - 1;
                    while (true) {
                        if (var25_15 < 0) {
                            v3 = new Object[1];
                            v3[0] = var9_6;
                            this.c(v3);
                            return true;
                        }
                        var26_18 = (iw_)this.t.get(var25_15);
                        v4 = new Object[4];
                        v4[3] = var24_14;
                        v4[2] = var22_12;
                        v4[1] = var11_7;
                        v4[0] = var20_11;
                        v5 = var26_18.a(v4);
                        {
                            if (true) { // pseudo catch (IndexOutOfBoundsException v6)
                                throw new RuntimeException(v6);
                            }
                        }
                        try {
                            if (v5) {
                                return true;
                            }
                        }
                        catch (IndexOutOfBoundsException v7) {
                            throw new RuntimeException(v7);
                        }
                        --var25_15;
                    }
                }
                while (var25_16.hasNext()) {
                    var26_19 = (kf_)var25_16.next();
                    try {
                        try {
                            v8 = new Object[4];
                            v8[3] = var24_14;
                            v8[2] = var22_12;
                            v8[1] = var17_10;
                            v8[0] = var20_11;
                            v9 = var26_19.e(v8);
                        }
                        catch (IndexOutOfBoundsException v10) {
                            throw new RuntimeException(v10);
                        }
                        if (!v9) continue;
                        return true;
                    }
                    catch (IndexOutOfBoundsException v11) {
                        throw new RuntimeException(v11);
                    }
                }
            }
            (new Object[1])[0] = var5_4;
            for (var25_17 = this.a(v1749898).size() - 1; var25_17 >= 0; --var25_17) {
                v12 = new Object[1];
                v12[0] = var5_4;
                var26_19 = (hS)this.a(v12).get(var25_17);
                v13 = new Object[4];
                v13[3] = var24_14;
                v13[2] = var15_9;
                v13[1] = var22_12;
                v13[0] = var20_11;
                v14 = var26_19.a(v13);
                {
                    if (true) { // pseudo catch (IndexOutOfBoundsException v15)
                        throw new RuntimeException(v15);
                    }
                }
                if (!v14) continue;
                try {
                    block66: {
                        break block66;
                        if (true) { // pseudo catch (IndexOutOfBoundsException v16)
                            throw new RuntimeException(v16);
                        }
                    }
                    if (this.k != false) return true;
                    // pseudo: GOTO lbl136
                }
                catch (IndexOutOfBoundsException v17) {
                    try {
                        throw new RuntimeException(v17);
lbl136:
                        // 2 sources

                        v18 = new Object[1];
                        v18[0] = var5_4;
                        this.a(v18).remove(var25_17);
                        v19 = new Object[1];
                        v19[0] = var5_4;
                        this.a(v19).add(var26_19);
                        return true;
                    }
                    catch (MatchException v20) {
                        throw new RuntimeException(v20);
                    }
                }
                catch (IndexOutOfBoundsException var27_20) {
                    // empty catch block
                }
                return true;
            }
            try {
                if (!nL.x.aP.a().booleanValue()) break block64;
                v21 = this;
                // pseudo: GOTO lbl163
            }
            catch (IndexOutOfBoundsException v22) {
                throw new RuntimeException(v22);
lbl163:
                // 1 sources

                try {
                    if (v21.x == null) break block64;
                    // pseudo: GOTO lbl171
                }
                catch (IndexOutOfBoundsException v23) {
                    throw new RuntimeException(v23);
lbl171:
                    // 1 sources

                    try {
                        v24 = this;
                        // pseudo: GOTO lbl189
                    }
                    catch (IndexOutOfBoundsException v25) {
                        try {
                            throw new RuntimeException(v25);
                        }
                        catch (IndexOutOfBoundsException v26) {
                            try {
                                throw new RuntimeException(v26);
                            }
                            catch (IndexOutOfBoundsException v27) {
                                throw new RuntimeException(v27);
                            }
                        }
lbl189:
                        // 2 sources

                        v28 = new Object[4];
                        v28[3] = var24_14;
                        v28[2] = var7_5;
                        v28[1] = var22_12;
                        v28[0] = var20_11;
                        if (v24.x.a(v28)) {
                            return true;
                        }
                    }
                }
            }
        }
        try {
            try {
                if (this.y == null) return super.mouseClicked(var1_1, var2_2);
            }
            catch (IndexOutOfBoundsException v29) {
                throw new RuntimeException(v29);
            }
            v30 = this.k;
            // pseudo: GOTO lbl216
        }
        catch (IndexOutOfBoundsException v31) {
            throw new RuntimeException(v31);
lbl216:
            // 1 sources

            try {
                if (v30 != false) return super.mouseClicked(var1_1, var2_2);
                // pseudo: GOTO lbl224
            }
            catch (IndexOutOfBoundsException v32) {
                throw new RuntimeException(v32);
lbl224:
                // 1 sources

                try {
                    v33 = new Object[4];
                    v33[3] = var24_14;
                    v33[2] = var13_8;
                    v33[1] = var22_12;
                    v33[0] = var20_11;
                    v34 = this.y.a(v33);
                    // pseudo: GOTO lbl250
                }
                catch (IndexOutOfBoundsException v35) {
                    try {
                        throw new RuntimeException(v35);
                    }
                    catch (IndexOutOfBoundsException v36) {
                        try {
                            throw new RuntimeException(v36);
                        }
                        catch (IndexOutOfBoundsException v37) {
                            throw new RuntimeException(v37);
                        }
                    }
lbl250:
                    // 2 sources

                    if (v34 == false) return super.mouseClicked(var1_1, var2_2);
                    return true;
                }
            }
        }
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent mouseButtonEvent) {
        int n;
        double d;
        double d9;
        long l;
        long l10;
        block9: {
            long l11;
            long l12 = l11 = B ^ 0x44C5A44692C9L;
            long l13 = l12 ^ 0x57B76378EC0AL;
            l10 = l12 ^ 0x6664F0A3474CL;
            l = l12 ^ 0x39AC63D5DA32L;
            d9 = mouseButtonEvent.x();
            d = mouseButtonEvent.y();
            int[] nArray = hS.b();
            n = mouseButtonEvent.button();
            for (Object object : this.t) {
                try {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = n;
                    objectArray[1] = d;
                    objectArray[0] = d9;
                    ((iw_)object).c(objectArray);
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw new RuntimeException(indexOutOfBoundsException);
                }
            }
            try {
                if (!this.k) break block9;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw new RuntimeException(indexOutOfBoundsException);
            }
            for (Object object : this.s) {
                try {
                    Object[] objectArray = new Object[4];
                    objectArray[3] = n;
                    objectArray[2] = d;
                    objectArray[1] = d9;
                    objectArray[0] = l13;
                    ((kf_)object).J(objectArray);
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw new RuntimeException(indexOutOfBoundsException);
                }
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        for (Object object : this.a(objectArray)) {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n;
            objectArray2[2] = l;
            objectArray2[1] = d;
            objectArray2[0] = d9;
            ((hS)object).b(objectArray2);
        }
        return super.mouseReleased(mouseButtonEvent);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean mouseDragged(MouseButtonEvent mouseButtonEvent, double d, double d9) {
        long l;
        long l10 = l = B ^ 0x5DD4C0B1350CL;
        long l11 = l10 ^ 0x7F759454E089L;
        long l12 = l10 ^ 0x42774B0DEA84L;
        long l13 = l10 ^ 0x7C8CA3B95D7L;
        long l14 = l10 ^ 0x42774B0DEA84L;
        double d10 = mouseButtonEvent.x();
        double d11 = mouseButtonEvent.y();
        int n = mouseButtonEvent.button();
        int[] nArray = hS.b();
        for (int i = this.t.size() - 1; i >= 0; --i) {
            boolean bl;
            ArrayList arrayList;
            try {
                arrayList = this.t;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                try {
                    throw new RuntimeException(indexOutOfBoundsException);
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                    throw new RuntimeException(indexOutOfBoundsException2);
                }
            }
            {
                Object[] objectArray = new Object[6];
                objectArray[5] = d9;
                objectArray[4] = l13;
                objectArray[3] = d;
                objectArray[2] = n;
                objectArray[1] = d11;
                objectArray[0] = d10;
                bl = ((iw_)arrayList.get(i)).b(objectArray);
            }
            if (!bl) continue;
            return true;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        for (hS hS2 : this.a(objectArray)) {
            try {
                boolean bl;
                try {
                    Object[] objectArray2 = new Object[6];
                    objectArray2[5] = l14;
                    objectArray2[4] = d9;
                    objectArray2[3] = d;
                    objectArray2[2] = n;
                    objectArray2[1] = d11;
                    objectArray2[0] = d10;
                    bl = hS2.b(objectArray2);
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw new RuntimeException(indexOutOfBoundsException);
                }
                if (!bl) continue;
                return true;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw new RuntimeException(indexOutOfBoundsException);
            }
        }
        try {
            try {
                if (nL.x.aP.a() == false) return super.mouseDragged(mouseButtonEvent, d, d9);
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw new RuntimeException(indexOutOfBoundsException);
            }
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            try {
                throw new RuntimeException(indexOutOfBoundsException);
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException3) {
                try {
                    throw new RuntimeException(indexOutOfBoundsException3);
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException4) {
                    try {
                        throw new RuntimeException(indexOutOfBoundsException4);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException5) {
                        try {
                            throw new RuntimeException(indexOutOfBoundsException5);
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException6) {
                            throw new RuntimeException(indexOutOfBoundsException6);
                        }
                    }
                }
            }
        }
        {
            if (this.x == null) return super.mouseDragged(mouseButtonEvent, d, d9);
        }
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = l12;
        objectArray3[4] = d9;
        objectArray3[3] = d;
        objectArray3[2] = n;
        objectArray3[1] = d11;
        objectArray3[0] = d10;
        if (!this.x.b(objectArray3)) return super.mouseDragged(mouseButtonEvent, d, d9);
        return true;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean mouseScrolled(double var1_1, double var3_2, double var5_3, double var7_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean keyPressed(KeyEvent var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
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
        Object v20 = null;
        Object[] v21 = new Object[0];
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        boolean v25 = false;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object[] v51 = new Object[0];
        Object v52 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        Object var18_18 = null;
        Object var19_19 = null;
        Object var20_20 = null;
        Object var21_12 = null;
        Object var22_10 = null;
        Object var23_11 = null;
        Object var24_13 = null;
        Object var25_14 = null;
        Object var25_15 = null;
        Object var26_17 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block96: {
            block94: {
                block93: {
                    v0 = var2_2 = wo.B ^ 101393424061920L;
                    var4_3 = v0 ^ 139183446540389L;
                    var6_4 = v0 ^ 106012809933975L;
                    var8_5 = v0 ^ 48068291475251L;
                    var10_6 = v0 ^ 70081945132285L;
                    var12_7 = v0 ^ 32853025578176L;
                    var14_8 = v0 ^ 82563376476782L;
                    var16_9 = v0 ^ 32853025578176L;
                    var22_10 = var1_1.key();
                    var23_11 = var1_1.scancode();
                    var21_12 = hS.b();
                    var24_13 = var1_1.modifiers();
                    try {
                        v1 = var22_10;
                        v2 = 256;
                    }
                    catch (IndexOutOfBoundsException v3) {
                        try {
                            throw new RuntimeException(v3);
                        }
                        catch (IndexOutOfBoundsException v4) {
                            try {
                                throw new RuntimeException(v4);
                            }
                            catch (IndexOutOfBoundsException v5) {
                                try {
                                    throw new RuntimeException(v5);
                                }
                                catch (IndexOutOfBoundsException v6) {
                                    try {
                                        throw new RuntimeException(v6);
                                    }
                                    catch (IndexOutOfBoundsException v7) {
                                        try {
                                            throw new RuntimeException(v7);
                                        }
                                        catch (IndexOutOfBoundsException v8) {
                                            throw new RuntimeException(v8);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    {
                        if (v1 != v2) break block93;
                        v9 = this.shouldCloseOnEsc();
                    }
                    if (!v9) break block93;
                    if (!this.t.isEmpty()) {
                        v10 = new Object[1];
                        v10[0] = var14_8;
                        this.c(v10);
                        return true;
                    }
                    try {
                        try {
                            if (nL.x.aI.a(new Object[0]) <= 0) break block93;
                        }
                        catch (IndexOutOfBoundsException v11) {
                            throw new RuntimeException(v11);
                        }
                    }
                    catch (IndexOutOfBoundsException v12) {
                        try {
                            throw new RuntimeException(v12);
                        }
                        catch (IndexOutOfBoundsException v13) {
                            throw new RuntimeException(v13);
                        }
                    }
                    {
                        // pseudo: if (this.g) goto lbl80
                    }
lbl_1000:
                    // 1 sources

                    {
                        this.g = true;
                        var25_14 = Math.min(1.0f, Math.max(0.0f, this.c));
                        this.f = System.currentTimeMillis() - (long)((1.0f - var25_14) * (float)nL.x.aI.a(new Object[0]).intValue());
                        return true;
                    }
                }
                try {
                    v14 = 86;
                }
                catch (IndexOutOfBoundsException v15) {
                    throw new RuntimeException(v15);
                }
                try {
                    if (var22_10 != v14) break block94;
                }
                catch (IndexOutOfBoundsException v16) {
                    try {
                        throw new RuntimeException(v16);
                    }
                    catch (IndexOutOfBoundsException v17) {
                        try {
                            throw new RuntimeException(v17);
                        }
                        catch (IndexOutOfBoundsException v18) {
                            try {
                                throw new RuntimeException(v18);
                            }
                            catch (IndexOutOfBoundsException v19) {
                                try {
                                    throw new RuntimeException(v19);
                                }
                                catch (IndexOutOfBoundsException v20) {
                                    throw new RuntimeException(v20);
                                }
                            }
                        }
                    }
                }
                {
                    v21 = new Object[2];
                    v21[1] = var6_4;
                    v21[0] = var24_13;
                    v22 = this.c(v21);
                    if (!v22) break block94;
                }
                if (this.x != null) {
                    v23 = this.x;
                    try {
                        if (!v23.g(new Object[0])) { /* pseudo: break block95 */ }
                    }
                    catch (IndexOutOfBoundsException v24) {
                        throw new RuntimeException(v24);
                    }
                    v25 = true;
                } else {
                    v25 = false;
                }
                var25_15 = v25;
                try {
                    v26 = this.t.isEmpty();
                }
                catch (IndexOutOfBoundsException v27) {
                    try {
                        throw new RuntimeException(v27);
                    }
                    catch (IndexOutOfBoundsException v28) {
                        try {
                            throw new RuntimeException(v28);
                        }
                        catch (IndexOutOfBoundsException v29) {
                            try {
                                throw new RuntimeException(v29);
                            }
                            catch (IndexOutOfBoundsException v30) {
                                try {
                                    throw new RuntimeException(v30);
                                }
                                catch (IndexOutOfBoundsException v31) {
                                    try {
                                        throw new RuntimeException(v31);
                                    }
                                    catch (IndexOutOfBoundsException v32) {
                                        throw new RuntimeException(v32);
                                    }
                                }
                            }
                        }
                    }
                }
                {
                    if (!v26) break block94;
                    // pseudo: if (ti_.a) goto lbl175
                }
lbl_1000:
                // 1 sources

                {
                    if (!var25_15) {
                        v33 = new Object[1];
                        v33[0] = var10_6;
                        this.l(v33);
                        return true;
                    }
                }
            }
            try {
                v34 = this.t.isEmpty();
            }
            catch (IndexOutOfBoundsException v35) {
                throw new RuntimeException(v35);
            }
            try {
                if (v34) break block96;
            }
            catch (IndexOutOfBoundsException v36) {
                try {
                    throw new RuntimeException(v36);
                }
                catch (IndexOutOfBoundsException v37) {
                    try {
                        throw new RuntimeException(v37);
                    }
                    catch (IndexOutOfBoundsException v38) {
                        throw new RuntimeException(v38);
                    }
                }
            }
            {
                v39 = this.t;
                v40 = new Object[4];
                v40[3] = var24_13;
                v40[2] = var23_11;
                v40[1] = var22_10;
                v40[0] = var8_5;
                if (!((iw_)v39.get(this.t.size() - 1)).d(v40)) break block96;
                return true;
            }
        }
        v41 = new Object[1];
        v41[0] = var4_3;
        for (hS var26_17 : this.a(v41)) {
            try {
                try {
                    v42 = new Object[4];
                    v42[3] = var24_13;
                    v42[2] = var23_11;
                    v42[1] = var22_10;
                    v42[0] = var12_7;
                    v43 = var26_17.d(v42);
                }
                catch (IndexOutOfBoundsException v44) {
                    throw new RuntimeException(v44);
                }
                if (!v43) continue;
                return true;
            }
            catch (IndexOutOfBoundsException v45) {
                throw new RuntimeException(v45);
            }
        }
        try {
            try {
                if (nL.x.aP.a() == false) return super.keyPressed(var1_1);
            }
            catch (IndexOutOfBoundsException v46) {
                throw new RuntimeException(v46);
            }
        }
        catch (IndexOutOfBoundsException v47) {
            try {
                throw new RuntimeException(v47);
            }
            catch (IndexOutOfBoundsException v48) {
                try {
                    throw new RuntimeException(v48);
                }
                catch (IndexOutOfBoundsException v49) {
                    throw new RuntimeException(v49);
                }
            }
        }
        {
            if (this.x == null) return super.keyPressed(var1_1);
        }
        v50 = this.x;
        var18_18 = var24_13;
        var19_19 = var23_11;
        var20_20 = var22_10;
        try {
            v51 = new Object[4];
            v51[3] = var18_18;
            v51[2] = var19_19;
            v51[1] = var20_20;
            v51[0] = var16_9;
            if (v50.d(v51)) {
                return true;
            }
        }
        catch (IndexOutOfBoundsException v52) {
            throw new RuntimeException(v52);
        }
        this.x.k = false;
        return super.keyPressed(var1_1);
    }

    @Override
    public boolean keyReleased(KeyEvent keyEvent) {
        long l;
        long l10 = l = B ^ 0x7ED6027D0624L;
        long l11 = l10 ^ 0x5C775698D3A1L;
        long l12 = l10 ^ 0x4189CBFF8636L;
        int n = keyEvent.key();
        int n10 = keyEvent.scancode();
        int n11 = keyEvent.modifiers();
        int[] nArray = hS.b();
        for (Object object : this.t) {
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = n11;
                objectArray[1] = (double)n10;
                objectArray[0] = (double)n;
                ((iw_)object).c(objectArray);
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw new RuntimeException(indexOutOfBoundsException);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        for (Object object : this.a(objectArray)) {
            try {
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = n11;
                objectArray2[2] = n10;
                objectArray2[1] = l12;
                objectArray2[0] = n;
                ((hS)object).e(objectArray2);
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw new RuntimeException(indexOutOfBoundsException);
            }
        }
        return super.keyReleased(keyEvent);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void k(Object[] objectArray) {
        block6: {
            ArrayList arrayList;
            long l;
            int n;
            block5: {
                n = (Integer)objectArray[0];
                long l10 = (Long)objectArray[1];
                l = (l10 = B ^ l10) ^ 0x407E113208CDL;
                CallSite callSite = StringDecryptor.a("r", (long)-1048944536877855030L, (long)l10);
                try {
                    arrayList = this.t;
                    if (callSite == null) break block5;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-942168393876200034L, (long)l10);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException2, (long)-942168393876200034L, (long)l10);
                    }
                }
                {
                    if (arrayList.isEmpty()) break block6;
                }
                arrayList = this.t.get(this.t.size() - 1);
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = n;
            objectArray2[0] = l;
            ((iw_)((Object)arrayList)).d(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onClose() {
        block25: {
            block24: {
                wo wo2;
                long l;
                long l10;
                block23: {
                    Hud hud;
                    boolean bl;
                    boolean bl2;
                    long l11;
                    long l12 = l11 = B ^ 0x7A6BDD6C2FDFL;
                    l10 = l12 ^ 0x10EAFAFA797CL;
                    long l13 = l12 ^ 0x618A55ECF4B0L;
                    l = l12 ^ 0x40DB6CCAEA13L;
                    int[] nArray = hS.b();
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l13;
                    objectArray[0] = dI.Normal;
                    th_.d(objectArray);
                    int[] nArray2 = nArray;
                    try {
                        bl2 = this.z;
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        try {
                            throw new RuntimeException(indexOutOfBoundsException);
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                            try {
                                throw new RuntimeException(indexOutOfBoundsException2);
                            }
                            catch (IndexOutOfBoundsException indexOutOfBoundsException3) {
                                throw new RuntimeException(indexOutOfBoundsException3);
                            }
                        }
                    }
                    {
                        if (!bl2) break block23;
                        this.z = false;
                        bl = wo.l.gui.hud.isHidden();
                    }
                    try {
                        if (!bl) break block23;
                        hud = wo.l.gui.hud;
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw new RuntimeException(indexOutOfBoundsException);
                    }
                    hud.toggle();
                }
                for (Module module : Boze.a((Object[])new Object[0]).a) {
                    for (Option option : module.a(new Object[0])) {
                        boolean bl;
                        try {
                            bl = option instanceof rY;
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                            throw new RuntimeException(indexOutOfBoundsException);
                        }
                        if (!bl) continue;
                        rY rY2 = (rY)option;
                        rY2.c(new Object[]{false});
                    }
                }
                try {
                    wo2 = this;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw new RuntimeException(indexOutOfBoundsException);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException4) {
                        throw new RuntimeException(indexOutOfBoundsException4);
                    }
                }
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = 1000.0;
                    objectArray[0] = l;
                    if (!wo2.d.a(objectArray)) break block24;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = true;
                sY.e(objectArray);
                this.d.a(new Object[0]);
            }
            try {
                try {
                    if (this.x == null) break block25;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw new RuntimeException(indexOutOfBoundsException);
                }
                this.x.k = true;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw new RuntimeException(indexOutOfBoundsException);
            }
        }
        super.onClose();
    }

    @Override
    public boolean shouldCloseOnEsc() {
        boolean bl;
        block3: {
            block2: {
                long l = B ^ 0x60F6E6953F1FL;
                int[] nArray = hS.b();
                try {
                    if (ti_.a) break block2;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw new RuntimeException(indexOutOfBoundsException);
                }
                bl = true;
                break block3;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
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
    private void l(Object[] objectArray) {
        String[] stringArray;
        long l = (Long)objectArray[0];
        long l10 = (l = B ^ l) ^ 0x6B0C447B93C4L;
        String string = GLFW.glfwGetClipboardString((long)wo.l.getWindow().handle());
        CallSite callSite = StringDecryptor.a("r", (long)-3628741045253295585L, (long)l);
        try {
            if (string == null) return;
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-3586616374540396213L, (long)l);
        }
        try {
            try {
                if (string.isEmpty()) {
                    return;
                }
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-3586616374540396213L, (long)l);
            }
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-3586616374540396213L, (long)l);
        }
        String[] stringArray2 = stringArray = string.trim().split("\\s+");
        int n = stringArray2.length;
        int n10 = 0;
        while (n10 < n) {
            block35: {
                String string2;
                block36: {
                    string2 = stringArray2[n10];
                    try {
                        try {
                            if (string2.length() != 10) break block35;
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                            throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-3586616374540396213L, (long)l);
                        }
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        try {
                            throw StringDecryptor.a("r", (Object)indexOutOfBoundsException, (long)-3586616374540396213L, (long)l);
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                            try {
                                throw StringDecryptor.a("r", (Object)indexOutOfBoundsException2, (long)-3586616374540396213L, (long)l);
                            }
                            catch (IndexOutOfBoundsException indexOutOfBoundsException3) {
                                try {
                                    throw StringDecryptor.a("r", (Object)indexOutOfBoundsException3, (long)-3586616374540396213L, (long)l);
                                }
                                catch (IndexOutOfBoundsException indexOutOfBoundsException4) {
                                    try {
                                        throw StringDecryptor.a("r", (Object)indexOutOfBoundsException4, (long)-3586616374540396213L, (long)l);
                                    }
                                    catch (IndexOutOfBoundsException indexOutOfBoundsException5) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)indexOutOfBoundsException5, (long)-3586616374540396213L, (long)l);
                                        }
                                        catch (IndexOutOfBoundsException indexOutOfBoundsException6) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)indexOutOfBoundsException6, (long)-3586616374540396213L, (long)l);
                                            }
                                            catch (IndexOutOfBoundsException indexOutOfBoundsException7) {
                                                throw StringDecryptor.a("r", (Object)indexOutOfBoundsException7, (long)-3586616374540396213L, (long)l);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    {
                        if (string2.startsWith("CF")) break block36;
                    }
                    if (string2.startsWith("PS")) break block36;
                    String string3 = string2;
                    if (!string3.startsWith("PR")) break block35;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = string2;
                objectArray2[0] = l10;
                eU.g(objectArray2);
            }
            ++n10;
        }
    }

    static {
        B = 41094821286825L;
        long l = B ^ 0x638C5B285658L;
        E = new HashMap(13);
        wo.b((Module[])new Module[3]);
        i = false;
        j = new wo();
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

