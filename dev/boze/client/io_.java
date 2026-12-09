/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.h9;
import dev.boze.client.hS;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class io_
extends h9
implements MinecraftAccess {
    private final ModeOption m;
    private static final long n = 73243672523880L;
    private static final Map q = new HashMap(13);

    public io_(ModeOption modeOption, hS hS2, double d, double d9, double d10, double d11) {
        super(modeOption, hS2, d, d9, d10, d11);
        this.m = modeOption;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        Object v25 = null;
        Object v28 = null;
        block50: {
            double d;
            double d9;
            double d10;
            double d11;
            String string;
            q6 q62;
            long l;
            long l10;
            long l11;
            long l12;
            block62: {
                block56: {
                    double d12;
                    double d13;
                    double d14;
                    double d15;
                    String string2;
                    q6 q63;
                    double d16;
                    double d17;
                    int n;
                    boolean bl;
                    long l13;
                    block61: {
                        block55: {
                            block58: {
                                double d18;
                                double d19;
                                double d20;
                                double d21;
                                double d22;
                                long l14;
                                block60: {
                                    block54: {
                                        double d23;
                                        double d24;
                                        double d25;
                                        block59: {
                                            block53: {
                                                double d26;
                                                block51: {
                                                    double d27;
                                                    double d28;
                                                    long l15;
                                                    block57: {
                                                        block52: {
                                                            l12 = (Long)objectArray[0];
                                                            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                            int n10 = (Integer)objectArray[2];
                                                            int n11 = (Integer)objectArray[3];
                                                            float f = ((Float)objectArray[4]).floatValue();
                                                            long l16 = l12;
                                                            l11 = l16 ^ 0x78A65755D918L;
                                                            long l17 = l16 ^ 0L;
                                                            l14 = l16 ^ 0x673732B58DD8L;
                                                            long l18 = l16 ^ 0x7AA03220802L;
                                                            l13 = l16 ^ 0x2E058EC17720L;
                                                            long l19 = l16 ^ 0x219F37E434ACL;
                                                            long l20 = l16 ^ 0x392460875469L;
                                                            l10 = l16 ^ 0x28D5457A569FL;
                                                            l = l16 ^ 0x67DB84E8A30EL;
                                                            l15 = l16 ^ 0x4D0181A88C0DL;
                                                            CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l12);
                                                            try {
                                                                Object[] objectArray2 = new Object[1];
                                                                objectArray2[0] = l20;
                                                                if (!this.m.d(objectArray2)) break block50;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            Object[] objectArray3 = new Object[1];
                                                            objectArray3[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l12);
                                                            this.g = io_.a(objectArray3);
                                                            Object[] objectArray4 = new Object[5];
                                                            objectArray4[4] = Float.valueOf(f);
                                                            objectArray4[3] = n11;
                                                            objectArray4[2] = n10;
                                                            objectArray4[1] = guiGraphicsExtractor;
                                                            objectArray4[0] = l17;
                                                            super.a(objectArray4);
                                                            double d29 = this.g - 22.0 * a;
                                                            double d30 = d29 == 0.0 ? 0 : (d29 < 0.0 ? -1 : 1);
                                                            bl = d30 <= 0;
                                                            this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l12);
                                                            Object[] objectArray5 = new Object[6];
                                                            objectArray5[5] = this.j;
                                                            objectArray5[4] = this.g;
                                                            objectArray5[3] = this.f;
                                                            objectArray5[2] = this.e;
                                                            objectArray5[1] = l18;
                                                            objectArray5[0] = this.d;
                                                            qj_.g(objectArray5);
                                                            Object[] objectArray6 = new Object[1];
                                                            objectArray6[0] = l10;
                                                            Object[] objectArray7 = new Object[1];
                                                            objectArray7[0] = l10;
                                                            Object[] objectArray8 = new Object[1];
                                                            objectArray8[0] = l11;
                                                            Object[] objectArray9 = new Object[5];
                                                            objectArray9[4] = l;
                                                            objectArray9[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
                                                            objectArray9[2] = this.e + this.g * (bl ? 0.5 : 0.25) - q6.a(objectArray7).h(objectArray8) / 2.0;
                                                            objectArray9[1] = this.d + 6.0 * a;
                                                            objectArray9[0] = this.b;
                                                            q6.a(objectArray6).j(objectArray9);
                                                            d26 = 0.0;
                                                            Object[] objectArray10 = new Object[1];
                                                            objectArray10[0] = l19;
                                                            try {
                                                                if (!this.m.b(objectArray10)) break block51;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            d28 = this.g;
                                                            if (!bl) break block52;
                                                            d27 = 9.0;
                                                            break block57;
                                                        }
                                                        d27 = 18.0;
                                                    }
                                                    double d31 = d28 / d27;
                                                    double d32 = this.d + this.f - a * 6.0 - d31;
                                                    if (this.m.c(new Object[0])) {
                                                        Object[] objectArray11 = new Object[8];
                                                        objectArray11[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
                                                        objectArray11[6] = l14;
                                                        objectArray11[5] = d31 / 2.0;
                                                        objectArray11[4] = 15;
                                                        objectArray11[3] = d31 * 5.0;
                                                        objectArray11[2] = d31;
                                                        objectArray11[1] = this.e + d31 * 2.0;
                                                        objectArray11[0] = d32;
                                                        qj_.n(objectArray11);
                                                    } else {
                                                        Object[] objectArray12 = new Object[5];
                                                        objectArray12[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
                                                        objectArray12[3] = d31;
                                                        objectArray12[2] = this.e + d31 * 2.0;
                                                        objectArray12[1] = d32;
                                                        objectArray12[0] = l15;
                                                        qj_.p(objectArray12);
                                                        Object[] objectArray13 = new Object[5];
                                                        objectArray13[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
                                                        objectArray13[3] = d31;
                                                        objectArray13[2] = this.e + d31 * 4.0;
                                                        objectArray13[1] = d32;
                                                        objectArray13[0] = l15;
                                                        qj_.p(objectArray13);
                                                        Object[] objectArray14 = new Object[5];
                                                        objectArray14[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
                                                        objectArray14[3] = d31;
                                                        objectArray14[2] = this.e + d31 * 6.0;
                                                        objectArray14[1] = d32;
                                                        objectArray14[0] = l15;
                                                        qj_.p(objectArray14);
                                                    }
                                                    d26 = a * 6.0 + d31 / 2.0;
                                                }
                                                n = 6;
                                                if (bl) {
                                                    Object[] objectArray15 = new Object[1];
                                                    objectArray15[0] = l10;
                                                    Object[] objectArray16 = new Object[2];
                                                    objectArray16[1] = this.b;
                                                    objectArray16[0] = l13;
                                                    v25 = this.d + 6.0 * a + q6.a(objectArray15).f(objectArray16);
                                                } else {
                                                    v25 = d17 = this.d;
                                                }
                                                if (bl) {
                                                    Object[] objectArray17 = new Object[1];
                                                    objectArray17[0] = l10;
                                                    Object[] objectArray18 = new Object[2];
                                                    objectArray18[1] = this.b;
                                                    objectArray18[0] = l13;
                                                    v28 = this.f - (6.0 * a + q6.a(objectArray17).f(objectArray18) + d26);
                                                } else {
                                                    v28 = d16 = this.f;
                                                }
                                                if (StringDecryptor.a("r", (Object)new Object[0], (long)1480222299775705355L, (long)l12) == false) break block58;
                                                try {
                                                    d22 = d17 + 6.0 * a;
                                                    d25 = this.e;
                                                    d24 = this.g;
                                                    if (!bl) break block53;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                d23 = 0.0;
                                                break block59;
                                            }
                                            d23 = 0.5;
                                        }
                                        d21 = d25 + d24 * d23 + a;
                                        try {
                                            d20 = d16 - 12.0 * a;
                                            d19 = this.g;
                                            if (!bl) break block54;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        d18 = 1.0;
                                        break block60;
                                    }
                                    d18 = 0.5;
                                }
                                Object[] objectArray19 = new Object[8];
                                objectArray19[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)l12);
                                objectArray19[6] = l14;
                                objectArray19[5] = a * 4.0;
                                objectArray19[4] = 15;
                                objectArray19[3] = d19 * d18 - a * 2.0;
                                objectArray19[2] = d20;
                                objectArray19[1] = d21;
                                objectArray19[0] = d22;
                                qj_.n(objectArray19);
                                n = 10;
                            }
                            Object[] objectArray20 = new Object[1];
                            objectArray20[0] = l10;
                            Object[] objectArray21 = new Object[1];
                            objectArray21[0] = l10;
                            Object[] objectArray22 = new Object[1];
                            objectArray22[0] = l11;
                            try {
                                Object[] objectArray23 = new Object[5];
                                objectArray23[4] = l;
                                objectArray23[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l12);
                                objectArray23[2] = this.e + this.g * (bl ? 0.5 : 0.75) - q6.a(objectArray21).h(objectArray22) / 2.0;
                                objectArray23[1] = d17 + (double)n * a;
                                objectArray23[0] = "<";
                                q6.a(objectArray20).j(objectArray23);
                                Object[] objectArray24 = new Object[1];
                                objectArray24[0] = l10;
                                q63 = q6.a(objectArray24);
                                string2 = this.m.a().name();
                                Object[] objectArray25 = new Object[1];
                                objectArray25[0] = l10;
                                Object[] objectArray26 = new Object[2];
                                objectArray26[1] = this.m.a().name();
                                objectArray26[0] = l13;
                                d15 = d17 + d16 * 0.5 - q6.a(objectArray25).f(objectArray26) * 0.5;
                                d14 = this.e;
                                d13 = this.g;
                                if (!bl) break block55;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            d12 = 0.5;
                            break block61;
                        }
                        d12 = 0.75;
                    }
                    Object[] objectArray27 = new Object[1];
                    objectArray27[0] = l10;
                    Object[] objectArray28 = new Object[1];
                    objectArray28[0] = l11;
                    try {
                        Object[] objectArray29 = new Object[5];
                        objectArray29[4] = l;
                        objectArray29[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
                        objectArray29[2] = d14 + d13 * d12 - q6.a(objectArray27).h(objectArray28) / 2.0;
                        objectArray29[1] = d15;
                        objectArray29[0] = string2;
                        q63.j(objectArray29);
                        Object[] objectArray30 = new Object[1];
                        objectArray30[0] = l10;
                        q62 = q6.a(objectArray30);
                        string = ">";
                        Object[] objectArray31 = new Object[1];
                        objectArray31[0] = l10;
                        Object[] objectArray32 = new Object[2];
                        objectArray32[1] = ">";
                        objectArray32[0] = l13;
                        d11 = d17 + d16 - (double)n * a - q6.a(objectArray31).f(objectArray32);
                        d10 = this.e;
                        d9 = this.g;
                        if (!bl) break block56;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    d = 0.5;
                    break block62;
                }
                d = 0.75;
            }
            Object[] objectArray33 = new Object[1];
            objectArray33[0] = l10;
            Object[] objectArray34 = new Object[1];
            objectArray34[0] = l11;
            Object[] objectArray35 = new Object[5];
            objectArray35[4] = l;
            objectArray35[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l12);
            objectArray35[2] = d10 + d9 * d - q6.a(objectArray33).h(objectArray34) / 2.0;
            objectArray35[1] = d11;
            objectArray35[0] = string;
            q62.j(objectArray35);
            return;
        }
        this.g = 0.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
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
    private boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        l = io_.n ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-5495050832858307539L, (long)l);
        int n10 = n;
        if (callSite != null) {
            try {
                if (n10 > ((Enum[])this.m.a().getClass().getEnumConstants()).length - 1) return 0 != 0;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n10 = n;
        }
        if (callSite == null) return n10 != 0;
        if (n10 < 0) return 0 != 0;
        return 1 != 0;
    }
}

