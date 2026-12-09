/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import dev.boze.api.addon.AddonDispatcher;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.e0;
import dev.boze.client.e1;
import dev.boze.client.e2;
import dev.boze.client.e3;
import dev.boze.client.e4;
import dev.boze.client.e6;
import dev.boze.client.e7;
import dev.boze.client.e8;
import dev.boze.client.e9;
import dev.boze.client.eA;
import dev.boze.client.eB;
import dev.boze.client.eC;
import dev.boze.client.eD;
import dev.boze.client.eE;
import dev.boze.client.eF;
import dev.boze.client.eG;
import dev.boze.client.eH;
import dev.boze.client.eI;
import dev.boze.client.eJ;
import dev.boze.client.eK;
import dev.boze.client.eL;
import dev.boze.client.eM;
import dev.boze.client.eN;
import dev.boze.client.eO;
import dev.boze.client.eP;
import dev.boze.client.eQ;
import dev.boze.client.eR;
import dev.boze.client.eS;
import dev.boze.client.eT;
import dev.boze.client.eU;
import dev.boze.client.eV;
import dev.boze.client.eW;
import dev.boze.client.eX;
import dev.boze.client.eY;
import dev.boze.client.eZ;
import dev.boze.client.e_;
import dev.boze.client.ei_;
import dev.boze.client.ek_;
import dev.boze.client.el_;
import dev.boze.client.em_;
import dev.boze.client.en_;
import dev.boze.client.eo_;
import dev.boze.client.ep_;
import dev.boze.client.eq_;
import dev.boze.client.er_;
import dev.boze.client.es_;
import dev.boze.client.et_;
import dev.boze.client.eu_;
import dev.boze.client.ev_;
import dev.boze.client.ew_;
import dev.boze.client.ex_;
import dev.boze.client.ey_;
import dev.boze.client.ez_;
import dev.boze.client.fA;
import dev.boze.client.fB;
import dev.boze.client.fa_;
import dev.boze.client.fb_;
import dev.boze.client.fc_;
import dev.boze.client.fd_;
import dev.boze.client.fe_;
import dev.boze.client.ff_;
import dev.boze.client.fg_;
import dev.boze.client.fh_;
import dev.boze.client.fi_;
import dev.boze.client.fj_;
import dev.boze.client.fk_;
import dev.boze.client.fl_;
import dev.boze.client.fm_;
import dev.boze.client.fn_;
import dev.boze.client.fo_;
import dev.boze.client.fp_;
import dev.boze.client.fq_;
import dev.boze.client.fr_;
import dev.boze.client.fs_;
import dev.boze.client.ft_;
import dev.boze.client.fu_;
import dev.boze.client.fv_;
import dev.boze.client.fw_;
import dev.boze.client.fx_;
import dev.boze.client.fy_;
import dev.boze.client.fz_;
import dev.boze.client.sH;
import dev.boze.client.wr;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class fC
implements MinecraftAccess {
    private final CommandDispatcher a = AddonDispatcher.dispatcher;
    private final SharedSuggestionProvider b = new wr(l);
    private final List c = new ArrayList();
    private final Map d = new HashMap();
    private static final long e = 3416002576234L;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object[] v17 = new Object[0];
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v20 = new Object[0];
        Object[] v21 = new Object[0];
        Object[] v22 = new Object[0];
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object[] v26 = new Object[0];
        Object[] v27 = new Object[0];
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object[] v36 = new Object[0];
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object[] v40 = new Object[0];
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object[] v43 = new Object[0];
        Object[] v44 = new Object[0];
        Object[] v45 = new Object[0];
        Object[] v46 = new Object[0];
        Object[] v47 = new Object[0];
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object[] v50 = new Object[0];
        Object[] v51 = new Object[0];
        Object[] v52 = new Object[0];
        Object[] v53 = new Object[0];
        Object[] v54 = new Object[0];
        Object[] v55 = new Object[0];
        Object[] v56 = new Object[0];
        Object[] v57 = new Object[0];
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v60 = new Object[0];
        Object[] v61 = new Object[0];
        Object[] v62 = new Object[0];
        Object[] v63 = new Object[0];
        Object[] v64 = new Object[0];
        Object[] v65 = new Object[0];
        Object[] v66 = new Object[0];
        Object[] v67 = new Object[0];
        Object[] v68 = new Object[0];
        Object[] v69 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v70 = new Object[0];
        Object[] v71 = new Object[0];
        Object[] v72 = new Object[0];
        Object[] v73 = new Object[0];
        Object[] v74 = new Object[0];
        Object[] v75 = new Object[0];
        Object[] v76 = new Object[0];
        Object[] v77 = new Object[0];
        Object[] v78 = new Object[0];
        Object[] v79 = new Object[0];
        Object[] v8 = new Object[0];
        Object[] v80 = new Object[0];
        Object[] v81 = new Object[0];
        Object[] v82 = new Object[0];
        Object[] v83 = new Object[0];
        Object v84 = null;
        Object v85 = null;
        boolean v86 = false;
        Object[] v9 = new Object[0];
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        block21: {
            block22: {
                block17: {
                    block19: {
                        block20: {
                            block18: {
                                block16: {
                                    var2_2 = (Long)var1_1[0];
                                    var4_3 = (var2_2 = fC.e ^ var2_2) ^ 54896552398682L;
                                    v0 = StringDecryptor.a("r", (long)-4110379360938701130L, (long)var2_2);
                                    v1 = new Object[2];
                                    v1[1] = new en_();
                                    v1[0] = var4_3;
                                    this.d(v1);
                                    v2 = new Object[2];
                                    v2[1] = ep_.f;
                                    v2[0] = var4_3;
                                    this.d(v2);
                                    var6_4 = v0;
                                    v3 = sH.a();
                                    if (var6_4 == false) break block18;
                                    try {
                                        if (!v3) break block16;
                                    }
                                    catch (MatchException v4) {
                                        throw v4;
                                    }
                                    catch (MatchException v5) {
                                        throw v5;
                                    }
                                    v6 = new Object[2];
                                    v6[1] = new er_();
                                    v6[0] = var4_3;
                                    this.d(v6);
                                }
                                v7 = new Object[2];
                                v7[1] = new es_();
                                v7[0] = var4_3;
                                this.d(v7);
                                v8 = new Object[2];
                                v8[1] = new et_();
                                v8[0] = var4_3;
                                this.d(v8);
                                v9 = new Object[2];
                                v9[1] = new eu_();
                                v9[0] = var4_3;
                                this.d(v9);
                                v10 = new Object[2];
                                v10[1] = new ey_();
                                v10[0] = var4_3;
                                this.d(v10);
                                v11 = new Object[2];
                                v11[1] = new ez_();
                                v11[0] = var4_3;
                                this.d(v11);
                                v12 = new Object[2];
                                v12[1] = new eB();
                                v12[0] = var4_3;
                                this.d(v12);
                                v13 = new Object[2];
                                v13[1] = new eD();
                                v13[0] = var4_3;
                                this.d(v13);
                                v14 = new Object[2];
                                v14[1] = new eG();
                                v14[0] = var4_3;
                                this.d(v14);
                                v15 = new Object[2];
                                v15[1] = new eI();
                                v15[0] = var4_3;
                                this.d(v15);
                                v16 = var6_4;
                                if (var2_2 < 0L) break block19;
                                if (v16 == false) break block20;
                                v3 = ei_.b;
                            }
                            if (v3) {
                                v17 = new Object[2];
                                v17[1] = new eE();
                                v17[0] = var4_3;
                                this.d(v17);
                            }
                            v18 = new Object[2];
                            v18[1] = new eJ();
                            v18[0] = var4_3;
                            this.d(v18);
                            v19 = new Object[2];
                            v19[1] = new eK();
                            v19[0] = var4_3;
                            this.d(v19);
                            v20 = new Object[2];
                            v20[1] = new eM();
                            v20[0] = var4_3;
                            this.d(v20);
                            v21 = new Object[2];
                            v21[1] = new e0();
                            v21[0] = var4_3;
                            this.d(v21);
                            v22 = new Object[2];
                            v22[1] = new e2();
                            v22[0] = var4_3;
                            this.d(v22);
                            v23 = new Object[2];
                            v23[1] = new eQ();
                            v23[0] = var4_3;
                            this.d(v23);
                            v24 = new Object[2];
                            v24[1] = new e9();
                            v24[0] = var4_3;
                            this.d(v24);
                            v25 = new Object[2];
                            v25[1] = new ff_();
                            v25[0] = var4_3;
                            this.d(v25);
                            v26 = new Object[2];
                            v26[1] = new fu_();
                            v26[0] = var4_3;
                            this.d(v26);
                            v27 = new Object[2];
                            v27[1] = new eL();
                            v27[0] = var4_3;
                            this.d(v27);
                            v28 = new Object[2];
                            v28[1] = new eH();
                            v28[0] = var4_3;
                            this.d(v28);
                            v29 = new Object[2];
                            v29[1] = new fw_();
                            v29[0] = var4_3;
                            this.d(v29);
                            v30 = new Object[2];
                            v30[1] = new fx_();
                            v30[0] = var4_3;
                            this.d(v30);
                            v31 = new Object[2];
                            v31[1] = new eV();
                            v31[0] = var4_3;
                            this.d(v31);
                            v32 = new Object[2];
                            v32[1] = new eY();
                            v32[0] = var4_3;
                            this.d(v32);
                            v33 = new Object[2];
                            v33[1] = new fd_();
                            v33[0] = var4_3;
                            this.d(v33);
                            v34 = new Object[2];
                            v34[1] = new fe_();
                            v34[0] = var4_3;
                            this.d(v34);
                            v35 = new Object[2];
                            v35[1] = new eX();
                            v35[0] = var4_3;
                            this.d(v35);
                            v36 = new Object[2];
                            v36[1] = new fq_();
                            v36[0] = var4_3;
                            this.d(v36);
                            v37 = new Object[2];
                            v37[1] = new eT();
                            v37[0] = var4_3;
                            this.d(v37);
                            v38 = new Object[2];
                            v38[1] = new eW();
                            v38[0] = var4_3;
                            this.d(v38);
                            v39 = new Object[2];
                            v39[1] = new eO();
                            v39[0] = var4_3;
                            this.d(v39);
                            v40 = new Object[2];
                            v40[1] = new fj_();
                            v40[0] = var4_3;
                            this.d(v40);
                            v41 = new Object[2];
                            v41[1] = new eS();
                            v41[0] = var4_3;
                            this.d(v41);
                            v42 = new Object[2];
                            v42[1] = new e6();
                            v42[0] = var4_3;
                            this.d(v42);
                            v43 = new Object[2];
                            v43[1] = new e7();
                            v43[0] = var4_3;
                            this.d(v43);
                            v44 = new Object[2];
                            v44[1] = new el_();
                            v44[0] = var4_3;
                            this.d(v44);
                            v45 = new Object[2];
                            v45[1] = new eC();
                            v45[0] = var4_3;
                            this.d(v45);
                            v46 = new Object[2];
                            v46[1] = new eU();
                            v46[0] = var4_3;
                            this.d(v46);
                            v47 = new Object[2];
                            v47[1] = new e_();
                            v47[0] = var4_3;
                            this.d(v47);
                            v48 = new Object[2];
                            v48[1] = new eA();
                            v48[0] = var4_3;
                            this.d(v48);
                            v49 = new Object[2];
                            v49[1] = new fc_();
                            v49[0] = var4_3;
                            this.d(v49);
                            v50 = new Object[2];
                            v50[1] = new fg_();
                            v50[0] = var4_3;
                            this.d(v50);
                            v51 = new Object[2];
                            v51[1] = new eq_();
                            v51[0] = var4_3;
                            this.d(v51);
                            v52 = new Object[2];
                            v52[1] = new eN();
                            v52[0] = var4_3;
                            this.d(v52);
                            v53 = new Object[2];
                            v53[1] = new ft_();
                            v53[0] = var4_3;
                            this.d(v53);
                            v54 = new Object[2];
                            v54[1] = new e4();
                            v54[0] = var4_3;
                            this.d(v54);
                            v55 = new Object[2];
                            v55[1] = new e8();
                            v55[0] = var4_3;
                            this.d(v55);
                            v56 = new Object[2];
                            v56[1] = new ex_();
                            v56[0] = var4_3;
                            this.d(v56);
                            v57 = new Object[2];
                            v57[1] = new fm_();
                            v57[0] = var4_3;
                            this.d(v57);
                            v58 = new Object[2];
                            v58[1] = new fr_();
                            v58[0] = var4_3;
                            this.d(v58);
                            v59 = new Object[2];
                            v59[1] = new fB();
                            v59[0] = var4_3;
                            this.d(v59);
                            v60 = new Object[2];
                            v60[1] = new fv_();
                            v60[0] = var4_3;
                            this.d(v60);
                            v61 = new Object[2];
                            v61[1] = new fp_();
                            v61[0] = var4_3;
                            this.d(v61);
                            v62 = new Object[2];
                            v62[1] = new eo_();
                            v62[0] = var4_3;
                            this.d(v62);
                            v63 = new Object[2];
                            v63[1] = new eP();
                            v63[0] = var4_3;
                            this.d(v63);
                            v64 = new Object[2];
                            v64[1] = new em_();
                            v64[0] = var4_3;
                            this.d(v64);
                            v65 = new Object[2];
                            v65[1] = new eF();
                            v65[0] = var4_3;
                            this.d(v65);
                            v66 = new Object[2];
                            v66[1] = new fa_();
                            v66[0] = var4_3;
                            this.d(v66);
                            v67 = new Object[2];
                            v67[1] = new fl_();
                            v67[0] = var4_3;
                            this.d(v67);
                            v68 = new Object[2];
                            v68[1] = new fA();
                            v68[0] = var4_3;
                            this.d(v68);
                            v69 = new Object[2];
                            v69[1] = new e1();
                            v69[0] = var4_3;
                            this.d(v69);
                            v70 = new Object[2];
                            v70[1] = new fk_();
                            v70[0] = var4_3;
                            this.d(v70);
                            v71 = new Object[2];
                            v71[1] = new fy_();
                            v71[0] = var4_3;
                            this.d(v71);
                            v72 = new Object[2];
                            v72[1] = new ew_();
                            v72[0] = var4_3;
                            this.d(v72);
                            v73 = new Object[2];
                            v73[1] = new eR();
                            v73[0] = var4_3;
                            this.d(v73);
                            v74 = new Object[2];
                            v74[1] = new ev_();
                            v74[0] = var4_3;
                            this.d(v74);
                            v75 = new Object[2];
                            v75[1] = new e3();
                            v75[0] = var4_3;
                            this.d(v75);
                            v76 = new Object[2];
                            v76[1] = new eZ();
                            v76[0] = var4_3;
                            this.d(v76);
                            v77 = new Object[2];
                            v77[1] = new fi_();
                            v77[0] = var4_3;
                            this.d(v77);
                            v78 = new Object[2];
                            v78[1] = new fh_();
                            v78[0] = var4_3;
                            this.d(v78);
                            v79 = new Object[2];
                            v79[1] = new fn_();
                            v79[0] = var4_3;
                            this.d(v79);
                            v80 = new Object[2];
                            v80[1] = new fo_();
                            v80[0] = var4_3;
                            this.d(v80);
                            v81 = new Object[2];
                            v81[1] = new fz_();
                            v81[0] = var4_3;
                            this.d(v81);
                            v82 = new Object[2];
                            v82[1] = new fs_();
                            v82[0] = var4_3;
                            this.d(v82);
                            v83 = new Object[2];
                            v83[1] = new fb_();
                            v83[0] = var4_3;
                            this.d(v83);
                            // pseudo: this.c.sort(Comparator.comparing((Function<ek_, String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, a(), (Ldev/boze/client/ek_;)Ljava/lang/String;)()));
                        }
                        v16 = var6_4;
                    }
                    if (var2_2 <= 0L) { /* pseudo: GOTO lbl503 */ }
                    if (v16 != false) break block21;
                    try {
                        v16 = StringDecryptor.a("r", (long)-4127879692821253118L, (long)var2_2);
lbl503:
                        // 2 sources

                        if (v16 == false) break block17;
                    }
                    catch (MatchException v84) {
                        throw v84;
                    }
                    catch (MatchException v85) {
                        throw v85;
                    }
                    v86 = false;
                    break block22;
                }
                v86 = true;
            }
            StringDecryptor.a("r", (boolean)v86, (long)-4082854980022909481L, (long)var2_2);
        }
    }

    public void b(Object[] objectArray) {
        String string = (String)objectArray[0];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = new wr(l);
        objectArray2[0] = string;
        this.c(objectArray2);
    }

    public void c(Object[] objectArray) {
        String string = (String)objectArray[0];
        SharedSuggestionProvider sharedSuggestionProvider = (SharedSuggestionProvider)objectArray[1];
        ParseResults<SharedSuggestionProvider> parseResults = this.a.parse(string.stripTrailing(), sharedSuggestionProvider);
        this.a.execute(parseResults);
    }
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - void declaration
     */
    public void d(Object[] objectArray) {
        Object var7_7 = null;
        long l = (Long)objectArray[0];
        ek_ ek_2 = (ek_)objectArray[1];
        long l10 = (l = e ^ l) ^ 0xEC9D9F903DBL;
        CallSite callSite = StringDecryptor.a("r", (long)3946504888967052934L, (long)l);
        ek_ ek_4 = ek_2;
        this.c.removeIf(ek_3 -> ek_3.a().equals(ek_4.a()));
        CallSite callSite2 = callSite;
        ek_ ek_5 = ek_2;
        this.d.values().removeIf(ek_3 -> ek_3.a().equals(ek_5.a()));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = this.a;
        ek_2.a(objectArray2);
        this.c.add(ek_2);
        this.d.put(ek_2.getClass(), ek_2);
        if (StringDecryptor.a("r", (long)3929075926553904178L, (long)l) == false) {
            // pseudo: void var7_7;
            StringDecryptor.a("r", (int)(++var7_7), (long)3996349757900400463L, (long)l);
        }
    }

    // removed duplicate method
}

