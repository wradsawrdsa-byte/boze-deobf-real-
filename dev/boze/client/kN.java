/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.oO;
import dev.boze.client.oP;
import dev.boze.client.oQ;
import dev.boze.client.oe_;
import dev.boze.client.q6;
import dev.boze.client.qb_;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class kN
extends kf_
implements oe_ {
    public static final kN K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final BooleanOption N;
    private final BooleanOption O;
    private final BooleanOption P;
    private final rt_ Q;
    private final rt_ R;
    private final BooleanOption S;
    private final DoubleOption T;
    private final LinkedList U;
    private final Comparator V;
    private final Comparator W;
    private static final long X;
    private static final Map ab;

    public kN() {
        long l;
        long l10 = l = X ^ 0x26177367894L;
        long l11 = l10 ^ 0x43DBDF84BBA5L;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x7B5B711E2CE7L;
        long l13 = l10 ^ 0x3B91C133AFC4L;
        long l14 = l10 ^ 0x3B1B95D95B7BL;
        super((short)n, n10, n11, "Effects", "Shows your current potion effects", 40.0, 40.0);
        this.L = new BooleanOption("Icons", false, "Show effect icons");
        this.M = new BooleanOption("Dynamic", true, "Dynamic text color");
        this.N = new BooleanOption("Reverse", false, "Reverse text/time order");
        this.O = new BooleanOption("Inverse", false, "Inverse sorting order");
        this.P = new BooleanOption("Custom", false, "Use custom theme settings");
        this.Q = new rt_(l12, "Text", qx_.j, "Text color", (Option)this.P);
        this.R = new rt_(l12, "Time", qx_.a, "Time color", (Option)this.P);
        this.S = new BooleanOption("Shadow", false, l13, "Text shadow", (Option)this.P);
        this.T = new DoubleOption("Spacing", 1.5, 0.0, 3.0, 0.1, "Spacing between lines", l14, this.P);
        this.U = new LinkedList();
        this.V = (oP2, oP3) -> {
            int n;
            block17: {
                Boolean bl;
                String string;
                q6 q62;
                double d;
                long l;
                block19: {
                    block16: {
                        Boolean bl2;
                        String string2;
                        q6 q63;
                        long l10;
                        block18: {
                            block15: {
                                long l11;
                                long l12 = l11 = X ^ 0x6ABA62C306F5L;
                                l10 = l12 ^ 0x3C0FEEED8DDFL;
                                l = l12 ^ 0x7EA09063369AL;
                                String string3 = oO.b();
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l10;
                                q63 = q6.a(objectArray);
                                string2 = oP3.a;
                                try {
                                    if (!this.P.a().booleanValue()) break block15;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl2 = this.S.a();
                                break block18;
                            }
                            bl2 = nM.x.M.a();
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = (boolean)bl2;
                        objectArray[1] = string2;
                        objectArray[0] = l;
                        d = q63.e(objectArray);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l10;
                        q62 = q6.a(objectArray2);
                        string = oP2.a;
                        try {
                            if (!this.P.a().booleanValue()) break block16;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = this.S.a();
                        break block19;
                    }
                    bl = nM.x.M.a();
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = (boolean)bl;
                objectArray[1] = string;
                objectArray[0] = l;
                double d9 = d - q62.e(objectArray);
                try {
                    if (d9 == 0.0) break block17;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n = (int)d9;
                return n;
            }
            n = oP3.a.compareTo(oP2.a);
            return n;
        };
        this.W = (oP2, oP3) -> {
            int n;
            block17: {
                Boolean bl;
                String string;
                q6 q62;
                double d;
                long l;
                block19: {
                    block16: {
                        Boolean bl2;
                        String string2;
                        q6 q63;
                        long l10;
                        block18: {
                            block15: {
                                long l11;
                                long l12 = l11 = X ^ 0x64101A6E5281L;
                                l10 = l12 ^ 0x32A59640D9ABL;
                                l = l12 ^ 0x700AE8CE62EEL;
                                String string3 = oO.b();
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l10;
                                q63 = q6.a(objectArray);
                                string2 = oP2.a;
                                try {
                                    if (!this.P.a().booleanValue()) break block15;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl2 = this.S.a();
                                break block18;
                            }
                            bl2 = nM.x.M.a();
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = (boolean)bl2;
                        objectArray[1] = string2;
                        objectArray[0] = l;
                        d = q63.e(objectArray);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l10;
                        q62 = q6.a(objectArray2);
                        string = oP3.a;
                        try {
                            if (!this.P.a().booleanValue()) break block16;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = this.S.a();
                        break block19;
                    }
                    bl = nM.x.M.a();
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = (boolean)bl;
                objectArray[1] = string;
                objectArray[0] = l;
                double d9 = d - q62.e(objectArray);
                try {
                    if (d9 == 0.0) break block17;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n = (int)d9;
                return n;
            }
            n = oP2.a.compareTo(oP3.a);
            return n;
        };
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        Object v101 = null;
        Object v109 = null;
        Object v111 = null;
        Object v122 = null;
        Object v124 = null;
        Object v86 = null;
        Object v88 = null;
        Object v99 = null;
        Object var32_41 = null;
        Object var34_42 = null;
        Object var62_51 = null;
        Object var64_35 = null;
        Object var67_38 = null;
        int n;
        double d;
        boolean bl;
        ArrayList<oP> arrayList;
        boolean bl2;
        boolean bl3;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        long l18;
        long l19;
        block170: {
            int n10;
            block184: {
                block169: {
                    long l20;
                    block182: {
                        Comparator comparator;
                        block183: {
                            block166: {
                                boolean bl4;
                                boolean bl5;
                                int n11;
                                int n12;
                                int n13;
                                block181: {
                                    block165: {
                                        block164: {
                                            boolean bl6;
                                            block180: {
                                                block163: {
                                                    block162: {
                                                        l19 = (Long)objectArray[0];
                                                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                        long l21 = l19;
                                                        long l22 = l21 ^ 0x1E51E534F92BL;
                                                        n13 = (int)(l22 >>> 32);
                                                        n12 = (int)(l22 << 32 >>> 48);
                                                        n11 = (int)(l22 << 48 >>> 48);
                                                        l18 = l21 ^ 0x180570883A4CL;
                                                        l17 = l21 ^ 0x5365FB689E5CL;
                                                        l16 = l21 ^ 0x7ACA768BE17EL;
                                                        l15 = l21 ^ 0x3100047F9BE1L;
                                                        l14 = l21 ^ 0x7C1ABD30C0C1L;
                                                        l13 = l21 ^ 0x14B04C0ED353L;
                                                        l12 = l21 ^ 0x39A435560A42L;
                                                        l11 = l21 ^ 0xF9921FFBFBCL;
                                                        l10 = l21 ^ 0x6775079A3D08L;
                                                        l20 = l21 ^ 0x453513E84CB5L;
                                                        l = l21 ^ 0x3EB5C3BE7B84L;
                                                        CallSite callSite = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l19);
                                                        try {
                                                            if (StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l19) == true) break block162;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l19);
                                                        if (callSite2 != 2) break block163;
                                                    }
                                                    bl6 = true;
                                                    break block180;
                                                }
                                                bl6 = false;
                                            }
                                            bl5 = bl6;
                                            try {
                                                if (StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l19) == 2) break block164;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l19);
                                            if (callSite != 4) break block165;
                                        }
                                        bl4 = true;
                                        break block181;
                                    }
                                    bl4 = false;
                                }
                                bl3 = bl4;
                                bl2 = this.L.a();
                                this.U.clear();
                                arrayList = new ArrayList<oP>();
                                Collection<MobEffectInstance> collection = kN.l.player.getActiveEffects();
                                if (collection == null || collection.isEmpty()) break block182;
                                for (MobEffectInstance mobEffectInstance : collection) {
                                    try {
                                        if (mobEffectInstance == null) continue;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    MobEffect mobEffect = mobEffectInstance.getEffect().value();
                                    if (mobEffect == null) continue;
                                    Object object = I18n.get(mobEffect.getDescriptionId(), new Object[0]);
                                    if (mobEffectInstance.getAmplifier() == 1) {
                                        object = (String)object + " 2";
                                    } else if (mobEffectInstance.getAmplifier() == 2) {
                                        object = (String)object + " 3";
                                    } else {
                                        int n14;
                                        try {
                                            n14 = mobEffectInstance.getAmplifier();
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (n14 == 3) {
                                            object = (String)object + " 4";
                                        }
                                    }
                                    Object[] objectArray2 = new Object[5];
                                    objectArray2[4] = (int)((short)n11);
                                    objectArray2[3] = Float.valueOf(1.0f);
                                    objectArray2[2] = n12;
                                    objectArray2[1] = n13;
                                    objectArray2[0] = mobEffectInstance;
                                    object = (String)object + " " + (String)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9171581595375313194L, (long)l19));
                                    arrayList.add(new oP((String)object, mobEffect.getColor(), mobEffectInstance.getEffect()));
                                }
                                try {
                                    if (this.O.a() == bl5) break block166;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                comparator = this.V;
                                break block183;
                            }
                            comparator = this.W;
                        }
                        arrayList.sort(comparator);
                    }
                    if (arrayList.size() == 0) {
                        block167: {
                            boolean bl7;
                            try {
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = 20.0;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-9086459215521021660L, (long)l19);
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = 20.0;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-8998889138698315926L, (long)l19);
                                bl7 = kN.l.gui.screen() instanceof wo;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (!bl7) break block167;
                            if (wo.j.k) {
                                block168: {
                                    if (nM.x.ac.a().booleanValue()) {
                                        boolean bl8;
                                        try {
                                            bl8 = this.y.a();
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (!bl8) break block168;
                                        Object[] objectArray5 = new Object[1];
                                        objectArray5[0] = l13;
                                        Object[] objectArray6 = new Object[1];
                                        objectArray6[0] = l15;
                                        Object[] objectArray7 = new Object[1];
                                        objectArray7[0] = l18;
                                        Object[] objectArray8 = new Object[7];
                                        objectArray8[6] = l11;
                                        objectArray8[5] = Float.valueOf(1.0f);
                                        objectArray8[4] = qx_.a.b.a(objectArray7);
                                        objectArray8[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l19);
                                        objectArray8[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l19);
                                        objectArray8[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-9061550572622596681L, (long)l19);
                                        objectArray8[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-9129062782000685416L, (long)l19);
                                        qb_.a.r(objectArray8);
                                    }
                                }
                                if (this.y.a().booleanValue()) {
                                    Object[] objectArray9 = new Object[1];
                                    objectArray9[0] = l13;
                                    Object[] objectArray10 = new Object[1];
                                    objectArray10[0] = l15;
                                    Object[] objectArray11 = new Object[6];
                                    objectArray11[5] = nM.x.ab.a(new Object[0]);
                                    objectArray11[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l19);
                                    objectArray11[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l19);
                                    objectArray11[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)-9061550572622596681L, (long)l19);
                                    objectArray11[1] = l17;
                                    objectArray11[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-9129062782000685416L, (long)l19);
                                    qj_.g(objectArray11);
                                }
                            }
                        }
                        return;
                    }
                    bl = this.P.a() != false ? this.S.a() : nM.x.M.a();
                    Object[] objectArray12 = new Object[1];
                    objectArray12[0] = l14;
                    Object[] objectArray13 = new Object[2];
                    objectArray13[1] = l20;
                    objectArray13[0] = bl;
                    d = q6.a(objectArray12).g(objectArray13);
                    try {
                        if (!bl2) break block169;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    n10 = (int)d;
                    break block184;
                }
                n10 = 0;
            }
            n = n10;
            try {
                if (!bl2) break block170;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            int n15 = n % 2;
            if (n15 != 0) {
                --n;
            }
        }
        double d9 = bl2 ? (double)(n + 2) : 0.0;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l14;
        Object[] objectArray15 = new Object[3];
        objectArray15[2] = bl;
        objectArray15[1] = ((oP)arrayList.get((int)(arrayList.size() - 1))).a;
        objectArray15[0] = l;
        double d10 = q6.a(objectArray14).e(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = d10 + d9;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)-9086459215521021660L, (long)l19);
        int[] nArray = new int[]{0};
        Iterator iterator = arrayList.iterator();
        while (true) {
            int n16;
            block191: {
                qv_ qv_2;
                reference v124;
                reference v122;
                q6 q62;
                Object object;
                reference var34_42;
                reference var32_41;
                qv_ qv_3;
                boolean bl9;
                String string;
                block193: {
                    block179: {
                        qv_ qv_4;
                        reference v111;
                        reference v109;
                        Object object2;
                        q6 q63;
                        Object object3;
                        reference var64_35;
                        int n17;
                        block192: {
                            block178: {
                                boolean bl10;
                                block188: {
                                    qv_ qv_5;
                                    reference v101;
                                    reference v99;
                                    q6 q64;
                                    block190: {
                                        block177: {
                                            qv_ qv_6;
                                            reference v88;
                                            reference v86;
                                            String string2;
                                            q6 q65;
                                            block189: {
                                                block176: {
                                                    boolean bl11;
                                                    double d11;
                                                    String string3;
                                                    oP oP2;
                                                    block174: {
                                                        Object object4;
                                                        CallSite callSite;
                                                        int n18;
                                                        block187: {
                                                            block175: {
                                                                block172: {
                                                                    Object object5;
                                                                    CallSite callSite3;
                                                                    qj_ qj_2;
                                                                    block186: {
                                                                        block173: {
                                                                            Double d12;
                                                                            block185: {
                                                                                block171: {
                                                                                    if (!iterator.hasNext()) {
                                                                                        Object[] objectArray17 = new Object[1];
                                                                                        objectArray17[0] = (double)nArray[0];
                                                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray17, (long)-8998889138698315926L, (long)l19);
                                                                                        return;
                                                                                    }
                                                                                    oP2 = (oP)iterator.next();
                                                                                    string3 = oP2.a;
                                                                                    n17 = oP2.b;
                                                                                    Object[] objectArray18 = new Object[1];
                                                                                    objectArray18[0] = l14;
                                                                                    Object[] objectArray19 = new Object[3];
                                                                                    objectArray19[2] = bl;
                                                                                    objectArray19[1] = string3;
                                                                                    objectArray19[0] = l;
                                                                                    double d13 = q6.a(objectArray18).e(objectArray19);
                                                                                    d11 = d13 + d9;
                                                                                    Object[] objectArray20 = new Object[1];
                                                                                    objectArray20[0] = l15;
                                                                                    n18 = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray20, (long)-9061550572622596681L, (long)l19) + nArray[0];
                                                                                    try {
                                                                                        if (!this.P.a().booleanValue()) break block171;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw matchException;
                                                                                    }
                                                                                    d12 = this.T.a(new Object[0]);
                                                                                    break block185;
                                                                                }
                                                                                d12 = nM.x.O.a(new Object[0]);
                                                                            }
                                                                            n16 = (int)(d + d12);
                                                                            try {
                                                                                if (!nM.x.ac.a().booleanValue()) break block172;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            boolean bl12 = this.y.a();
                                                                            if (!bl12) break block172;
                                                                            boolean bl13 = nM.x.aa.a();
                                                                            if (!bl13) break block172;
                                                                            qj_2 = qb_.a;
                                                                            Object[] objectArray21 = new Object[1];
                                                                            objectArray21[0] = l13;
                                                                            callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray21, (long)-9129062782000685416L, (long)l19);
                                                                            if (!bl3) break block173;
                                                                            object5 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l19) - d11 - 4.0;
                                                                            break block186;
                                                                        }
                                                                        object5 = 0.0;
                                                                    }
                                                                    Object[] objectArray22 = new Object[1];
                                                                    objectArray22[0] = l18;
                                                                    Object[] objectArray23 = new Object[7];
                                                                    objectArray23[6] = l11;
                                                                    objectArray23[5] = Float.valueOf(1.0f);
                                                                    objectArray23[4] = qx_.a.b.a(objectArray22);
                                                                    objectArray23[3] = (double)n16;
                                                                    objectArray23[2] = d11 + 4.0;
                                                                    objectArray23[1] = (double)n18;
                                                                    objectArray23[0] = (double)(callSite3 + object5);
                                                                    qj_2.r(objectArray23);
                                                                }
                                                                if (!this.y.a().booleanValue()) break block174;
                                                                try {
                                                                    if (!nM.x.aa.a().booleanValue()) break block174;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                Object[] objectArray24 = new Object[1];
                                                                objectArray24[0] = l13;
                                                                callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray24, (long)-9129062782000685416L, (long)l19);
                                                                if (!bl3) break block175;
                                                                object4 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l19) - d11 - 4.0;
                                                                break block187;
                                                            }
                                                            object4 = 0.0;
                                                        }
                                                        Object[] objectArray25 = new Object[6];
                                                        objectArray25[5] = nM.x.ab.a(new Object[0]);
                                                        objectArray25[4] = (double)n16;
                                                        objectArray25[3] = d11 + 4.0;
                                                        objectArray25[2] = (double)n18;
                                                        objectArray25[1] = l17;
                                                        objectArray25[0] = (double)(callSite + object4);
                                                        qj_.g(objectArray25);
                                                    }
                                                    Object[] objectArray26 = new Object[1];
                                                    objectArray26[0] = l13;
                                                    reference var62_51 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray26, (long)-9129062782000685416L, (long)l19) + (bl3 ? (double)(StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l19) - d11 - 2.0) : 2.0);
                                                    var64_35 = var62_51 + d9;
                                                    if (bl2) {
                                                        object3 = Hud.getMobEffectSprite(oP2.c);
                                                        Object[] objectArray27 = new Object[1];
                                                        objectArray27[0] = l15;
                                                        reference var67_38 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray27, (long)-9061550572622596681L, (long)l19) + (double)nArray[0] + d / 2.0 - (double)n / 2.0;
                                                        this.U.add(new oQ((Identifier)object3, (int)var62_51, (int)var67_38, n));
                                                    }
                                                    object3 = string3.substring(0, string3.lastIndexOf(32));
                                                    string = string3.substring(string3.lastIndexOf(32) + 1);
                                                    if (!this.N.a().booleanValue()) break block188;
                                                    try {
                                                        Object[] objectArray28 = new Object[1];
                                                        objectArray28[0] = l14;
                                                        q65 = q6.a(objectArray28);
                                                        string2 = string;
                                                        v86 = var64_35;
                                                        Object[] objectArray29 = new Object[1];
                                                        objectArray29[0] = l15;
                                                        v88 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray29, (long)-9061550572622596681L, (long)l19) + (double)nArray[0];
                                                        bl11 = this.M.a();
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    if (!bl11) break block176;
                                                    qv_6 = new qv_(new qt_(n17 >> 16 & 0xFF, n17 >> 8 & 0xFF, n17 & 0xFF), 1.0f, l10, 1.0f);
                                                    break block189;
                                                }
                                                qv_6 = this.P.a() != false ? this.R.a(new Object[0]) : nM.x.K.a(new Object[0]);
                                            }
                                            bl9 = bl;
                                            qv_3 = qv_6;
                                            var32_41 = v88;
                                            var34_42 = v86;
                                            object = string2;
                                            Object[] objectArray30 = new Object[6];
                                            objectArray30[5] = bl9;
                                            objectArray30[4] = qv_3;
                                            objectArray30[3] = (double)var32_41;
                                            objectArray30[2] = (double)var34_42;
                                            objectArray30[1] = object;
                                            objectArray30[0] = l12;
                                            q65.i(objectArray30);
                                            Object[] objectArray31 = new Object[1];
                                            objectArray31[0] = l14;
                                            q64 = q6.a(objectArray31);
                                            Object[] objectArray32 = new Object[1];
                                            objectArray32[0] = l14;
                                            Object[] objectArray33 = new Object[2];
                                            objectArray33[1] = string + " ";
                                            objectArray33[0] = l16;
                                            v99 = var64_35 + q6.a(objectArray32).f(objectArray33);
                                            Object[] objectArray34 = new Object[1];
                                            objectArray34[0] = l15;
                                            v101 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray34, (long)-9061550572622596681L, (long)l19) + (double)nArray[0];
                                            try {
                                                if (!this.M.a().booleanValue()) break block177;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            qv_5 = new qv_(new qt_(n17 >> 16 & 0xFF, n17 >> 8 & 0xFF, n17 & 0xFF), 1.0f, l10, 1.0f);
                                            break block190;
                                        }
                                        qv_5 = this.P.a() != false ? this.Q.a(new Object[0]) : nM.x.J.a(new Object[0]);
                                    }
                                    bl9 = bl;
                                    qv_3 = qv_5;
                                    var32_41 = v101;
                                    var34_42 = v99;
                                    object = object3;
                                    Object[] objectArray35 = new Object[6];
                                    objectArray35[5] = bl9;
                                    objectArray35[4] = qv_3;
                                    objectArray35[3] = (double)var32_41;
                                    objectArray35[2] = (double)var34_42;
                                    objectArray35[1] = object;
                                    objectArray35[0] = l12;
                                    q64.i(objectArray35);
                                    break block191;
                                }
                                try {
                                    Object[] objectArray36 = new Object[1];
                                    objectArray36[0] = l14;
                                    q63 = q6.a(objectArray36);
                                    object2 = object3;
                                    v109 = var64_35;
                                    Object[] objectArray37 = new Object[1];
                                    objectArray37[0] = l15;
                                    v111 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray37, (long)-9061550572622596681L, (long)l19) + (double)nArray[0];
                                    bl10 = this.M.a();
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (!bl10) break block178;
                                qv_4 = new qv_(new qt_(n17 >> 16 & 0xFF, n17 >> 8 & 0xFF, n17 & 0xFF), 1.0f, l10, 1.0f);
                                break block192;
                            }
                            qv_4 = this.P.a() != false ? this.Q.a(new Object[0]) : nM.x.J.a(new Object[0]);
                        }
                        bl9 = bl;
                        qv_3 = qv_4;
                        var32_41 = v111;
                        var34_42 = v109;
                        object = object2;
                        Object[] objectArray38 = new Object[6];
                        objectArray38[5] = bl9;
                        objectArray38[4] = qv_3;
                        objectArray38[3] = (double)var32_41;
                        objectArray38[2] = (double)var34_42;
                        objectArray38[1] = object;
                        objectArray38[0] = l12;
                        q63.i(objectArray38);
                        Object[] objectArray39 = new Object[1];
                        objectArray39[0] = l14;
                        q62 = q6.a(objectArray39);
                        Object[] objectArray40 = new Object[1];
                        objectArray40[0] = l14;
                        Object[] objectArray41 = new Object[2];
                        objectArray41[1] = (String)object3 + " ";
                        objectArray41[0] = l16;
                        v122 = var64_35 + q6.a(objectArray40).f(objectArray41);
                        Object[] objectArray42 = new Object[1];
                        objectArray42[0] = l15;
                        v124 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray42, (long)-9061550572622596681L, (long)l19) + (double)nArray[0];
                        try {
                            if (!this.M.a().booleanValue()) break block179;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        qv_2 = new qv_(new qt_(n17 >> 16 & 0xFF, n17 >> 8 & 0xFF, n17 & 0xFF), 1.0f, l10, 1.0f);
                        break block193;
                    }
                    qv_2 = this.P.a() != false ? this.R.a(new Object[0]) : nM.x.K.a(new Object[0]);
                }
                bl9 = bl;
                qv_3 = qv_2;
                var32_41 = v124;
                var34_42 = v122;
                object = string;
                Object[] objectArray43 = new Object[6];
                objectArray43[5] = bl9;
                objectArray43[4] = qv_3;
                objectArray43[3] = (double)var32_41;
                objectArray43[2] = (double)var34_42;
                objectArray43[1] = object;
                objectArray43[0] = l12;
                q62.i(objectArray43);
            }
            nArray[0] = nArray[0] + n16;
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void a(Object[] var1_1) {
        Object v0 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        Object var5_4 = null;
        Object var6_5 = null;
        block5: {
            var3_2 = (Long)var1_1[0];
            var2_3 = (GuiGraphicsExtractor)var1_1[1];
            var5_4 = StringDecryptor.a("r", (long)8469037135489789837L, (long)var3_2);
            v0 = this.L.a();
            if (var5_4 != null) {
                if (v0) break block5;
            }
            // pseudo: GOTO lbl17
            return;
        }
        block2: while (true) {
            v0 = this.U.isEmpty();
lbl17:
            // 2 sources

            if (v0) { /* pseudo: GOTO lbl22 */ }
            { // pseudo: do
                var6_5 = (oQ)this.U.poll();
                var2_3.blitSprite(RenderPipelines.GUI_TEXTURED, var6_5.a, var6_5.b, var6_5.c, var6_5.d, var6_5.d);
                if (var5_4 != null) continue block2;
// label lbl22
                // 2 sources
            }
            break;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String c(Object[] objectArray) {
        String string;
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        l = X ^ l;
        int n10 = n / 0;
        int n11 = n10 / 0;
        CallSite callSite = StringDecryptor.a("r", (long)-7000501686523132708L, (long)l);
        int n12 = n10 %= 0;
        int n13 = 0;
        if (callSite != null) {
            block6: {
                try {
                    if (n12 >= n13) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                string = n11 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/kN.c>" + n10;
                return string;
            }
            n12 = n11;
            n13 = n10;
        }
        string = n12 + ":" + n13;
        return string;
    }

    static {
        X = 13687096987020L;
        ab = new HashMap(13);
        K = new kN();
    }

    private static String c(byte[] byArray) {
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

