/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.oO;
import dev.boze.client.oR;
import dev.boze.client.q6;
import dev.boze.client.qb_;
import dev.boze.client.qj_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;

public class kR
extends kf_ {
    private final IntOption K;
    private final BooleanOption L;
    private final rt_ M;
    private final rt_ N;
    private final rt_ O;
    private final BooleanOption P;
    private final DoubleOption Q;
    public static final kR R;
    public float S;
    private final ArrayList T;
    private static final long U;
    private static final Map X;

    public kR() {
        long l;
        long l10 = l = U ^ 0x7E8A4B2B7476L;
        long l11 = l10 ^ 0x377055C73147L;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0xFF0FB5DA605L;
        long l13 = l10 ^ 0x57B8868ED4E4L;
        long l14 = l10 ^ 0x4F3A4B702526L;
        long l15 = l10 ^ 0x4FB01F9AD199L;
        super((short)n, n10, n11, "ItemRadar", "Shows a list of nearby items", 40.0, 40.0);
        this.K = new IntOption("Range", 64, 8, 256, 1, "Range to display players");
        this.L = new BooleanOption("Custom", false, "Use custom theme settings");
        this.M = new rt_(l12, "Name", qx_.j, "Name color", (Option)this.L);
        this.N = new rt_(l12, "Text", qx_.a, "Text color", (Option)this.L);
        this.O = new rt_(l12, "Brackets", qx_.O, "Info color", (Option)this.L);
        this.P = new BooleanOption("Shadow", false, l14, "Text shadow", (Option)this.L);
        this.Q = new DoubleOption("Spacing", 1.5, 0.0, 3.0, 0.1, "Spacing between lines", l15, this.L);
        this.S = 0.0f;
        this.T = new ArrayList();
        Object[] objectArray = new Object[2];
        objectArray[1] = l13;
        objectArray[0] = 0.75;
        this.x.c(objectArray);
    }

    @EventHandler
    public void a(RotationEvent rotationEvent) {
        block4: {
            long l = U ^ 0x2EFA688DC6F4L;
            String string = oO.b();
            if (rotationEvent.a(new Object[0]) != RotationMode.Grim) break block4;
            return;
        }
        this.T.clear();
        StreamSupport.stream(kR.l.level.entitiesForRendering().spliterator(), false).filter(entity -> entity instanceof ItemEntity).map(entity -> (ItemEntity)entity).filter(itemEntity -> {
            boolean bl;
            block3: {
                block2: {
                    long l = U ^ 0x6727B2FACC49L;
                    String string = oO.b();
                    if (!(kR.l.player.distanceTo((Entity)itemEntity) <= (float)this.K.a(new Object[0]).intValue())) break block2;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        }).forEach(this.T::add);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        Object object;
        CallSite callSite;
        int[] nArray;
        int[] nArray2;
        long l;
        block29: {
            Object object2;
            CallSite callSite2;
            block28: {
                l = (Long)objectArray[0];
                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                nArray2 = new int[]{0};
                nArray = new int[]{1};
                callSite2 = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l);
                object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
                if (callSite2 != null) {
                    block25: {
                        block24: {
                            try {
                                if (object2 == true) break block24;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
                            if (callSite3 != 2) break block25;
                        }
                        object2 = true;
                        break block28;
                    }
                    object2 = false;
                }
            }
            callSite = object2;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
            if (callSite2 != null) {
                block27: {
                    block26: {
                        try {
                            if (object == 2) break block26;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        CallSite callSite4 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
                        if (callSite4 != 4) break block27;
                    }
                    object = true;
                    break block29;
                }
                object = false;
            }
        }
        CallSite callSite5 = object;
        List list2 = this.T.stream().map(this::a).collect(Collectors.toList());
        this.S = (float)list2.stream().mapToDouble(list -> {
            long l = U ^ 0x1D864B083806L;
            long l10 = l ^ 0x764D46538DC8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = list;
            return (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)8365636007209721451L, (long)l);
        }).max().orElse(0.0);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = (double)this.S;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9086459215521021660L, (long)l);
        CallSite callSite6 = callSite;
        kR kR2 = this;
        int[] nArray3 = nArray;
        CallSite callSite7 = callSite5;
        int[] nArray4 = nArray2;
        kR kR3 = this;
        list2.stream().sorted(Comparator.comparingDouble(arg_0 -> kR2.lambda$onRender$1((boolean)callSite6, arg_0))).forEach(arg_0 -> kR3.lambda$onRender$2(nArray4, (boolean)callSite7, nArray3, arg_0));
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = (double)nArray2[0];
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8998889138698315926L, (long)l);
    }

    private ArrayList a(ItemEntity itemEntity) {
        oR oR2;
        long l = U ^ 0x59131A4E75A6L;
        ArrayList<oR> arrayList = new ArrayList<oR>();
        ArrayList<oR> arrayList2 = arrayList;
        oR oR3 = oR2;
        oR oR4 = oR2;
        String string = itemEntity.getItem().getHoverName().getString() + " x" + itemEntity.getItem().getCount();
        qv_ qv_2 = this.L.a() != false ? this.M.a(new Object[0]) : nM.x.J.a(new Object[0]);
        oR3(string, qv_2);
        arrayList2.add(oR4);
        arrayList.add(new oR("- [", this.L.a() != false ? this.O.a(new Object[0]) : nM.x.L.a(new Object[0])));
        arrayList.add(new oR(String.format("%.1f", Float.valueOf(kR.l.player.distanceTo(itemEntity))), this.L.a() != false ? this.N.a(new Object[0]) : nM.x.K.a(new Object[0])));
        arrayList.add(new oR("]", this.L.a() != false ? this.O.a(new Object[0]) : nM.x.L.a(new Object[0])));
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double p(Object[] var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v15 = null;
        Object v16 = null;
        Object[] v17 = new Object[0];
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        Object var10_7 = null;
        Object var12_8 = null;
        Object var13_9 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        Object var9_6 = null;
        block23: {
            block20: {
                var4_2 = (List)var1_1[0];
                var2_3 = (Long)var1_1[1];
                v0 = var2_3 = kR.U ^ var2_3;
                var5_4 = v0 ^ 53928816866152L;
                var7_5 = v0 ^ 127144880916525L;
                var9_6 = StringDecryptor.a("r", (long)-5743730138170643889L, (long)var2_3);
                v1 = new Object[1];
                v1[0] = var5_4;
                v2 = q6.a(v1);
                try {
                    if (!this.L.a().booleanValue()) break block20;
                }
                catch (MatchException v3) {
                    throw v3;
                }
                catch (MatchException v4) {
                    throw v4;
                }
                v5 = this.P.a();
                break block23;
            }
            v5 = nM.x.M.a();
        }
        v6 = new Object[3];
        v6[2] = (boolean)v5;
        v6[1] = " ";
        v6[0] = var7_5;
        var10_7 = -v2.e(v6);
        var12_8 = var4_2.iterator();
        while (true) {
            block25: {
                block22: {
                    block24: {
                        block21: {
                            if (!var12_8.hasNext()) {
                                return var10_7;
                            }
                            var13_9 = (oR)var12_8.next();
                            v7 = var10_7;
                            try {
                                v8 = new Object[1];
                                v8[0] = var5_4;
                                v9 = q6.a(v8);
                                v10 = var13_9.a;
                                v11 = this.L;
                            }
                            catch (MatchException v12) {
                                throw v12;
                            }
                            catch (MatchException v13) {
                                throw v13;
                            }
                            if (!v11.a().booleanValue()) break block21;
                            v15 = this.P.a();
                            break block24;
                        }
                        v15 = nM.x.M.a();
                    }
                    v16 = v15;
                    if (var2_3 < 0L) { /* pseudo: GOTO lbl76 */ }
                    v17 = new Object[3];
                    v17[2] = v16;
                    v17[1] = v10;
                    v17[0] = var7_5;
                    v7 = var10_7 = v7 + v9.e(v17);
                    v18 = new Object[1];
                    v18[0] = var5_4;
                    v9 = q6.a(v18);
                    v10 = " ";
                    try {
                        v16 = this.L.a();
lbl76:
                        // 2 sources

                        if (!v16) break block22;
                    }
                    catch (MatchException v19) {
                        throw v19;
                    }
                    catch (MatchException v20) {
                        throw v20;
                    }
                    v21 = this.P.a();
                    break block25;
                }
                v21 = nM.x.M.a();
            }
            v22 = new Object[3];
            v22[2] = (boolean)v21;
            v22[1] = v10;
            v22[0] = var7_5;
            var10_7 = v7 + v9.e(v22);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRender$2(int[] nArray, boolean bl, int[] nArray2, List list) {
        Double d;
        double d9;
        int n;
        block74: {
            block67: {
                Boolean bl2;
                q6 q62;
                long l;
                block73: {
                    block66: {
                        CallSite callSite;
                        long l10;
                        long l11;
                        long l12;
                        long l13;
                        long l14;
                        block63: {
                            double d10;
                            double d11;
                            int n10;
                            int n11;
                            long l15;
                            block71: {
                                block64: {
                                    block61: {
                                        double d12;
                                        double d13;
                                        qj_ qj_2;
                                        long l16;
                                        long l17;
                                        block70: {
                                            block62: {
                                                Double d14;
                                                double d15;
                                                block69: {
                                                    block60: {
                                                        Boolean bl3;
                                                        q6 q63;
                                                        block68: {
                                                            block59: {
                                                                long l18;
                                                                long l19 = l18 = U ^ 0x3A0D49132639L;
                                                                long l20 = l19 ^ 0x51C6444893F7L;
                                                                l17 = l19 ^ 0xE7BEDBD19EL;
                                                                l15 = l19 ^ 0x4B87353B758EL;
                                                                l14 = l19 ^ 0x29E2CA2C7033L;
                                                                l13 = l19 ^ 0x64F873632B13L;
                                                                l12 = l19 ^ 0x2BF6B2F1DE82L;
                                                                l11 = l19 ^ 0xC52825D3881L;
                                                                l16 = l19 ^ 0x177BEFAC546EL;
                                                                l = l19 ^ 0x5DD7DDBBA767L;
                                                                l10 = l19 ^ 0x26570DED9056L;
                                                                Object[] objectArray = new Object[2];
                                                                objectArray[1] = l20;
                                                                objectArray[0] = list;
                                                                callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)7649243206095781972L, (long)l18);
                                                                String string = oO.b();
                                                                Object[] objectArray2 = new Object[1];
                                                                objectArray2[0] = l14;
                                                                n11 = (int)this.g(objectArray2) + nArray[0];
                                                                Object[] objectArray3 = new Object[1];
                                                                objectArray3[0] = l13;
                                                                q63 = q6.a(objectArray3);
                                                                try {
                                                                    if (!this.L.a().booleanValue()) break block59;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                bl3 = this.P.a();
                                                                break block68;
                                                            }
                                                            bl3 = nM.x.M.a();
                                                        }
                                                        Object[] objectArray = new Object[2];
                                                        objectArray[1] = l;
                                                        objectArray[0] = (boolean)bl3;
                                                        d15 = q63.g(objectArray);
                                                        try {
                                                            if (!this.L.a().booleanValue()) break block60;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        d14 = this.Q.a(new Object[0]);
                                                        break block69;
                                                    }
                                                    d14 = nM.x.O.a(new Object[0]);
                                                }
                                                n10 = (int)(d15 + d14);
                                                try {
                                                    if (!nM.x.ac.a().booleanValue()) break block61;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                boolean bl4 = this.y.a();
                                                if (!bl4) break block61;
                                                boolean bl5 = nM.x.aa.a();
                                                if (!bl5) break block61;
                                                qj_2 = qb_.a;
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l11;
                                                d13 = this.d(objectArray);
                                                if (!bl) break block62;
                                                d12 = this.k(new Object[0]) - callSite - 4.0;
                                                break block70;
                                            }
                                            d12 = 0.0;
                                        }
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l17;
                                        Object[] objectArray4 = new Object[7];
                                        objectArray4[6] = l16;
                                        objectArray4[5] = Float.valueOf(1.0f);
                                        objectArray4[4] = qx_.a.b.a(objectArray);
                                        objectArray4[3] = (double)n10;
                                        objectArray4[2] = (double)(callSite + 4.0);
                                        objectArray4[1] = (double)n11;
                                        objectArray4[0] = d13 + d12;
                                        qj_2.r(objectArray4);
                                    }
                                    if (!this.y.a().booleanValue()) break block63;
                                    try {
                                        if (!nM.x.aa.a().booleanValue()) break block63;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l11;
                                    d11 = this.d(objectArray);
                                    if (!bl) break block64;
                                    d10 = this.k(new Object[0]) - callSite - 4.0;
                                    break block71;
                                }
                                d10 = 0.0;
                            }
                            Object[] objectArray = new Object[6];
                            objectArray[5] = nM.x.ab.a(new Object[0]);
                            objectArray[4] = (double)n10;
                            objectArray[3] = (double)(callSite + 4.0);
                            objectArray[2] = (double)n11;
                            objectArray[1] = l15;
                            objectArray[0] = d11 + d10;
                            qj_.g(objectArray);
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l14;
                        double d16 = this.g(objectArray) + (double)nArray[0] + 0.5;
                        double d17 = bl ? this.k(new Object[0]) - callSite - 2.0 : 2.0;
                        for (oR oR2 : list) {
                            Boolean bl6;
                            String string;
                            q6 q64;
                            double d18;
                            block72: {
                                block65: {
                                    BooleanOption booleanOption;
                                    Object[] objectArray5 = new Object[1];
                                    objectArray5[0] = l13;
                                    Object[] objectArray6 = new Object[1];
                                    objectArray6[0] = l11;
                                    Object[] objectArray7 = new Object[5];
                                    objectArray7[4] = l12;
                                    objectArray7[3] = oR2.b;
                                    objectArray7[2] = d16;
                                    objectArray7[1] = this.d(objectArray6) + d17;
                                    objectArray7[0] = oR2.a;
                                    q6.a(objectArray5).j(objectArray7);
                                    try {
                                        d18 = d17;
                                        Object[] objectArray8 = new Object[1];
                                        objectArray8[0] = l13;
                                        q64 = q6.a(objectArray8);
                                        string = oR2.a + " ";
                                        booleanOption = this.L;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (!booleanOption.a().booleanValue()) break block65;
                                    bl6 = this.P.a();
                                    break block72;
                                }
                                bl6 = nM.x.M.a();
                            }
                            Object[] objectArray9 = new Object[3];
                            objectArray9[2] = (boolean)bl6;
                            objectArray9[1] = string;
                            objectArray9[0] = l10;
                            d17 = d18 + q64.e(objectArray9);
                        }
                        n = nArray[0];
                        Object[] objectArray10 = new Object[1];
                        objectArray10[0] = l13;
                        q62 = q6.a(objectArray10);
                        try {
                            if (!this.L.a().booleanValue()) break block66;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl2 = this.P.a();
                        break block73;
                    }
                    bl2 = nM.x.M.a();
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = (boolean)bl2;
                d9 = q62.g(objectArray);
                try {
                    if (!this.L.a().booleanValue()) break block67;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d = this.Q.a(new Object[0]);
                break block74;
            }
            d = nM.x.O.a(new Object[0]);
        }
        nArray[0] = n + (int)(d9 + d);
        nArray2[0] = nArray2[0] + 1;
    }

    private /* synthetic */ double lambda$onRender$1(boolean bl, List list) {
        CallSite callSite;
        block3: {
            long l;
            long l10;
            block2: {
                l10 = U ^ 0x3084FB11CC03L;
                l = l10 ^ 0x5B4FF64A79CDL;
                if (!bl) break block2;
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = list;
                callSite = -StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-9215041438530000274L, (long)l10);
                break block3;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = list;
            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-9215041438530000274L, (long)l10);
        }
        return (double)callSite;
    }

    static {
        U = 4614687771532L;
        X = new HashMap(13);
        R = new kR();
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

