/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.option.ModeOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.hS;
import dev.boze.client.hU;
import dev.boze.client.jS;
import dev.boze.client.nL;
import dev.boze.client.q6;
import dev.boze.client.qj_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class hX
extends hU
implements MinecraftAccess {
    private final ModeOption m;
    public boolean n = false;
    private static final Map q = new HashMap(13);

    public hX(ModeOption modeOption, hS hS2, double d, double d9, double d10, double d11) {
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
        Object v20 = null;
        Object v23 = null;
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
        block53: {
            block47: {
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
                block52: {
                    block46: {
                        block49: {
                            double d18;
                            double d19;
                            double d20;
                            double d21;
                            double d22;
                            long l14;
                            block51: {
                                block45: {
                                    double d23;
                                    double d24;
                                    double d25;
                                    block50: {
                                        block44: {
                                            double d26;
                                            block42: {
                                                double d27;
                                                double d28;
                                                long l15;
                                                block48: {
                                                    block43: {
                                                        l12 = (Long)objectArray[0];
                                                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                        int n10 = (Integer)objectArray[2];
                                                        int n11 = (Integer)objectArray[3];
                                                        float f = ((Float)objectArray[4]).floatValue();
                                                        long l16 = l12;
                                                        l11 = l16 ^ 0x78A65755D918L;
                                                        l14 = l16 ^ 0x673732B58DD8L;
                                                        long l17 = l16 ^ 0x7AA03220802L;
                                                        l13 = l16 ^ 0x2E058EC17720L;
                                                        long l18 = l16 ^ 0x357FA65B455L;
                                                        l10 = l16 ^ 0x28D5457A569FL;
                                                        l = l16 ^ 0x67DB84E8A30EL;
                                                        long l19 = l16 ^ 0L;
                                                        l15 = l16 ^ 0x4D0181A88C0DL;
                                                        Object[] objectArray2 = new Object[1];
                                                        objectArray2[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l12);
                                                        this.g = hX.a(objectArray2);
                                                        CallSite callSite = StringDecryptor.a("r", (long)1645763996055601478L, (long)l12);
                                                        Object[] objectArray3 = new Object[5];
                                                        objectArray3[4] = Float.valueOf(f);
                                                        objectArray3[3] = n11;
                                                        objectArray3[2] = n10;
                                                        objectArray3[1] = guiGraphicsExtractor;
                                                        objectArray3[0] = l19;
                                                        super.a(objectArray3);
                                                        bl = this.g < 18.0;
                                                        this.j = StringDecryptor.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l12);
                                                        Object[] objectArray4 = new Object[6];
                                                        objectArray4[5] = this.j;
                                                        objectArray4[4] = this.g;
                                                        objectArray4[3] = this.f;
                                                        objectArray4[2] = this.e;
                                                        objectArray4[1] = l17;
                                                        objectArray4[0] = this.d;
                                                        qj_.g(objectArray4);
                                                        Object[] objectArray5 = new Object[1];
                                                        objectArray5[0] = l10;
                                                        Object[] objectArray6 = new Object[1];
                                                        objectArray6[0] = l10;
                                                        Object[] objectArray7 = new Object[1];
                                                        objectArray7[0] = l11;
                                                        Object[] objectArray8 = new Object[5];
                                                        objectArray8[4] = l;
                                                        objectArray8[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
                                                        objectArray8[2] = this.e + this.g * (bl ? 0.5 : 0.25) - q6.a(objectArray6).h(objectArray7) / 2.0;
                                                        objectArray8[1] = this.d + 6.0 * a;
                                                        objectArray8[0] = this.b;
                                                        q6.a(objectArray5).j(objectArray8);
                                                        d26 = 0.0;
                                                        Object[] objectArray9 = new Object[2];
                                                        objectArray9[1] = this.m;
                                                        objectArray9[0] = l18;
                                                        try {
                                                            if (!jS.a(objectArray9)) break block42;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        d28 = this.g;
                                                        if (!bl) break block43;
                                                        d27 = 9.0;
                                                        break block48;
                                                    }
                                                    d27 = 18.0;
                                                }
                                                double d29 = d28 / d27;
                                                double d30 = this.d + this.f - a * 6.0 - d29;
                                                if (this.n) {
                                                    Object[] objectArray10 = new Object[8];
                                                    objectArray10[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
                                                    objectArray10[6] = l14;
                                                    objectArray10[5] = d29 / 2.0;
                                                    objectArray10[4] = 15;
                                                    objectArray10[3] = d29 * 5.0;
                                                    objectArray10[2] = d29;
                                                    objectArray10[1] = this.e + d29 * 2.0;
                                                    objectArray10[0] = d30;
                                                    qj_.n(objectArray10);
                                                } else {
                                                    Object[] objectArray11 = new Object[5];
                                                    objectArray11[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
                                                    objectArray11[3] = d29;
                                                    objectArray11[2] = this.e + d29 * 2.0;
                                                    objectArray11[1] = d30;
                                                    objectArray11[0] = l15;
                                                    qj_.p(objectArray11);
                                                    Object[] objectArray12 = new Object[5];
                                                    objectArray12[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
                                                    objectArray12[3] = d29;
                                                    objectArray12[2] = this.e + d29 * 4.0;
                                                    objectArray12[1] = d30;
                                                    objectArray12[0] = l15;
                                                    qj_.p(objectArray12);
                                                    Object[] objectArray13 = new Object[5];
                                                    objectArray13[4] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
                                                    objectArray13[3] = d29;
                                                    objectArray13[2] = this.e + d29 * 6.0;
                                                    objectArray13[1] = d30;
                                                    objectArray13[0] = l15;
                                                    qj_.p(objectArray13);
                                                }
                                                d26 = a * 6.0 + d29 / 2.0;
                                            }
                                            n = 6;
                                            if (bl) {
                                                Object[] objectArray14 = new Object[1];
                                                objectArray14[0] = l10;
                                                Object[] objectArray15 = new Object[2];
                                                objectArray15[1] = this.b;
                                                objectArray15[0] = l13;
                                                v20 = this.d + 6.0 * a + q6.a(objectArray14).f(objectArray15);
                                            } else {
                                                v20 = d17 = this.d;
                                            }
                                            if (bl) {
                                                Object[] objectArray16 = new Object[1];
                                                objectArray16[0] = l10;
                                                Object[] objectArray17 = new Object[2];
                                                objectArray17[1] = this.b;
                                                objectArray17[0] = l13;
                                                v23 = this.f - (6.0 * a + q6.a(objectArray16).f(objectArray17) + d26);
                                            } else {
                                                v23 = d16 = this.f;
                                            }
                                            if (!nL.x.a1.a().booleanValue()) break block49;
                                            try {
                                                d22 = d17 + 6.0 * a;
                                                d25 = this.e;
                                                d24 = this.g;
                                                if (!bl) break block44;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            d23 = 0.0;
                                            break block50;
                                        }
                                        d23 = 0.5;
                                    }
                                    d21 = d25 + d24 * d23 + a;
                                    try {
                                        d20 = d16 - 12.0 * a;
                                        d19 = this.g;
                                        if (!bl) break block45;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    d18 = 1.0;
                                    break block51;
                                }
                                d18 = 0.5;
                            }
                            Object[] objectArray18 = new Object[8];
                            objectArray18[7] = StringDecryptor.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)l12);
                            objectArray18[6] = l14;
                            objectArray18[5] = a * 4.0;
                            objectArray18[4] = 15;
                            objectArray18[3] = d19 * d18 - a * 2.0;
                            objectArray18[2] = d20;
                            objectArray18[1] = d21;
                            objectArray18[0] = d22;
                            qj_.n(objectArray18);
                            n = 10;
                        }
                        Object[] objectArray19 = new Object[1];
                        objectArray19[0] = l10;
                        Object[] objectArray20 = new Object[1];
                        objectArray20[0] = l10;
                        Object[] objectArray21 = new Object[1];
                        objectArray21[0] = l11;
                        try {
                            Object[] objectArray22 = new Object[5];
                            objectArray22[4] = l;
                            objectArray22[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l12);
                            objectArray22[2] = this.e + this.g * (bl ? 0.5 : 0.75) - q6.a(objectArray20).h(objectArray21) / 2.0;
                            objectArray22[1] = d17 + (double)n * a;
                            objectArray22[0] = "<";
                            q6.a(objectArray19).j(objectArray22);
                            Object[] objectArray23 = new Object[1];
                            objectArray23[0] = l10;
                            q63 = q6.a(objectArray23);
                            string2 = this.m.getModeName();
                            Object[] objectArray24 = new Object[1];
                            objectArray24[0] = l10;
                            Object[] objectArray25 = new Object[2];
                            objectArray25[1] = this.m.getModeName();
                            objectArray25[0] = l13;
                            d15 = d17 + d16 * 0.5 - q6.a(objectArray24).f(objectArray25) * 0.5;
                            d14 = this.e;
                            d13 = this.g;
                            if (!bl) break block46;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        d12 = 0.5;
                        break block52;
                    }
                    d12 = 0.75;
                }
                Object[] objectArray26 = new Object[1];
                objectArray26[0] = l10;
                Object[] objectArray27 = new Object[1];
                objectArray27[0] = l11;
                try {
                    Object[] objectArray28 = new Object[5];
                    objectArray28[4] = l;
                    objectArray28[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l12);
                    objectArray28[2] = d14 + d13 * d12 - q6.a(objectArray26).h(objectArray27) / 2.0;
                    objectArray28[1] = d15;
                    objectArray28[0] = string2;
                    q63.j(objectArray28);
                    Object[] objectArray29 = new Object[1];
                    objectArray29[0] = l10;
                    q62 = q6.a(objectArray29);
                    string = ">";
                    Object[] objectArray30 = new Object[1];
                    objectArray30[0] = l10;
                    Object[] objectArray31 = new Object[2];
                    objectArray31[1] = ">";
                    objectArray31[0] = l13;
                    d11 = d17 + d16 - (double)n * a - q6.a(objectArray30).f(objectArray31);
                    d10 = this.e;
                    d9 = this.g;
                    if (!bl) break block47;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d = 0.5;
                break block53;
            }
            d = 0.75;
        }
        Object[] objectArray32 = new Object[1];
        objectArray32[0] = l10;
        Object[] objectArray33 = new Object[1];
        objectArray33[0] = l11;
        Object[] objectArray34 = new Object[5];
        objectArray34[4] = l;
        objectArray34[3] = StringDecryptor.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l12);
        objectArray34[2] = d10 + d9 * d - q6.a(objectArray32).h(objectArray33) / 2.0;
        objectArray34[1] = d11;
        objectArray34[0] = string;
        q62.j(objectArray34);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}

