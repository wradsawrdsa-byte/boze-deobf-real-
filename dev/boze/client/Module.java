/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package dev.boze.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.api.BozeInstance;
import dev.boze.api.addon.Addon;
import dev.boze.api.client.module.ClientModule;
import dev.boze.api.client.module.ClientModuleExtension;
import dev.boze.api.event.EventModuleToggle;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModuleCategory;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.g2;
import dev.boze.client.j4;
import dev.boze.client.j8;
import dev.boze.client.kJ;
import dev.boze.client.ka_;
import dev.boze.client.lc_;
import dev.boze.client.mW;
import dev.boze.client.n__;
import dev.boze.client.oO;
import dev.boze.client.o__;
import dev.boze.client.p__;
import dev.boze.client.rI;
import dev.boze.client.rY;
import dev.boze.client.s5;
import dev.boze.client.sK;
import dev.boze.client.tl_;
import dev.boze.client.uq_;
import dev.boze.client.ur_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.nbt.CompoundTag;
import org.jetbrains.annotations.NotNull;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class Module
implements j4,
j8,
Comparable,
MinecraftAccess,
ka_ {
    public static boolean a;
    public boolean b;
    public final String c;
    private String d;
    public String e;
    public boolean f;
    public final ModuleCategory g;
    public final p__ h;
    public final tl_ i;
    private boolean j;
    private boolean k;
    private boolean m;
    private boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public o__ r;
    private n__ s;
    private Supplier t;
    private final List u;
    private final List v;
    private static final long eb;
    private static final Map ib;

    public n__ a(Object[] objectArray) {
        return this.s;
    }

    // removed duplicate method

    public void h(Object[] objectArray) {
        this.s = n__.Limited;
    }

    public void i(Object[] objectArray) {
        Supplier supplier = (Supplier)objectArray[0];
        this.s = n__.Popup;
        this.t = supplier;
    }

    public void j(Object[] objectArray) {
        Option[] optionArray = (Option[])objectArray[0];
        this.v.addAll(Arrays.asList(optionArray));
    }

    public Module(String string, String string2, ModuleCategory moduleCategory, long l) {
        long l10 = (l = eb ^ l) ^ 0x62DB891EC29L;
        this(string, string2, moduleCategory, l10, moduleCategory.configCategory);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Module(String string, String string2, ModuleCategory moduleCategory, long l, p__ p__2) {
        block15: {
            l = eb ^ l;
            this.b = false;
            this.f = false;
            this.i = tl_.a(new Object[0]);
            this.j = false;
            this.k = true;
            this.m = false;
            this.n = false;
            this.o = false;
            this.p = false;
            this.q = false;
            this.r = null;
            this.s = n__.Normal;
            this.t = null;
            this.u = new ArrayList();
            this.v = new ArrayList();
            this.c = string;
            this.d = string;
            this.e = string2;
            this.g = moduleCategory;
            this.h = p__2;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)3119590833808834627L, (long)l) == null && moduleCategory != ModuleCategory.Legit) {
                try {
                    if (moduleCategory == ModuleCategory.Client) break block15;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                if (moduleCategory == ModuleCategory.Render) break block15;
                if (moduleCategory == ModuleCategory.Graph) break block15;
                if (moduleCategory != ModuleCategory.Hud) return;
            }
        }
        this.p = true;
    }

    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    public void l() {
    }

    public boolean l(Object[] objectArray) {
        boolean bl;
        Module module;
        long l;
        long l10;
        block2: {
            block3: {
                l10 = (Long)objectArray[0];
                l = (l10 = eb ^ l10) ^ 0x69D546F73462L;
                CallSite callSite = StringDecryptor.a("r", (long)3730338331035450077L, (long)l10);
                module = this;
                bl = this.b;
                if (callSite != false) break block2;
                if (bl) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = bl;
        return (boolean)StringDecryptor.a("\u00fd", (Object)module, (Object)objectArray2, (long)3730741844952416674L, (long)l10);
    }

    public boolean m(Object[] objectArray) {
        return this.b;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean n(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        boolean bl;
        block25: {
            long l13;
            long l14;
            long l15;
            long l16;
            block24: {
                bl = (Boolean)objectArray[0];
                l12 = (Long)objectArray[1];
                long l17 = l12;
                l11 = l17 ^ 0x636231AB0094L;
                long l18 = l17 ^ 0x1955BCEC3D67L;
                l16 = l17 ^ 0x3D997572FDFCL;
                long l19 = l17 ^ 0xF38C0F6E07EL;
                l15 = l17 ^ 0x66C67088BEE3L;
                l10 = l17 ^ 0x1F72C5ECDD8BL;
                l = l17 ^ 0x4093C3954141L;
                l14 = l17 ^ 0x114A88CD71F7L;
                l13 = l17 ^ 0x4F5224AE23E6L;
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = "setState";
                objectArray2[3] = l18;
                objectArray2[2] = bl;
                objectArray2[1] = this.b;
                objectArray2[0] = this;
                s5.a(objectArray2);
                if (bl == this.b) return false;
                try {
                    if (!a) break block24;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l19;
                objectArray3[1] = new Object[0];
                objectArray3[0] = "Setting " + this.c + " state to " + bl;
                ChatUtility.c(objectArray3);
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l19;
                objectArray4[1] = new Object[0];
                objectArray4[0] = "See latest.log for stack trace";
                ChatUtility.c(objectArray4);
                new RuntimeException().printStackTrace();
            }
            if (bl) {
                try {
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l14;
                    objectArray5[0] = this;
                    if (StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray5, (long)341662358178048718L, (long)l12) == false) {
                        return false;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Boze.a.debug("Enabling module " + this.c);
                this.b = true;
                Boze.d.subscribe(this);
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l16;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)320251829507933051L, (long)l12);
            } else {
                Boze.a.debug("Disabling module " + this.c);
                this.b = false;
                Boze.d.unsubscribe(this);
                StringDecryptor.a("\u00fd", (Object)this, (long)539544624106356930L, (long)l12);
            }
            if (kJ.V != null) {
                try {
                    if (StringDecryptor.a("\u00fd", (Object)kJ.V, (Object)new Object[0], (long)339433757916671272L, (long)l12) == false) break block25;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                if (!kJ.V.M.a().booleanValue()) break block25;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l15;
                kJ.V.W.put(new oO((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)369604267252373313L, (long)l12)), l13, (String)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)434679066901392273L, (long)l12)), this.b), System.currentTimeMillis());
            }
        }
        if (StringDecryptor.a("\u00fd", (Object)mW.x, (Object)new Object[0], (long)339433757916671272L, (long)l12) != false) {
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = bl;
            objectArray8[0] = l;
            StringDecryptor.a("\u00fd", (Object)mW.x, (Object)objectArray8, (long)558116359192867177L, (long)l12);
        }
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l10;
        objectArray9[0] = this;
        ClientModule clientModule = ModuleRegistry.a.a(objectArray9);
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = bl;
        objectArray10[1] = clientModule;
        objectArray10[0] = l11;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)445548819149602674L, (long)l12);
        BozeInstance.INSTANCE.post(EventModuleToggle.get(clientModule));
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean o(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        boolean bl;
        long l12;
        block18: {
            long l13;
            long l14;
            block19: {
                block17: {
                    l12 = (Long)objectArray[0];
                    bl = (Boolean)objectArray[1];
                    long l15 = l12;
                    l11 = l15 ^ 0x7E0822CB4583L;
                    long l16 = l15 ^ 0x43FAF8C7870L;
                    long l17 = l15 ^ 0x20F36612B8EBL;
                    l14 = l15 ^ 0x7BAC63E8FBF4L;
                    l10 = l15 ^ 0x218D68C989CL;
                    l = l15 ^ 0x5DF9D0F50456L;
                    l13 = l15 ^ 0x523837CE66F1L;
                    Object[] objectArray2 = new Object[5];
                    objectArray2[4] = "forceState";
                    objectArray2[3] = l16;
                    objectArray2[2] = bl;
                    objectArray2[1] = this.b;
                    objectArray2[0] = this;
                    s5.a(objectArray2);
                    if (bl == this.b) {
                        return false;
                    }
                    try {
                        if (!bl) break block17;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    Boze.a.debug("Force-enabling module " + this.c);
                    this.b = true;
                    Boze.d.subscribe(this);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l17;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)4712698415998109292L, (long)l12);
                    break block19;
                }
                Boze.a.debug("Force-disabling module " + this.c);
                this.b = false;
                Boze.d.unsubscribe(this);
                StringDecryptor.a("\u00fd", (Object)this, (long)4786136251532346837L, (long)l12);
            }
            if (kJ.V != null) {
                try {
                    if (StringDecryptor.a("\u00fd", (Object)kJ.V, (Object)new Object[0], (long)4729611244431370303L, (long)l12) == false) break block18;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                if (!kJ.V.M.a().booleanValue()) break block18;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l14;
                kJ.V.W.put(new oO((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)4626890569378665046L, (long)l12)), l13, (String)((Object)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)4836680341220814470L, (long)l12)), this.b), System.currentTimeMillis());
            }
        }
        if (StringDecryptor.a("\u00fd", (Object)mW.x, (Object)new Object[0], (long)4729611244431370303L, (long)l12) != false) {
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = bl;
            objectArray5[0] = l;
            StringDecryptor.a("\u00fd", (Object)mW.x, (Object)objectArray5, (long)4803597755264414846L, (long)l12);
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l10;
        objectArray6[0] = this;
        ClientModule clientModule = ModuleRegistry.a.a(objectArray6);
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = bl;
        objectArray7[1] = clientModule;
        objectArray7[0] = l11;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)4844172393157098085L, (long)l12);
        BozeInstance.INSTANCE.post(EventModuleToggle.get(clientModule));
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public String a() {
        return this.d;
    }

    // removed duplicate method

    public boolean p(Object[] objectArray) {
        return this.j;
    }

    // removed duplicate method

    public boolean q() {
        return this.k;
    }

    // removed duplicate method

    public boolean r(Object[] objectArray) {
        return this.m;
    }

    // removed duplicate method

    public boolean s(Object[] objectArray) {
        return this.n;
    }

    public void q(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.n = bl;
    }

    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "";
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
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
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public CompoundTag c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x3F70B0E067E9L;
        long l12 = l10 ^ 0x3F70B0E067E9L;
        CompoundTag compoundTag = new CompoundTag();
        CallSite callSite = StringDecryptor.a("r", (long)6567350331731561123L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        compoundTag.put("bind", this.i.e(objectArray2));
        compoundTag.putBoolean("onlyWhenHolding", this.j);
        compoundTag.putBoolean("bindHidden", this.n);
        CompoundTag compoundTag2 = new CompoundTag();
        Iterator iterator = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)6500706812687958796L, (long)l).iterator();
        while (true) {
            if (!iterator.hasNext()) {
                if (compoundTag2.isEmpty()) return compoundTag;
                compoundTag.put("settings", compoundTag2);
                return compoundTag;
            }
            Option option = (Option)iterator.next();
            try {
                if (!(option instanceof rI)) continue;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            compoundTag2.put(option.a, option.e(objectArray3));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public CompoundTag d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x1447DF67181FL;
        CompoundTag compoundTag = new CompoundTag();
        CallSite callSite = StringDecryptor.a("r", (long)-8509926344601069466L, (long)l);
        if (callSite != false) {
            block6: {
                try {
                    if (this.h != p__.Client) break block6;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = compoundTag;
                objectArray2[0] = l10;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8496352050583220546L, (long)l);
            }
            compoundTag.putString("<UNRESOLVED_ZKM_STRING:dev/boze/client/Module.d>", this.d);
            compoundTag.putBoolean("<UNRESOLVED_ZKM_STRING:dev/boze/client/Module.d>", this.k);
            compoundTag.putBoolean("<UNRESOLVED_ZKM_STRING:dev/boze/client/Module.d>", this.m);
            compoundTag.putBoolean("<UNRESOLVED_ZKM_STRING:dev/boze/client/Module.d>", this.o);
        }
        return compoundTag;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void t(Object[] objectArray) {
        block7: {
            long l = (Long)objectArray[0];
            CompoundTag compoundTag = (CompoundTag)objectArray[1];
            long l10 = (l = eb ^ l) ^ 0x531C0CC7CCDBL;
            boolean bl = compoundTag.getBooleanOr("<UNRESOLVED_ZKM_STRING:dev/boze/client/Module.t>", this.b);
            CallSite callSite = StringDecryptor.a("r", (long)-8321043443403219707L, (long)l);
            Module module = this;
            boolean bl2 = bl;
            if (callSite != false) {
                try {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = bl2;
                    objectArray2[0] = l10;
                    StringDecryptor.a("\u00fd", (Object)module, (Object)objectArray2, (long)-8296772918095959754L, (long)l);
                    if (!compoundTag.getBoolean("<UNRESOLVED_ZKM_STRING:dev/boze/client/Module.t>").isPresent()) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                module = this;
                bl2 = compoundTag.getBoolean("<UNRESOLVED_ZKM_STRING:dev/boze/client/Module.t>").get();
            }
            module.r = bl2 ? o__.On : o__.Off;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void u(Object[] objectArray) {
        Object object;
        Object object2;
        String string;
        Option option;
        CompoundTag compoundTag;
        block16: {
            Option option2;
            block15: {
                block12: {
                    CallSite callSite;
                    block14: {
                        rY rY2;
                        block13: {
                            block11: {
                                compoundTag = (CompoundTag)objectArray[0];
                                long l = (Long)objectArray[1];
                                option = (Option)objectArray[2];
                                l = eb ^ l;
                                callSite = StringDecryptor.a("r", (long)21289653052836178L, (long)l);
                                string = option.f(new Object[0]) ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/Module.u>" : "";
                                rY2 = option.e;
                                if (callSite != false) break block13;
                                try {
                                    if (rY2 != null) break block11;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                object2 = "";
                                break block14;
                            }
                            rY2 = option.e;
                        }
                        object2 = rY2.a + ".";
                    }
                    option2 = option.g;
                    if (callSite != false) break block15;
                    try {
                        if (option2 != null) break block12;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    object = option.a;
                    break block16;
                }
                option2 = option.g;
            }
            object = option2.a + "." + option.a;
        }
        String string2 = string + (String)object2 + (String)object;
        compoundTag.getCompound(string2).ifPresent(option::a);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void v(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = eb ^ l;
        long l11 = l10 ^ 0x6A2546B6B927L;
        long l12 = l10 ^ 0x3DA729193706L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag;
        objectArray2[0] = l11;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6943855454777793647L, (long)l);
        CompoundTag compoundTag2 = compoundTag.getCompoundOrEmpty("<UNRESOLVED_ZKM_STRING:dev/boze/client/Module.v>");
        Iterator iterator = this.u.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-7033037386759432324L, (long)l);
        block14: while (true) {
            boolean bl = iterator.hasNext();
            block15: while (bl) {
                Module module;
                Option option;
                block23: {
                    Option option2;
                    block21: {
                        block22: {
                            boolean bl2;
                            option = (Option)iterator.next();
                            bl = option instanceof rY;
                            do {
                                CallSite callSite2 = callSite;
                                if (l >= 0L) {
                                    if (callSite2 == false) {
                                        if (bl) continue block14;
                                        bl = this.v.contains(option);
                                    }
                                    callSite2 = callSite;
                                }
                                if (callSite2 != false) continue block15;
                                if (bl) continue block14;
                                option2 = option.g;
                                if (l < 0L || callSite != false) break block21;
                                try {
                                    if (option2 == null) break block22;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw runtimeException;
                                }
                                bl2 = this.v.contains(option.g);
                            } while (l < 0L);
                            if (bl2) continue block14;
                        }
                        option2 = option;
                    }
                    if (option2.e != null) {
                        try {
                            module = this;
                            if (callSite != false) break block23;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        catch (RuntimeException runtimeException) {
                            throw runtimeException;
                        }
                        if (module.v.contains(option.e)) {
                            continue block14;
                        }
                    }
                    module = this;
                }
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = option;
                objectArray3[1] = l12;
                objectArray3[0] = compoundTag2;
                StringDecryptor.a("\u00fd", (Object)module, (Object)objectArray3, (long)-7002548978118951329L, (long)l);
                if (callSite != false) break block14;
                continue block14;
            }
            break;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(CompoundTag compoundTag) {
        block10: {
            p__ p__2;
            p__ p__3;
            long l;
            block9: {
                long l10 = eb ^ 0x1306B037F45CL;
                l = l10 ^ 0x5F222876FB5L;
                int n = ModuleCategory.b();
                try {
                    p__3 = this.h;
                    p__2 = p__.Visuals;
                    if (n != 0) break block9;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw Module.b((Exception)runtimeException);
                    }
                    catch (RuntimeException runtimeException2) {
                        try {
                            throw Module.b((Exception)runtimeException2);
                        }
                        catch (RuntimeException runtimeException3) {
                            throw Module.b((Exception)runtimeException3);
                        }
                    }
                }
                {
                    if (p__3 == p__2) break block10;
                    p__3 = this.h;
                }
                p__2 = p__.Client;
            }
            if (p__3 != p__2) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = compoundTag;
                this.v(objectArray);
                return;
            }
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
    public void b(CompoundTag var1_1) {
        long v0 = 0L;
        Object v1 = null;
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
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_7 = null;
        Object var11_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        v0 = var2_2 = Module.eb ^ 56258482944637L;
        var4_3 = v0 ^ 124578584703387L;
        var6_4 = v0 ^ 42674155831226L;
        this.k = var1_1.getBooleanOr("visible", this.k);
        var8_5 = ModuleCategory.c();
        try {
            this.m = var1_1.getBooleanOr("notify", this.m);
            v1 = this;
        }
        catch (RuntimeException v2) {
            try {
                throw Module.b((Exception)v2);
            }
            catch (RuntimeException v3) {
                throw Module.b((Exception)v3);
            }
        }
        {
            if (v1.h != p__.Visuals) { /* pseudo: GOTO lbl_1000 */ }
        }
        try {
            v4 = new Object[2];
            v4[1] = var1_1;
            v4[0] = var4_3;
            this.t(v4);
            // pseudo: var1_1.getCompound("settings").ifPresent((Consumer<CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$loadVisualsTag$0(net.minecraft.nbt.CompoundTag ), (Lnet/minecraft/nbt/CompoundTag;)V)((Module)this));
            return;
        }
        catch (RuntimeException v5) {
            try {
                throw Module.b((Exception)v5);
            }
            catch (RuntimeException v6) {
                try {
                    throw Module.b((Exception)v6);
                }
                catch (RuntimeException v7) {
                    throw Module.b((Exception)v7);
                }
            }
        }
lbl_1000:
        // 1 sources

        {
            if (var1_1.getCompound("settings").isPresent() == false) return;
        }
        var9_6 = var1_1.getCompound("settings").get();
        var10_7 = this.u.iterator();
        while (var10_7.hasNext() != false) {
            block42: {
                block43: {
                    var11_8 = (Option)var10_7.next();
                    try {
                        if (var11_8 instanceof rY) {
                            continue;
                        }
                    }
                    catch (RuntimeException v8) {
                        throw Module.b((Exception)v8);
                    }
                    try {
                        v9 = this.v.contains(var11_8);
                    }
                    catch (RuntimeException v10) {
                        throw Module.b((Exception)v10);
                    }
                    try {
                        if (v9) break block42;
                    }
                    catch (RuntimeException v11) {
                        try {
                            throw Module.b((Exception)v11);
                        }
                        catch (RuntimeException v12) {
                            try {
                                throw Module.b((Exception)v12);
                            }
                            catch (RuntimeException v13) {
                                try {
                                    throw Module.b((Exception)v13);
                                }
                                catch (RuntimeException v14) {
                                    try {
                                        throw Module.b((Exception)v14);
                                    }
                                    catch (RuntimeException v15) {
                                        throw Module.b((Exception)v15);
                                    }
                                }
                            }
                        }
                    }
                    {
                        if (var11_8.g == null) break block43;
                    }
                    if (this.v.contains(var11_8.g)) break block42;
                }
                try {
                    if (var11_8.e == null) continue;
                }
                catch (RuntimeException v16) {
                    try {
                        throw Module.b((Exception)v16);
                    }
                    catch (RuntimeException v17) {
                        try {
                            throw Module.b((Exception)v17);
                        }
                        catch (RuntimeException v18) {
                            throw Module.b((Exception)v18);
                        }
                    }
                }
                {
                    v19 = this;
                    if (!v19.v.contains(var11_8.e)) continue;
                }
            }
            v20 = new Object[3];
            v20[2] = var11_8;
            v20[1] = var6_4;
            v20[0] = var9_6;
            this.u(v20);
        }
    }

    @Override
    public void c(CompoundTag compoundTag2) {
        compoundTag2.getCompound("bind").ifPresent(this.i::a);
        this.j = compoundTag2.getBooleanOr("onlyWhenHolding", this.j);
        this.n = compoundTag2.getBooleanOr("bindHidden", this.n);
        compoundTag2.getCompound("settings").ifPresent(compoundTag -> {
            long l = eb ^ 0x48EFAFD081FL;
            long l10 = l ^ 0x116B91FF0DD8L;
            Iterator iterator = this.a(new Object[0]).iterator();
            int n = ModuleCategory.c();
            while (iterator.hasNext()) {
                Option option = (Option)iterator.next();
                try {
                    if (option instanceof rI) {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = option;
                        objectArray[1] = l10;
                        objectArray[0] = compoundTag;
                        this.u(objectArray);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw Module.b((Exception)runtimeException);
                }
                if (n != 0) continue;
            }
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(CompoundTag compoundTag) {
        block5: {
            Module module;
            block6: {
                long l = eb ^ 0x194CC7501780L;
                long l10 = l ^ 0xFB855E08C69L;
                int n = ModuleCategory.c();
                try {
                    module = this;
                    if (n == 0) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw Module.b((Exception)runtimeException);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw Module.b((Exception)runtimeException2);
                    }
                }
                {
                    if (module.h != p__.Client) break block6;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = compoundTag;
                this.v(objectArray);
            }
            compoundTag.getString("title").ifPresent(string -> {
                this.d = string;
            });
            this.k = compoundTag.getBooleanOr("visible", true);
            this.m = compoundTag.getBooleanOr("notify", false);
            module = this;
        }
        module.o = compoundTag.getBooleanOr("expanded", false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public CompoundTag e(Object[] objectArray) {
        CompoundTag compoundTag;
        long l;
        long l10;
        block17: {
            boolean bl;
            String string;
            CompoundTag compoundTag2;
            block20: {
                block18: {
                    long l11 = (Long)objectArray[0];
                    long l12 = l11;
                    l10 = l12 ^ 0L;
                    l = l12 ^ 0L;
                    compoundTag = new CompoundTag();
                    CallSite callSite = StringDecryptor.a("r", (long)4478151871615743804L, (long)l11);
                    compoundTag.putBoolean("State", this.b);
                    try {
                        if (this.r == null) break block17;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    compoundTag2 = compoundTag;
                    string = "PrevState";
                    if (this.r != o__.On) break block18;
                    bl = true;
                    break block20;
                }
                bl = false;
            }
            compoundTag2.putBoolean(string, bl);
        }
        compoundTag.putString("Title", this.d);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        compoundTag.put("Keybind", this.i.e(objectArray2));
        compoundTag.putBoolean("OnlyWhileHolding", this.j);
        compoundTag.putBoolean("Visible", this.k);
        compoundTag.putBoolean("Notify", this.m);
        compoundTag.putBoolean("Expanded", this.o);
        compoundTag.putBoolean("BindHidden", this.n);
        Iterator iterator = this.u.iterator();
        while (true) {
            Object object;
            String string;
            Option option;
            block21: {
                block19: {
                    if (!iterator.hasNext()) {
                        return compoundTag;
                    }
                    option = (Option)iterator.next();
                    if (option instanceof rY) continue;
                    string = option.f(new Object[0]) ? "Ghost." : "";
                    try {
                        if (option.g != null) break block19;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    object = option.a;
                    break block21;
                }
                object = option.g.a + "." + option.a;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            compoundTag.put(string + (String)object, option.e(objectArray3));
        }
    }

    /*
     * Loose catch block
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    /*
     * Loose catch block
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        Object object2;
        block15: {
            block16: {
                Object object3;
                int n;
                block13: {
                    block14: {
                        long l = eb ^ 0x1BA4BAC89FDBL;
                        n = ModuleCategory.b();
                        try {
                            object3 = this;
                            if (n != 0) break block13;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw Module.b((Exception)runtimeException);
                            }
                            catch (RuntimeException runtimeException2) {
                                throw Module.b((Exception)runtimeException2);
                            }
                        }
                        {
                            if (object3 != object) break block14;
                            return true;
                        }
                    }
                    object3 = object;
                }
                try {
                    if (object3 == null) return false;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw Module.b((Exception)runtimeException);
                    }
                    catch (RuntimeException runtimeException3) {
                        try {
                            throw Module.b((Exception)runtimeException3);
                        }
                        catch (RuntimeException runtimeException4) {
                            throw Module.b((Exception)runtimeException4);
                        }
                    }
                }
                {
                    object2 = this.getClass();
                    if (n != 0) break block15;
                    if (object2 == object.getClass()) break block16;
                    return false;
                }
            }
            object2 = object;
        }
        Module module = (Module)object2;
        return Objects.equals(this.c, module.c);
    }

    public int hashCode() {
        return Objects.hash(this.c);
    }

    public int a(@NotNull Module module) {
        return this.c.compareTo(module.c);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void w(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ClientModule clientModule = (ClientModule)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        l = eb ^ l;
        for (Object object : BozeInstance.INSTANCE.getAddons()) {
            block6: while (true) {
                Addon addon = (Addon)object;
                for (ClientModuleExtension clientModuleExtension : addon.extensions) {
                    block11: {
                        block9: {
                            block10: {
                                if (l < 0L) break block10;
                                object = clientModuleExtension.parent;
                                if (l <= 0L) continue block6;
                                if (object != clientModule) break block11;
                            }
                            try {
                                if (!bl) break block9;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            catch (RuntimeException runtimeException) {
                                throw runtimeException;
                            }
                            clientModuleExtension.enable();
                            break block11;
                        }
                        clientModuleExtension.disable();
                    }
                    if (l >= 0L) continue;
                }
                break;
            }
            if (l > 0L) continue;
        }
    }

    @Override
    // removed duplicate method

    public int compareTo(@NotNull Object object) {
        long l = eb ^ 0x6BFB6086BFAEL;
        return this.a((Module)object);
    }

    private /* synthetic */ void lambda$loadVisualsTag$0(CompoundTag compoundTag) {
        long l = eb ^ 0x3C839ECE175FL;
        long l10 = l ^ 0x2966F5CC1298L;
        Iterator iterator = this.u.iterator();
        int n = ModuleCategory.c();
        while (iterator.hasNext()) {
            block7: {
                Option option = (Option)iterator.next();
                try {
                    if (n == 0) break block7;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw Module.b((Exception)runtimeException);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw Module.b((Exception)runtimeException2);
                    }
                }
                if (option instanceof rY) {
                    continue;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = option;
                objectArray[1] = l10;
                objectArray[0] = compoundTag;
                this.u(objectArray);
            }
            if (n != 0) continue;
        }
    }

    static {
        eb = 68954905880872L;
        long l = eb ^ 0x420AFD8442D3L;
        ib = new HashMap(13);
        Module.r((boolean)false);
        a = false;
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

