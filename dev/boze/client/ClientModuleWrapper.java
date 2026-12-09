/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.client.module.ClientModule;
import dev.boze.api.client.module.ClientModuleExtension;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.d_;
import dev.boze.client.ea_;
import dev.boze.client.eb_;
import dev.boze.client.ec_;
import dev.boze.client.ed_;
import dev.boze.client.ee_;
import dev.boze.client.ef_;
import dev.boze.client.jS;
import dev.boze.client.rI;
import dev.boze.client.rP;
import dev.boze.client.rY;
import dev.boze.client.rt_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientModuleWrapper
extends ClientModule {
    private final Module a;
    private final ArrayList c;
    private final Map d;
    private static final long f = 123871225532758L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientModuleWrapper(long l, Module module) {
        Object var20_17 = null;
        Object object;
        Option option;
        jS jS2;
        Object object2;
        long l10 = l = f ^ l;
        long l11 = l10 ^ 0x55B373E7D8B0L;
        long l12 = l10 ^ 0x2E511DFAE4A8L;
        this.a = module;
        this.c = new ArrayList();
        this.d = new IdentityHashMap();
        Iterator iterator = StringDecryptor.a("\u00fd", (Object)module, (Object)new Object[0], (long)-8797758011254727469L, (long)l).iterator();
        while (iterator.hasNext()) {
            object2 = (Option)iterator.next();
            jS2 = null;
            if (object2 instanceof BooleanOption) {
                option = (BooleanOption)object2;
                var20_17 = new ef_(this, (BooleanOption)option);
                jS2 = var20_17;
                this.d.put(var20_17, option);
            } else if (object2 instanceof rt_) {
                object = (rt_)object2;
                var20_17 = new ea_(this, (rt_)object, l11);
                jS2 = var20_17;
                this.d.put(var20_17, object);
            } else if (object2 instanceof DoubleOption) {
                DoubleOption doubleOption = (DoubleOption)object2;
                var20_17 = new ee_((ClientModule)this, doubleOption);
                jS2 = var20_17;
                this.d.put(var20_17, doubleOption);
            } else if (object2 instanceof FloatOption) {
                FloatOption floatOption = (FloatOption)object2;
                var20_17 = new ee_((ClientModule)this, floatOption);
                jS2 = var20_17;
                this.d.put(var20_17, floatOption);
            } else if (object2 instanceof IntOption) {
                IntOption intOption = (IntOption)object2;
                var20_17 = new ee_((ClientModule)this, intOption);
                jS2 = var20_17;
                this.d.put(var20_17, intOption);
            } else if (object2 instanceof ModeOption) {
                ModeOption modeOption = (ModeOption)object2;
                var20_17 = new eb_(this, modeOption);
                jS2 = var20_17;
                this.d.put(var20_17, modeOption);
            } else if (object2 instanceof rI) {
                rI rI2 = (rI)object2;
                var20_17 = new d_(this, rI2);
                jS2 = var20_17;
                this.d.put(var20_17, rI2);
            } else if (object2 instanceof rP) {
                rP rP2 = (rP)object2;
                var20_17 = new ed_(this, rP2);
                jS2 = var20_17;
                this.d.put(var20_17, rP2);
            } else if (object2 instanceof rY) {
                rY rY2 = (rY)object2;
                var20_17 = new ec_(this, rY2);
                jS2 = var20_17;
                this.d.put(var20_17, rY2);
            }
            if (jS2 == null) continue;
            this.c.add(jS2);
        }
        iterator = this.c.iterator();
        while (iterator.hasNext()) {
            object2 = (dev.boze.api.option.Option)iterator.next();
            if (!(object2 instanceof jS)) continue;
            jS2 = (jS)object2;
            option = jS2.a((Object[])new Object[0]).g;
            if (option == null) continue;
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = option;
            object = this.a(objectArray);
            if (object == null) continue;
            try {
                if (object == object2) continue;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            ((dev.boze.api.option.Option)object2).setParent((dev.boze.api.option.Option)object);
        }
        return;
    }

    @Override
    public String getName() {
        return this.a.c;
    }

    @Override
    public String getDescription() {
        return this.a.e;
    }

    @Override
    public void setDescription(String string) {
        this.a.e = string;
    }

    @Override
    public String getTitle() {
        long l = f ^ 0x9FBF1C13A9CL;
        return this.a.a();
    }

    @Override
    public void setTitle(String string) {
        long l = f ^ 0x59FB1CC7663DL;
        this.a.l(new Object[]{string});
    }

    @Override
    public Bind getBind() {
        long l = f ^ 0x3084C9D03A45L;
        long l10 = l ^ 0x685E1BBE8CEAL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        return this.a.i.a(objectArray);
    }

    @Override
    public void setBind(Bind bind) {
        long l = f ^ 0x22BA278CCBBFL;
        long l10 = l ^ 0x75C1CDF0D465L;
        Object[] objectArray = new Object[2];
        objectArray[1] = bind;
        objectArray[0] = l10;
        this.a.i.a(objectArray);
    }

    @Override
    public boolean getState() {
        long l = f ^ 0x13945508F7F0L;
        return this.a.m(new Object[0]);
    }

    @Override
    public boolean setState(boolean bl) {
        long l = f ^ 0x5A692FA0D18BL;
        long l10 = l ^ 0x26D130CF82F7L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = bl;
        return this.a.n(objectArray);
    }

    @Override
    public void onEnable() {
        long l = f ^ 0x5959657AC99EL;
        long l10 = l ^ 0x18780F67671EL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.a.k(objectArray);
    }

    @Override
    public void onDisable() {
        long l = f ^ 0x27F72B413449L;
        this.a.l();
    }

    @Override
    public String getArrayListInfo() {
        long l = f ^ 0x1B78281913CBL;
        long l10 = l ^ 0x10647FEFE54L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        return this.a.b(objectArray);
    }

    @Override
    public boolean isVisible() {
        long l = f ^ 0x13A6825CAB6AL;
        return this.a.q();
    }

    @Override
    public void setVisible(boolean bl) {
        long l = f ^ 0x77F9696F5DF2L;
        this.a.o(new Object[]{bl});
    }

    @Override
    public boolean shouldNotify() {
        long l = f ^ 0x15F1AA5FDBB5L;
        return this.a.r(new Object[0]);
    }

    @Override
    public void setNotify(boolean bl) {
        long l = f ^ 0x2E6515A53CCAL;
        this.a.p(new Object[]{bl});
    }

    @Override
    public boolean isOnlyWhileHolding() {
        long l = f ^ 0x282D0D4E0143L;
        return this.a.p(new Object[0]);
    }

    @Override
    public void setOnlyWhileHolding(boolean bl) {
        long l = f ^ 0x15E8F81BB276L;
        this.a.n(new Object[]{bl});
    }

    @Override
    public List getOptions() {
        return this.c;
    }

    @Override
    public List getExtensionOptions(ClientModuleExtension clientModuleExtension) {
        return (List)ModuleRegistry.a.a(new Object[0]).get(clientModuleExtension);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    l = (Long)objectArray[0];
                    CallSite callSite = StringDecryptor.a("r", (long)74642743206286304L, (long)(l = f ^ l));
                    if (callSite == false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)118343870128118316L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)106904030706205690L, (long)l);
        }
        return this.c.stream().filter(option -> {
            boolean bl;
            block2: {
                block3: {
                    long l = f ^ 0x292E4EFA2F8DL;
                    boolean bl2 = ClientModuleWrapper.b();
                    try {
                        bl = option instanceof jS;
                        if (!bl2) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }).collect(Collectors.toList());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    static {
        long l = f ^ 0x6B27E8A46435L;
        if (ClientModuleWrapper.a()) {
            ClientModuleWrapper.b((boolean)true);
        }
    }
}

