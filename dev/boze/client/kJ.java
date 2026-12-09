/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.BozeInstance;
import dev.boze.api.addon.AddonModule;
import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.oO;
import dev.boze.client.od_;
import dev.boze.client.p8;
import dev.boze.client.q6;
import dev.boze.client.qb_;
import dev.boze.client.qj_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.s2;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class kJ
extends kf_ {
    private final BooleanOption K;
    private final BooleanOption L;
    public final BooleanOption M;
    private final DoubleOption N;
    private final BooleanOption O;
    private final BooleanOption P;
    private final rt_ Q;
    private final rt_ R;
    private final rt_ S;
    private final BooleanOption T;
    private final DoubleOption U;
    public static final kJ V;
    public final HashMap W;
    public final HashMap X;
    public float Y;
    private static final long Z;
    private static final Map kb;

    public kJ() {
        long l;
        long l10 = l = Z ^ 0x177B9DD94B73L;
        long l11 = l10 ^ 0x4ABD866B55E8L;
        long l12 = l10 ^ 0x33E45DC4CE3DL;
        long l13 = l10 ^ 0xA773646D6CBL;
        long l14 = l10 ^ 0x2C7BD768582BL;
        int n = (int)(l14 >>> 48);
        int n10 = (int)(l14 << 16 >>> 32);
        int n11 = (int)(l14 << 48 >>> 48);
        long l15 = l10 ^ 0xAFD62AC2274L;
        super("ArrayList", "Shows a list of enabled modules", ModuleCategory.Hud, 0.0, 0.0, (short)n, 2, n10, 40.0, (short)n11, 40.0);
        this.K = new BooleanOption("OnlyBound", false, "Only show modules with binds");
        this.L = new BooleanOption("Addons", true, "Show addon modules in the arraylist");
        this.M = new BooleanOption("Animations", false, "Enables animations\nNote: For this to work, ArrayList has to be on one side of the screen");
        this.N = new DoubleOption("Duration", 0.25, 0.1, 5.0, 0.1, "Animation duration in seconds", this.M::a);
        this.O = new BooleanOption("Brackets", true, "Show brackets around module info");
        this.P = new BooleanOption("Custom", false, "Use custom theme settings");
        this.Q = new rt_(l11, "Text", qx_.j, "Text color", (Option)this.P);
        this.R = new rt_(l11, "Info", qx_.a, "Bind color", (Option)this.P);
        this.S = new rt_(l11, "Brackets", qx_.O, "Info color", (Option)this.P);
        this.T = new BooleanOption("Shadow", false, l13, "Text shadow", (Option)this.P);
        this.U = new DoubleOption("Spacing", 1.5, 0.0, 3.0, 0.1, "Spacing between lines", l15, this.P);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = 0.0f;
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = true;
        this.n(objectArray);
    }

    private String d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = Z ^ l;
        String string = this.O.a() != false ? "[" : "";
        return string;
    }

    private String e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = Z ^ l;
        String string = this.O.a() != false ? "]" : "";
        return string;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        block16: {
            long l = Z ^ 0x2F1BDC0B9269L;
            long l10 = l ^ 0x44D638B834C1L;
            String string = oO.b();
            if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                return;
            }
            try {
                if (!this.m(new Object[0])) break block16;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (this.M.a().booleanValue() && this.L.a().booleanValue()) {
                for (AddonModule addonModule : BozeInstance.INSTANCE.getModules()) {
                    block17: {
                        try {
                            if (this.X.getOrDefault(addonModule, addonModule.getState()).booleanValue() == addonModule.getState()) break block17;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        this.W.put(new oO(addonModule.getTitle(), l10, addonModule.getArrayListInfo(), addonModule.getState()), System.currentTimeMillis());
                    }
                    this.X.put(addonModule, addonModule.getState());
                }
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        int[] nArray;
        Object object;
        long l;
        long l10;
        block34: {
            block32: {
                block31: {
                    boolean bl3;
                    block33: {
                        block30: {
                            block29: {
                                l10 = (Long)objectArray[0];
                                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                l = l10 ^ 0x6E2B9193D2A3L;
                                Iterator iterator = this.W.entrySet().iterator();
                                CallSite callSite = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l10);
                                while (iterator.hasNext()) {
                                    object = iterator.next();
                                    long l11 = (Long)object.getValue();
                                    long l12 = System.currentTimeMillis();
                                    long l13 = l12 - l11;
                                    try {
                                        if (!((double)l13 > this.N.a(new Object[0]) * 1000.0)) continue;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    iterator.remove();
                                }
                                object = new int[]{0};
                                nArray = new int[]{1};
                                try {
                                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l10) == true) break block29;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l10);
                                if (callSite2 != 2) break block30;
                            }
                            bl3 = true;
                            break block33;
                        }
                        bl3 = false;
                    }
                    bl2 = bl3;
                    try {
                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l10) == 2) break block31;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l10);
                    if (callSite != 4) break block32;
                }
                bl = true;
                break block34;
            }
            bl = false;
        }
        boolean bl4 = bl;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        List list = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9000090771742045388L, (long)l10).stream().filter(oO2 -> {
            long l = Z ^ 0x2C2294723ED1L;
            String string = oO.b();
            try {
                if (oO2.c) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl = this.M.a();
            if (!bl) return false;
            if (!this.W.containsKey(oO2)) return false;
            return true;
        }).collect(Collectors.toList());
        this.Y = (float)list.stream().mapToDouble(oO2 -> {
            Boolean bl;
            CallSite callSite;
            q6 q62;
            long l;
            block6: {
                block5: {
                    long l10;
                    long l11 = l10 = Z ^ 0x25871CB2B7EL;
                    long l12 = l11 ^ 0x7011E07FEABCL;
                    long l13 = l11 ^ 0x4DC82A697FBEL;
                    l = l11 ^ 0x32BE9EF151F9L;
                    String string = oO.b();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l12;
                    q62 = q6.a(objectArray);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l13;
                    objectArray2[0] = oO2;
                    callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6266875794666953331L, (long)l10);
                    try {
                        if (!this.P.a().booleanValue()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = this.T.a();
                    break block6;
                }
                bl = nM.x.M.a();
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = (boolean)bl;
            objectArray[1] = callSite;
            objectArray[0] = l;
            return q62.e(objectArray);
        }).max().orElse(0.0);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = (double)this.Y;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-9086459215521021660L, (long)l10);
        boolean bl5 = bl2;
        kJ kJ2 = this;
        int[] nArray2 = nArray;
        boolean bl6 = bl4;
        Object object2 = object;
        kJ kJ3 = this;
        list.stream().sorted(Comparator.comparingDouble(oO2 -> {
            Boolean bl2;
            CallSite callSite;
            q6 q62;
            double d;
            long l;
            block17: {
                block14: {
                    long l10;
                    long l11;
                    long l12;
                    block15: {
                        Boolean bl3;
                        CallSite callSite2;
                        q6 q63;
                        block16: {
                            block13: {
                                BooleanOption booleanOption;
                                long l13 = l12 = Z ^ 0x22F1C9C71A41L;
                                l11 = l13 ^ 0x50B85873DB83L;
                                l10 = l13 ^ 0x6D6192654E81L;
                                l = l13 ^ 0x121726FD60C6L;
                                String string = oO.b();
                                if (!bl5) break block15;
                                try {
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l11;
                                    q63 = q6.a(objectArray);
                                    Object[] objectArray2 = new Object[2];
                                    objectArray2[1] = l10;
                                    objectArray2[0] = oO2;
                                    callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7478028157842500430L, (long)l12);
                                    booleanOption = this.P;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (!booleanOption.a().booleanValue()) break block13;
                                bl3 = this.T.a();
                                break block16;
                            }
                            bl3 = nM.x.M.a();
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = (boolean)bl3;
                        objectArray[1] = callSite2;
                        objectArray[0] = l;
                        d = -q63.e(objectArray);
                        return d;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l11;
                    q62 = q6.a(objectArray);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l10;
                    objectArray3[0] = oO2;
                    callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-7478028157842500430L, (long)l12);
                    try {
                        if (!this.P.a().booleanValue()) break block14;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl2 = this.T.a();
                    break block17;
                }
                bl2 = nM.x.M.a();
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = (boolean)bl2;
            objectArray[1] = callSite;
            objectArray[0] = l;
            d = q62.e(objectArray);
            return d;
        })).forEach(arg_0 -> kJ3.lambda$onRender$3((int[])object2, bl6, nArray2, arg_0));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = (double)object[0];
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-8998889138698315926L, (long)l10);
        if (l10 < 0L) return;
        if (StringDecryptor.a("r", (long)-9050990776155940372L, (long)l10) == false) return;
        StringDecryptor.a("r", "s2tMYb", (long)-9208003910465785498L, (long)l10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    private ArrayList a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = Z ^ l) ^ 0x233B82B3F26CL;
        ArrayList<oO> arrayList = new ArrayList<oO>();
        CallSite callSite = StringDecryptor.a("r", (long)-3016250196751397855L, (long)l);
        ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-2975421251604397101L, (long)l))).a.stream().filter(Module::q).filter(module -> {
            long l = Z ^ 0x5DB3C8A73AD2L;
            long l10 = l ^ 0x4D221CBBEDC3L;
            String string = oO.b();
            try {
                if (this.K.a() == false) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl = module.i.a(objectArray);
            if (bl) return true;
            return false;
        }).filter(module -> {
            long l = Z ^ 0x23E86E53E62EL;
            String string = oO.b();
            try {
                if (module.g == ModuleCategory.Hud) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (module.g == ModuleCategory.Graph) return false;
            return true;
        }).map(module -> {
            long l;
            long l10 = l = Z ^ 0x201563716FCEL;
            long l11 = l10 ^ 0x624CD3E45463L;
            long l12 = l10 ^ 0x4BD887C2C966L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            return new oO(module.a(), l12, module.b(objectArray), module.m(new Object[0]));
        }).forEach(arrayList::add);
        CallSite callSite2 = callSite;
        boolean bl = this.L.a();
        if (callSite2 != null) {
            block8: {
                try {
                    if (!bl) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                BozeInstance.INSTANCE.getModules().stream().filter(AddonModule::isVisible).map(addonModule -> {
                    long l = Z ^ 0x7F5CB4D7EBFCL;
                    long l10 = l ^ 0x149150644D54L;
                    return new oO(addonModule.getTitle(), l10, addonModule.getArrayListInfo(), addonModule.getState());
                }).forEach(arrayList::add);
            }
            bl = arrayList.isEmpty();
        }
        if (!bl) return arrayList;
        arrayList.add(new oO("HudEditor", l10, "", true));
        return arrayList;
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
    private /* synthetic */ void lambda$onRender$3(int[] nArray, boolean bl, int[] nArray2, oO oO2) {
        int n;
        block163: {
            Boolean bl2;
            qv_ qv_2;
            double d;
            double d9;
            CallSite callSite;
            q6 q62;
            Object object;
            double d10;
            double d11;
            qv_ qv_3;
            boolean bl3;
            long l;
            block197: {
                block176: {
                    block196: {
                        block175: {
                            Boolean bl4;
                            String string;
                            q6 q63;
                            double d12;
                            long l10;
                            long l11;
                            block195: {
                                block174: {
                                    double d13;
                                    double d14;
                                    long l12;
                                    long l13;
                                    long l14;
                                    block194: {
                                        block173: {
                                            Boolean bl5;
                                            qv_ qv_4;
                                            double d15;
                                            double d16;
                                            String string2;
                                            q6 q64;
                                            double d17;
                                            double d18;
                                            long l15;
                                            long l16;
                                            block193: {
                                                block172: {
                                                    block192: {
                                                        block171: {
                                                            Boolean bl6;
                                                            String string3;
                                                            q6 q65;
                                                            double d19;
                                                            block191: {
                                                                block170: {
                                                                    double d20;
                                                                    double d21;
                                                                    block190: {
                                                                        block169: {
                                                                            block164: {
                                                                                Boolean bl7;
                                                                                qv_ qv_5;
                                                                                double d22;
                                                                                double d23;
                                                                                CallSite callSite2;
                                                                                q6 q66;
                                                                                block189: {
                                                                                    block168: {
                                                                                        block188: {
                                                                                            block167: {
                                                                                                Boolean bl8;
                                                                                                String string4;
                                                                                                q6 q67;
                                                                                                double d24;
                                                                                                block187: {
                                                                                                    block166: {
                                                                                                        double d25;
                                                                                                        double d26;
                                                                                                        block186: {
                                                                                                            block165: {
                                                                                                                Boolean bl9;
                                                                                                                qv_ qv_6;
                                                                                                                double d27;
                                                                                                                double d28;
                                                                                                                String string5;
                                                                                                                q6 q68;
                                                                                                                block185: {
                                                                                                                    block162: {
                                                                                                                        block184: {
                                                                                                                            block161: {
                                                                                                                                double d29;
                                                                                                                                double d30;
                                                                                                                                block183: {
                                                                                                                                    block160: {
                                                                                                                                        long l17;
                                                                                                                                        block159: {
                                                                                                                                            block181: {
                                                                                                                                                double d31;
                                                                                                                                                double d32;
                                                                                                                                                int n10;
                                                                                                                                                long l18;
                                                                                                                                                block182: {
                                                                                                                                                    block158: {
                                                                                                                                                        block156: {
                                                                                                                                                            double d33;
                                                                                                                                                            double d34;
                                                                                                                                                            qj_ qj_2;
                                                                                                                                                            long l19;
                                                                                                                                                            block180: {
                                                                                                                                                                block157: {
                                                                                                                                                                    Double d35;
                                                                                                                                                                    double d36;
                                                                                                                                                                    block179: {
                                                                                                                                                                        block155: {
                                                                                                                                                                            Boolean bl10;
                                                                                                                                                                            q6 q69;
                                                                                                                                                                            long l20;
                                                                                                                                                                            block178: {
                                                                                                                                                                                block154: {
                                                                                                                                                                                    Boolean bl11;
                                                                                                                                                                                    q6 q610;
                                                                                                                                                                                    CallSite callSite3;
                                                                                                                                                                                    block177: {
                                                                                                                                                                                        block153: {
                                                                                                                                                                                            long l21 = l14 = Z ^ 0x6CC7AE820C36L;
                                                                                                                                                                                            l17 = l21 ^ 0x7A91F28E3779L;
                                                                                                                                                                                            l18 = l21 ^ 0x31F1796E9369L;
                                                                                                                                                                                            l11 = l21 ^ 0x5394867996D4L;
                                                                                                                                                                                            l16 = l21 ^ 0x22780985254L;
                                                                                                                                                                                            l13 = l21 ^ 0x1E8E3F36CDF4L;
                                                                                                                                                                                            l15 = l21 ^ 0x7624CE08DE66L;
                                                                                                                                                                                            l = l21 ^ 0x5B30B7500777L;
                                                                                                                                                                                            l19 = l21 ^ 0x6D0DA3F9B289L;
                                                                                                                                                                                            l12 = l21 ^ 0x19D04E2ABA02L;
                                                                                                                                                                                            long l22 = l21 ^ 0x2357F52058F6L;
                                                                                                                                                                                            l10 = l21 ^ 0x5C2141B876B1L;
                                                                                                                                                                                            l20 = l21 ^ 0x27A191EE4180L;
                                                                                                                                                                                            Object[] objectArray = new Object[2];
                                                                                                                                                                                            objectArray[1] = l22;
                                                                                                                                                                                            objectArray[0] = oO2;
                                                                                                                                                                                            callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-8192052992780221755L, (long)l14);
                                                                                                                                                                                            String string6 = oO.b();
                                                                                                                                                                                            Object[] objectArray2 = new Object[1];
                                                                                                                                                                                            objectArray2[0] = l13;
                                                                                                                                                                                            q610 = q6.a(objectArray2);
                                                                                                                                                                                            try {
                                                                                                                                                                                                if (!this.P.a().booleanValue()) break block153;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                                                                throw matchException;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                                                                throw matchException;
                                                                                                                                                                                            }
                                                                                                                                                                                            bl11 = this.T.a();
                                                                                                                                                                                            break block177;
                                                                                                                                                                                        }
                                                                                                                                                                                        bl11 = nM.x.M.a();
                                                                                                                                                                                    }
                                                                                                                                                                                    Object[] objectArray = new Object[3];
                                                                                                                                                                                    objectArray[2] = (boolean)bl11;
                                                                                                                                                                                    objectArray[1] = callSite3;
                                                                                                                                                                                    objectArray[0] = l10;
                                                                                                                                                                                    d18 = q610.e(objectArray);
                                                                                                                                                                                    Object[] objectArray3 = new Object[1];
                                                                                                                                                                                    objectArray3[0] = l11;
                                                                                                                                                                                    n10 = (int)this.g(objectArray3) + nArray[0];
                                                                                                                                                                                    Object[] objectArray4 = new Object[1];
                                                                                                                                                                                    objectArray4[0] = l13;
                                                                                                                                                                                    q69 = q6.a(objectArray4);
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (!this.P.a().booleanValue()) break block154;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (MatchException matchException) {
                                                                                                                                                                                        throw matchException;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (MatchException matchException) {
                                                                                                                                                                                        throw matchException;
                                                                                                                                                                                    }
                                                                                                                                                                                    bl10 = this.T.a();
                                                                                                                                                                                    break block178;
                                                                                                                                                                                }
                                                                                                                                                                                bl10 = nM.x.M.a();
                                                                                                                                                                            }
                                                                                                                                                                            Object[] objectArray = new Object[2];
                                                                                                                                                                            objectArray[1] = l20;
                                                                                                                                                                            objectArray[0] = (boolean)bl10;
                                                                                                                                                                            d36 = q69.g(objectArray);
                                                                                                                                                                            try {
                                                                                                                                                                                if (!this.P.a().booleanValue()) break block155;
                                                                                                                                                                            }
                                                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                                                throw matchException;
                                                                                                                                                                            }
                                                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                                                throw matchException;
                                                                                                                                                                            }
                                                                                                                                                                            d35 = this.U.a(new Object[0]);
                                                                                                                                                                            break block179;
                                                                                                                                                                        }
                                                                                                                                                                        d35 = nM.x.O.a(new Object[0]);
                                                                                                                                                                    }
                                                                                                                                                                    n = (int)(d36 + d35);
                                                                                                                                                                    try {
                                                                                                                                                                        if (!nM.x.ac.a().booleanValue()) break block156;
                                                                                                                                                                    }
                                                                                                                                                                    catch (MatchException matchException) {
                                                                                                                                                                        throw matchException;
                                                                                                                                                                    }
                                                                                                                                                                    catch (MatchException matchException) {
                                                                                                                                                                        throw matchException;
                                                                                                                                                                    }
                                                                                                                                                                    boolean bl12 = this.y.a();
                                                                                                                                                                    if (!bl12) break block156;
                                                                                                                                                                    boolean bl13 = nM.x.aa.a();
                                                                                                                                                                    if (!bl13) break block156;
                                                                                                                                                                    qj_2 = qb_.a;
                                                                                                                                                                    Object[] objectArray = new Object[1];
                                                                                                                                                                    objectArray[0] = l15;
                                                                                                                                                                    d34 = this.d(objectArray);
                                                                                                                                                                    if (!bl) break block157;
                                                                                                                                                                    d33 = this.k(new Object[0]) - d18 - 4.0;
                                                                                                                                                                    break block180;
                                                                                                                                                                }
                                                                                                                                                                d33 = 0.0;
                                                                                                                                                            }
                                                                                                                                                            Object[] objectArray = new Object[1];
                                                                                                                                                            objectArray[0] = l17;
                                                                                                                                                            Object[] objectArray5 = new Object[7];
                                                                                                                                                            objectArray5[6] = l19;
                                                                                                                                                            objectArray5[5] = Float.valueOf(1.0f);
                                                                                                                                                            objectArray5[4] = qx_.a.b.a(objectArray);
                                                                                                                                                            objectArray5[3] = (double)n;
                                                                                                                                                            objectArray5[2] = d18 + 4.0;
                                                                                                                                                            objectArray5[1] = (double)n10;
                                                                                                                                                            objectArray5[0] = d34 + d33;
                                                                                                                                                            qj_2.r(objectArray5);
                                                                                                                                                        }
                                                                                                                                                        if (!this.y.a().booleanValue() || !nM.x.aa.a().booleanValue()) break block181;
                                                                                                                                                        try {
                                                                                                                                                            Object[] objectArray = new Object[1];
                                                                                                                                                            objectArray[0] = l15;
                                                                                                                                                            d32 = this.d(objectArray);
                                                                                                                                                            if (!bl) break block158;
                                                                                                                                                        }
                                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                                            throw matchException;
                                                                                                                                                        }
                                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                                            throw matchException;
                                                                                                                                                        }
                                                                                                                                                        d31 = this.k(new Object[0]) - d18 - 4.0;
                                                                                                                                                        break block182;
                                                                                                                                                    }
                                                                                                                                                    d31 = 0.0;
                                                                                                                                                }
                                                                                                                                                Object[] objectArray = new Object[6];
                                                                                                                                                objectArray[5] = nM.x.ab.a(new Object[0]);
                                                                                                                                                objectArray[4] = (double)n;
                                                                                                                                                objectArray[3] = d18 + 4.0;
                                                                                                                                                objectArray[2] = (double)n10;
                                                                                                                                                objectArray[1] = l18;
                                                                                                                                                objectArray[0] = d32 + d31;
                                                                                                                                                qj_.g(objectArray);
                                                                                                                                            }
                                                                                                                                            d17 = 0.0;
                                                                                                                                            try {
                                                                                                                                                if (!this.M.a().booleanValue()) break block159;
                                                                                                                                            }
                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                throw matchException;
                                                                                                                                            }
                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                throw matchException;
                                                                                                                                            }
                                                                                                                                            boolean bl14 = this.W.containsKey(oO2);
                                                                                                                                            if (bl14) {
                                                                                                                                                long l23 = (Long)this.W.get(oO2);
                                                                                                                                                long l24 = System.currentTimeMillis();
                                                                                                                                                long l25 = l24 - l23;
                                                                                                                                                double d37 = (double)l25 / (this.N.a(new Object[0]) * 1000.0);
                                                                                                                                                d17 = (bl ? d18 : -d18) * (oO2.c ? 1.0 - d37 : d37);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        if (s2.a && nArray2[0] == 1) {
                                                                                                                                            kJ kJ2;
                                                                                                                                            try {
                                                                                                                                                kJ2 = this;
                                                                                                                                            }
                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                throw matchException;
                                                                                                                                            }
                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                throw matchException;
                                                                                                                                            }
                                                                                                                                            Object[] objectArray = new Object[1];
                                                                                                                                            objectArray[0] = l17;
                                                                                                                                            qt_ qt_2 = (kJ2.P.a().booleanValue() ? this.Q.a((Object[])new Object[0]) : nM.x.J.a((Object[])new Object[0])).b.a(objectArray);
                                                                                                                                            boolean bl15 = p8.a;
                                                                                                                                            int n11 = qt_2.f;
                                                                                                                                            int n12 = qt_2.e;
                                                                                                                                            int n13 = qt_2.d;
                                                                                                                                            String string7 = this.P.a() != false ? "Custom textColor" : "HUD.accentColor";
                                                                                                                                            System.out.println("[ArrayList.Main] " + string7 + ": r=" + n13 + " g=" + n12 + " b=" + n11 + " | SPECIAL_ENCODE=" + bl15);
                                                                                                                                        }
                                                                                                                                        Object[] objectArray = new Object[1];
                                                                                                                                        objectArray[0] = l13;
                                                                                                                                        q68 = q6.a(objectArray);
                                                                                                                                        string5 = oO2.a;
                                                                                                                                        Object[] objectArray6 = new Object[1];
                                                                                                                                        objectArray6[0] = l15;
                                                                                                                                        try {
                                                                                                                                            d30 = this.d(objectArray6) + d17;
                                                                                                                                            if (!bl) break block160;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw matchException;
                                                                                                                                        }
                                                                                                                                        d29 = this.k(new Object[0]) - d18 - 2.0;
                                                                                                                                        break block183;
                                                                                                                                    }
                                                                                                                                    d29 = 2.0;
                                                                                                                                }
                                                                                                                                d28 = d30 + d29;
                                                                                                                                Object[] objectArray = new Object[1];
                                                                                                                                objectArray[0] = l11;
                                                                                                                                d27 = this.g(objectArray) + (double)nArray[0];
                                                                                                                                try {
                                                                                                                                    if (!this.P.a().booleanValue()) break block161;
                                                                                                                                }
                                                                                                                                catch (MatchException matchException) {
                                                                                                                                    throw matchException;
                                                                                                                                }
                                                                                                                                catch (MatchException matchException) {
                                                                                                                                    throw matchException;
                                                                                                                                }
                                                                                                                                qv_6 = this.Q.a(new Object[0]);
                                                                                                                                break block184;
                                                                                                                            }
                                                                                                                            qv_6 = nM.x.J.a(new Object[0]);
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            if (!this.P.a().booleanValue()) break block162;
                                                                                                                        }
                                                                                                                        catch (MatchException matchException) {
                                                                                                                            throw matchException;
                                                                                                                        }
                                                                                                                        catch (MatchException matchException) {
                                                                                                                            throw matchException;
                                                                                                                        }
                                                                                                                        bl9 = this.T.a();
                                                                                                                        break block185;
                                                                                                                    }
                                                                                                                    bl9 = nM.x.M.a();
                                                                                                                }
                                                                                                                bl3 = bl9;
                                                                                                                qv_3 = qv_6;
                                                                                                                d11 = d27;
                                                                                                                d10 = d28;
                                                                                                                object = string5;
                                                                                                                Object[] objectArray = new Object[6];
                                                                                                                objectArray[5] = bl3;
                                                                                                                objectArray[4] = qv_3;
                                                                                                                objectArray[3] = d11;
                                                                                                                objectArray[2] = d10;
                                                                                                                objectArray[1] = object;
                                                                                                                objectArray[0] = l;
                                                                                                                q68.i(objectArray);
                                                                                                                try {
                                                                                                                    if (oO2.b.isEmpty()) break block163;
                                                                                                                }
                                                                                                                catch (MatchException matchException) {
                                                                                                                    throw matchException;
                                                                                                                }
                                                                                                                catch (MatchException matchException) {
                                                                                                                    throw matchException;
                                                                                                                }
                                                                                                                if (!this.O.a().booleanValue()) break block164;
                                                                                                                Object[] objectArray7 = new Object[1];
                                                                                                                objectArray7[0] = l13;
                                                                                                                q66 = q6.a(objectArray7);
                                                                                                                Object[] objectArray8 = new Object[1];
                                                                                                                objectArray8[0] = l12;
                                                                                                                callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-8248465322669771865L, (long)l14);
                                                                                                                Object[] objectArray9 = new Object[1];
                                                                                                                objectArray9[0] = l15;
                                                                                                                double d38 = this.d(objectArray9);
                                                                                                                double d39 = d17;
                                                                                                                d26 = d38 + d39;
                                                                                                                if (!bl) break block165;
                                                                                                                d25 = this.k(new Object[0]) - d18 - 2.0;
                                                                                                                break block186;
                                                                                                            }
                                                                                                            d25 = 2.0;
                                                                                                        }
                                                                                                        d24 = d26 + d25;
                                                                                                        Object[] objectArray = new Object[1];
                                                                                                        objectArray[0] = l13;
                                                                                                        q67 = q6.a(objectArray);
                                                                                                        string4 = oO2.a + " ";
                                                                                                        try {
                                                                                                            if (!this.P.a().booleanValue()) break block166;
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw matchException;
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw matchException;
                                                                                                        }
                                                                                                        bl8 = this.T.a();
                                                                                                        break block187;
                                                                                                    }
                                                                                                    bl8 = nM.x.M.a();
                                                                                                }
                                                                                                Object[] objectArray = new Object[3];
                                                                                                objectArray[2] = (boolean)bl8;
                                                                                                objectArray[1] = string4;
                                                                                                objectArray[0] = l10;
                                                                                                d23 = d24 + q67.e(objectArray);
                                                                                                Object[] objectArray10 = new Object[1];
                                                                                                objectArray10[0] = l11;
                                                                                                d22 = this.g(objectArray10) + (double)nArray[0];
                                                                                                try {
                                                                                                    if (!this.P.a().booleanValue()) break block167;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw matchException;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw matchException;
                                                                                                }
                                                                                                qv_5 = this.S.a(new Object[0]);
                                                                                                break block188;
                                                                                            }
                                                                                            qv_5 = nM.x.L.a(new Object[0]);
                                                                                        }
                                                                                        try {
                                                                                            if (!this.P.a().booleanValue()) break block168;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw matchException;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw matchException;
                                                                                        }
                                                                                        bl7 = this.T.a();
                                                                                        break block189;
                                                                                    }
                                                                                    bl7 = nM.x.M.a();
                                                                                }
                                                                                bl3 = bl7;
                                                                                qv_3 = qv_5;
                                                                                d11 = d22;
                                                                                d10 = d23;
                                                                                object = callSite2;
                                                                                Object[] objectArray = new Object[6];
                                                                                objectArray[5] = bl3;
                                                                                objectArray[4] = qv_3;
                                                                                objectArray[3] = d11;
                                                                                objectArray[2] = d10;
                                                                                objectArray[1] = object;
                                                                                objectArray[0] = l;
                                                                                q66.i(objectArray);
                                                                            }
                                                                            Object[] objectArray = new Object[1];
                                                                            objectArray[0] = l13;
                                                                            q64 = q6.a(objectArray);
                                                                            string2 = oO2.b;
                                                                            Object[] objectArray11 = new Object[1];
                                                                            objectArray11[0] = l15;
                                                                            try {
                                                                                d21 = this.d(objectArray11) + d17;
                                                                                if (!bl) break block169;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw matchException;
                                                                            }
                                                                            d20 = this.k(new Object[0]) - d18 - 2.0;
                                                                            break block190;
                                                                        }
                                                                        d20 = 2.0;
                                                                    }
                                                                    d19 = d21 + d20;
                                                                    Object[] objectArray = new Object[1];
                                                                    objectArray[0] = l13;
                                                                    q65 = q6.a(objectArray);
                                                                    Object[] objectArray12 = new Object[1];
                                                                    objectArray12[0] = l12;
                                                                    string3 = oO2.a + " " + (String)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)-8248465322669771865L, (long)l14));
                                                                    try {
                                                                        if (!this.P.a().booleanValue()) break block170;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw matchException;
                                                                    }
                                                                    bl6 = this.T.a();
                                                                    break block191;
                                                                }
                                                                bl6 = nM.x.M.a();
                                                            }
                                                            Object[] objectArray = new Object[3];
                                                            objectArray[2] = (boolean)bl6;
                                                            objectArray[1] = string3;
                                                            objectArray[0] = l10;
                                                            d16 = d19 + q65.e(objectArray);
                                                            Object[] objectArray13 = new Object[1];
                                                            objectArray13[0] = l11;
                                                            d15 = this.g(objectArray13) + (double)nArray[0];
                                                            try {
                                                                if (!this.P.a().booleanValue()) break block171;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            qv_4 = this.R.a(new Object[0]);
                                                            break block192;
                                                        }
                                                        qv_4 = nM.x.K.a(new Object[0]);
                                                    }
                                                    try {
                                                        if (!this.P.a().booleanValue()) break block172;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    bl5 = this.T.a();
                                                    break block193;
                                                }
                                                bl5 = nM.x.M.a();
                                            }
                                            bl3 = bl5;
                                            qv_3 = qv_4;
                                            d11 = d15;
                                            d10 = d16;
                                            object = string2;
                                            Object[] objectArray = new Object[6];
                                            objectArray[5] = bl3;
                                            objectArray[4] = qv_3;
                                            objectArray[3] = d11;
                                            objectArray[2] = d10;
                                            objectArray[1] = object;
                                            objectArray[0] = l;
                                            q64.i(objectArray);
                                            try {
                                                if (!this.O.a().booleanValue()) break block163;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            Object[] objectArray14 = new Object[1];
                                            objectArray14[0] = l13;
                                            q62 = q6.a(objectArray14);
                                            Object[] objectArray15 = new Object[1];
                                            objectArray15[0] = l16;
                                            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray15, (long)-8246283154748326815L, (long)l14);
                                            Object[] objectArray16 = new Object[1];
                                            objectArray16[0] = l15;
                                            double d40 = this.d(objectArray16);
                                            double d41 = d17;
                                            d14 = d40 + d41;
                                            if (!bl) break block173;
                                            d13 = this.k(new Object[0]) - d18 - 2.0;
                                            break block194;
                                        }
                                        d13 = 2.0;
                                    }
                                    d12 = d14 + d13;
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l13;
                                    q63 = q6.a(objectArray);
                                    Object[] objectArray17 = new Object[1];
                                    objectArray17[0] = l12;
                                    string = oO2.a + " " + (String)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray17, (long)-8248465322669771865L, (long)l14)) + oO2.b;
                                    try {
                                        if (!this.P.a().booleanValue()) break block174;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    bl4 = this.T.a();
                                    break block195;
                                }
                                bl4 = nM.x.M.a();
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = (boolean)bl4;
                            objectArray[1] = string;
                            objectArray[0] = l10;
                            d9 = d12 + q63.e(objectArray);
                            Object[] objectArray18 = new Object[1];
                            objectArray18[0] = l11;
                            d = this.g(objectArray18) + (double)nArray[0];
                            try {
                                if (!this.P.a().booleanValue()) break block175;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            qv_2 = this.S.a(new Object[0]);
                            break block196;
                        }
                        qv_2 = nM.x.L.a(new Object[0]);
                    }
                    try {
                        if (!this.P.a().booleanValue()) break block176;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl2 = this.T.a();
                    break block197;
                }
                bl2 = nM.x.M.a();
            }
            bl3 = bl2;
            qv_3 = qv_2;
            d11 = d;
            d10 = d9;
            object = callSite;
            Object[] objectArray = new Object[6];
            objectArray[5] = bl3;
            objectArray[4] = qv_3;
            objectArray[3] = d11;
            objectArray[2] = d10;
            objectArray[1] = object;
            objectArray[0] = l;
            q62.i(objectArray);
        }
        nArray[0] = nArray[0] + n;
        nArray2[0] = nArray2[0] + 1;
    }

    static {
        Z = 44594026219364L;
        kb = new HashMap(13);
        V = new kJ();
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

