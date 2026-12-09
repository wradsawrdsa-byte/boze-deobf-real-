/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ei_;
import dev.boze.client.gr_;
import dev.boze.client.rX;
import dev.boze.client.t__;
import dev.boze.client.uQ;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.discordipc.DiscordIPC;
import meteordevelopment.discordipc.RichPresence;
import meteordevelopment.orbit.EventHandler;
import org.meteordev.starscript.Script;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class k7
extends Module {
    public static final String x;
    public static k7 y;
    public final BooleanOption z;
    public final rX A;
    public final rX B;
    private RichPresence C;
    private String D;
    private Script E;
    private String F;
    private Script G;
    private String H;
    private String I;
    private int J;
    private static final long K;
    private static final Map N;

    public k7() {
        long l = K ^ 0x35F2A50BD0F7L;
        long l10 = l ^ 0x4349F71D3E3CL;
        super("DiscordPresence", "Boze Discord Presence", ModuleCategory.Client, l10);
        this.z = new BooleanOption("Custom", false, "Use custom details / state text.\nSet with .rpc details <text> and .rpc state <text>.\nText is formatted (e.g. {player.name}, {server.address}).\n");
        this.A = new rX("Details", x, "Custom details line", this.z::a);
        this.B = new rX("State", "https://boze.dev/", "Custom state line", this.z::a);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        long v6 = 0L;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        block27: {
            block28: {
                block31: {
                    block29: {
                        block24: {
                            block30: {
                                block25: {
                                    block26: {
                                        var2_2 = (Long)var1_1[0];
                                        v0 = var2_2;
                                        var4_3 = v0 ^ 42216146542024L;
                                        var6_4 = v0 ^ 67729309761020L;
                                        var8_5 = StringDecryptor.a("r", (long)-517559423617347467L, (long)var2_2);
                                        v1 /* !! */  = DiscordIPC.isConnected();
                                        if (var8_5 != false) break block29;
                                        try {
                                            if (v1 /* !! */ ) break block24;
                                        }
                                        catch (MatchException v2) {
                                            throw v2;
                                        }
                                        catch (MatchException v3) {
                                            throw v3;
                                        }
                                        v4 = ei_.b;
                                        if (var2_2 < 0L) break block25;
                                        if (v4 == 0) break block26;
                                        v6 = 0L;
                                        break block30;
                                    }
                                    v4 = 10960;
                                }
                                v6 = 0L;
                            }
                            // pseudo: v1 /* !! */  = DiscordIPC.start(v6, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onEnable$0(), ()V)());
                            if (var2_2 > 0L) {
                                try {
                                    if (v1 /* !! */ ) break block24;
                                }
                                catch (MatchException v7) {
                                    throw v7;
                                }
                                catch (MatchException v8) {
                                    throw v8;
                                }
                                v9 = new Object[2];
                                v9[1] = var6_4;
                                v9[0] = false;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v9, (long)-407551864203720644L, (long)var2_2);
                                return;
                            }
                            break block29;
                        }
                        if (var2_2 > 0L) {
                            this.C = new RichPresence();
                        }
                        v1 /* !! */  = ei_.b;
                    }
                    if (var2_2 < 0L) { /* pseudo: GOTO lbl59 */ }
                    if (!v1 /* !! */ ) break block31;
                    try {
                        this.C.setLargeImage("<UNRESOLVED_ZKM_STRING:dev/boze/client/k7.k>", "<UNRESOLVED_ZKM_STRING:dev/boze/client/k7.k>");
                        if (var2_2 <= 0L) break block27;
                        v1 /* !! */  = var8_5;
lbl59:
                        // 2 sources

                        if (!v1 /* !! */ ) break block28;
                    }
                    catch (MatchException v10) {
                        throw v10;
                    }
                    catch (MatchException v11) {
                        throw v11;
                    }
                }
                this.C.setLargeImage("<UNRESOLVED_ZKM_STRING:dev/boze/client/k7.k>", "<UNRESOLVED_ZKM_STRING:dev/boze/client/k7.k>");
            }
            this.C.setStart(Instant.now().getEpochSecond());
            this.H = null;
            this.I = null;
            this.J = 0;
            v12 = new Object[2];
            v12[1] = var4_3;
            v12[0] = true;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v12, (long)-479882252946734609L, (long)var2_2);
        }
    }

    @Override
    public void l() {
        DiscordIPC.stop();
        this.H = null;
        this.I = null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(gr_ gr_2) {
        boolean bl;
        k7 k72;
        long l;
        block12: {
            block13: {
                k7 k73;
                boolean bl2;
                block10: {
                    block11: {
                        long l10 = K ^ 0x2D7E05144452L;
                        l = l10 ^ 0x3BEF5DAA894BL;
                        bl2 = t__.b();
                        try {
                            k73 = this;
                            if (bl2) break block10;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException2) {
                                throw new RuntimeException(matchException2);
                            }
                        }
                        if (k73.C != null) break block11;
                        return;
                    }
                    k73 = this;
                }
                try {
                    k72 = k73;
                    bl = k73.J + 1;
                    if (bl2) break block12;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
                k72.J = bl;
                if (bl >= 20 != 0) break block13;
                return;
            }
            this.J = 0;
            k72 = this;
            bl = false;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = bl;
        k72.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        boolean bl;
        block29: {
            CallSite callSite;
            boolean bl2;
            String string;
            block28: {
                Object object;
                String string2;
                CallSite callSite2;
                long l;
                boolean bl3;
                block27: {
                    block24: {
                        int n;
                        block25: {
                            Object object2;
                            long l10;
                            block26: {
                                block23: {
                                    bl3 = (Boolean)objectArray[0];
                                    l = (Long)objectArray[1];
                                    long l11 = l = K ^ l;
                                    l10 = l11 ^ 0x45163F51D4E1L;
                                    long l12 = l11 ^ 0x5B39790943A3L;
                                    callSite2 = StringDecryptor.a("r", (long)-3897063728613771856L, (long)l);
                                    k7 k72 = this;
                                    if (callSite2 != false) {
                                        try {
                                            if (!k72.z.a().booleanValue()) break block23;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        k72 = this;
                                    }
                                    Object[] objectArray2 = new Object[2];
                                    objectArray2[1] = this.A.b(new Object[0]);
                                    objectArray2[0] = l12;
                                    object2 = StringDecryptor.a("\u00fd", (Object)k72, (Object)objectArray2, (long)-3852585734891851196L, (long)l);
                                    break block26;
                                }
                                object2 = x;
                            }
                            string2 = object2;
                            k7 k73 = this;
                            if (callSite2 != false) {
                                try {
                                    n = k73.z.a().booleanValue();
                                    if (l <= 0L) break block24;
                                    if (n == 0) break block25;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                k73 = this;
                            }
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = this.B.b(new Object[0]);
                            objectArray3[0] = l10;
                            object = StringDecryptor.a("\u00fd", (Object)k73, (Object)objectArray3, (long)-3990643392311627887L, (long)l);
                            break block27;
                        }
                        n = 12503;
                    }
                    object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/k7.a>";
                }
                string = object;
                bl2 = bl3;
                bl = string2.equals(this.H);
                callSite = callSite2;
                if (l < 0L) break block28;
                if (callSite != false) {
                    if (!bl) {
                        this.C.setDetails(string2);
                        this.H = string2;
                        bl2 = true;
                    }
                    bl = string.equals(this.I);
                }
                if (l < 0L) break block29;
                callSite = callSite2;
            }
            if (callSite != false) {
                if (!bl) {
                    this.C.setState(string);
                    this.I = string;
                    bl2 = true;
                }
                bl = bl2;
            }
        }
        if (!bl) return;
        DiscordIPC.setActivity(this.C);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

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
        block32: {
            String string3;
            CallSite callSite;
            block31: {
                block30: {
                    long l11 = (Long)objectArray[0];
                    string2 = (String)objectArray[1];
                    long l12 = l11 = K ^ l11;
                    l10 = l12 ^ 0x5E4A5D3BA08BL;
                    l = l12 ^ 0x51E103299A5FL;
                    callSite = StringDecryptor.a("r", (long)3606430323628723798L, (long)l11);
                    string3 = string2;
                    if (callSite == false) break block31;
                    try {
                        if (string3 == null) break block30;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    String string4 = string2;
                    if (string4.isEmpty()) break block30;
                    int n = string2.indexOf(123);
                    if (n >= 0) break block32;
                }
                string3 = string2;
            }
            if (callSite == false) return string3;
            if (string3 == null) {
                return "";
            }
            string3 = string2;
            return string3;
        }
        if (!string2.equals(this.F)) {
            this.F = string2;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = string2;
            objectArray2[0] = l10;
            this.G = uQ.a(objectArray2);
        }
        try {
            if (this.G == null) {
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
        objectArray3[0] = this.G;
        String string5 = uQ.i(objectArray3);
        if (string5 == null) {
            string = string2;
            return string;
        }
        string = string5;
        return string;
    }

    private static /* synthetic */ void lambda$onEnable$0() {
        System.out.println("Started Discord Presence Controller");
    }

    static {
        String string;
        K = 1632098922247L;
        long l = K ^ 0xC179D7AAF70L;
        N = new HashMap(13);
        try {
            string = ei_.b ? "Boze Client Beta" : "Boze Client";
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        x = string;
        y = new k7();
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

