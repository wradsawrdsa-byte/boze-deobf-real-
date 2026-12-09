/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import java.util.regex.Pattern;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

public class l8
extends Module {
    public static final l8 x;
    private final BooleanOption y;
    private final BooleanOption z;
    private final BooleanOption A;
    private static final Pattern B;
    private static final long C;

    public l8() {
        long l = C ^ 0x57D8FDAA76AEL;
        long l10 = l ^ 0x4C69C9B5AFB2L;
        super("Teams", "Automatically marks your team members as friends", ModuleCategory.Legit, l10);
        this.y = new BooleanOption("Vanilla", true, "Detect team members using vanilla team system");
        this.z = new BooleanOption("NameStyle", false, "Detect team members using their name formatting style");
        this.A = new BooleanOption("NameColor", false, "Detect team members using their name color");
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_9 = null;
        Object var11_10 = null;
        Object var11_11 = null;
        Object var12_12 = null;
        Object var13_13 = null;
        Object var14_14 = null;
        Object var15_15 = null;
        Object var16_16 = null;
        Object var16_17 = null;
        Object var17_18 = null;
        Object var1_4 = null;
        Object var2_2 = null;
        Object var3_1 = null;
        Object var4_3 = null;
        long var5_5 = 0L;
        Object var7_6 = null;
        Object var8_7 = null;
        Object var9_8 = null;
        block80: {
            block106: {
                block97: {
                    block98: {
                        block105: {
                            block103: {
                                block104: {
                                    block101: {
                                        block102: {
                                            block99: {
                                                block100: {
                                                    block88: {
                                                        block89: {
                                                            block87: {
                                                                block86: {
                                                                    block84: {
                                                                        block85: {
                                                                            block83: {
                                                                                block81: {
                                                                                    block82: {
                                                                                        var3_1 = (Player)var0[0];
                                                                                        var2_2 = (Integer)var0[1];
                                                                                        var4_3 = (Integer)var0[2];
                                                                                        var1_4 = (Integer)var0[3];
                                                                                        var5_5 = ((long)var2_2 << 32 | (long)var4_3 << 56 >>> 32 | (long)var1_4 << 40 >>> 40) ^ l8.C;
                                                                                        var7_6 = StringDecryptor.a("r", (long)-1164727748835140154L, (long)var5_5);
                                                                                        v0 /* !! */  = l8.x.y.a();
                                                                                        if (var7_6 == false) break block81;
                                                                                        if (!v0 /* !! */ ) break block82;
                                                                                        v0 /* !! */  = var3_1.isAlliedTo(l8.l.player);
                                                                                        v1 = var7_6;
                                                                                        if (var1_4 < 0) break block83;
                                                                                        if (v1 != false) {
                                                                                            if (v0 /* !! */ ) {
                                                                                                return true;
                                                                                            } else {
                                                                                                // pseudo: GOTO lbl18
                                                                                            }
                                                                                        }
                                                                                        break block81;
                                                                                    }
                                                                                    v0 /* !! */  = l8.x.z.a();
                                                                                }
                                                                                v1 = var7_6;
                                                                            }
                                                                            if (var2_2 < 0) break block84;
                                                                            if (v1 == false) break block85;
                                                                            if (v0 /* !! */ ) break block86;
                                                                            v0 /* !! */  = l8.x.A.a();
                                                                        }
                                                                        v1 = var7_6;
                                                                    }
                                                                    if (v1 == false) return v0 /* !! */ ;
                                                                    if (v0 /* !! */  == false) return false;
                                                                }
                                                                var8_7 = null;
                                                                var9_8 = null;
                                                                v2 = l8.l.getConnection();
                                                                if (var4_3 < 0 || var7_6 == false) break block87;
                                                                if (v2 == null) break block88;
                                                                v2 = l8.l.getConnection();
                                                            }
                                                            v3 = v2.getOnlinePlayers();
                                                            if (var7_6 == false) break block89;
                                                            if (v3 == null) break block88;
                                                            v3 = l8.l.getConnection().getOnlinePlayers();
                                                        }
                                                        block49: for (PlayerInfo var11_10 : v3) {
                                                            do {
                                                                block96: {
                                                                    block95: {
                                                                        block93: {
                                                                            block94: {
                                                                                block92: {
                                                                                    block90: {
                                                                                        block91: {
                                                                                            v0 /* !! */  = var11_10.getProfile().id().equals(l8.l.player.getUUID());
                                                                                            v4 = var7_6;
                                                                                            if (var2_2 >= 0) {
                                                                                                if (v4 == false) return v0 /* !! */ ;
                                                                                                v4 = var7_6;
                                                                                            }
                                                                                            if (v4 == false) break block90;
                                                                                            if (!v0 /* !! */ ) break block91;
                                                                                            var8_7 = var11_10;
                                                                                            if (var2_2 > 0 && var7_6 != false) break block92;
                                                                                        }
                                                                                        v5 = var11_10;
                                                                                        v6 = var7_6;
                                                                                        if (var4_3 <= 0) break block93;
                                                                                        if (v6 == false) break block94;
                                                                                        v7 = v5.getProfile().id().equals(var3_1.getUUID());
                                                                                    }
                                                                                    if (v7) {
                                                                                        var9_8 = var11_10;
                                                                                    }
                                                                                }
                                                                                v5 = var8_7;
                                                                            }
                                                                            if (var4_3 < 0) break block95;
                                                                            v6 = var7_6;
                                                                        }
                                                                        if (v6 == false) break block95;
                                                                        if (v5 == null) break block96;
                                                                        v5 = var9_8;
                                                                    }
                                                                    if (v5 != null && (var1_4 <= 0 || var7_6 != false)) break block49;
                                                                }
                                                                if (var7_6 != false) continue block49;
                                                            } while (var1_4 < 0);
                                                        }
                                                    }
                                                    v8 = var8_7;
                                                    if (var7_6 != false) {
                                                        if (v8 == null) return false;
                                                        v8 = var9_8;
                                                    }
                                                    if (v8 == null) return false;
                                                    var10_9 = l8.l.gui.hud.getTabList().getNameForDisplay(var8_7);
                                                    var11_11 = l8.l.gui.hud.getTabList().getNameForDisplay(var9_8);
                                                    v9 = var10_9;
                                                    if (var2_2 > 0 && var7_6 != false) {
                                                        if (v9 == null) return false;
                                                        v9 = var11_11;
                                                    }
                                                    if (v9 == null) return false;
                                                    v0 /* !! */  = l8.x.z.a();
                                                    if (var7_6 == false) break block97;
                                                    if (!v0 /* !! */ ) break block98;
                                                    v10 = StringDecryptor.a("\u00fd", (Object)var10_9, (long)-1156422488190444555L, (long)var5_5);
                                                    v11 = var7_6;
                                                    if (var2_2 <= 0) break block99;
                                                    if (v11 == false) break block100;
                                                    if (v10 == null) break block101;
                                                    v10 = StringDecryptor.a("\u00fd", (Object)var11_11, (long)-1156422488190444555L, (long)var5_5);
                                                }
                                                if (var2_2 <= 0) break block102;
                                                v11 = var7_6;
                                            }
                                            if (v11 == false) break block102;
                                            if (v10 == null) break block101;
                                            v10 = StringDecryptor.a("\u00fd", (Object)var10_9, (long)-1156422488190444555L, (long)var5_5);
                                        }
                                        if (StringDecryptor.a("\u00fd", (Object)v10, (Object)StringDecryptor.a("\u00fd", (Object)var11_11, (long)-1156422488190444555L, (long)var5_5), (long)-1324597962433631920L, (long)var5_5) != false) {
                                            return true;
                                        }
                                    }
                                    var12_12 = null;
                                    var13_13 = null;
                                    var14_14 = StringDecryptor.a("\u00fd", (Object)var10_9, (long)-1305160719545455793L, (long)var5_5).iterator();
                                    while (var14_14.hasNext()) {
                                        v12 = var15_15 = (Component)var14_14.next();
                                        if (var2_2 > 0) {
                                            if (StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)v12, (long)-1156422488190444555L, (long)var5_5), (long)-1381370375316476892L, (long)var5_5) == null) continue;
                                            var12_12 = StringDecryptor.a("\u00fd", (Object)var15_15, (long)-1156422488190444555L, (long)var5_5);
                                            break;
                                        }
                                        break block80;
                                    }
                                    var14_14 = StringDecryptor.a("\u00fd", (Object)var11_11, (long)-1305160719545455793L, (long)var5_5).iterator();
                                    while (var14_14.hasNext()) {
                                        v12 = var15_15 = (Component)var14_14.next();
                                        if (var1_4 >= 0) {
                                            if (StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)v12, (long)-1156422488190444555L, (long)var5_5), (long)-1381370375316476892L, (long)var5_5) == null) continue;
                                            var13_13 = StringDecryptor.a("\u00fd", (Object)var15_15, (long)-1156422488190444555L, (long)var5_5);
                                            break;
                                        }
                                        break block80;
                                    }
                                    v13 = var12_12;
                                    v14 = var7_6;
                                    if (var4_3 <= 0) break block103;
                                    if (v14 == false) break block104;
                                    if (v13 == null) break block98;
                                    v13 = var13_13;
                                }
                                if (var4_3 <= 0) break block105;
                                v14 = var7_6;
                            }
                            if (v14 == false) break block105;
                            if (v13 == null) break block98;
                            v13 = var12_12;
                        }
                        v0 /* !! */  = StringDecryptor.a("\u00fd", (Object)v13, (Object)var13_13, (long)-1324597962433631920L, (long)var5_5);
                        v15 = var7_6;
                        if (var2_2 <= 0) break block106;
                        if (v15 != false) {
                            if (v0 /* !! */ ) {
                                return true;
                            } else {
                                // pseudo: GOTO lbl151
                            }
                        }
                        break block97;
                    }
                    v0 /* !! */  = l8.x.A.a();
                }
                v15 = var7_6;
            }
            if (v15 == false) return v0 /* !! */ ;
            if (v0 /* !! */  == false) return false;
            v12 = var10_9;
        }
        var12_12 = StringDecryptor.a("\u00fd", (Object)v12, (long)-1279348635452314871L, (long)var5_5);
        var13_13 = StringDecryptor.a("\u00fd", (Object)var11_11, (long)-1279348635452314871L, (long)var5_5);
        var14_14 = l8.B.matcher((CharSequence)var12_12);
        var15_15 = l8.B.matcher((CharSequence)var13_13);
        v0 /* !! */  = var14_14.find();
        if (var7_6 == false) return v0 /* !! */ ;
        if (v0 /* !! */  == false) return false;
        if (var15_15.find() == false) return false;
        if (var14_14.groupCount() <= 1) return false;
        if (var15_15.groupCount() <= 1) return false;
        try {
            var16_16 = var14_14.group(1);
            var17_18 = var15_15.group(1);
            if (var16_16.equals(var17_18) == false) return false;
            return true;
        }
        catch (Exception var16_17) {
            return false;
        }
    }

    static {
        C = 119255783971024L;
        x = new l8();
        B = Pattern.compile("(?i)\u00a7[0-9A-F]");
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

