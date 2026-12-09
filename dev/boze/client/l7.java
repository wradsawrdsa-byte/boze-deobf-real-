/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.f7;
import dev.boze.client.gG;
import dev.boze.client.nL;
import dev.boze.client.r1;
import dev.boze.client.uX;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;

public class l7
extends Module {
    public static final l7 x;
    private final BooleanOption y;
    private final uX z;
    private boolean A;
    private boolean B;
    private static final long C;
    private static final Map F;

    private l7() {
        long l = C ^ 0x2BE9787DEA3L;
        long l10 = l ^ 0x5974CE1CB571L;
        super("SlowDown", "Releases your forward key in the air so you always crit", ModuleCategory.Legit, l10);
        this.y = new BooleanOption("OnlyWhileHolding", true, "Only release your forward key while holding attack\nWhen off, releases whenever a target is in your crosshair");
        this.z = new uX();
        this.A = false;
        this.B = false;
    }

    @Override
    public void l() {
        this.A = false;
        this.B = false;
    }

    @EventHandler
    public void a(f7 f72) {
        long l = C ^ 0x192A118DE2D1L;
        try {
            if (f72.c instanceof LivingEntity) {
                this.A = true;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        long l = C ^ 0x36D55F2A69BAL;
        long l10 = l ^ 0x295B7BEE7C01L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.B = this.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        Minecraft minecraft;
        CallSite callSite;
        long l;
        long l10;
        block39: {
            block38: {
                boolean bl;
                block41: {
                    CallSite callSite2;
                    block40: {
                        l10 = (Long)objectArray[0];
                        long l11 = l10 = C ^ l10;
                        long l12 = l11 ^ 0x43C3244AD9A3L;
                        l = l11 ^ 0x63B69907FF01L;
                        callSite = StringDecryptor.a("r", (long)1220787277785064161L, (long)l10);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l12;
                        bl = r1.a(objectArray2);
                        if (callSite != false) {
                            try {
                                if (!bl) {
                                    return false;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bl = l7.l.player.onGround();
                        }
                        callSite2 = callSite;
                        if (l10 >= 0L) {
                            if (callSite2 != false) {
                                block37: {
                                    try {
                                        if (!bl) break block37;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    this.A = false;
                                    return false;
                                }
                                bl = this.A;
                            }
                            callSite2 = callSite;
                        }
                        if (l10 < 0L) break block40;
                        if (callSite2 != false) {
                            try {
                                if (bl) {
                                    return false;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bl = this.y.a();
                        }
                        if (l10 <= 0L) break block41;
                        callSite2 = callSite;
                    }
                    if (callSite2 != false) {
                        try {
                            if (!bl) break block38;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        minecraft = l7.l;
                        if (callSite == false) break block39;
                        bl = minecraft.options.keyAttack.isDown();
                    }
                }
                if (l10 <= 0L) return bl;
                if (!bl) {
                    return false;
                }
            }
            minecraft = l7.l;
        }
        Object object = minecraft.hitResult;
        Object object2 = object instanceof EntityHitResult;
        if (callSite == false) return object2;
        if (!object2) return false;
        EntityHitResult entityHitResult = (EntityHitResult)object;
        object2 = callSite;
        if (l10 < 0L) return object2;
        if (!object2) return false;
        Entity entity = entityHitResult.getEntity();
        if (!(entity instanceof LivingEntity)) return false;
        object = (LivingEntity)entity;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = object;
        objectArray3[0] = l;
        return this.z.b(objectArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(gG gG2) {
        gG gG3;
        block8: {
            block9: {
                long l = C ^ 0x547E2B8FFC85L;
                int n = nL.m();
                try {
                    if (!this.B) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    gG3 = gG2;
                    if (n == 0) break block8;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (gG3.a(new Object[0]) == l7.l.options.keyUp) break block9;
                return;
            }
            gG3 = gG2;
        }
        gG3.a(new Object[]{false});
    }

    static {
        C = 48434532887070L;
        F = new HashMap(13);
        x = new l7();
    }

    private static String b(byte[] byArray) {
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

