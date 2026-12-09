/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.BozeInstance;
import dev.boze.api.addon.Addon;
import dev.boze.api.client.module.ClientModule;
import dev.boze.api.client.module.ClientModuleExtension;
import dev.boze.api.internal.interfaces.IModules;
import dev.boze.api.option.Option;
import dev.boze.client.Boze;
import dev.boze.client.ClientModuleWrapper;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModuleRegistry
implements IModules {
    public static final ModuleRegistry a;
    private final HashMap b = new HashMap();
    private final ArrayList c = new ArrayList();
    private final HashMap d = new HashMap();
    private static final long f;
    private static final Map i;

    private ModuleRegistry() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean getState(String string) {
        Module module;
        Module module2;
        block5: {
            long l = f ^ 0x637EF08155D1L;
            long l10 = l ^ 0x577485A2956DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = string;
            objectArray[0] = l10;
            module2 = Boze.a(new Object[0]).a(objectArray);
            String[] stringArray = ModuleRegistry.b();
            try {
                module = module2;
                if (stringArray == null) return module.m(new Object[0]);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ModuleRegistry.a((Exception)illegalArgumentException);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ModuleRegistry.a((Exception)illegalArgumentException2);
                }
            }
            if (module != null) break block5;
            throw new IllegalArgumentException(string + " not found");
        }
        module = module2;
        return module.m(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean setState(String string, boolean bl) {
        Module module;
        long l;
        block5: {
            Module module2;
            block6: {
                long l10;
                long l11 = l10 = f ^ 0x14987655F50DL;
                l = l11 ^ 0x1BC38F9357C8L;
                long l12 = l11 ^ 0x2092037635B1L;
                Object[] objectArray = new Object[2];
                objectArray[1] = string;
                objectArray[0] = l12;
                module2 = Boze.a(new Object[0]).a(objectArray);
                String[] stringArray = ModuleRegistry.b();
                try {
                    module = module2;
                    if (stringArray == null) break block5;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ModuleRegistry.a((Exception)illegalArgumentException);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw ModuleRegistry.a((Exception)illegalArgumentException2);
                    }
                }
                if (module != null) break block6;
                throw new IllegalArgumentException(string + " not found");
            }
            module = module2;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = bl;
        return module.n(objectArray);
    }

    @Override
    public ClientModule getClientModule(String string) {
        long l;
        long l10 = l = f ^ 0x2892A171A4C6L;
        long l11 = l10 ^ 0x1C98D452647AL;
        long l12 = l10 ^ 0x38BB9D5BDB88L;
        Object[] objectArray = new Object[2];
        objectArray[1] = string;
        objectArray[0] = l11;
        Module module = Boze.a(new Object[0]).a(objectArray);
        try {
            if (module != null) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l12;
                objectArray2[0] = module;
                return this.a(objectArray2);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ModuleRegistry.a((Exception)illegalArgumentException);
        }
        return null;
    }

    @Override
    public List getClientModules() {
        block6: {
            long l = f ^ 0x22080CCE5D2FL;
            String[] stringArray = ModuleRegistry.b();
            try {
                if (this.c.isEmpty()) {
                }
                break block6;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ModuleRegistry.a((Exception)illegalArgumentException);
            }
            for (Module module : Boze.a((Object[])new Object[0]).a) {
                try {
                    this.c.add(this.getClientModule(module.c));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ModuleRegistry.a((Exception)illegalArgumentException);
                }
            }
        }
        return this.c;
    }

    public ClientModule a(Object[] objectArray) {
        Module module = (Module)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = f ^ l) ^ 0x4C7439B4AD87L;
        try {
            if (this.b.containsKey(module)) {
                return (ClientModule)this.b.get(module);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)8910989491533784969L, (long)l);
        }
        ClientModuleWrapper clientModuleWrapper = new ClientModuleWrapper(l10, module);
        this.b.put(module, clientModuleWrapper);
        return clientModuleWrapper;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        block19: {
            ArrayList<Option> arrayList;
            boolean bl;
            ArrayList<Option> arrayList2;
            ClientModuleExtension clientModuleExtension;
            block18: {
                Field[] fieldArray;
                clientModuleExtension = (ClientModuleExtension)objectArray[0];
                ClientModuleWrapper clientModuleWrapper = (ClientModuleWrapper)objectArray[1];
                long l = (Long)objectArray[2];
                l = f ^ l;
                arrayList2 = new ArrayList<Option>();
                Field[] fieldArray2 = fieldArray = clientModuleExtension.getClass().getDeclaredFields();
                int n = fieldArray2.length;
                int n10 = 0;
                CallSite callSite = StringDecryptor.a("r", (long)-4478481637580037041L, (long)l);
                while (n10 < n) {
                    Field field = fieldArray2[n10];
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 != null) {
                            bl = Option.class.isAssignableFrom(field.getType());
                            if (l <= 0L || callSite == null) break block18;
                            if (bl) {
                                try {
                                    field.setAccessible(true);
                                    Option option = (Option)field.get(clientModuleExtension);
                                    if (option != null) {
                                        clientModuleWrapper.a(new Object[]{option});
                                        arrayList2.add(option);
                                    }
                                }
                                catch (Exception exception) {
                                    exception.printStackTrace();
                                }
                            }
                            ++n10;
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue;
                }
                arrayList = arrayList2;
                if (l < 0L || callSite == null) break block19;
                bl = arrayList.isEmpty();
            }
            if (!bl) {
                arrayList = this.d.put(clientModuleExtension, arrayList2);
            }
        }
    }

    // removed duplicate method

    static {
        f = 3620167524591L;
        long l = f ^ 0x349943E1FC98L;
        i = new HashMap(13);
        ModuleRegistry.b((String[])new String[3]);
        a = new ModuleRegistry();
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

