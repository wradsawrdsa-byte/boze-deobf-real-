/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.uX;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;

public class lx_
extends Module {
    public static final lx_ x;
    private final DoubleOption y;
    private final BooleanOption z;
    private final uX A;
    private static final long B;
    private static final Map E;

    public lx_() {
        long l;
        long l10 = l = B ^ 0x45989C96591BL;
        long l11 = l10 ^ 0xEDD6EA2E9C5L;
        long l12 = l11 >>> 8;
        int n = (int)(l11 << 56 >>> 56);
        long l13 = l10 ^ 0x518310FEDAD6L;
        super("Hitboxes", "Expands entity hitboxes", ModuleCategory.Combat, l13);
        this.y = new DoubleOption("Expand", 0.5, 0.0, 2.5, 0.1, "How much to expand hitbox");
        this.z = new BooleanOption("OnlyWeapon", false, "Only expand hitbox when holding weapon");
        this.A = new uX(l12, false, (byte)n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double a(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v2 = null;
        Object[] v3 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v8 = null;
        Object v9 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        Object var7_5 = null;
        block42: {
            block41: {
                block39: {
                    block40: {
                        var3_2 = (Long)var1_1[0];
                        var2_3 = (Entity)var1_1[1];
                        var5_4 = (var3_2 = lx_.B ^ var3_2) ^ 104363852152125L;
                        var7_5 = StringDecryptor.a("r", (long)5975049150389450939L, (long)var3_2);
                        v0 /* !! */  = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)5843640379814606981L, (long)var3_2);
                        if (var7_5 == null) {
                            try {
                                if (v0 /* !! */  == false) {
                                    return 0.0;
                                }
                            }
                            catch (MatchException v1) {
                                throw v1;
                            }
                            catch (MatchException v2) {
                                throw v2;
                            }
                            v3 = new Object[2];
                            v3[1] = var2_3;
                            v3[0] = var5_4;
                            v0 /* !! */  = (CallSite)this.A.b(v3);
                        }
                        if (var3_2 > 0L && var7_5 == null) {
                            try {
                                if (v0 /* !! */  == false) return 0.0;
                            }
                            catch (MatchException v4) {
                                throw v4;
                            }
                            catch (MatchException v5) {
                                throw v5;
                            }
                            v6 = this;
                            v0 /* !! */  = (CallSite)v6.z.a();
                        }
                        if (var3_2 <= 0L) { /* pseudo: GOTO lbl40 */ }
                        if (v0 /* !! */  == false) return this.y.a(new Object[0]);
                        try {
                            v0 /* !! */  = (CallSite)lx_.l.player.getMainHandItem().is(ItemTags.SWORDS);
lbl40:
                            // 2 sources

                            v8 = var7_5;
                            if (var3_2 <= 0L) break block39;
                            if (v8 != null) break block40;
                        }
                        catch (MatchException v9) {
                            throw v9;
                        }
                        catch (MatchException v10) {
                            throw v10;
                        }
                        if (v0 /* !! */  != false) return this.y.a(new Object[0]);
                        v0 /* !! */  = (CallSite)(lx_.l.player.getMainHandItem().getItem() instanceof AxeItem);
                    }
                    v8 = var7_5;
                }
                if (var3_2 <= 0L) break block41;
                if (v8 == null) {
                    try {
                        if (v0 /* !! */  != false) return this.y.a(new Object[0]);
                    }
                    catch (MatchException v12) {
                        throw v12;
                    }
                    catch (MatchException v13) {
                        throw v13;
                    }
                    v0 /* !! */  = (CallSite)(lx_.l.player.getMainHandItem().getItem() instanceof TridentItem);
                }
                if (var3_2 <= 0L) break block42;
                v8 = var7_5;
            }
            if (v8 == null) {
                try {
                    if (v0 /* !! */  != false) return this.y.a(new Object[0]);
                }
                catch (MatchException v14) {
                    throw v14;
                }
                catch (MatchException v15) {
                    throw v15;
                }
                v0 /* !! */  = (CallSite)(lx_.l.player.getMainHandItem().getItem() instanceof MaceItem);
            }
        }
        if (v0 /* !! */  != false) return this.y.a(new Object[0]);
        return 0.0;
    }

    static {
        B = 109800282341889L;
        E = new HashMap(13);
        x = new lx_();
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

