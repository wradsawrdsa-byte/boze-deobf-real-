/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rX;
import dev.boze.client.rt_;
import dev.boze.client.uQ;
import java.lang.invoke.CallSite;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.meteordev.starscript.Script;

public class k0
extends kf_ {
    public static final k0 K;
    private final BooleanOption L;
    public final rX M;
    private String N;
    private Script O;
    private String P;
    private Script Q;
    public final BooleanOption R;
    public final rt_ S;
    public final rt_ T;
    public final BooleanOption U;
    private static final long V;
    private static final Map Y;

    public k0() {
        long l;
        long l10 = l = V ^ 0x63968C26FE70L;
        long l11 = l10 ^ 0x6A016BC45434L;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x5281C55EC376L;
        long l13 = l10 ^ 0x124B75734055L;
        super((short)n, n10, n11, "Welcomer", "Greets you", 20.0, 20.0);
        this.L = new BooleanOption("CustomText", false, "Use custom text for greeting\nUse .welcomer text <text> to set custom text\nPut {name} as placeholder for your name\nExample: .welcomer text Hello, {name}!\n");
        this.M = new rX("Text", "Hello, {name}", "Custom text for greeting");
        this.R = new BooleanOption("Custom", false, "Use custom theme settings");
        this.S = new rt_(l12, "Text", qx_.j, "Text color", (Option)this.R);
        this.T = new rt_(l12, "Name", qx_.a, "Name color", (Option)this.R);
        this.U = new BooleanOption("Shadow", false, l13, "Text shadow", (Option)this.R);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        Boolean bl;
        qv_ qv_2;
        CallSite callSite;
        k0 k02;
        long l;
        long l10;
        block51: {
            block45: {
                block50: {
                    block44: {
                        k0 k03;
                        CallSite callSite2;
                        long l11;
                        block39: {
                            Boolean bl2;
                            qv_ qv_3;
                            qv_ qv_4;
                            qv_ qv_5;
                            CallSite callSite3;
                            CallSite callSite4;
                            CallSite callSite5;
                            int n;
                            int n10;
                            int n11;
                            block49: {
                                block43: {
                                    block48: {
                                        block42: {
                                            block47: {
                                                block41: {
                                                    block46: {
                                                        block40: {
                                                            l10 = (Long)objectArray[0];
                                                            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                            long l12 = l10;
                                                            l11 = l12 ^ 0x3C73F8AB3FABL;
                                                            long l13 = l12 ^ 0x736AFFDD7FD5L;
                                                            long l14 = l12 ^ 0xF6940179D3BL;
                                                            long l15 = l12 ^ 0x3F57F6CACF2L;
                                                            n11 = (int)(l15 >>> 32);
                                                            n10 = (int)(l15 << 32 >>> 48);
                                                            n = (int)(l15 << 48 >>> 48);
                                                            l = l12 ^ 0x448D1EED2533L;
                                                            long l16 = l12 ^ 0x4ABA3ECD5808L;
                                                            Object[] objectArray2 = new Object[1];
                                                            objectArray2[0] = l14;
                                                            callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8951971031659891546L, (long)l10);
                                                            CallSite callSite6 = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l10);
                                                            try {
                                                                if (!((String)((Object)callSite2)).contains("<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.b>")) break block39;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            String string = ((String)((Object)callSite2)).substring(0, ((String)((Object)callSite2)).indexOf("<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.b>"));
                                                            Object[] objectArray3 = new Object[2];
                                                            objectArray3[1] = l16;
                                                            objectArray3[0] = StringDecryptor.a("\u00fd", (Object)k0.l.player.getName(), (long)-9023529591125735438L, (long)l10);
                                                            callSite5 = StringDecryptor.a("r", (Object)objectArray3, (long)-9079805359289060194L, (long)l10);
                                                            String string2 = ((String)((Object)callSite2)).substring(((String)((Object)callSite2)).indexOf("<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.b>") + 0);
                                                            Object[] objectArray4 = new Object[2];
                                                            objectArray4[1] = l11;
                                                            objectArray4[0] = string;
                                                            callSite4 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-8950173745981463062L, (long)l10);
                                                            Object[] objectArray5 = new Object[2];
                                                            objectArray5[1] = l13;
                                                            objectArray5[0] = string2;
                                                            callSite3 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-9047693782265505082L, (long)l10);
                                                            try {
                                                                if (!this.R.a().booleanValue()) break block40;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw matchException;
                                                            }
                                                            qv_5 = this.S.a(new Object[0]);
                                                            break block46;
                                                        }
                                                        qv_5 = nM.x.J.a(new Object[0]);
                                                    }
                                                    try {
                                                        if (!this.R.a().booleanValue()) break block41;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    qv_4 = this.T.a(new Object[0]);
                                                    break block47;
                                                }
                                                qv_4 = nM.x.K.a(new Object[0]);
                                            }
                                            try {
                                                if (!this.R.a().booleanValue()) break block42;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            qv_3 = this.S.a(new Object[0]);
                                            break block48;
                                        }
                                        qv_3 = nM.x.J.a(new Object[0]);
                                    }
                                    try {
                                        if (!this.R.a().booleanValue()) break block43;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    bl2 = this.U.a();
                                    break block49;
                                }
                                bl2 = nM.x.M.a();
                            }
                            boolean bl3 = bl2;
                            qv_ qv_6 = qv_3;
                            qv_ qv_7 = qv_4;
                            qv_ qv_8 = qv_5;
                            CallSite callSite7 = callSite3;
                            CallSite callSite8 = callSite5;
                            CallSite callSite9 = callSite4;
                            Object[] objectArray6 = new Object[10];
                            objectArray6[9] = bl3;
                            objectArray6[8] = qv_6;
                            objectArray6[7] = qv_7;
                            objectArray6[6] = (int)((short)n);
                            objectArray6[5] = (int)((short)n10);
                            objectArray6[4] = qv_8;
                            objectArray6[3] = callSite7;
                            objectArray6[2] = callSite8;
                            objectArray6[1] = callSite9;
                            objectArray6[0] = n11;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-9180883616617078948L, (long)l10);
                            if (l10 > 0L) {
                                return;
                            }
                        }
                        try {
                            k02 = this;
                            Object[] objectArray7 = new Object[2];
                            objectArray7[1] = l11;
                            objectArray7[0] = callSite2;
                            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-8950173745981463062L, (long)l10);
                            k03 = this;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!k03.R.a().booleanValue()) break block44;
                        qv_2 = this.S.a(new Object[0]);
                        break block50;
                    }
                    qv_2 = nM.x.J.a(new Object[0]);
                }
                try {
                    if (!this.R.a().booleanValue()) break block45;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.U.a();
                break block51;
            }
            bl = nM.x.M.a();
        }
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = (boolean)bl;
        objectArray8[2] = qv_2;
        objectArray8[1] = l;
        objectArray8[0] = callSite;
        StringDecryptor.a("\u00fd", (Object)k02, (Object)objectArray8, (long)-8981879986437162900L, (long)l10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Object[] objectArray) {
        String string;
        long l;
        long l10;
        String string2;
        block23: {
            String string3;
            block22: {
                string2 = (String)objectArray[0];
                long l11 = (Long)objectArray[1];
                long l12 = l11 = V ^ l11;
                l10 = l12 ^ 0x5240BC9C8B41L;
                l = l12 ^ 0x5DEBE28EB195L;
                CallSite callSite = StringDecryptor.a("r", (long)1779237294522008244L, (long)l11);
                string3 = string2;
                if (callSite == null) return string3;
                try {
                    if (string3.isEmpty()) break block22;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                int n = string2.indexOf(123);
                if (n >= 0) break block23;
            }
            string3 = string2;
            return string3;
        }
        if (!string2.equals(this.N)) {
            this.N = string2;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = string2;
            objectArray2[0] = l10;
            this.O = uQ.a(objectArray2);
        }
        try {
            if (this.O == null) {
                return string2;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = this.O;
        String string4 = uQ.i(objectArray3);
        if (string4 == null) {
            string = string2;
            return string;
        }
        string = string4;
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String c(Object[] objectArray) {
        String string;
        long l;
        long l10;
        String string2;
        block23: {
            String string3;
            block22: {
                string2 = (String)objectArray[0];
                long l11 = (Long)objectArray[1];
                long l12 = l11 = V ^ l11;
                l10 = l12 ^ 0x1D59BBEACB3FL;
                l = l12 ^ 0x12F2E5F8F1EBL;
                CallSite callSite = StringDecryptor.a("r", (long)6399423744605602506L, (long)l11);
                string3 = string2;
                if (callSite == null) return string3;
                try {
                    if (string3.isEmpty()) break block22;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                int n = string2.indexOf(123);
                if (n >= 0) break block23;
            }
            string3 = string2;
            return string3;
        }
        if (!string2.equals(this.P)) {
            this.P = string2;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = string2;
            objectArray2[0] = l10;
            this.Q = uQ.a(objectArray2);
        }
        try {
            if (this.Q == null) {
                return string2;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = this.Q;
        String string4 = uQ.i(objectArray3);
        if (string4 == null) {
            string = string2;
            return string;
        }
        string = string4;
        return string;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String d(Object[] objectArray) {
        k0 k02;
        long l;
        long l10;
        block5: {
            block6: {
                l10 = (Long)objectArray[0];
                l = (l10 = V ^ l10) ^ 0x1F80E4C6D783L;
                CallSite callSite = StringDecryptor.a("r", (long)-5034692336129400796L, (long)l10);
                k02 = this;
                if (callSite == null) break block5;
                if (!k02.L.a().booleanValue()) break block6;
                return this.M.b(new Object[0]);
            }
            k02 = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return (String)((Object)StringDecryptor.a("\u00fd", (Object)k02, (Object)objectArray2, (long)-4905145938269927190L, (long)l10)) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.d>";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String e(Object[] objectArray) {
        int n;
        int n10;
        block33: {
            CallSite callSite;
            int n11;
            block32: {
                long l = (Long)objectArray[0];
                l = V ^ l;
                n11 = Calendar.getInstance().get(0);
                CallSite callSite2 = StringDecryptor.a("r", (long)-3937423562234965154L, (long)l);
                n10 = n11;
                n = 3;
                if (callSite2 != null) {
                    try {
                        if (n10 < n) {
                            return "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.e>";
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    n10 = n11;
                    n = 0;
                }
                callSite = callSite2;
                if (l > 0L) {
                    if (callSite != null) {
                        try {
                            if (n10 < n) {
                                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.e>";
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        n10 = n11;
                        n = 0;
                    }
                    callSite = callSite2;
                }
                if (l <= 0L) break block32;
                if (callSite != null) {
                    try {
                        if (n10 < n) {
                            return "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.e>";
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    n10 = n11;
                    n = 0;
                }
                if (l < 0L) break block33;
                callSite = callSite2;
            }
            if (callSite != null) {
                try {
                    if (n10 < n) {
                        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.e>";
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n10 = n11;
                n = 0;
            }
        }
        if (n10 >= n) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.e>";
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/k0.e>";
    }

    static {
        V = 75177125586169L;
        Y = new HashMap(13);
        K = new k0();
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

