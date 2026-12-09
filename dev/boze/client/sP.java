/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ContainerInput;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class sP
implements MinecraftAccess {
    private static final boolean a;
    private static Method b;
    private static Method c;
    private static Method d;
    private static Object e;
    private static Object f;
    private static boolean g;
    private static Method h;
    private static Object i;
    private static Method j;
    private static Object k;
    private static Method m;
    private static boolean n;
    private static final long p;
    private static final Map s;

    public static boolean a() {
        return a;
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(Object[] objectArray) {
        CallSite callSite;
        long l;
        block18: {
            l = (Long)objectArray[0];
            l = p ^ l;
            callSite = StringDecryptor.a("r", (long)6957552732717909377L, (long)l);
            if (!a) return;
            {
                if (true) { // pseudo catch (ClassNotFoundException classNotFoundException)
                    throw StringDecryptor.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
                }
            }
            try {
                if (sP.l.player != null) break block18;
                return;
            }
            catch (ClassNotFoundException classNotFoundException) {
                throw StringDecryptor.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
            }
        }
        try {
            Object object;
            GenericDeclaration genericDeclaration;
            block21: {
                block22: {
                    block20: {
                        boolean bl;
                        block19: {
                            try {
                                bl = g;
                                if (callSite == null) break block19;
                                if (bl) break block20;
                            }
                            catch (ClassNotFoundException classNotFoundException) {
                                throw StringDecryptor.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
                            }
                            bl = true;
                        }
                        g = bl;
                        try {
                            genericDeclaration = Class.forName("com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator");
                            h = ((Class)genericDeclaration).getMethod("getTargetVersion", new Class[0]);
                        }
                        catch (ClassNotFoundException | NoSuchMethodException reflectiveOperationException) {
                            Class<?> clazz = Class.forName("com.viaversion.viafabricplus.ViaFabricPlus");
                            i = clazz.getMethod("api", new Class[0]).invoke(null, new Object[0]);
                            h = Class.forName("com.viaversion.viafabricplus.api.ViaFabricPlusAPI").getMethod("targetVersion", new Class[0]);
                        }
                        genericDeclaration = Class.forName("com.viaversion.viaversion.api.protocol.version.ProtocolVersion");
                        j = ((Class)genericDeclaration).getMethod("olderThanOrEqualTo", new Class[]{genericDeclaration});
                        k = ((Class)genericDeclaration).getField("v1_21").get(null);
                        m = LocalPlayer.class.getDeclaredMethod("viaFabricPlus$sendSneakingPacket", new Class[0]);
                        m.setAccessible(true);
                    }
                    try {
                        object = m;
                        if (callSite == null) break block21;
                        if (object != null) break block22;
                        return;
                    }
                    catch (ClassNotFoundException classNotFoundException) {
                        throw StringDecryptor.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
                    }
                }
                object = h.invoke(i, new Object[0]);
            }
            genericDeclaration = object;
            Object object2 = (Boolean)j.invoke((Object)genericDeclaration, k);
            if (callSite == null) return;
            {
                if (true) { // pseudo catch (ClassNotFoundException classNotFoundException)
                    throw StringDecryptor.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
                }
            }
            try {
                if (!((Boolean)object2).booleanValue()) return;
                object2 = m.invoke((Object)sP.l.player, new Object[0]);
                return;
            }
            catch (ClassNotFoundException classNotFoundException) {
                throw StringDecryptor.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
            }
        }
        catch (LinkageError | ReflectiveOperationException | RuntimeException throwable) {
            boolean bl;
            block23: {
                try {
                    bl = n;
                    if (callSite == null) break block23;
                    if (bl) return;
                }
                catch (ClassNotFoundException classNotFoundException) {
                    throw StringDecryptor.a("r", (Object)classNotFoundException, (long)7052707092015547802L, (long)l);
                }
                bl = true;
            }
            n = bl;
            Boze.a.warn("Could not synchronize ViaFabricPlus legacy crouching", throwable);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = p ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-5784172117080552779L, (long)l);
        boolean bl = a;
        if (callSite == null) return bl;
        if (!bl) return false;
        if (b == null) return false;
        if (c == null) return false;
        if (e == null) {
            return false;
        }
        try {
            Object object = b.invoke(null, new Object[0]);
            if (object == null) {
                return false;
            }
            return (Boolean)c.invoke(object, e);
        }
        catch (Exception exception) {
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = p ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)4433551450240342152L, (long)l);
        boolean bl = a;
        if (callSite == null) return bl;
        if (!bl) return false;
        if (b == null) return false;
        if (d == null) return false;
        if (f == null) {
            return false;
        }
        try {
            Object object = b.invoke(null, new Object[0]);
            if (object == null) {
                return false;
            }
            return (Boolean)d.invoke(object, f);
        }
        catch (Exception exception) {
            return false;
        }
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
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        int n10 = (Integer)objectArray[2];
        l = p ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)6104941032221585846L, (long)l);
        Minecraft minecraft = sP.l;
        if (callSite != null) {
            try {
                if (minecraft.player == null) return;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            minecraft = sP.l;
        }
        if (callSite != null) {
            try {
                if (minecraft.gameMode == null) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            minecraft = sP.l;
        }
        int n11 = minecraft.player.containerMenu.containerId;
        int n12 = 36 + n10;
        sP.l.gameMode.handleContainerInput(n11, n, 0, ContainerInput.PICKUP, sP.l.player);
        sP.l.gameMode.handleContainerInput(n11, n12, 0, ContainerInput.PICKUP, sP.l.player);
        Minecraft minecraft2 = sP.l;
        if (callSite != null) {
            try {
                if (minecraft2.player.containerMenu.getCarried().isEmpty()) return;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
            minecraft2 = sP.l;
        }
        minecraft2.gameMode.handleContainerInput(n11, n, 0, ContainerInput.PICKUP, sP.l.player);
    }

    static {
        p = 134239437249555L;
        long l = p ^ 0x7CF7895B2577L;
        int[] cfr_ignored_0 = new int[4];
        s = new HashMap(13);
        a = FabricLoader.getInstance().isModLoaded("viafabricplus");
        if (a) {
            try {
                Class<?> clazz = Class.forName("com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator");
                b = clazz.getMethod("getTargetVersion", new Class[0]);
                Class<?> clazz2 = Class.forName("com.viaversion.viaversion.api.protocol.version.ProtocolVersion");
                c = clazz2.getMethod("olderThanOrEqualTo", clazz2);
                d = clazz2.getMethod("olderThan", clazz2);
                e = clazz2.getField("v1_15_2").get(null);
                f = clazz2.getField("v1_18_2").get(null);
            }
            catch (Exception exception) {
                b = null;
                c = null;
                d = null;
                e = null;
                f = null;
            }
        }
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

