/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ei_;
import dev.boze.client.kt_;
import dev.boze.client.oO;
import dev.boze.client.uQ;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.meteordev.starscript.Script;

public class kG
extends kt_ {
    private final BooleanOption Q;
    private final BooleanOption R;
    public static final kG S;
    private String T;
    private Script U;
    private static final long W;
    private static final Map kb;
    private static final long lb;

    public kG() {
        long l;
        long l10 = l = W ^ 0x504D92D7161CL;
        long l11 = l10 ^ 0x137AF6C28CC7L;
        long l12 = l10 ^ 0x49D986E0F1EFL;
        super("Watermark", l12, "Shows the client watermark", 0.0, 0.0, 1);
        this.Q = new BooleanOption("Version", true, "Show client version in watermark");
        this.R = new BooleanOption("Build", false, "Show client build in watermark", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = W ^ 0x525B71024194L;
                    String string = oO.b();
                    if (Boze.b.isEmpty()) break block2;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        Object[] objectArray = new Object[2];
        objectArray[1] = l11;
        objectArray[0] = true;
        this.n(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String d(Object[] objectArray) {
        Object object;
        int n;
        CallSite callSite;
        long l;
        long l10;
        block23: {
            block24: {
                CallSite callSite2;
                block22: {
                    long l11 = (Long)objectArray[0];
                    long l12 = l11;
                    l10 = l12 ^ 0x6C477D5B3E88L;
                    l = l12 ^ 0x63EC2349045CL;
                    long l13 = l12 ^ 0x2BD02687F6FL;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l13;
                    callSite = StringDecryptor.a("r", (Object)objectArray2, (long)-5897395934264105148L, (long)l11);
                    CallSite callSite3 = StringDecryptor.a("r", (long)-5946967145411037315L, (long)l11);
                    callSite2 = callSite;
                    if (callSite3 == null) return callSite2;
                    try {
                        if (((String)((Object)callSite2)).isEmpty()) break block22;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    n = ((String)((Object)callSite)).indexOf((int)lb);
                    if (l11 < 0L) break block23;
                    if (n >= 0) break block24;
                }
                callSite2 = callSite;
                return callSite2;
            }
            n = ((String)((Object)callSite)).equals(this.T) ? 1 : 0;
        }
        if (n == 0) {
            this.T = callSite;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = callSite;
            objectArray3[0] = l10;
            this.U = uQ.a(objectArray3);
        }
        try {
            if (this.U == null) {
                return callSite;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = this.U;
        String string = uQ.i(objectArray4);
        if (string == null) {
            object = callSite;
            return object;
        }
        object = string;
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String e(Object[] objectArray) {
        Object object;
        String string;
        block17: {
            boolean bl;
            block19: {
                CallSite callSite;
                block18: {
                    long l = (Long)objectArray[0];
                    CallSite callSite2 = StringDecryptor.a("r", (long)7837117928830858950L, (long)l);
                    string = this.Q.a() != false ? ei_.a : "";
                    bl = this.R.a();
                    callSite = callSite2;
                    if (l < 0L) break block18;
                    if (callSite != null) {
                        try {
                            if (!bl) break block17;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = Boze.b.isEmpty();
                    }
                    if (l < 0L) break block19;
                    callSite = callSite2;
                }
                if (callSite != null) {
                    try {
                        if (bl) break block17;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = this.Q.a();
                }
            }
            if (bl) {
                object = "+" + Boze.b;
                return string + (String)object;
            }
            object = Boze.b;
            return string + (String)object;
        }
        object = "";
        return string + (String)object;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        W = 87026760128753L;
        kb = new HashMap(13);
        long l = W ^ 0x744CFD46E0E4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 5035242392466846273L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                lb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                S = new kG();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String d(byte[] byArray) {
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

