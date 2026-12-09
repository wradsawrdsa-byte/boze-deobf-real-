/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.api.utility.cape;

import com.mojang.authlib.GameProfile;
import dev.boze.api.utility.cape.CapeLoadResult;
import dev.boze.client.Module;
import java.net.URL;
import java.util.Objects;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;

public abstract class CapeSource {
    public final String name;
    private static final long a = 35600718240370L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public CapeSource(String string) {
        block5: {
            boolean bl;
            block7: {
                block6: {
                    long l = a ^ 0x243059291BA7L;
                    String[] stringArray = CapeSource.b();
                    String[] stringArray2 = stringArray;
                    try {
                        this.name = string;
                        if (stringArray2 == null) break block5;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            throw new RuntimeException(matchException2);
                        }
                    }
                    {
                        if (!Module.t()) break block6;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            Module.r((boolean)bl);
        }
    }

    public abstract URL getUrl(GameProfile var1);

    public abstract void callback(GameProfile var1, CapeLoadResult var2, @Nullable Identifier var3);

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
                String[] stringArray;
                block13: {
                    block14: {
                        long l = a ^ 0x712E2B298BEAL;
                        stringArray = CapeSource.b();
                        try {
                            object3 = this;
                            if (stringArray != null) break block13;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException2) {
                                throw new RuntimeException(matchException2);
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
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw new RuntimeException(matchException3);
                        }
                        catch (MatchException matchException4) {
                            throw new RuntimeException(matchException4);
                        }
                    }
                }
                {
                    object2 = this.getClass();
                    if (stringArray != null) break block15;
                    if (object2 == object.getClass()) break block16;
                    return false;
                }
            }
            object2 = object;
        }
        CapeSource capeSource = (CapeSource)object2;
        return Objects.equals(this.name, capeSource.name);
    }

    static {
        long l = a ^ 0x5AD1B6810516L;
        if (CapeSource.b() != null) {
            CapeSource.b((String[])new String[3]);
        }
    }
}

