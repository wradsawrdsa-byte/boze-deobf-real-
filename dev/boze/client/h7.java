/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.BindOption;
import dev.boze.api.option.ColorOption;
import dev.boze.api.option.PageOption;
import dev.boze.api.option.ParentOption;
import dev.boze.api.option.SliderOption;
import dev.boze.api.option.ToggleOption;
import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.ClientModuleWrapper;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.dI;
import dev.boze.client.dc_;
import dev.boze.client.df_;
import dev.boze.client.dh_;
import dev.boze.client.dv_;
import dev.boze.client.h0;
import dev.boze.client.h2;
import dev.boze.client.h3;
import dev.boze.client.h9;
import dev.boze.client.hS;
import dev.boze.client.hU;
import dev.boze.client.hV;
import dev.boze.client.hW;
import dev.boze.client.hX;
import dev.boze.client.h_;
import dev.boze.client.i5;
import dev.boze.client.iR;
import dev.boze.client.ia_;
import dev.boze.client.ib_;
import dev.boze.client.ic_;
import dev.boze.client.id_;
import dev.boze.client.ie_;
import dev.boze.client.ig_;
import dev.boze.client.ih_;
import dev.boze.client.ii_;
import dev.boze.client.ij_;
import dev.boze.client.ik_;
import dev.boze.client.il_;
import dev.boze.client.im_;
import dev.boze.client.in_;
import dev.boze.client.io_;
import dev.boze.client.ip_;
import dev.boze.client.iq_;
import dev.boze.client.ir_;
import dev.boze.client.is_;
import dev.boze.client.it_;
import dev.boze.client.iu_;
import dev.boze.client.iv_;
import dev.boze.client.iw_;
import dev.boze.client.jS;
import dev.boze.client.ja_;
import dev.boze.client.jb_;
import dev.boze.client.jc_;
import dev.boze.client.k4;
import dev.boze.client.k6;
import dev.boze.client.lN;
import dev.boze.client.lc_;
import dev.boze.client.le_;
import dev.boze.client.nL;
import dev.boze.client.n__;
import dev.boze.client.p8;
import dev.boze.client.q6;
import dev.boze.client.qc_;
import dev.boze.client.qj_;
import dev.boze.client.rA;
import dev.boze.client.rC;
import dev.boze.client.rD;
import dev.boze.client.rE;
import dev.boze.client.rI;
import dev.boze.client.rK;
import dev.boze.client.rL;
import dev.boze.client.rM;
import dev.boze.client.rP;
import dev.boze.client.rR;
import dev.boze.client.rU;
import dev.boze.client.rV;
import dev.boze.client.rY;
import dev.boze.client.ro_;
import dev.boze.client.rt_;
import dev.boze.client.rv_;
import dev.boze.client.th_;
import dev.boze.client.ti_;
import dev.boze.client.tj_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class h7
extends hS
implements MinecraftAccess {
    public final Module i;
    private final double j;
    private final ArrayList k;
    private final ArrayList m;
    private final ArrayList n;
    private final Map o;
    private final Map p;
    private final ClientModuleWrapper q;
    private final jc_[] r;
    private boolean s;
    private Timer t;
    private double u;
    private double v;
    public rY w;
    private double x;
    private double y;
    private double z;
    private double A;
    private static final long C = 90312889687051L;
    private static final Map F = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public h7(Module module, hS hS2, double d, double d9, double d10, long l) {
        block138: {
            block137: {
                double d11;
                long l10;
                long l11;
                long l12;
                long l13;
                block135: {
                    ClientModuleWrapper clientModuleWrapper;
                    block139: {
                        block134: {
                            ClientModuleWrapper clientModuleWrapper2;
                            long l14 = l = C ^ l;
                            l13 = l14 ^ 0x1EC530049546L;
                            l12 = l14 ^ 0x7F23840F2840L;
                            l11 = l14 ^ 0x3289C8A6E464L;
                            long l15 = l14 ^ 0x6D5670016F34L;
                            l10 = l14 ^ 0x3F2C2377B42CL;
                            CallSite callSite = StringDecryptor.a("r", (long)-5297674049760321046L, (long)l);
                            Object[] objectArray = new Object[1];
                            objectArray[0] = (double)nL.d(new Object[0]);
                            super(module.c, hS2, d, d9, d10, h7.a(objectArray));
                            this.k = new ArrayList();
                            this.m = new ArrayList();
                            this.n = new ArrayList();
                            CallSite callSite2 = callSite;
                            this.o = new HashMap();
                            this.p = new HashMap();
                            this.r = new jc_[4];
                            this.s = false;
                            this.t = new Timer();
                            this.w = null;
                            this.i = module;
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l15;
                            objectArray2[0] = module;
                            ClientModule clientModule = ModuleRegistry.a.a(objectArray2);
                            try {
                                if (!(clientModule instanceof ClientModuleWrapper)) break block134;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            clientModuleWrapper = clientModuleWrapper2 = (ClientModuleWrapper)clientModule;
                            break block139;
                        }
                        clientModuleWrapper = null;
                    }
                    this.q = clientModuleWrapper;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5454511096258325916L, (long)l);
                    d11 = this.j = h7.a(objectArray);
                    try {
                        if (nL.x.aM.a().booleanValue()) break block135;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    this.i.o = false;
                }
                if (StringDecryptor.a("\u00fd", (Object)module, (Object)new Object[0], (long)-5415254701184612719L, (long)l) == n__.Popup) {
                    return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                this.k.add(new ip_(module, this, d, d11, l10, d10, h7.a(objectArray)));
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                d11 += h7.a(objectArray3);
                Iterator iterator = StringDecryptor.a("\u00fd", (Object)module, (Object)new Object[0], (long)-5268570058442100775L, (long)l).iterator();
                while (iterator.hasNext()) {
                    double d12;
                    Object object;
                    block140: {
                        block136: {
                            object = (Option)iterator.next();
                            try {
                                if (((Option)object).g != null) break block136;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            d12 = a * 3.0;
                            break block140;
                        }
                        d12 = a * 3.0 * 2.0;
                    }
                    double d13 = d12;
                    double d14 = d + d13;
                    double d15 = d10 - d13;
                    if (object instanceof rP) {
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new iq_((rP)object, (hS)this, d14, d11, d15, h7.a(objectArray4)));
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray5);
                        continue;
                    }
                    if (object instanceof BooleanOption) {
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new iv_((BooleanOption)object, (hS)this, d14, d11, d15, h7.a(objectArray6)));
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray7);
                        continue;
                    }
                    if (object instanceof ModeOption) {
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l) + 4);
                        this.k.add(new io_((ModeOption)object, (hS)this, d14, d11, d15, h7.a(objectArray8)));
                        Object[] objectArray9 = new Object[1];
                        objectArray9[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray9);
                        continue;
                    }
                    if (object instanceof DoubleOption) {
                        boolean bl;
                        try {
                            bl = ((DoubleOption)object).s;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!bl) {
                            Object[] objectArray10 = new Object[1];
                            objectArray10[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l) + 4);
                            this.k.add(new id_((DoubleOption)object, (hS)this, d14, d11, d15, h7.a(objectArray10)));
                            Object[] objectArray11 = new Object[1];
                            objectArray11[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                            d11 += h7.a(objectArray11);
                            continue;
                        }
                    }
                    if (object instanceof rv_) {
                        boolean bl;
                        try {
                            bl = ((rv_)object).t;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!bl) {
                            Object[] objectArray12 = new Object[1];
                            objectArray12[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l) + 4);
                            this.k.add(new ic_((rv_)object, (hS)this, d14, d11, d15, h7.a(objectArray12)));
                            Object[] objectArray13 = new Object[1];
                            objectArray13[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                            d11 += h7.a(objectArray13);
                            continue;
                        }
                    }
                    if (object instanceof FloatOption) {
                        boolean bl;
                        try {
                            bl = ((FloatOption)object).s;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!bl) {
                            Object[] objectArray14 = new Object[1];
                            objectArray14[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l) + 4);
                            this.k.add(new ie_((FloatOption)object, (hS)this, d14, d11, d15, h7.a(objectArray14)));
                            Object[] objectArray15 = new Object[1];
                            objectArray15[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                            d11 += h7.a(objectArray15);
                            continue;
                        }
                    }
                    if (object instanceof IntOption) {
                        boolean bl;
                        try {
                            bl = ((IntOption)object).s;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!bl) {
                            Object[] objectArray16 = new Object[1];
                            objectArray16[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l) + 4);
                            this.k.add(new ik_((IntOption)object, (hS)this, d14, d11, d15, h7.a(objectArray16)));
                            Object[] objectArray17 = new Object[1];
                            objectArray17[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                            d11 += h7.a(objectArray17);
                            continue;
                        }
                    }
                    if (object instanceof rE) {
                        boolean bl;
                        try {
                            bl = ((rE)object).t;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!bl) {
                            Object[] objectArray18 = new Object[1];
                            objectArray18[0] = (double)(StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l) + 4);
                            this.k.add(new ij_((rE)object, (hS)this, d14, d11, d15, h7.a(objectArray18)));
                            Object[] objectArray19 = new Object[1];
                            objectArray19[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                            d11 += h7.a(objectArray19);
                            continue;
                        }
                    }
                    if (object instanceof rI) {
                        Object[] objectArray20 = new Object[1];
                        objectArray20[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new il_((rI)object, (hS)this, d14, d11, d15, h7.a(objectArray20)));
                        Object[] objectArray21 = new Object[1];
                        objectArray21[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray21);
                        continue;
                    }
                    if (object instanceof rt_) {
                        Object[] objectArray22 = new Object[1];
                        objectArray22[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new ib_((rt_)object, (hS)this, d14, d11, d15, h7.a(objectArray22)));
                        Object[] objectArray23 = new Object[1];
                        objectArray23[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray23);
                        continue;
                    }
                    if (object instanceof rC) {
                        Object[] objectArray24 = new Object[1];
                        objectArray24[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new ih_((rC)object, (hS)this, d14, d11, d15, h7.a(objectArray24)));
                        Object[] objectArray25 = new Object[1];
                        objectArray25[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray25);
                        continue;
                    }
                    if (object instanceof rR) {
                        Object[] objectArray26 = new Object[1];
                        objectArray26[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new ir_((rR)object, (hS)this, d14, d11, d15, h7.a(objectArray26)));
                        Object[] objectArray27 = new Object[1];
                        objectArray27[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray27);
                        continue;
                    }
                    if (object instanceof rK) {
                        Object[] objectArray28 = new Object[1];
                        objectArray28[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new im_((rK)object, (hS)this, d14, d11, d15, h7.a(objectArray28)));
                        Object[] objectArray29 = new Object[1];
                        objectArray29[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray29);
                        continue;
                    }
                    if (object instanceof rD) {
                        Object[] objectArray30 = new Object[1];
                        objectArray30[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new ii_((rD)object, (hS)this, d14, d11, d15, h7.a(objectArray30)));
                        Object[] objectArray31 = new Object[1];
                        objectArray31[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray31);
                        continue;
                    }
                    if (object instanceof rV) {
                        Object[] objectArray32 = new Object[1];
                        objectArray32[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new it_((rV)object, (hS)this, d14, d11, d15, h7.a(objectArray32)));
                        Object[] objectArray33 = new Object[1];
                        objectArray33[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray33);
                        continue;
                    }
                    if (object instanceof rU) {
                        Object[] objectArray34 = new Object[1];
                        objectArray34[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new is_((rU)object, (hS)this, d14, d11, d15, h7.a(objectArray34)));
                        Object[] objectArray35 = new Object[1];
                        objectArray35[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray35);
                        continue;
                    }
                    if (object instanceof rL) {
                        Object[] objectArray36 = new Object[1];
                        objectArray36[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new ia_((rL)object, (hS)this, d14, d11, d15, h7.a(objectArray36)));
                        Object[] objectArray37 = new Object[1];
                        objectArray37[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray37);
                        continue;
                    }
                    if (object instanceof ro_) {
                        Object[] objectArray38 = new Object[1];
                        objectArray38[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new h_((ro_)object, (hS)this, d14, d11, d15, h7.a(objectArray38)));
                        Object[] objectArray39 = new Object[1];
                        objectArray39[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray39);
                        continue;
                    }
                    if (object instanceof rM) {
                        Object[] objectArray40 = new Object[1];
                        objectArray40[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new in_((rM)object, (hS)this, d14, d11, d15, h7.a(objectArray40)));
                        Object[] objectArray41 = new Object[1];
                        objectArray41[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray41);
                        continue;
                    }
                    if (object instanceof rA) {
                        Object[] objectArray42 = new Object[1];
                        objectArray42[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        this.k.add(new ig_((rA)object, (hS)this, d14, d11, d15, h7.a(objectArray42)));
                        Object[] objectArray43 = new Object[1];
                        objectArray43[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                        d11 += h7.a(objectArray43);
                        continue;
                    }
                    if (!(object instanceof rY)) continue;
                    Object[] objectArray44 = new Object[1];
                    objectArray44[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                    this.k.add(new iu_((rY)object, (hS)this, d14, d11, d15, h7.a(objectArray44)));
                    Object[] objectArray45 = new Object[1];
                    objectArray45[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)l);
                    d11 += h7.a(objectArray45);
                }
                try {
                    if (this.q == null) break block137;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray46 = new Object[1];
                objectArray46[0] = l11;
                for (Object object : this.q.a(objectArray46)) {
                    Object[] objectArray47 = new Object[6];
                    objectArray47[5] = d10;
                    objectArray47[4] = l12;
                    objectArray47[3] = 0.0;
                    objectArray47[2] = d;
                    objectArray47[1] = this;
                    objectArray47[0] = object;
                    hU hU2 = this.a(objectArray47);
                    try {
                        if (hU2 == null) {
                            continue;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    this.m.add(hU2);
                    this.o.put(object, hU2);
                    Object[] objectArray48 = new Object[3];
                    objectArray48[2] = l13;
                    objectArray48[1] = hU2;
                    objectArray48[0] = object;
                    this.c(objectArray48);
                }
            }
            try {
                if (StringDecryptor.a("\u00fd", (Object)module, (Object)new Object[0], (long)-5415254701184612719L, (long)l) != n__.Normal) break block138;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Module module2 = module;
            this.r[0] = new jc_(dv_.POWER, () -> {
                long l = C ^ 0x32E9C5968156L;
                long l10 = l ^ 0x3BB8D375423DL;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                module2.l(objectArray);
                h7.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            }, (BooleanOption)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-5313453752781516987L, (long)l)));
            Module module3 = module;
            this.r[1] = new jc_(dv_.TUNE, () -> {
                long l;
                long l10 = l = C ^ 0x797AA1503AB2L;
                long l11 = l10 ^ 0x3F4C0DCDDDE1L;
                long l12 = l10 ^ 0x59AAF755B7AFL;
                Object[] objectArray = new Object[2];
                objectArray[1] = l12;
                objectArray[0] = new i5(module3, l11);
                wo.j.a(objectArray);
                h7.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            }, (BooleanOption)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-5197725375128197227L, (long)l)));
        }
        if (module != le_.x && module != k6.x) {
            Module module4 = module;
            this.r[2] = new jc_(dv_.VIEW_LIST, () -> {
                long l;
                long l10 = l = C ^ 0x3B68C37378A1L;
                long l11 = l10 ^ 0x5BF429A03091L;
                long l12 = l10 ^ 0x1BB89576F5BCL;
                Object[] objectArray = new Object[2];
                objectArray[1] = l12;
                objectArray[0] = new iR(l11, module4);
                wo.j.a(objectArray);
                h7.l.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
            }, (BooleanOption)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-5300974444273812190L, (long)l)));
        }
        Module module5 = module;
        h7 h72 = this;
        this.r[3] = new jc_(module.o ? dv_.EXPAND_LESS : dv_.EXPAND_MORE, () -> {
            dv_ dv_2;
            boolean bl;
            block5: {
                block4: {
                    long l = C ^ 0x5AB82F5DD0EBL;
                    int[] nArray = h9.a();
                    try {
                        Module module2 = module5;
                        if (module.o) break block4;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block5;
                }
                bl = false;
            }
            try {
                module2.o = bl;
                jc_ jc_2 = this.r[3];
                dv_2 = module.o ? dv_.EXPAND_LESS : dv_.EXPAND_MORE;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            jc_2.a = dv_2;
        }, (BooleanOption)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-5331754630246259592L, (long)l)));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] var1_1) {
        block376: {
            block358: {
                block375: {
                    block359: {
                        block372: {
                            block356: {
                                block357: {
                                    block373: {
                                        block353: {
                                            block349: {
                                                block371: {
                                                    block351: {
                                                        block352: {
                                                            block350: {
                                                                block369: {
                                                                    block370: {
                                                                        block348: {
                                                                            block367: {
                                                                                block368: {
                                                                                    block347: {
                                                                                        block346: {
                                                                                            block366: {
                                                                                                block345: {
                                                                                                    var3_2 = (Long)var1_1[0];
                                                                                                    var5_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                                                    var7_4 = (Integer)var1_1[2];
                                                                                                    var6_5 = (Integer)var1_1[3];
                                                                                                    var2_6 = ((Float)var1_1[4]).floatValue();
                                                                                                    v0 = var3_2;
                                                                                                    var8_7 = v0 ^ 132655825148184L;
                                                                                                    var10_8 = v0 ^ 82925836061265L;
                                                                                                    var12_9 = v0 ^ 9469896643779L;
                                                                                                    var14_10 = v0 ^ 24371835938082L;
                                                                                                    var16_11 = v0 ^ 137881552288303L;
                                                                                                    var18_12 = v0 ^ 68353351917219L;
                                                                                                    var20_13 = v0 ^ 120682612934236L;
                                                                                                    var22_14 = v0 ^ 84668865612813L;
                                                                                                    var24_15 = v0 ^ 41615982414841L;
                                                                                                    var26_16 = v0 ^ 100021560831093L;
                                                                                                    var28_17 = v0 ^ 51440875879944L;
                                                                                                    var30_18 = v0 ^ 86315961381208L;
                                                                                                    var32_19 = v0 ^ 76937729467625L;
                                                                                                    var34_20 = v0 ^ 113486771621336L;
                                                                                                    var36_21 = v0 ^ 118682146462757L;
                                                                                                    var38_22 = v0 ^ 50601404757792L;
                                                                                                    var40_23 = v0 ^ 8426778396674L;
                                                                                                    var42_24 = v0 ^ 111686389454335L;
                                                                                                    var44_25 = v0 ^ 36967721219244L;
                                                                                                    var46_26 = v0 ^ 44896458790559L;
                                                                                                    var48_27 = v0 ^ 114192525337358L;
                                                                                                    var57_28 = StringDecryptor.a("r", (long)1645763996055601478L, (long)var3_2);
                                                                                                    v1 = new Object[7];
                                                                                                    v1[6] = this.j;
                                                                                                    v1[5] = this.f;
                                                                                                    v1[4] = var36_21;
                                                                                                    v1[3] = this.e;
                                                                                                    v1[2] = this.d;
                                                                                                    v1[1] = (double)var6_5;
                                                                                                    v1[0] = (double)var7_4;
                                                                                                    try {
                                                                                                        if (!h7.f(v1)) break block345;
                                                                                                    }
                                                                                                    catch (MatchException v2) {
                                                                                                        throw v2;
                                                                                                    }
                                                                                                    catch (MatchException v3) {
                                                                                                        throw v3;
                                                                                                    }
                                                                                                    if (!(Math.abs((double)var7_4 - this.u) > this.f / 4.0)) break block366;
                                                                                                }
                                                                                                this.t.a(new Object[0]);
                                                                                            }
                                                                                            this.u = var7_4;
                                                                                            this.v = var6_5;
                                                                                            var58_29 = null;
                                                                                            try {
                                                                                                if (!this.i.o) break block346;
                                                                                            }
                                                                                            catch (MatchException v4) {
                                                                                                throw v4;
                                                                                            }
                                                                                            catch (MatchException v5) {
                                                                                                throw v5;
                                                                                            }
                                                                                            if (nL.x.aK.a().booleanValue()) {
                                                                                                for (var59_30 = 0; var59_30 < this.k.size(); ++var59_30) {
                                                                                                    var60_32 = (hS)this.k.get(var59_30);
                                                                                                    if (!(var60_32 instanceof h9) || !this.a(var61_33 = (h9)var60_32)) continue;
                                                                                                    v6 = new Object[7];
                                                                                                    v6[6] = var61_33.g;
                                                                                                    v6[5] = var61_33.f;
                                                                                                    v6[4] = var36_21;
                                                                                                    v6[3] = var61_33.e;
                                                                                                    v6[2] = var61_33.d;
                                                                                                    v6[1] = (double)var6_5;
                                                                                                    v6[0] = (double)var7_4;
                                                                                                    if (!h7.f(v6)) continue;
                                                                                                    try {
                                                                                                        v7 = var61_33.i;
                                                                                                    }
                                                                                                    catch (MatchException v8) {
                                                                                                        throw v8;
                                                                                                    }
                                                                                                    catch (MatchException v9) {
                                                                                                        throw v9;
                                                                                                    }
                                                                                                    v10 = new Object[1];
                                                                                                    v10[0] = var44_25;
                                                                                                    if (v7.b(v10)) {
                                                                                                        try {
                                                                                                            v11 = var61_33.i;
                                                                                                        }
                                                                                                        catch (MatchException v12) {
                                                                                                            throw v12;
                                                                                                        }
                                                                                                        catch (MatchException v13) {
                                                                                                            throw v13;
                                                                                                        }
                                                                                                        if (!v11.c(new Object[0])) continue;
                                                                                                        var58_29 = var61_33.i;
                                                                                                        break;
                                                                                                    }
                                                                                                    if (var61_33.i.g == null) continue;
                                                                                                    var58_29 = var61_33.i.g;
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        var59_31 = p8.b;
                                                                                        if (var58_29 != null) {
                                                                                            p8.b *= 1.0f - nL.x.aJ.a(new Object[0]).floatValue();
                                                                                        }
                                                                                        v15 = new Object[3];
                                                                                        v15[2] = StringDecryptor.a("\u00fd", (Object)this.i, (long)1671511783373325650L, (long)var3_2);
                                                                                        v15[1] = StringDecryptor.a("r", (Object)new Object[0], (long)1496529583554560331L, (long)var3_2);
                                                                                        v15[0] = var12_9;
                                                                                        var60_32 = StringDecryptor.a("r", (Object)v15, (long)1547069444871277489L, (long)var3_2);
                                                                                        switch (ja_.a[StringDecryptor.a("r", (Object)new Object[0], (long)1665118003769726805L, (long)var3_2).ordinal()]) {
                                                                                            default: {
                                                                                                throw new MatchException(null, null);
                                                                                            }
                                                                                            case 1: {
                                                                                                v16 = this.d + h7.a * 6.0;
                                                                                                break;
                                                                                            }
                                                                                            case 2: {
                                                                                                v17 = new Object[1];
                                                                                                v17[0] = var46_26;
                                                                                                v18 = new Object[2];
                                                                                                v18[1] = var60_32;
                                                                                                v18[0] = var38_22;
                                                                                                v16 = this.d + this.f / 2.0 - q6.a(v17).f(v18) / 2.0;
                                                                                                break;
                                                                                            }
                                                                                            case 3: {
                                                                                                v19 = new Object[1];
                                                                                                v19[0] = var46_26;
                                                                                                v20 = new Object[2];
                                                                                                v20[1] = var60_32;
                                                                                                v20[0] = var38_22;
                                                                                                v16 = var61_34 = this.d + this.f - h7.a * 6.0 - q6.a(v19).f(v20);
                                                                                            }
                                                                                        }
                                                                                        if (StringDecryptor.a("r", (Object)new Object[0], (long)1637809478208200329L, (long)var3_2) == false) break block367;
                                                                                        try {
                                                                                            v21 = this.d;
                                                                                            v22 = this.e;
                                                                                            v23 = this.f;
                                                                                            v24 = this.j;
                                                                                            if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) == false) break block347;
                                                                                        }
                                                                                        catch (MatchException v25) {
                                                                                            throw v25;
                                                                                        }
                                                                                        catch (MatchException v26) {
                                                                                            throw v26;
                                                                                        }
                                                                                        v27 = new Object[1];
                                                                                        v27[0] = var32_19;
                                                                                        v28 = StringDecryptor.a("r", (Object)v27, (long)1484450362481333008L, (long)var3_2);
                                                                                        break block368;
                                                                                    }
                                                                                    v29 = new Object[1];
                                                                                    v29[0] = var26_16;
                                                                                    v28 = StringDecryptor.a("r", (Object)v29, (long)1425436343335844897L, (long)var3_2);
                                                                                }
                                                                                var50_35 = v28;
                                                                                var51_36 = v24;
                                                                                var53_37 = v23;
                                                                                var55_38 = v22;
                                                                                v30 = new Object[6];
                                                                                v30[5] = var50_35;
                                                                                v30[4] = var51_36;
                                                                                v30[3] = var53_37;
                                                                                v30[2] = var55_38;
                                                                                v30[1] = var40_23;
                                                                                v30[0] = v21;
                                                                                qj_.g(v30);
                                                                                break block369;
                                                                            }
                                                                            try {
                                                                                v31 = this.d;
                                                                                v32 = this.e;
                                                                                v33 = this.f;
                                                                                v34 = this.j;
                                                                                if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) == false) break block348;
                                                                            }
                                                                            catch (MatchException v35) {
                                                                                throw v35;
                                                                            }
                                                                            catch (MatchException v36) {
                                                                                throw v36;
                                                                            }
                                                                            v37 = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var3_2);
                                                                            break block370;
                                                                        }
                                                                        v37 = StringDecryptor.a("r", (Object)new Object[0], (long)1528678256491428829L, (long)var3_2);
                                                                    }
                                                                    var50_35 = v37;
                                                                    var51_36 = v34;
                                                                    var53_37 = v33;
                                                                    var55_38 = v32;
                                                                    v38 = new Object[6];
                                                                    v38[5] = var50_35;
                                                                    v38[4] = var51_36;
                                                                    v38[3] = var53_37;
                                                                    v38[2] = var55_38;
                                                                    v38[1] = var40_23;
                                                                    v38[0] = v31;
                                                                    qj_.g(v38);
                                                                }
                                                                v39 = new Object[1];
                                                                v39[0] = var46_26;
                                                                v40 = new Object[1];
                                                                v40[0] = var46_26;
                                                                v41 = new Object[1];
                                                                v41[0] = var8_7;
                                                                v42 = new Object[5];
                                                                v42[4] = var48_27;
                                                                v42[3] = StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) != false ? StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)var3_2) : StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                                                                v42[2] = this.e + this.j / 2.0 - q6.a(v40).h(v41) / 2.0;
                                                                v42[1] = var61_34;
                                                                v42[0] = var60_32;
                                                                q6.a(v39).j(v42);
                                                                try {
                                                                    if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1474131379823191613L, (long)var3_2) != n__.Popup) break block349;
                                                                }
                                                                catch (MatchException v43) {
                                                                    throw v43;
                                                                }
                                                                catch (MatchException v44) {
                                                                    throw v44;
                                                                }
                                                                this.g = this.j;
                                                                if (StringDecryptor.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)var3_2) != df_.Icons) return;
                                                                try {
                                                                    v45 = StringDecryptor.a("r", (Object)new Object[0], (long)1519664714067793624L, (long)var3_2);
                                                                }
                                                                catch (MatchException v46) {
                                                                    throw v46;
                                                                }
                                                                catch (MatchException v47) {
                                                                    throw v47;
                                                                }
                                                                if (v45 == false) break block350;
                                                                v49 = var7_4;
                                                                v51 = new Object[7];
                                                                v51[6] = this.j;
                                                                v51[5] = this.f;
                                                                v51[4] = var36_21;
                                                                v51[3] = this.e;
                                                                v51[2] = this.d;
                                                                v51[1] = (double)var6_5;
                                                                v51[0] = v49;
                                                                if (h7.f(v51) == false) return;
                                                            }
                                                            v52 = new Object[1];
                                                            v52[0] = var14_10;
                                                            var63_39 = qc_.a(v52);
                                                            var65_44 = Math.min((this.j - var63_39) * 0.5, h7.a * 6.0);
                                                            var67_47 = this.d + this.f - var63_39 - var65_44;
                                                            var69_50 = this.e + this.j * 0.5 - var63_39 * 0.5;
                                                            v53 = new Object[7];
                                                            v53[6] = var63_39;
                                                            v53[5] = var63_39;
                                                            v53[4] = var36_21;
                                                            v53[3] = var69_50;
                                                            v53[2] = var67_47;
                                                            v53[1] = (double)var6_5;
                                                            v53[0] = (double)var7_4;
                                                            var71_55 = h7.f(v53);
                                                            try {
                                                                if (!var71_55) break block351;
                                                            }
                                                            catch (MatchException v54) {
                                                                throw v54;
                                                            }
                                                            catch (MatchException v55) {
                                                                throw v55;
                                                            }
                                                            if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) == false) break block352;
                                                            v57 = StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)var3_2);
                                                            break block371;
                                                        }
                                                        v57 = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                                                        break block371;
                                                    }
                                                    v57 = StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) != false ? StringDecryptor.a("r", (Object)new Object[0], (long)1532256883927107019L, (long)var3_2) : StringDecryptor.a("r", (Object)new Object[0], (long)1453055346187997700L, (long)var3_2);
                                                }
                                                v58 = new Object[4];
                                                v58[3] = v57;
                                                v58[2] = var42_24;
                                                v58[1] = var69_50;
                                                v58[0] = var67_47;
                                                dv_.POPUP.a(v58);
                                                if (var58_29 == null) return;
                                                p8.b = var59_31;
                                                return;
                                            }
                                            try {
                                                if (StringDecryptor.a("r", (Object)new Object[0], (long)1519664714067793624L, (long)var3_2) == false) break block353;
                                            }
                                            catch (MatchException v59) {
                                                throw v59;
                                            }
                                            catch (MatchException v60) {
                                                throw v60;
                                            }
                                            v61 = new Object[7];
                                            v61[6] = this.j;
                                            v61[5] = this.f;
                                            v61[4] = var36_21;
                                            v61[3] = this.e;
                                            v61[2] = this.d;
                                            v61[1] = (double)var6_5;
                                            v61[0] = (double)var7_4;
                                            if (!h7.f(v61)) break block372;
                                        }
                                        try {
                                            v62 = StringDecryptor.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)var3_2);
                                            v63 = df_.Icons;
                                        }
                                        catch (MatchException v64) {
                                            throw v64;
                                        }
                                        catch (MatchException v65) {
                                            throw v65;
                                        }
                                        if (v62 != v63) break block373;
                                        v66 = new Object[1];
                                        v66[0] = var14_10;
                                        var63_40 = qc_.a(v66);
                                        var65_45 = Math.min((this.j - var63_40) * 0.5, h7.a * 6.0);
                                        var67_48 = 0;
                                        for (jc_ var71_56 : this.r) {
                                            if (var71_56 == null) continue;
                                            v67 = new Object[1];
                                            v67[0] = var24_15;
                                            if (!var71_56.a(v67)) continue;
                                            ++var67_48;
                                        }
                                        var68_61 = this.d + this.f - var63_40 * (double)var67_48 - var65_45 * (double)var67_48;
                                        if (StringDecryptor.a("r", (Object)new Object[0], (long)1665118003769726805L, (long)var3_2) == dc_.Right) {
                                            var68_61 = this.d + h7.a * 6.0;
                                        }
                                        var70_66 = this.e + this.j * 0.5 - var63_40 * 0.5;
                                        for (jc_ var75_74 : this.r) {
                                            block374: {
                                                block354: {
                                                    block355: {
                                                        if (var75_74 == null) continue;
                                                        v68 = new Object[1];
                                                        v68[0] = var24_15;
                                                        if (!var75_74.a(v68)) continue;
                                                        var75_74.d = var68_61;
                                                        var75_74.e = var70_66;
                                                        var75_74.f = var63_40;
                                                        var68_61 += var63_40 + var65_45;
                                                        v69 = new Object[7];
                                                        v69[6] = var75_74.f;
                                                        v69[5] = var75_74.f;
                                                        v69[4] = var36_21;
                                                        v69[3] = var75_74.e;
                                                        v69[2] = var75_74.d;
                                                        v69[1] = (double)var6_5;
                                                        v69[0] = (double)var7_4;
                                                        var76_75 = h7.f(v69);
                                                        v70 = var75_74.a;
                                                        v71 = var75_74.d;
                                                        v72 = var75_74.e;
                                                        try {
                                                            if (!var76_75) break block354;
                                                        }
                                                        catch (MatchException v73) {
                                                            throw v73;
                                                        }
                                                        catch (MatchException v74) {
                                                            throw v74;
                                                        }
                                                        if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) == false) break block355;
                                                        v76 = StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)var3_2);
                                                        break block374;
                                                    }
                                                    v76 = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                                                    break block374;
                                                }
                                                v76 = StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) != false ? StringDecryptor.a("r", (Object)new Object[0], (long)1532256883927107019L, (long)var3_2) : StringDecryptor.a("r", (Object)new Object[0], (long)1453055346187997700L, (long)var3_2);
                                            }
                                            v77 = new Object[4];
                                            v77[3] = v76;
                                            v77[2] = var42_24;
                                            v77[1] = v72;
                                            v77[0] = v71;
                                            v70.a(v77);
                                        }
                                        break block358;
                                    }
                                    if (StringDecryptor.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)var3_2) != df_.Bind) break block356;
                                    try {
                                        v78 = this;
                                    }
                                    catch (MatchException v79) {
                                        throw v79;
                                    }
                                    catch (MatchException v80) {
                                        throw v80;
                                    }
                                    if (StringDecryptor.a("\u00fd", (Object)v78.i, (Object)new Object[0], (long)1474131379823191613L, (long)var3_2) != n__.Normal) break block356;
                                    if (this.s) {
                                        var63_41 = "...";
                                    } else if (this.i.i.a(new Object[0]) == -1) {
                                        var63_41 = " ";
                                    } else if (this.i.i.c(new Object[0])) {
                                        v82 = new Object[2];
                                        v82[1] = this.i.i.a(new Object[0]);
                                        v82[0] = var10_8;
                                        v83 = tj_.a(v82);
                                    } else {
                                        v83 = var63_41 = tj_.b(new Object[]{this.i.i.a(new Object[0])});
                                    }
                                    if (this.i.i.a(new Object[0]) == -1) {
                                        v84 = new Object[1];
                                        v84[0] = var46_26;
                                        v85 = new Object[1];
                                        v85[0] = var8_7;
                                        v86 = q6.a(v84).h(v85) - h7.a * 2.0;
                                    } else {
                                        v87 = new Object[1];
                                        v87[0] = var46_26;
                                        v88 = new Object[2];
                                        v88[1] = var63_41;
                                        v88[0] = var38_22;
                                        v86 = q6.a(v87).f(v88);
                                    }
                                    var64_76 = v86;
                                    v89 = new Object[1];
                                    v89[0] = var46_26;
                                    v90 = new Object[1];
                                    v90[0] = var8_7;
                                    var66_77 = q6.a(v89).h(v90);
                                    var68_61 = Math.max(var64_76, var66_77);
                                    this.x = this.d + this.f - (var68_61 + h7.a * (double)(var68_61 > var64_76 ? 2 : 4)) - h7.a * 6.0;
                                    this.y = this.e + this.j * 0.5 - (var66_77 * 0.5 + h7.a);
                                    this.z = var68_61 + h7.a * (double)(var68_61 > var64_76 ? 2 : 4);
                                    this.A = var66_77 + h7.a * 2.0;
                                    v91 = new Object[8];
                                    v91[7] = StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) != false ? StringDecryptor.a("r", (Object)new Object[0], (long)1480423194982039488L, (long)var3_2) : StringDecryptor.a("r", (Object)new Object[0], (long)1528678256491428829L, (long)var3_2);
                                    v91[6] = var34_20;
                                    v91[5] = h7.a * 4.0;
                                    v91[4] = 15;
                                    v91[3] = this.A;
                                    v91[2] = this.z;
                                    v91[1] = this.y;
                                    v91[0] = this.x;
                                    qj_.n(v91);
                                    v92 = new Object[1];
                                    v92[0] = var46_26;
                                    v93 = new Object[5];
                                    v93[4] = var48_27;
                                    v93[3] = StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) != false ? StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)var3_2) : StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                                    v93[2] = this.e + this.j * 0.5 - var66_77 * 0.5;
                                    v93[1] = this.d + this.f - (var68_61 + h7.a * (double)(var68_61 > var64_76 ? 2 : 4)) * 0.5 - h7.a * 6.0 - var64_76 / 2.0;
                                    v93[0] = var63_41;
                                    q6.a(v92).j(v93);
                                    v94 = new Object[7];
                                    v94[6] = this.A;
                                    v94[5] = this.z;
                                    v94[4] = var36_21;
                                    v94[3] = this.y;
                                    v94[2] = this.x;
                                    v94[1] = (double)var6_5;
                                    v94[0] = (double)var7_4;
                                    try {
                                        if (!h7.f(v94)) break block357;
                                    }
                                    catch (MatchException v95) {
                                        throw v95;
                                    }
                                    catch (MatchException v96) {
                                        throw v96;
                                    }
                                    wo.j.o = dI.IBeam;
                                }
                                if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1539788745260027419L, (long)var3_2) != false && !this.s) {
                                    try {
                                        v97 = new Object[1];
                                        v97[0] = var46_26;
                                        v98 = q6.a(v97);
                                        v99 = "_";
                                        v100 = this.d + this.f;
                                        v101 = var68_61;
                                        v102 = h7.a;
                                        v103 = var68_61 == var64_76 ? 0 : (var68_61 > var64_76 ? 1 : -1);
                                    }
                                    catch (MatchException v104) {
                                        throw v104;
                                    }
                                    catch (MatchException v105) {
                                        throw v105;
                                    }
                                    v106 = new Object[1];
                                    v106[0] = var46_26;
                                    v107 = new Object[2];
                                    v107[1] = "_";
                                    v107[0] = var38_22;
                                    v108 = new Object[5];
                                    v108[4] = var48_27;
                                    v108[3] = StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) != false ? StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)var3_2) : StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                                    v108[2] = this.e + this.j * 0.5 - var66_77 * 0.5;
                                    v108[1] = v100 - (v101 + v102 * (double)(v103 > 0 ? 2 : 4)) * 0.5 - h7.a * 6.0 - q6.a(v106).f(v107) / 2.0;
                                    v108[0] = v99;
                                    v98.j(v108);
                                }
                                break block358;
                            }
                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)var3_2) != df_.State) break block358;
                            try {
                                if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1474131379823191613L, (long)var3_2) != n__.Normal) break block358;
                            }
                            catch (MatchException v109) {
                                try {
                                    throw v109;
                                }
                                catch (MatchException v110) {
                                    throw StringDecryptor.a("r", (Object)v110, (long)1493747675243536533L, (long)var3_2);
                                }
                            }
                            switch (ja_.b[((dh_)nL.x.a0.a()).ordinal()]) {
                                case 1: {
                                    try {
                                        v111 = this.d + this.f - 6.0 * h7.a - this.j * 1.2;
                                        v112 = this.e + this.j * 0.2;
                                        v113 = this.j * 1.2;
                                        v114 = this.j * 0.6;
                                        v115 = 15;
                                        v116 = this.j * 0.8;
                                        if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) != false) {
                                        }
                                        // pseudo: GOTO lbl637
                                    }
                                    catch (MatchException v117) {
                                        throw v117;
                                    }
                                    catch (MatchException v118) {
                                        throw v118;
                                    }
                                    v119 = StringDecryptor.a("r", (Object)new Object[0], (long)1480423194982039488L, (long)var3_2);
                                    // pseudo: GOTO lbl639
lbl637:
                                    // 1 sources

                                    v119 = StringDecryptor.a("r", (Object)new Object[0], (long)1528678256491428829L, (long)var3_2);
lbl639:
                                    // 2 sources

                                    v120 = new Object[8];
                                    v120[7] = v119;
                                    v120[6] = var34_20;
                                    v120[5] = v116;
                                    v120[4] = v115;
                                    v120[3] = v114;
                                    v120[2] = v113;
                                    v120[1] = v112;
                                    v120[0] = v111;
                                    qj_.n(v120);
                                    try {
                                        if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) != false) {
                                        }
                                        // pseudo: GOTO lbl665
                                    }
                                    catch (MatchException v121) {
                                        throw v121;
                                    }
                                    catch (MatchException v122) {
                                        throw v122;
                                    }
                                    v123 = this.j * 0.5;
                                    // pseudo: GOTO lbl666
lbl665:
                                    // 1 sources

                                    v123 = this.j * 1.1;
lbl666:
                                    // 2 sources

                                    var50_35 = StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) != false ? StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)var3_2) : StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                                    var51_36 = this.j * 0.4;
                                    var53_37 = this.e + this.j * 0.3;
                                    var55_38 = this.d + this.f - 6.0 * h7.a - v123;
                                    v124 = new Object[5];
                                    v124[4] = var50_35;
                                    v124[3] = var51_36;
                                    v124[2] = var53_37;
                                    v124[1] = var55_38;
                                    v124[0] = var22_14;
                                    qj_.p(v124);
                                    break;
                                }
                                case 2: {
                                    try {
                                        v125 = this.d + this.f - 6.0 * h7.a - this.j * 0.6;
                                        v126 = this.e + this.j * 0.2;
                                        v127 = this.j * 0.6;
                                        if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) != false) {
                                        }
                                        // pseudo: GOTO lbl696
                                    }
                                    catch (MatchException v128) {
                                        throw v128;
                                    }
                                    catch (MatchException v129) {
                                        throw v129;
                                    }
                                    v130 = StringDecryptor.a("r", (Object)new Object[0], (long)1480423194982039488L, (long)var3_2);
                                    // pseudo: GOTO lbl697
lbl696:
                                    // 1 sources

                                    v130 = StringDecryptor.a("r", (Object)new Object[0], (long)1528678256491428829L, (long)var3_2);
lbl697:
                                    // 2 sources

                                    var50_35 = v130;
                                    var51_36 = v127;
                                    var53_37 = v126;
                                    var55_38 = v125;
                                    v131 = new Object[5];
                                    v131[4] = var50_35;
                                    v131[3] = var51_36;
                                    v131[2] = var53_37;
                                    v131[1] = var55_38;
                                    v131[0] = var22_14;
                                    qj_.p(v131);
                                    try {
                                        if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) == false) break block358;
                                    }
                                    catch (MatchException v132) {
                                        throw v132;
                                    }
                                    catch (MatchException v133) {
                                        throw v133;
                                    }
                                }
                                v134 = new Object[5];
                                v134[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)var3_2);
                                v134[3] = this.j * 0.3;
                                v134[2] = this.e + this.j * 0.35;
                                v134[1] = this.d + this.f - 6.0 * h7.a - this.j * 0.45;
                                v134[0] = var22_14;
                                qj_.p(v134);
                                break;
                                case 3: {
                                    try {
                                        v135 = this.d + this.f - 6.0 * h7.a - this.j * 0.3;
                                        v136 = this.e + this.j * 0.5;
                                        v137 = this.d + this.f - 6.0 * h7.a - this.j * 0.15;
                                        v138 = this.e + this.j * 0.8;
                                        if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) == false) {
                                        }
                                        // pseudo: GOTO lbl746
                                    }
                                    catch (MatchException v139) {
                                        throw v139;
                                    }
                                    catch (MatchException v140) {
                                        throw v140;
                                    }
                                    v141 = StringDecryptor.a("r", (Object)new Object[0], (long)1528678256491428829L, (long)var3_2);
                                    // pseudo: GOTO lbl747
lbl746:
                                    // 1 sources

                                    v141 = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var3_2);
lbl747:
                                    // 2 sources

                                    var50_35 = v141;
                                    var51_36 = v138;
                                    var53_37 = v137;
                                    var55_38 = v136;
                                    v142 = new Object[6];
                                    v142[5] = var50_35;
                                    v142[4] = var51_36;
                                    v142[3] = var53_37;
                                    v142[2] = var55_38;
                                    v142[1] = var28_17;
                                    v142[0] = v135;
                                    qj_.l(v142);
                                    var50_35 = StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) == false ? StringDecryptor.a("r", (Object)new Object[0], (long)1528678256491428829L, (long)var3_2) : StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var3_2);
                                    var51_36 = this.e + this.j * 0.2;
                                    var53_37 = this.d + this.f - 6.0 * h7.a;
                                    var55_38 = this.e + this.j * 0.8;
                                    v143 = new Object[6];
                                    v143[5] = var50_35;
                                    v143[4] = var51_36;
                                    v143[3] = var53_37;
                                    v143[2] = var55_38;
                                    v143[1] = var28_17;
                                    v143[0] = this.d + this.f - 6.0 * h7.a - this.j * 0.15;
                                    qj_.l(v143);
                                    break;
                                }
                            }
                            break block358;
                        }
                        try {
                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)var3_2) != df_.Icons) break block358;
                        }
                        catch (MatchException v144) {
                            throw v144;
                        }
                        catch (MatchException v145) {
                            throw v145;
                        }
                        v146 = StringDecryptor.a("r", (Object)new Object[0], (long)1499166776510172385L, (long)var3_2);
                        if (v146 == false) break block358;
                        if (this.i.i.a(new Object[0]) == -1) {
                            var63_42 = " ";
                        } else if (this.i.i.c(new Object[0])) {
                            v149 = new Object[2];
                            v149[1] = this.i.i.a(new Object[0]);
                            v149[0] = var10_8;
                            v150 = tj_.a(v149);
                        } else {
                            v150 = var63_42 = tj_.b(new Object[]{this.i.i.a(new Object[0])});
                        }
                        if (this.i.i.a(new Object[0]) == -1) {
                            v151 = new Object[1];
                            v151[0] = var46_26;
                            v152 = new Object[1];
                            v152[0] = var8_7;
                            v153 = q6.a(v151).h(v152) - h7.a * 2.0;
                        } else {
                            v154 = new Object[1];
                            v154[0] = var46_26;
                            v155 = new Object[2];
                            v155[1] = var63_42;
                            v155[0] = var38_22;
                            v153 = q6.a(v154).f(v155);
                        }
                        var64_76 = v153;
                        v156 = new Object[1];
                        v156[0] = var46_26;
                        v157 = new Object[1];
                        v157[0] = var8_7;
                        var66_77 = q6.a(v156).h(v157);
                        var68_61 = Math.max(var64_76, var66_77);
                        var70_66 = StringDecryptor.a("r", (Object)new Object[0], (long)1665118003769726805L, (long)var3_2) == dc_.Right ? this.d + h7.a * 6.0 : this.d + this.f - (var68_61 + h7.a * (double)(var68_61 > var64_76 ? 2 : 4)) * 0.5 - this.j * 0.1 - var64_76 / 2.0;
                        v158 = new Object[1];
                        v158[0] = var46_26;
                        v159 = new Object[5];
                        v159[4] = var48_27;
                        v159[3] = StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) != false ? StringDecryptor.a("r", (Object)new Object[0], (long)1532256883927107019L, (long)var3_2) : StringDecryptor.a("r", (Object)new Object[0], (long)1453055346187997700L, (long)var3_2);
                        v159[2] = this.e + this.j * 0.5 - var66_77 * 0.5;
                        v159[1] = var70_66;
                        v159[0] = var63_42;
                        q6.a(v158).j(v159);
                        try {
                            if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1539788745260027419L, (long)var3_2) == false) break block358;
                        }
                        catch (MatchException v160) {
                            throw v160;
                        }
                        catch (MatchException v161) {
                            throw v161;
                        }
                        if (this.s) break block358;
                        try {
                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1665118003769726805L, (long)var3_2) != dc_.Right) break block359;
                        }
                        catch (MatchException v162) {
                            throw v162;
                        }
                        catch (MatchException v163) {
                            throw v163;
                        }
                        v164 = this.d + h7.a * 6.0;
                        break block375;
                    }
                    v165 = new Object[1];
                    v165[0] = var46_26;
                    v166 = new Object[2];
                    v166[1] = "_";
                    v166[0] = var38_22;
                    v164 = this.d + this.f - (var68_61 + h7.a * (double)(var68_61 > var64_76 ? 2 : 4)) * 0.5 - this.j * 0.1 - q6.a(v165).f(v166) / 2.0;
                }
                var72_71 = v164;
                v167 = new Object[1];
                v167[0] = var46_26;
                v168 = new Object[5];
                v168[4] = var48_27;
                v168[3] = StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) != false ? StringDecryptor.a("r", (Object)new Object[0], (long)1498378853227240816L, (long)var3_2) : StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                v168[2] = this.e + this.j * 0.5 - var66_77 * 0.5;
                v168[1] = var72_71;
                v168[0] = "_";
                q6.a(v167).j(v168);
            }
            if (var58_29 != null) {
                p8.b = var59_31;
            }
            if (!this.i.o) {
                this.g = this.j;
                return;
            }
            var63_43 = this.j;
            var65_46 = new HashSet<E>();
            var66_78 = -1;
            if (this.w == null) break block376;
            for (var67_48 = 0; var67_48 < this.k.size(); ++var67_48) {
                block360: {
                    var68_62 = (hS)this.k.get(var67_48);
                    if (!(var68_62 instanceof iu_)) continue;
                    var69_52 = (iu_)var68_62;
                    if (var69_52.m != this.w) continue;
                    var70_67 = p8.b;
                    if (var58_29 == null) { /* pseudo: GOTO lbl_1000 */ }
                    try {
                        v169 = var69_52.m;
                        v170 = var58_29;
                    }
                    catch (MatchException v171) {
                        throw v171;
                    }
                    catch (MatchException v172) {
                        throw v172;
                    }
                    if (v169 != v170) {
                    }
                    // pseudo: GOTO lbl_1000
                    if (var69_52.m.g != var58_29) {
                        v174 = true;
                    } else lbl_1000:
                    // 3 sources

                    {
                        v174 = false;
                    }
                    var71_57 = v174;
                    try {
                        if (!var71_57) break block360;
                    }
                    catch (MatchException v175) {
                        throw v175;
                    }
                    catch (MatchException v176) {
                        throw v176;
                    }
                    p8.b *= 1.0f - nL.x.aJ.a(new Object[0]).floatValue();
                }
                v177 = new Object[7];
                v177[6] = Float.valueOf(var2_6);
                v177[5] = var18_12;
                v177[4] = var6_5;
                v177[3] = var7_4;
                v177[2] = var5_3;
                v177[1] = var63_43;
                v177[0] = var69_52;
                var63_43 += this.b(v177);
                if (var71_57) {
                    p8.b = var70_67;
                }
                v178 = new Object[9];
                v178[8] = var65_46;
                v178[7] = Float.valueOf(var2_6);
                v178[6] = var6_5;
                v178[5] = var7_4;
                v178[4] = var5_3;
                v178[3] = var16_11;
                v178[2] = var63_43;
                v178[1] = var67_48;
                v178[0] = var69_52;
                var63_43 = this.e(v178);
                var66_78 = var67_48;
                break;
            }
        }
        for (var67_48 = 0; var67_48 < this.k.size(); ++var67_48) {
            block362: {
                block361: {
                    var68_63 = (hS)this.k.get(var67_48);
                    if (!(var68_63 instanceof h9)) continue;
                    var69_53 = (h9)var68_63;
                    try {
                        if (var67_48 == var66_78) {
                            continue;
                        }
                    }
                    catch (MatchException v179) {
                        throw v179;
                    }
                    catch (MatchException v180) {
                        throw v180;
                    }
                    if (var69_53 instanceof ip_) {
                        try {
                            if (StringDecryptor.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)var3_2) == df_.Bind) {
                                continue;
                            }
                        }
                        catch (MatchException v181) {
                            throw v181;
                        }
                        catch (MatchException v182) {
                            throw v182;
                        }
                    }
                    if (!this.a(var69_53)) continue;
                    var70_68 = p8.b;
                    var71_58 = false;
                    try {
                        if (var58_29 == null) break block361;
                    }
                    catch (MatchException v183) {
                        throw v183;
                    }
                    catch (MatchException v184) {
                        throw v184;
                    }
                    try {
                        if (var69_53.i == var58_29) break block361;
                    }
                    catch (MatchException v185) {
                        throw v185;
                    }
                    catch (MatchException v186) {
                        throw v186;
                    }
                    if (var69_53.i.g != var58_29) {
                        var71_58 = true;
                    }
                }
                try {
                    if (!var71_58) break block362;
                }
                catch (MatchException v187) {
                    throw v187;
                }
                catch (MatchException v188) {
                    throw v188;
                }
                p8.b *= 1.0f - nL.x.aJ.a(new Object[0]).floatValue();
            }
            v189 = new Object[7];
            v189[6] = Float.valueOf(var2_6);
            v189[5] = var18_12;
            v189[4] = var6_5;
            v189[3] = var7_4;
            v189[2] = var5_3;
            v189[1] = var63_43;
            v189[0] = var69_53;
            var63_43 += this.b(v189);
            if (var71_58) {
                p8.b = var70_68;
            }
            v190 = new Object[9];
            v190[8] = var65_46;
            v190[7] = Float.valueOf(var2_6);
            v190[6] = var6_5;
            v190[5] = var7_4;
            v190[4] = var5_3;
            v190[3] = var16_11;
            v190[2] = var63_43;
            v190[1] = var67_48;
            v190[0] = var69_53;
            var63_43 = this.e(v190);
        }
        if (this.w == null) {
            v191 = new Object[6];
            v191[5] = var30_18;
            v191[4] = var63_43;
            v191[3] = Float.valueOf(var2_6);
            v191[2] = var6_5;
            v191[1] = var7_4;
            v191[0] = var5_3;
            var63_43 = this.c(v191);
        }
        this.g = var63_43;
        v192 = new Object[7];
        v192[6] = this.j;
        v192[5] = this.f;
        v192[4] = var36_21;
        v192[3] = this.e;
        v192[2] = this.d;
        v192[1] = (double)var6_5;
        v192[0] = (double)var7_4;
        if (h7.f(v192) == false) return;
        try {
            v193 = nL.x;
        }
        catch (MatchException v194) {
            throw v194;
        }
        catch (MatchException v195) {
            throw v195;
        }
        if (v193.aF.a(new Object[0]) != 0) {
            try {
                v196 = this;
            }
            catch (MatchException v197) {
                throw v197;
            }
            catch (MatchException v198) {
                throw v198;
            }
            v199 = new Object[2];
            v199[1] = (double)nL.x.aF.a(new Object[0]).intValue() * 1000.0;
            v199[0] = var20_13;
            if (v196.t.a(v199) == false) return;
        }
        var67_49 = this.i.e;
        var68_64 = this.r;
        var69_54 = var68_64.length;
        var70_69 = 0;
        while (true) {
            block363: {
                block378: {
                    block364: {
                        block377: {
                            block365: {
                                if (var70_69 >= var69_54) {
                                    v201 = new Object[3];
                                    v201[2] = this.d + this.f + (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)var3_2) * h7.a;
                                    v201[1] = this.d - (double)StringDecryptor.a("r", (Object)new Object[0], (long)1462002843906271404L, (long)var3_2) * h7.a;
                                    v201[0] = var67_49;
                                    wo.j.g(v201);
                                    this.i.f = true;
                                    return;
                                }
                                var71_59 = var68_64[var70_69];
                                if (var71_59 == null) break block363;
                                try {
                                    v202 = new Object[1];
                                    v202[0] = var24_15;
                                    v203 = var71_59.a(v202);
                                }
                                catch (MatchException v204) {
                                    throw v204;
                                }
                                catch (MatchException v205) {
                                    throw v205;
                                }
                                if (!v203) break block363;
                                v207 = new Object[7];
                                v207[6] = var71_59.f;
                                v207[5] = var71_59.f;
                                v207[4] = var36_21;
                                v207[3] = var71_59.e;
                                v207[2] = var71_59.d;
                                v207[1] = (double)var6_5;
                                v207[0] = (double)var7_4;
                                if (!h7.f(v207)) break block363;
                                try {
                                    v208 = var71_59.a;
                                    v209 = dv_.POWER;
                                }
                                catch (MatchException v210) {
                                    throw v210;
                                }
                                catch (MatchException v211) {
                                    throw v211;
                                }
                                if (v208 != v209) break block364;
                                if (StringDecryptor.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)1632158178549776187L, (long)var3_2) == false) break block365;
                                v214 = "Disable ";
                                break block377;
                            }
                            v214 = "Enable ";
                        }
                        v215 = v214 + (String)StringDecryptor.a("\u00fd", (Object)this.i, (long)1671511783373325650L, (long)var3_2);
                        break block378;
                    }
                    v215 = var71_59.a == dv_.TUNE ? "Change " + (String)StringDecryptor.a("\u00fd", (Object)this.i, (long)1671511783373325650L, (long)var3_2) + " bind" : (var71_59.a == dv_.VIEW_LIST ? "View " + (String)StringDecryptor.a("\u00fd", (Object)this.i, (long)1671511783373325650L, (long)var3_2) + " presets" : (this.i.o != false ? "Hide " : "Show ") + (String)StringDecryptor.a("\u00fd", (Object)this.i, (long)1671511783373325650L, (long)var3_2) + " settings");
                }
                var67_49 = v215;
            }
            ++var70_69;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double b(Object[] objectArray) {
        h9 h92 = (h9)objectArray[0];
        double d = (Double)objectArray[1];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[2];
        int n = (Integer)objectArray[3];
        int n10 = (Integer)objectArray[4];
        long l = (Long)objectArray[5];
        float f = ((Float)objectArray[6]).floatValue();
        long l10 = l = C ^ l;
        long l11 = l10 ^ 0x6C095AF7C2A8L;
        long l12 = l10 ^ 0x6BA359D5CAAAL;
        long l13 = l10 ^ 0x552D3A7096C1L;
        CallSite callSite = StringDecryptor.a("r", (long)-3134925715473808402L, (long)l);
        double d9 = h92.i.g == null ? a * 3.0 : a * 3.0 * 2.0;
        h92.d = this.d + d9;
        h92.e = this.e + d;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = Float.valueOf(f);
        objectArray2[3] = n10;
        objectArray2[2] = n;
        objectArray2[1] = guiGraphicsExtractor;
        objectArray2[0] = l11;
        h92.a(objectArray2);
        h9 h93 = h92;
        if (callSite != null) {
            block25: {
                block26: {
                    try {
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l13;
                        if (!h93.i.d(objectArray3)) break block25;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    double d10 = h92.g;
                    if (!(d10 > 0.0)) break block25;
                    if (h92.j == null) break block26;
                    Object[] objectArray4 = new Object[6];
                    objectArray4[5] = h92.j;
                    objectArray4[4] = h92.g;
                    objectArray4[3] = d9;
                    objectArray4[2] = this.e + d;
                    objectArray4[1] = l12;
                    objectArray4[0] = this.d;
                    qj_.g(objectArray4);
                }
                if (StringDecryptor.a("r", (Object)new Object[0], (long)-3038764289424752851L, (long)l) != false) {
                    h9 h94;
                    try {
                        Object[] objectArray5 = new Object[6];
                        objectArray5[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-2989785237058006868L, (long)l);
                        objectArray5[4] = h92.g;
                        objectArray5[3] = a;
                        objectArray5[2] = this.e + d;
                        objectArray5[1] = l12;
                        objectArray5[0] = this.d;
                        qj_.g(objectArray5);
                        h94 = h92;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (h94.i.g == null) break block25;
                    Object[] objectArray6 = new Object[6];
                    objectArray6[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-2989785237058006868L, (long)l);
                    objectArray6[4] = h92.g;
                    objectArray6[3] = a;
                    objectArray6[2] = this.e + d;
                    objectArray6[1] = l12;
                    objectArray6[0] = this.d + a;
                    qj_.g(objectArray6);
                }
            }
            h93 = h92;
        }
        return h93.g;
    }

    private double c(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n = (Integer)objectArray[1];
        int n10 = (Integer)objectArray[2];
        float f = ((Float)objectArray[3]).floatValue();
        double d = (Double)objectArray[4];
        long l = (Long)objectArray[5];
        long l10 = l = C ^ l;
        long l11 = l10 ^ 0x1D5821C5BE31L;
        long l12 = l10 ^ 0x5E9564971070L;
        Iterator iterator = this.n.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)4289099202887658517L, (long)l);
        while (iterator.hasNext()) {
            block7: {
                hU hU2 = (hU)iterator.next();
                if (callSite == null) break block7;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l12;
                objectArray2[0] = hU2;
                if (!this.k(objectArray2)) {
                    continue;
                }
                Object[] objectArray3 = new Object[7];
                objectArray3[6] = l11;
                objectArray3[5] = Float.valueOf(f);
                objectArray3[4] = n10;
                objectArray3[3] = n;
                objectArray3[2] = guiGraphicsExtractor;
                objectArray3[1] = d;
                objectArray3[0] = hU2;
                d += this.d(objectArray3);
            }
            if (callSite != null) continue;
        }
        return d;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double d(Object[] objectArray) {
        double d;
        block37: {
            hU hU2;
            block34: {
                boolean bl;
                CallSite callSite;
                long l;
                long l10;
                long l11;
                float f;
                int n;
                int n10;
                GuiGraphicsExtractor guiGraphicsExtractor;
                double d9;
                block33: {
                    block36: {
                        hU2 = (hU)objectArray[0];
                        d9 = (Double)objectArray[1];
                        guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[2];
                        n10 = (Integer)objectArray[3];
                        n = (Integer)objectArray[4];
                        f = ((Float)objectArray[5]).floatValue();
                        l11 = (Long)objectArray[6];
                        long l12 = l11 = C ^ l11;
                        long l13 = l12 ^ 0x1DB1BB404526L;
                        l10 = l12 ^ 0x547322D0C76BL;
                        l = l12 ^ 0x53D921F2CF69L;
                        dev.boze.api.option.Option option = hU2.i.getParent();
                        callSite = StringDecryptor.a("r", (long)-2756275008736637393L, (long)l11);
                        if (option == null) break block36;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l13;
                        objectArray2[0] = option;
                        bl = this.n(objectArray2);
                        if (callSite != null) {
                        }
                        break block33;
                        if (bl) break block36;
                        bl = true;
                        break block33;
                        if (true) { // pseudo catch (MatchException matchException)
                            throw matchException;
                        }
                    }
                    bl = false;
                }
                boolean bl2 = bl;
                double d10 = bl2 ? a * 3.0 * 2.0 : a * 3.0;
                hU2.d = this.d + d10;
                hU2.e = this.e + d9;
                Object[] objectArray3 = new Object[5];
                objectArray3[4] = Float.valueOf(f);
                objectArray3[3] = n;
                objectArray3[2] = n10;
                objectArray3[1] = guiGraphicsExtractor;
                objectArray3[0] = l;
                hU2.a(objectArray3);
                d = hU2.g;
                if (callSite == null) break block37;
                if (d > 0.0) {
                }
                break block34;
                hU hU3 = hU2;
                if (hU3.j != null) {
                }
                break block34;
                double d11 = this.d;
                Object[] objectArray4 = new Object[6];
                objectArray4[5] = hU2.j;
                objectArray4[4] = hU2.g;
                objectArray4[3] = d10;
                objectArray4[2] = this.e + d9;
                objectArray4[1] = l10;
                objectArray4[0] = d11;
                qj_.g(objectArray4);
                if (StringDecryptor.a("r", (Object)new Object[0], (long)-2876361816270376212L, (long)l11) != false) {
                }
                break block34;
                double d12 = this.d;
                Object[] objectArray5 = new Object[6];
                objectArray5[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-2647243591655203475L, (long)l11);
                objectArray5[4] = hU2.g;
                objectArray5[3] = a;
                objectArray5[2] = this.e + d9;
                objectArray5[1] = l10;
                objectArray5[0] = d12;
                qj_.g(objectArray5);
                if (!bl2) break block34;
                Object[] objectArray6 = new Object[6];
                objectArray6[5] = StringDecryptor.a("r", (Object)new Object[0], (long)-2647243591655203475L, (long)l11);
                objectArray6[4] = hU2.g;
                objectArray6[3] = a;
                objectArray6[2] = this.e + d9;
                objectArray6[1] = l10;
                objectArray6[0] = this.d + a;
                qj_.g(objectArray6);
                break block34;
                if (true) { // pseudo catch (MatchException matchException)
                    throw matchException;
                }
            }
            d = hU2.g;
        }
        return d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(h9 h92) {
        block10: {
            rY rY2;
            long l = C ^ 0x22C8AFA27E8BL;
            int[] nArray = h9.a();
            try {
                rY2 = this.w;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                if (rY2 != null) break block10;
                if (h92.i.e != null) return false;
            }
            return true;
        }
        try {
            if (h92.i.e != this.w) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(h9 h92) {
        block15: {
            rY rY2;
            long l = C ^ 0x2030EC7C3D9EL;
            int[] nArray = h9.a();
            try {
                rY2 = this.w;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                if (rY2 != null) break block15;
                if (h92.i.e != null) return false;
            }
            return true;
        }
        try {
            try {
                if (h92.i.e == this.w) {
                    return true;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Option option = h92.i;
        try {
            if (!(option instanceof rY)) return false;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        rY rY3 = (rY)option;
        return rY3.a(new Object[0]);
    }

    private double e(Object[] objectArray) {
        h9 h92 = (h9)objectArray[0];
        int n = (Integer)objectArray[1];
        double d = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[4];
        int n10 = (Integer)objectArray[5];
        int n11 = (Integer)objectArray[6];
        float f = ((Float)objectArray[7]).floatValue();
        Set set = (Set)objectArray[8];
        long l10 = (l = C ^ l) ^ 0x2DCCCC2034DFL;
        Object[] objectArray2 = new Object[9];
        objectArray2[8] = set;
        objectArray2[7] = l10;
        objectArray2[6] = Float.valueOf(f);
        objectArray2[5] = n11;
        objectArray2[4] = n10;
        objectArray2[3] = guiGraphicsExtractor;
        objectArray2[2] = d;
        objectArray2[1] = n;
        objectArray2[0] = h92.i;
        d = this.f(objectArray2);
        Object[] objectArray3 = new Object[9];
        objectArray3[8] = set;
        objectArray3[7] = l10;
        objectArray3[6] = Float.valueOf(f);
        objectArray3[5] = n11;
        objectArray3[4] = n10;
        objectArray3[3] = guiGraphicsExtractor;
        objectArray3[2] = d;
        objectArray3[1] = n;
        objectArray3[0] = h92.i.g;
        d = this.f(objectArray3);
        Object[] objectArray4 = new Object[9];
        objectArray4[8] = set;
        objectArray4[7] = l10;
        objectArray4[6] = Float.valueOf(f);
        objectArray4[5] = n11;
        objectArray4[4] = n10;
        objectArray4[3] = guiGraphicsExtractor;
        objectArray4[2] = d;
        objectArray4[1] = n;
        objectArray4[0] = h92.i.e;
        return this.f(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double f(Object[] objectArray) {
        boolean bl;
        Option option = (Option)objectArray[0];
        int n11 = (Integer)objectArray[1];
        double d = (Double)objectArray[2];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[3];
        int n10 = (Integer)objectArray[4];
        int n = (Integer)objectArray[5];
        float f = ((Float)objectArray[6]).floatValue();
        long l12 = (Long)objectArray[7];
        Set set = (Set)objectArray[8];
        long l = l12 = C ^ l12;
        long l11 = l ^ 0x51517A965D92L;
        long l10 = l ^ 0x129C3FC4F3D3L;
        long l13 = l ^ 0x4B2019DB814BL;
        CallSite callSite = StringDecryptor.a("r", (long)-2871399864945324106L, (long)l12);
        try {
            if (option == null) {
                return d;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        List list = (List)this.p.get(option);
        if (list == null) return d;
        try {
            bl = set.contains(option);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (bl) {
            return d;
        }
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = this::a;
        objectArray2[2] = option;
        objectArray2[1] = n11;
        objectArray2[0] = l13;
        if (this.g(objectArray2)) {
            return d;
        }
        Iterator iterator = list.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                set.add(option);
                return d;
            }
            hU hU2 = (hU)iterator.next();
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l10;
            objectArray3[0] = hU2;
            try {
                if (!this.k(objectArray3)) {
                    continue;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray4 = new Object[7];
            objectArray4[6] = l11;
            objectArray4[5] = Float.valueOf(f);
            objectArray4[4] = n;
            objectArray4[3] = n10;
            objectArray4[2] = guiGraphicsExtractor;
            objectArray4[1] = d;
            objectArray4[0] = hU2;
            d += this.d(objectArray4);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        Option option = (Option)objectArray[2];
        Predicate predicate = (Predicate)objectArray[3];
        l = C ^ l;
        int n10 = n + 1;
        CallSite callSite = StringDecryptor.a("r", (long)389178783954539254L, (long)l);
        while (true) {
            block36: {
                boolean bl;
                block38: {
                    block39: {
                        boolean bl2;
                        h9 h92;
                        block40: {
                            block37: {
                                block35: {
                                    if (n10 >= this.k.size()) {
                                        return false;
                                    }
                                    hS hS2 = (hS)this.k.get(n10);
                                    if (!(hS2 instanceof h9)) break block36;
                                    h92 = (h9)hS2;
                                    try {
                                        if (!(h92 instanceof ip_)) break block35;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (StringDecryptor.a("r", (Object)new Object[0], (long)463043907761447883L, (long)l) != df_.Bind) break block35;
                                    break block36;
                                }
                                if (!predicate.test(h92)) break block36;
                                try {
                                    if (h92.i.g != option) break block37;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl2 = true;
                                break block40;
                            }
                            bl2 = false;
                        }
                        bl = bl2;
                        try {
                            if (bl) break block38;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        boolean bl3 = option instanceof rY;
                        if (!bl3) break block38;
                        if (h92.i.e != option) break block39;
                        return true;
                    }
                    boolean bl4 = bl = false;
                }
                if (bl) {
                    return true;
                }
            }
            ++n10;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean h(Object[] objectArray) {
        boolean bl;
        long l;
        jb_ jb_2;
        Predicate predicate;
        Set set;
        int n;
        h9 h92;
        block12: {
            CallSite callSite;
            block10: {
                block11: {
                    h92 = (h9)objectArray[0];
                    n = (Integer)objectArray[1];
                    long l10 = (Long)objectArray[2];
                    set = (Set)objectArray[3];
                    predicate = (Predicate)objectArray[4];
                    jb_2 = (jb_)objectArray[5];
                    l = (l10 = C ^ l10) ^ 0xF9D610152C9L;
                    callSite = StringDecryptor.a("r", (long)-49830613039159074L, (long)l10);
                    Object[] objectArray2 = new Object[6];
                    objectArray2[5] = jb_2;
                    objectArray2[4] = predicate;
                    objectArray2[3] = set;
                    objectArray2[2] = n;
                    objectArray2[1] = h92.i;
                    objectArray2[0] = l;
                    bl = this.i(objectArray2);
                    if (callSite == null) break block10;
                    if (!bl) break block11;
                    return true;
                }
                Object[] objectArray3 = new Object[6];
                objectArray3[5] = jb_2;
                objectArray3[4] = predicate;
                objectArray3[3] = set;
                objectArray3[2] = n;
                objectArray3[1] = h92.i.g;
                objectArray3[0] = l;
                bl = this.i(objectArray3);
            }
            if (callSite == null) return bl;
            if (!bl) break block12;
            return true;
        }
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = jb_2;
        objectArray4[4] = predicate;
        objectArray4[3] = set;
        objectArray4[2] = n;
        objectArray4[1] = h92.i.e;
        objectArray4[0] = l;
        bl = this.i(objectArray4);
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] objectArray) {
        boolean bl;
        long l11 = (Long)objectArray[0];
        Option option = (Option)objectArray[1];
        int n = (Integer)objectArray[2];
        Set set = (Set)objectArray[3];
        Predicate predicate = (Predicate)objectArray[4];
        jb_ jb_2 = (jb_)objectArray[5];
        long l = l11 = C ^ l11;
        long l10 = l ^ 0x579CE78DA79L;
        long l102 = l ^ 0x5CC5E867A8E1L;
        CallSite callSite = StringDecryptor.a("r", (long)-1041269480280791524L, (long)l11);
        try {
            if (option == null) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        List list = (List)this.p.get(option);
        if (list == null) return false;
        try {
            bl = set.contains(option);
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (bl) {
            return false;
        }
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = predicate;
        objectArray2[2] = option;
        objectArray2[1] = n;
        objectArray2[0] = l102;
        if (this.g(objectArray2)) {
            return false;
        }
        Iterator iterator = list.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                set.add(option);
                return false;
            }
            hU hU2 = (hU)iterator.next();
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l10;
            objectArray3[0] = hU2;
            try {
                if (!this.k(objectArray3)) {
                    continue;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (jb_2.a(hU2)) break;
        }
        set.add(option);
        return true;
    }

    private boolean j(Object[] objectArray) {
        jb_ jb_2 = (jb_)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = C ^ l) ^ 0x1337C1050BCCL;
        Iterator iterator = this.n.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)2322094490062796713L, (long)l);
        while (iterator.hasNext()) {
            hU hU2 = (hU)iterator.next();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = hU2;
            boolean bl = this.k(objectArray2);
            if (!bl) {
                continue;
            }
            if (!jb_2.a(hU2)) continue;
            return true;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean k(Object[] objectArray) {
        dev.boze.api.option.Option option;
        long l;
        block8: {
            dev.boze.api.option.Option option2;
            block9: {
                hU hU2 = (hU)objectArray[0];
                long l10 = (Long)objectArray[1];
                l = (l10 = C ^ l10) ^ 0x1905ECDE2966L;
                option2 = hU2.i;
                CallSite callSite = StringDecryptor.a("r", (long)8646627296576659566L, (long)l10);
                option = option2;
                if (callSite == null) break block8;
                if (option.isVisible()) break block9;
                return false;
            }
            option = option2.getParent();
        }
        dev.boze.api.option.Option option3 = option;
        if (option3 == null) {
            return true;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = option3;
        objectArray2[0] = l;
        return this.l(objectArray2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean l(Object[] var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        boolean v14 = false;
        Object v15 = null;
        Object v16 = null;
        boolean v17 = false;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        boolean v20 = false;
        Object v21 = null;
        Object v22 = null;
        boolean v23 = false;
        Object v24 = null;
        Object v25 = null;
        boolean v26 = false;
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v8 = null;
        Object v9 = null;
        long var11_7 = 0L;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_16 = null;
        Object var16_10 = null;
        Object var16_11 = null;
        Object var16_12 = null;
        Object var16_13 = null;
        Object var16_14 = null;
        Object var16_15 = null;
        Object var17_17 = null;
        Object var17_18 = null;
        Object var17_19 = null;
        Object var17_20 = null;
        Object var17_21 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block83: {
            block82: {
                block81: {
                    block80: {
                        block79: {
                            var2_2 = (Long)var1_1[0];
                            var4_3 = (dev.boze.api.option.Option)var1_1[1];
                            v0 = var2_2 = h7.C ^ var2_2;
                            var5_4 = v0 ^ 90312889687051L;
                            var7_5 = v0 ^ 24155543783750L;
                            var9_6 = v0 ^ 79851338121594L;
                            var11_7 = v0 ^ 107848563179564L;
                            var13_8 = StringDecryptor.a("r", (long)185692741706880259L, (long)var2_2);
                            if (var4_3 == null) {
                                return true;
                            }
                            v1 = new Object[2];
                            v1[1] = var4_3;
                            v1[0] = var9_6;
                            var14_9 = this.a(v1);
                            if (var14_9 != null) {
                                v2 = new Object[1];
                                v2[0] = var11_7;
                                try {
                                    if (!var14_9.d(v2)) {
                                        return false;
                                    }
                                }
                                catch (MatchException v3) {
                                    throw v3;
                                }
                                catch (MatchException v4) {
                                    throw v4;
                                }
                                if (var14_9 instanceof rY) {
                                    var16_10 = (rY)var14_9;
                                    v5 = new Object[2];
                                    v5[1] = var16_10;
                                    v5[0] = var7_5;
                                    return this.m(v5);
                                }
                                var15_16 = var14_9.c(new Object[0]);
                            } else {
                                v6 = var4_3 instanceof ToggleOption;
                            }
lbl44:
                            // 7 sources

                            while (true) {
                                try {
                                    if (!var15_16) {
                                        return false;
                                    }
                                }
                                catch (MatchException v8) {
                                    throw v8;
                                }
                                catch (MatchException v9) {
                                    throw v9;
                                }
                                v10 = new Object[2];
                                v10[1] = var4_3.getParent();
                                v10[0] = var5_4;
                                return this.l(v10);
                            }
                            if (!v6) break block79;
                            var16_11 = (hU)this.o.get(var4_3);
                            try {
                                if (var16_11 instanceof h3) {
                                }
                                // pseudo: GOTO lbl_1000
                            }
                            catch (MatchException v11) {
                                throw v11;
                            }
                            catch (MatchException v12) {
                                throw v12;
                            }
                            catch (MatchException v13) {
                                throw v13;
                            }
                            var17_17 = (h3)var16_11;
                            if (var17_17.o) {
                                v14 = true;
                            } else lbl_1000:
                            // 2 sources

                            {
                                v14 = false;
                            }
                            var15_16 = v14;
                            // pseudo: GOTO lbl44
                        }
                        if (!(var4_3 instanceof SliderOption)) break block80;
                        var16_12 = (hU)this.o.get(var4_3);
                        try {
                            if (var16_12 instanceof h2) {
                            }
                            // pseudo: GOTO lbl_1000
                        }
                        catch (MatchException v15) {
                            throw v15;
                        }
                        catch (MatchException v16) {
                            throw v16;
                        }
                        var17_18 = (h2)var16_12;
                        if (var17_18.o) {
                            v17 = true;
                        } else lbl_1000:
                        // 2 sources

                        {
                            v17 = false;
                        }
                        var15_16 = v17;
                        // pseudo: GOTO lbl44
                    }
                    if (!(var4_3 instanceof dev.boze.api.option.ModeOption)) break block81;
                    var16_13 = (hU)this.o.get(var4_3);
                    try {
                        if (var16_13 instanceof hX) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v18) {
                        throw v18;
                    }
                    catch (MatchException v19) {
                        throw v19;
                    }
                    var17_19 = (hX)var16_13;
                    if (var17_19.n) {
                        v20 = true;
                    } else lbl_1000:
                    // 2 sources

                    {
                        v20 = false;
                    }
                    var15_16 = v20;
                    // pseudo: GOTO lbl44
                }
                if (!(var4_3 instanceof BindOption)) break block82;
                var16_14 = (hU)this.o.get(var4_3);
                try {
                    if (var16_14 instanceof hV) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v21) {
                    throw v21;
                }
                catch (MatchException v22) {
                    throw v22;
                }
                var17_20 = (hV)var16_14;
                if (var17_20.o) {
                    v23 = true;
                } else lbl_1000:
                // 2 sources

                {
                    v23 = false;
                }
                var15_16 = v23;
                // pseudo: GOTO lbl44
            }
            if (!(var4_3 instanceof ParentOption)) break block83;
            var16_15 = (hU)this.o.get(var4_3);
            try {
                if (var16_15 instanceof h0) {
                }
                // pseudo: GOTO lbl_1000
            }
            catch (MatchException v24) {
                throw v24;
            }
            catch (MatchException v25) {
                throw v25;
            }
            var17_21 = (h0)var16_15;
            if (var17_21.n) {
                v26 = true;
            } else lbl_1000:
            // 2 sources

            {
                v26 = false;
            }
            var15_16 = v26;
            // pseudo: GOTO lbl44
        }
        var15_16 = true;
        // pseudo: while (true)
    }

    private boolean m(Object[] objectArray) {
        long l = (Long)objectArray[0];
        rY rY2 = (rY)objectArray[1];
        l = C ^ l;
        boolean bl = this.w == rY2;
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean n(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        dev.boze.api.option.Option option;
        block19: {
            block20: {
                dev.boze.api.option.Option option2;
                block17: {
                    block18: {
                        option = (dev.boze.api.option.Option)objectArray[0];
                        long l = (Long)objectArray[1];
                        l = C ^ l;
                        callSite = StringDecryptor.a("r", (long)-4570324686650321150L, (long)l);
                        option2 = option;
                        if (callSite == null) break block17;
                        if (option2 != null) break block18;
                        return false;
                    }
                    option2 = option;
                }
                bl = option2 instanceof PageOption;
                if (callSite == null) break block19;
                if (!bl) break block20;
                return true;
            }
            bl = option instanceof jS;
        }
        if (callSite == null) return bl;
        if (!bl) return false;
        jS jS2 = (jS)((Object)option);
        boolean bl2 = jS2.a(new Object[0]) instanceof rY;
        if (!bl2) return false;
        return true;
    }

    /*
     * Loose catch block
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean o(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = C ^ l) ^ 0x3FD0488BA74L;
        CallSite callSite = StringDecryptor.a("r", (long)-3510976927570372394L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = this.i;
        Object object = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)-3513152211761307315L, (long)l);
        if (callSite != null) {
            try {
                if (object == false) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.i instanceof k4;
        }
        if (object != false) {
            return false;
        }
        Module module = this.i;
        boolean bl = module instanceof lN;
        if (callSite == null) return bl;
        if (!bl) {
            return true;
        }
        lN lN2 = (lN)module;
        try {
            if (StringDecryptor.a("\u00fd", (Object)lN2, (Object)new Object[0], (long)-3515345915413797205L, (long)l) != false) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
    // removed duplicate method
        boolean bl2 = lN2.y.a();
        if (bl2) return true;
        return false;
    }
    // removed duplicate method
    // removed duplicate method
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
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

