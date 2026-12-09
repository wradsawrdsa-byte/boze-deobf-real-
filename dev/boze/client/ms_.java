/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.authlib.GameProfile;
import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dA;
import dev.boze.client.k8;
import dev.boze.client.pe_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.tF;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.GameType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ms_
extends Module {
    public static final ms_ x;
    public final IntOption y;
    public final IntOption z;
    public final FloatOption A;
    public final BooleanOption B;
    public final BooleanOption C;
    private final rt_ D;
    public final rt_ E;
    private static final long F;
    private static final Map I;

    public ms_() {
        long l = F ^ 0x5AEB6EF92B86L;
        long l10 = l ^ 0x12244AFE6B44L;
        super("BetterTab", "Better player tab", ModuleCategory.Misc, l10);
        this.y = new IntOption("Size", 750, 50, 1000, 10, "Max players to show in tab");
        this.z = new IntOption("Height", 50, 5, 100, 1, "Max players per column");
        this.A = new FloatOption("Scale", 1.0f, 0.1f, 2.0f, 0.05f, "Tab scale");
        this.B = new BooleanOption("ShowPing", true, "Show players' ping instead of bars");
        this.C = new BooleanOption("GameMode", false, "Show gamemode prefix before name");
        this.D = new rt_("Friends", qx_.x, "Color for friends");
        this.E = new rt_("Users", qx_.j, "Color for Boze users", tF::a);
        this.p = true;
        this.j(new Object[]{new Option[]{this.D, this.E}});
        this.D.o = true;
        this.D.h(new Object[]{dA.SIMPLE});
        this.E.o = true;
        this.E.h(new Object[]{dA.SIMPLE});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private qv_ a(Object[] objectArray) {
        Object object;
        block25: {
            CallSite callSite;
            long l;
            long l10;
            String string;
            block23: {
                CallSite callSite2;
                long l11;
                block24: {
                    int n = (Integer)objectArray[0];
                    l11 = (Long)objectArray[1];
                    GameProfile gameProfile = (GameProfile)objectArray[2];
                    string = (String)objectArray[3];
                    long l12 = l10 = ((long)n << 56 | l11 << 8 >>> 8) ^ F;
                    l = l12 ^ 0x34C498518692L;
                    long l13 = l12 ^ 0x8CDBDD27FB4L;
                    callSite2 = StringDecryptor.a("r", (long)-9144383639793515721L, (long)l10);
                    object = tF.a();
                    if (callSite2 != null) {
                        block22: {
                            try {
                                if (!object) break block22;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l13;
                            objectArray2[0] = gameProfile.id().toString();
                            object = tF.a(objectArray2);
                            callSite = callSite2;
                            if (l11 < 0L) break block23;
                            if (callSite == null) break block24;
                            if (object) {
                                return this.E.a(new Object[0]);
                            }
                        }
                        object = StringDecryptor.a("\u00fd", (Object)k8.x, (Object)new Object[0], (long)-9171996006254335701L, (long)l10);
                    }
                }
                if (l11 <= 0L) break block25;
                callSite = callSite2;
            }
            if (callSite != null) {
                try {
                    if (!object) return null;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l;
                objectArray3[0] = string;
                object = StringDecryptor.a("r", (Object)objectArray3, (long)-8808675202283831991L, (long)l10);
            }
        }
        if (!object) return null;
        return this.D.a(new Object[0]);
    }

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

    static {
        F = 69305584353550L;
        I = new HashMap(13);
        x = new ms_();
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

