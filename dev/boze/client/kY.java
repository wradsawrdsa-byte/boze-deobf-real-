/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.oO;
import dev.boze.client.oW;
import dev.boze.client.oX;
import dev.boze.client.oe_;
import dev.boze.client.q6;
import dev.boze.client.qb_;
import dev.boze.client.qj_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.s9;
import dev.boze.client.uS;
import dev.boze.client.uW;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class kY
extends kf_
implements oe_ {
    private final IntOption K;
    private final BooleanOption L;
    private final IntOption M;
    private final BooleanOption N;
    private final BooleanOption O;
    private final BooleanOption P;
    private final BooleanOption Q;
    private final BooleanOption R;
    public final BooleanOption S;
    private final rt_ T;
    private final rt_ U;
    private final rt_ V;
    private final rt_ W;
    private final rt_ X;
    public final BooleanOption Y;
    private final DoubleOption Z;
    public static final kY aa;
    private final qv_ ab;
    private final qv_ ac;
    private final qv_ ad;
    public float ae;
    private final ArrayList af;
    public final LinkedList ag;
    private static final long cb;
    private static final Map mb;

    public kY() {
        long l;
        long l10 = l = cb ^ 0x28E0F8DC499L;
        long l11 = l10 ^ 0x4A1FC501C833L;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x729F6B9B5F71L;
        long l13 = l10 ^ 0x2AD716482D90L;
        long l14 = l10 ^ 0x3255DBB6DC52L;
        long l15 = l10 ^ 0x32DF8F5C28EDL;
        long l16 = l10 ^ 0x5B22217B064FL;
        int n12 = (int)(l16 >>> 32);
        int n13 = (int)(l16 << 32 >>> 48);
        int n14 = (int)(l16 << 48 >>> 48);
        super((short)n, n10, n11, "TextRadar", "Shows a list of nearby players", 40.0, 40.0);
        this.K = new IntOption("Range", 64, 8, 256, 1, "Range to display players");
        this.L = new BooleanOption("Limit", false, "Limit players to display");
        this.M = new IntOption(n12, (short)n13, "MaxPlayers", 10, (char)n14, 1, 25, 1, "Max amount of nearest players to display", this.L);
        this.N = new BooleanOption("Heads", true, "Show player heads");
        this.O = new BooleanOption("Health", true, "Show player health");
        this.P = new BooleanOption("ColorCode", true, l14, "Color codes health", (Option)this.O);
        this.Q = new BooleanOption("Ping", true, "Show player ping");
        this.R = new BooleanOption("Pops", true, "Show player pops");
        this.S = new BooleanOption("Custom", false, "Use custom theme settings");
        this.T = new rt_(l12, "Name", qx_.j, "Name color", (Option)this.S);
        this.U = new rt_(l12, "FriendColor", qx_.x, "Friend name color", (Option)this.S);
        this.V = new rt_(l12, "Text", qx_.a, "Text color", (Option)this.S);
        this.W = new rt_(l12, "Info", qx_.a, "Info color", (Option)this.S);
        this.X = new rt_(l12, "Brackets", qx_.O, "Bracket color", (Option)this.S);
        this.Y = new BooleanOption("Shadow", false, l14, "Text shadow", (Option)this.S);
        this.Z = new DoubleOption("Spacing", 1.5, 0.0, 3.0, 0.1, "Spacing between lines", l15, this.S);
        this.ab = qx_.f;
        this.ac = qx_.e;
        this.ad = qx_.g;
        this.ae = 0.0f;
        this.af = new ArrayList();
        this.ag = new LinkedList();
        Object[] objectArray = new Object[2];
        objectArray[1] = l13;
        objectArray[0] = 0.75;
        this.x.c(objectArray);
    }

    @EventHandler
    public void a(RotationEvent rotationEvent) {
        block4: {
            long l = cb ^ 0x65C741A32193L;
            String string = oO.b();
            if (rotationEvent.a(new Object[0]) != RotationMode.Grim) break block4;
            return;
        }
        this.af.clear();
        this.af.addAll(kY.l.level.players().stream().filter(abstractClientPlayer -> {
            long l = cb ^ 0x61E04433E4FDL;
            String string = oO.b();
            try {
                if (abstractClientPlayer == kY.l.player) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            try {
                if (abstractClientPlayer instanceof ww) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!(kY.l.player.distanceTo((Entity)abstractClientPlayer) <= (float)this.K.a(new Object[0]).intValue())) return false;
            return true;
        }).collect(Collectors.toList()));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        block31: {
            List list2;
            boolean bl;
            boolean bl2;
            int[] nArray;
            int[] nArray2;
            long l;
            block32: {
                block30: {
                    block29: {
                        boolean bl3;
                        block27: {
                            block26: {
                                boolean bl4;
                                block28: {
                                    block25: {
                                        block24: {
                                            l = (Long)objectArray[0];
                                            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                            nArray2 = new int[]{0};
                                            CallSite callSite = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l);
                                            nArray = new int[]{1};
                                            try {
                                                if (StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l) == true) break block24;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
                                            if (callSite2 != 2) break block25;
                                        }
                                        bl4 = true;
                                        break block28;
                                    }
                                    bl4 = false;
                                }
                                bl2 = bl4;
                                try {
                                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l) == 2) break block26;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
                                if (callSite != 4) break block27;
                            }
                            bl3 = true;
                            break block29;
                        }
                        bl3 = bl = false;
                    }
                    if (!this.L.a().booleanValue()) break block30;
                    list2 = this.af.stream().filter(player -> {
                        boolean bl;
                        block3: {
                            block2: {
                                long l = cb ^ 0x4C75BAE7F282L;
                                long l10 = l ^ 0x7D1C51356777L;
                                String string = oO.b();
                                Object[] objectArray = new Object[2];
                                objectArray[1] = l10;
                                objectArray[0] = player;
                                if (uS.a(objectArray)) break block2;
                                bl = true;
                                break block3;
                            }
                            bl = false;
                        }
                        return bl;
                    }).sorted(Comparator.comparingDouble(kY.l.player::distanceTo).reversed()).limit(this.M.a(new Object[0]).intValue()).map(this::a).collect(Collectors.toList());
                    if (l < 0L) break block31;
                    break block32;
                }
                list2 = this.af.stream().map(this::a).collect(Collectors.toList());
            }
            this.ae = (float)list2.stream().mapToDouble(list -> {
                long l = cb ^ 0x5AB7BDE063AEL;
                long l10 = l ^ 0x60B2C2B210AFL;
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = list;
                return (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)7291393820513735841L, (long)l);
            }).max().orElse(0.0);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = (double)this.ae;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9086459215521021660L, (long)l);
            boolean bl5 = bl2;
            kY kY2 = this;
            int[] nArray3 = nArray;
            boolean bl6 = bl;
            int[] nArray4 = nArray2;
            kY kY3 = this;
            list2.stream().sorted(Comparator.comparingDouble(list -> {
                CallSite callSite;
                block3: {
                    long l;
                    long l10;
                    block2: {
                        l10 = cb ^ 0x1E9B039CC7E6L;
                        l = l10 ^ 0x249E7CCEB4E7L;
                        if (!bl5) break block2;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l;
                        objectArray[0] = list;
                        callSite = -StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-4505719344536243991L, (long)l10);
                        break block3;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l;
                    objectArray[0] = list;
                    callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-4505719344536243991L, (long)l10);
                }
                return (double)callSite;
            })).forEach(list -> {
                Double d;
                double d9;
                int n;
                block65: {
                    block59: {
                        Boolean bl2;
                        q6 q62;
                        long l;
                        block64: {
                            block58: {
                                CallSite callSite;
                                long l10;
                                long l11;
                                long l12;
                                long l13;
                                long l14;
                                block56: {
                                    double d10;
                                    double d11;
                                    int n10;
                                    int n11;
                                    long l15;
                                    block63: {
                                        block57: {
                                            block54: {
                                                double d12;
                                                double d13;
                                                qj_ qj_2;
                                                long l16;
                                                long l17;
                                                block62: {
                                                    block55: {
                                                        Double d14;
                                                        double d15;
                                                        block61: {
                                                            block53: {
                                                                Boolean bl3;
                                                                q6 q63;
                                                                block60: {
                                                                    block52: {
                                                                        long l18;
                                                                        long l19 = l18 = cb ^ 0xA4C438C07C3L;
                                                                        long l20 = l19 ^ 0x30493CDE74C2L;
                                                                        l17 = l19 ^ 0x31CD6024B9FFL;
                                                                        l15 = l19 ^ 0x7AADEBC41DEFL;
                                                                        l14 = l19 ^ 0x20488EF21F07L;
                                                                        l13 = l19 ^ 0x18C814D31852L;
                                                                        l12 = l19 ^ 0x55D2AD9C4372L;
                                                                        l11 = l19 ^ 0x3D785CA250E0L;
                                                                        l16 = l19 ^ 0x265131533C0FL;
                                                                        l10 = l19 ^ 0x56E256554234L;
                                                                        l = l19 ^ 0x6CFD0344CF06L;
                                                                        Object[] objectArray = new Object[2];
                                                                        objectArray[1] = l20;
                                                                        objectArray[0] = list;
                                                                        callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)98354577725681868L, (long)l18);
                                                                        String string = oO.b();
                                                                        Object[] objectArray2 = new Object[1];
                                                                        objectArray2[0] = l13;
                                                                        n11 = (int)this.g(objectArray2) + nArray4[0];
                                                                        Object[] objectArray3 = new Object[1];
                                                                        objectArray3[0] = l12;
                                                                        q63 = q6.a(objectArray3);
                                                                        try {
                                                                            if (!this.S.a().booleanValue()) break block52;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw matchException;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw matchException;
                                                                        }
                                                                        bl3 = this.Y.a();
                                                                        break block60;
                                                                    }
                                                                    bl3 = nM.x.M.a();
                                                                }
                                                                Object[] objectArray = new Object[2];
                                                                objectArray[1] = l;
                                                                objectArray[0] = (boolean)bl3;
                                                                d15 = q63.g(objectArray);
                                                                try {
                                                                    if (!this.S.a().booleanValue()) break block53;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                d14 = this.Z.a(new Object[0]);
                                                                break block61;
                                                            }
                                                            d14 = nM.x.O.a(new Object[0]);
                                                        }
                                                        n10 = (int)(d15 + d14);
                                                        try {
                                                            if (!nM.x.ac.a().booleanValue()) break block54;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        boolean bl4 = this.y.a();
                                                        if (!bl4) break block54;
                                                        boolean bl5 = nM.x.aa.a();
                                                        if (!bl5) break block54;
                                                        qj_2 = qb_.a;
                                                        Object[] objectArray = new Object[1];
                                                        objectArray[0] = l11;
                                                        d13 = this.d(objectArray);
                                                        if (!bl6) break block55;
                                                        d12 = this.k(new Object[0]) - callSite - 4.0;
                                                        break block62;
                                                    }
                                                    d12 = 0.0;
                                                }
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l17;
                                                Object[] objectArray4 = new Object[7];
                                                objectArray4[6] = l16;
                                                objectArray4[5] = Float.valueOf(1.0f);
                                                objectArray4[4] = qx_.a.b.a(objectArray);
                                                objectArray4[3] = (double)n10;
                                                objectArray4[2] = (double)(callSite + 4.0);
                                                objectArray4[1] = (double)n11;
                                                objectArray4[0] = d13 + d12;
                                                qj_2.r(objectArray4);
                                            }
                                            if (!this.y.a().booleanValue()) break block56;
                                            try {
                                                if (!nM.x.aa.a().booleanValue()) break block56;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l11;
                                            d11 = this.d(objectArray);
                                            if (!bl6) break block57;
                                            d10 = this.k(new Object[0]) - callSite - 4.0;
                                            break block63;
                                        }
                                        d10 = 0.0;
                                    }
                                    Object[] objectArray = new Object[6];
                                    objectArray[5] = nM.x.ab.a(new Object[0]);
                                    objectArray[4] = (double)n10;
                                    objectArray[3] = (double)(callSite + 4.0);
                                    objectArray[2] = (double)n11;
                                    objectArray[1] = l15;
                                    objectArray[0] = d11 + d10;
                                    qj_.g(objectArray);
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l13;
                                double d16 = this.g(objectArray) + (double)nArray4[0] + 0.5;
                                double d17 = bl6 ? this.k(new Object[0]) - callSite - 2.0 : 2.0;
                                for (oW oW2 : list) {
                                    Object[] objectArray5 = new Object[1];
                                    objectArray5[0] = l11;
                                    Object[] objectArray6 = new Object[3];
                                    objectArray6[2] = l14;
                                    objectArray6[1] = d16;
                                    objectArray6[0] = this.d(objectArray5) + d17;
                                    oW2.a(objectArray6);
                                    Object[] objectArray7 = new Object[1];
                                    objectArray7[0] = l10;
                                    d17 += oW2.a(objectArray7);
                                }
                                n = nArray4[0];
                                Object[] objectArray8 = new Object[1];
                                objectArray8[0] = l12;
                                q62 = q6.a(objectArray8);
                                try {
                                    if (!this.S.a().booleanValue()) break block58;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl2 = this.Y.a();
                                break block64;
                            }
                            bl2 = nM.x.M.a();
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l;
                        objectArray[0] = (boolean)bl2;
                        d9 = q62.g(objectArray);
                        try {
                            if (!this.S.a().booleanValue()) break block59;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        d = this.Z.a(new Object[0]);
                        break block65;
                    }
                    d = nM.x.O.a(new Object[0]);
                }
                nArray[0] = n + (int)(d9 + d);
                nArray2[0] = nArray3[0] + 1;
            });
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = (double)nArray2[0];
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8998889138698315926L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ArrayList a(Player player) {
        ArrayList<oW> arrayList;
        block53: {
            qv_ qv_2;
            String string;
            oW oW2;
            oW oW3;
            ArrayList<oW> arrayList2;
            block54: {
                block48: {
                    block51: {
                        qv_ qv_3;
                        String string2;
                        oW oW4;
                        oW oW5;
                        ArrayList<oW> arrayList3;
                        long l;
                        block52: {
                            block47: {
                                block49: {
                                    double d;
                                    qv_ qv_4;
                                    block46: {
                                        qv_ qv_5;
                                        String string3;
                                        oW oW6;
                                        oW oW7;
                                        ArrayList<oW> arrayList4;
                                        block50: {
                                            block45: {
                                                Object object;
                                                block44: {
                                                    long l10;
                                                    long l11 = l10 = cb ^ 0x3BE5B9E7AA6L;
                                                    long l12 = l11 ^ 0x1D00F42B5052L;
                                                    l = l11 ^ 0x64EBA7884D36L;
                                                    arrayList = new ArrayList<oW>();
                                                    String string4 = oO.b();
                                                    if (this.N.a().booleanValue() && (object = kY.l.getConnection().getPlayerInfo(player.getUUID())) != null) {
                                                        arrayList.add(new oX((PlayerInfo)object));
                                                    }
                                                    object = this.S.a() != false ? this.T.a(new Object[0]) : nM.x.J.a(new Object[0]);
                                                    try {
                                                        if (!this.S.a().booleanValue()) break block44;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    Object[] objectArray = new Object[2];
                                                    objectArray[1] = l12;
                                                    objectArray[0] = player;
                                                    CallSite callSite = StringDecryptor.a("r", (Object)objectArray, (long)8940917528341481649L, (long)l10);
                                                    if (callSite != false) {
                                                        object = this.U.a(new Object[0]);
                                                    }
                                                }
                                                arrayList.add(new oW(player.getScoreboardName(), (qv_)object));
                                                arrayList.add(new oW("- [", this.S.a() != false ? this.X.a(new Object[0]) : nM.x.L.a(new Object[0])));
                                                arrayList.add(new oW(String.format("%.1f", Float.valueOf(kY.l.player.distanceTo(player))), this.S.a() != false ? this.V.a(new Object[0]) : nM.x.K.a(new Object[0])));
                                                if (!this.O.a().booleanValue()) break block49;
                                                try {
                                                    oW oW8;
                                                    arrayList4 = arrayList;
                                                    oW7 = oW8;
                                                    oW6 = oW8;
                                                    string3 = "|";
                                                    if (!this.S.a().booleanValue()) break block45;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                qv_5 = this.X.a(new Object[0]);
                                                break block50;
                                            }
                                            qv_5 = nM.x.L.a(new Object[0]);
                                        }
                                        oW7(string3, qv_5);
                                        arrayList4.add(oW6);
                                        qv_4 = this.S.a() != false ? this.V.a(new Object[0]) : nM.x.K.a(new Object[0]);
                                        d = player.getHealth() + player.getAbsorptionAmount();
                                        try {
                                            if (!this.P.a().booleanValue()) break block46;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        double d9 = d - 5.0;
                                        double d10 = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                                        qv_4 = d10 < 0 ? this.ab : (d < 20.0 ? this.ac : this.ad);
                                    }
                                    arrayList.add(new oW(String.format("%.1f", d), qv_4));
                                    arrayList.add(new oW("hp", this.S.a() != false ? this.W.a(new Object[0]) : nM.x.K.a(new Object[0])));
                                }
                                if (!this.Q.a().booleanValue()) break block51;
                                try {
                                    oW oW9;
                                    arrayList3 = arrayList;
                                    oW5 = oW9;
                                    oW4 = oW9;
                                    string2 = "|";
                                    if (!this.S.a().booleanValue()) break block47;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                qv_3 = this.X.a(new Object[0]);
                                break block52;
                            }
                            qv_3 = nM.x.L.a(new Object[0]);
                        }
                        oW5(string2, qv_3);
                        arrayList3.add(oW4);
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l;
                        objectArray[0] = player;
                        arrayList.add(new oW(Integer.toString(s9.b(objectArray)), this.S.a() != false ? this.V.a(new Object[0]) : nM.x.K.a(new Object[0])));
                        arrayList.add(new oW("ms", this.S.a() != false ? this.W.a(new Object[0]) : nM.x.K.a(new Object[0])));
                    }
                    if (!this.R.a().booleanValue() || !uW.b.containsKey(player.getScoreboardName())) break block53;
                    try {
                        oW oW10;
                        arrayList2 = arrayList;
                        oW3 = oW10;
                        oW2 = oW10;
                        string = "|";
                        if (!this.S.a().booleanValue()) break block48;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    qv_2 = this.X.a(new Object[0]);
                    break block54;
                }
                qv_2 = nM.x.L.a(new Object[0]);
            }
            oW3(string, qv_2);
            arrayList2.add(oW2);
            arrayList.add(new oW("-" + String.valueOf(uW.b.get(player.getScoreboardName())), this.S.a() != false ? this.V.a(new Object[0]) : nM.x.K.a(new Object[0])));
            arrayList.add(new oW("pops", this.S.a() != false ? this.W.a(new Object[0]) : nM.x.K.a(new Object[0])));
        }
        arrayList.add(new oW("]", this.S.a() != false ? this.X.a(new Object[0]) : nM.x.L.a(new Object[0])));
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double p(Object[] objectArray) {
        Boolean bl;
        q6 q62;
        long l;
        long l10;
        long l11;
        List list;
        block8: {
            block7: {
                list = (List)objectArray[0];
                l11 = (Long)objectArray[1];
                long l12 = l11 = cb ^ l11;
                long l13 = l12 ^ 0x60C235F135A7L;
                l10 = l12 ^ 0x63F2CE3834E1L;
                l = l12 ^ 0x226D4B7F8EE2L;
                CallSite callSite = StringDecryptor.a("r", (long)8540366479775493248L, (long)l11);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l13;
                q62 = q6.a(objectArray2);
                try {
                    if (!this.S.a().booleanValue()) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.Y.a();
                break block8;
            }
            bl = nM.x.M.a();
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = (boolean)bl;
        objectArray3[1] = " ";
        objectArray3[0] = l;
        double d = -q62.e(objectArray3);
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            oW oW2 = (oW)iterator.next();
            if (l11 < 0L) continue;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l10;
            d += StringDecryptor.a("\u00fd", (Object)oW2, (Object)objectArray4, (long)8556360108033184233L, (long)l11);
        }
        return d;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void a(Object[] var1_1) {
        Object v0 = null;
        Object[] v2 = new Object[0];
        long var2_2 = 0L;
        Object var4_3 = null;
        long var5_4 = 0L;
        Object var7_5 = null;
        Object var8_6 = null;
        block5: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (GuiGraphicsExtractor)var1_1[1];
            var5_4 = var2_2 ^ 7334348244462L;
            var7_5 = StringDecryptor.a("r", (long)8469037135489789837L, (long)var2_2);
            v0 = this.N.a();
            if (var7_5 != null) {
                if (v0) break block5;
            }
            // pseudo: GOTO lbl19
            return;
        }
        block2: while (true) {
            v0 = this.ag.isEmpty();
lbl19:
            // 2 sources

            if (v0) { /* pseudo: GOTO lbl28 */ }
            { // pseudo: do
                var8_6 = (oX)this.ag.poll();
                v2 = new Object[2];
                v2[1] = var5_4;
                v2[0] = var4_3;
                StringDecryptor.a("\u00fd", (Object)var8_6, (Object)v2, (long)8521812942346646742L, (long)var2_2);
                if (var7_5 != null) continue block2;
// label lbl28
                // 2 sources
            }
            break;
        }
    }

    static {
        cb = 5882573423127L;
        mb = new HashMap(13);
        aa = new kY();
    }

    private static String c(byte[] byArray) {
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

