/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.bh_;
import dev.boze.client.mixininterfaces.IOtherClientPlayerEntity;
import dev.boze.client.mw_;
import dev.boze.client.s9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class lR
extends Module {
    public static final lR x;
    private final BooleanOption y;
    private final IntOption z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final ModeOption C;
    private static final long D;
    private static final Map G;

    private lR() {
        long l;
        long l10 = l = D ^ 0x22F3EB511C0L;
        long l11 = l10 ^ 0x40C478C34B5DL;
        long l12 = l10 ^ 0x6BF6A03D4A50L;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        super("AntiBots", "Detects bots and prevents modules from attacking them\nOnly applies to ghost modules\n", ModuleCategory.Legit, l11);
        this.y = new BooleanOption("TicksExisted", true, "Check if entity has existed for a certain amount of ticks");
        this.z = new IntOption(n, (short)n10, "Ticks", 20, (char)n11, 1, 100, 1, "Amount of ticks entity has to exist for before attacking", this.y);
        this.A = new BooleanOption("Moving", true, "Check if entity has moved within visual range");
        this.B = new BooleanOption("Invis", false, "Mark invisible players as bots");
        this.C = new ModeOption("TabList", bh_.On, "Tab list check mode\n - Off: Don't check tab list\n - On: Ignore players not present in tab list\n - ZeroPing: Ignore zero-ping players in tab list\n");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        lR lR2;
        CallSite callSite;
        long l;
        long l10;
        Player player;
        block90: {
            block84: {
                Object object;
                block82: {
                    block81: {
                        CallSite callSite2;
                        block79: {
                            block80: {
                                player = (Player)objectArray[0];
                                l10 = (Long)objectArray[1];
                                l = (l10 = D ^ l10) ^ 0x725865182C29L;
                                callSite = StringDecryptor.a("r", (long)2081811286274404084L, (long)l10);
                                object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)2247847556657788588L, (long)l10);
                                if (callSite != false) {
                                    try {
                                        if (object == false) {
                                            return false;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    object = lR.x.B.a();
                                }
                                if (callSite != false) {
                                    block78: {
                                        try {
                                            if (object == false) break block78;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        boolean bl2 = player instanceof RemotePlayer;
                                        if (!bl2) break block78;
                                        object = player.hasEffect(MobEffects.INVISIBILITY);
                                        callSite2 = callSite;
                                        if (l10 < 0L) break block79;
                                        if (callSite2 == false) break block80;
                                        if (object != false) {
                                            return true;
                                        }
                                    }
                                    object = lR.x.y.a();
                                }
                            }
                            callSite2 = callSite;
                        }
                        if (callSite2 == false) break block82;
                        try {
                            if (object == false) break block81;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = player.tickCount;
                        if (l10 <= 0L || callSite == false) break block82;
                        if (object < lR.x.z.a(new Object[0])) {
                            return true;
                        }
                    }
                    lR2 = x;
                    if (l10 < 0L || callSite == false) break block90;
                    object = lR2.A.a();
                }
                if (object != false) {
                    Player player2;
                    block83: {
                        try {
                            player2 = player;
                            if (callSite == false) break block83;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!(player2 instanceof RemotePlayer)) break block84;
                        player2 = player;
                    }
                    RemotePlayer remotePlayer = (RemotePlayer)player2;
                    boolean bl3 = ((IOtherClientPlayerEntity)((Object)remotePlayer)).hasMoved();
                    if (callSite == false) return bl3;
                    if (bl3) return false;
                    return true;
                }
            }
            lR2 = x;
        }
        Enum enum_ = lR2.C.a();
        bh_ bh_2 = bh_.On;
        if (l10 > 0L && callSite != false) {
            block85: {
                CallSite callSite3;
                int n;
                block88: {
                    block89: {
                        Player player3;
                        block86: {
                            block87: {
                                try {
                                    if (enum_ != bh_2) break block85;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (!(player instanceof RemotePlayer)) return 0 != 0;
                                player3 = mw_.x.E;
                                if (l10 < 0L) break block86;
                                if (player3 == null) break block87;
                                n = player.getId();
                                callSite3 = callSite;
                                if (l10 <= 0L) break block88;
                                if (callSite3 == false) break block89;
                                if (n == mw_.x.E.getId()) return 0 != 0;
                            }
                            player3 = player;
                        }
                        n = ((String)((Object)StringDecryptor.a("\u00fd", (Object)player3.getName(), (long)2093273518074959931L, (long)l10))).contains("-") ? 1 : 0;
                    }
                    callSite3 = callSite;
                }
                if (callSite3 == false) return n != 0;
                if (n != 0) return 0 != 0;
                return 1 != 0;
            }
            enum_ = lR.x.C.a();
            bh_2 = bh_.ZeroPing;
        }
        if (enum_ != bh_2) return false;
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = player;
            bl = s9.b(objectArray2);
            if (callSite == false) return bl;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (bl) return false;
        return true;
    }

    public static boolean b(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                Entity entity = (Entity)objectArray[1];
                long l10 = (l = D ^ l) ^ 0x2FD663801167L;
                CallSite callSite = StringDecryptor.a("r", (long)-7578979074764872510L, (long)l);
                bl = entity instanceof Player;
                if (callSite == false) break block2;
                if (!bl) break block3;
                Player player = (Player)entity;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = player;
                return (boolean)StringDecryptor.a("r", (Object)objectArray2, (long)-7559945814630269190L, (long)l);
            }
            bl = false;
        }
        return bl;
    }

    static {
        D = 58463443852113L;
        G = new HashMap(13);
        x = new lR();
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

