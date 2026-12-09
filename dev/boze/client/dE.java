/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.r1;
import dev.boze.client.sL;
import java.util.function.BooleanSupplier;
import net.minecraft.world.effect.MobEffects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class dE
extends Enum
implements MinecraftAccess {
    public static final dE Off;
    public static final dE Normal;
    public static final dE Force;
    public static final dE Auto;
    public static final String description;
    private final BooleanSupplier a;
    private static final dE[] b;
    private static final long c;

    public static dE[] values() {
        return (dE[])b.clone();
    }

    public static dE valueOf(String string) {
        return Enum.valueOf(dE.class, string);
    }

    public boolean a(Object[] objectArray) {
        return this.a.getAsBoolean();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private dE() {
        Object var3_2 = null;
        // pseudo: void var3_2;
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
        this.a = var3_2;
    }

    // removed duplicate method

    static {
        c = 93537980059895L;
        Off = new dE("Off", 0, () -> false);
        Normal = new dE("Normal", 1, () -> {
            boolean bl;
            Module[] moduleArray;
            block21: {
                block22: {
                    block19: {
                        block20: {
                            block17: {
                                block18: {
                                    long l = c ^ 0x5D059B5B750FL;
                                    long l10 = l ^ 0x545A19C6A9E0L;
                                    moduleArray = sL.b();
                                    try {
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l10;
                                        bl = r1.a(objectArray);
                                        if (moduleArray == null) break block17;
                                    }
                                    catch (MatchException matchException) {
                                        try {
                                            throw new RuntimeException(matchException);
                                        }
                                        catch (MatchException matchException2) {
                                            throw new RuntimeException(matchException2);
                                        }
                                    }
                                    if (bl) break block18;
                                    return false;
                                }
                                bl = dE.l.player.hasEffect(MobEffects.LEVITATION);
                            }
                            try {
                                if (moduleArray == null) break block19;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException3) {
                                    throw new RuntimeException(matchException3);
                                }
                            }
                            if (!bl) break block20;
                            return false;
                        }
                        bl = dE.l.player.onGround();
                    }
                    try {
                        if (moduleArray == null) break block21;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException4) {
                            throw new RuntimeException(matchException4);
                        }
                    }
                    if (!bl) break block22;
                    return false;
                }
                double d = dE.l.player.getY() - dE.l.player.yo;
                bl = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            }
            try {
                if (moduleArray == null) return bl;
                if (bl < false) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        Force = new dE("Force", 2, () -> {
            boolean bl;
            Module[] moduleArray;
            block21: {
                block22: {
                    block19: {
                        block20: {
                            block17: {
                                block18: {
                                    long l = c ^ 0x673005524E05L;
                                    long l10 = l ^ 0x6E6F87CF92EAL;
                                    moduleArray = sL.b();
                                    try {
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l10;
                                        bl = r1.a(objectArray);
                                        if (moduleArray == null) break block17;
                                    }
                                    catch (MatchException matchException) {
                                        try {
                                            throw new RuntimeException(matchException);
                                        }
                                        catch (MatchException matchException2) {
                                            throw new RuntimeException(matchException2);
                                        }
                                    }
                                    if (bl) break block18;
                                    return false;
                                }
                                bl = dE.l.player.hasEffect(MobEffects.LEVITATION);
                            }
                            try {
                                if (moduleArray == null) break block19;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException3) {
                                    throw new RuntimeException(matchException3);
                                }
                            }
                            if (!bl) break block20;
                            return false;
                        }
                        bl = dE.l.player.onGround();
                    }
                    try {
                        if (moduleArray == null) break block21;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException4) {
                            throw new RuntimeException(matchException4);
                        }
                    }
                    if (!bl) break block22;
                    return true;
                }
                double d = dE.l.player.getY() - dE.l.player.yo;
                bl = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            }
            try {
                if (moduleArray == null) return bl;
                if (bl < false) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        Auto = new dE("Auto", 3, () -> {
            boolean bl;
            Module[] moduleArray;
            block21: {
                block22: {
                    block19: {
                        block20: {
                            block17: {
                                block18: {
                                    long l = c ^ 0x47220A512DFL;
                                    long l10 = l ^ 0xD2DA238CE30L;
                                    moduleArray = sL.b();
                                    try {
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l10;
                                        bl = r1.a(objectArray);
                                        if (moduleArray == null) break block17;
                                    }
                                    catch (MatchException matchException) {
                                        try {
                                            throw new RuntimeException(matchException);
                                        }
                                        catch (MatchException matchException2) {
                                            throw new RuntimeException(matchException2);
                                        }
                                    }
                                    if (bl) break block18;
                                    return false;
                                }
                                bl = dE.l.player.hasEffect(MobEffects.LEVITATION);
                            }
                            try {
                                if (moduleArray == null) break block19;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException3) {
                                    throw new RuntimeException(matchException3);
                                }
                            }
                            if (!bl) break block20;
                            return false;
                        }
                        bl = dE.l.player.onGround();
                    }
                    try {
                        if (moduleArray == null) break block21;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException4) {
                            throw new RuntimeException(matchException4);
                        }
                    }
                    if (!bl) break block22;
                    return true;
                }
                double d = dE.l.player.getY() - dE.l.player.yo;
                bl = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            }
            try {
                if (moduleArray == null) return bl;
                if (bl < false) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        b = dE.a(new Object[0]);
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

