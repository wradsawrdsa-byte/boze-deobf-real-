/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api;

import dev.boze.api.addon.Addon;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventBus;
import meteordevelopment.orbit.IEventBus;
import net.minecraft.client.Minecraft;

public final class BozeInstance {
    public static final BozeInstance INSTANCE;
    private final ArrayList addons = new ArrayList();
    private IEventBus EVENT_BUS = new EventBus();
    public static final boolean $assertionsDisabled;
    private static String b;
    private static final long a;

    private BozeInstance() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void registerAddon(Addon var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        block16: {
            var2_2 = BozeInstance.a ^ 1445227765878L;
            var4_3 = BozeInstance.b();
            try {
                v0 = BozeInstance.$assertionsDisabled;
            }
            catch (MatchException v1) {
                try {
                    throw new RuntimeException(v1);
                }
                catch (MatchException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (MatchException v3) {
                        try {
                            throw new RuntimeException(v3);
                        }
                        catch (MatchException v4) {
                            throw new RuntimeException(v4);
                        }
                    }
                }
            }
            {
                if (v0) break block16;
                // pseudo: if (Minecraft.getInstance().isSameThread()) goto lbl30
            }
lbl_1000:
            // 1 sources

            {
                throw new AssertionError();
            }
        }
        this.addons.add(var1_1);
        try {
            return;
        }
        catch (MatchException v5) {
            try {
                throw new RuntimeException(v5);
            }
            catch (MatchException v6) {
                throw new RuntimeException(v6);
            }
        }
    }

    public ArrayList getAddons() {
        return this.addons;
    }

    public List getModules() {
        return this.addons.stream().map(addon -> addon.modules).flatMap(Collection::stream).collect(Collectors.toList());
    }

    public void registerPackage(String string) {
        this.EVENT_BUS.registerLambdaFactory(string, (method, clazz) -> (MethodHandles.Lookup)method.invoke(null, clazz, MethodHandles.lookup()));
    }

    public void subscribe(Object object) {
        this.EVENT_BUS.subscribe(object);
    }

    public void subscribe(Class clazz) {
        this.EVENT_BUS.subscribe(clazz);
    }

    public void unsubscribe(Object object) {
        this.EVENT_BUS.unsubscribe(object);
    }

    public void unsubscribe(Class clazz) {
        this.EVENT_BUS.unsubscribe(clazz);
    }

    public void post(Object object) {
        this.EVENT_BUS.post(object);
    }

    static {
        boolean bl;
        a = 85877746216608L;
        long l = a ^ 0x1EC399CF0B1L;
        if (BozeInstance.b() == null) {
            BozeInstance.b("tEoQxb");
        }
        try {
            bl = !BozeInstance.class.desiredAssertionStatus();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        $assertionsDisabled = bl;
        INSTANCE = new BozeInstance();
    }

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
    }
}

