/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.r_;
import dev.boze.client.sa_;
import dev.boze.client.uc_;
import dev.boze.client.wd_;
import java.io.OutputStream;
import java.lang.invoke.CallSite;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class sd_
implements HttpHandler {
    private static final long a = 39348007523854L;
    private static final Map d = new HashMap(13);
    private static final long e;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void handle(HttpExchange var1_1) {
        long v0 = 0L;
        Object v1 = null;
        String v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        String v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        boolean var14_9 = false;
        Object var15_10 = null;
        Object var17_12 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block28: {
            block29: {
                v0 = var2_2 = sd_.a ^ 111103314143433L;
                var4_3 = v0 ^ 86162383207745L;
                var6_4 = v0 ^ 95084485026663L;
                var8_5 = v0 ^ 23984438555927L;
                var10_6 = v0 ^ 30474339764182L;
                var12_7 = StringDecryptor.a("r", (long)8681491399321065646L, (long)var2_2);
                try {
                    if (!var1_1.getRequestMethod().equals("GET")) break block28;
                }
                catch (MatchException v1) {
                    throw new RuntimeException(v1);
                }
                v2 = new Object[2];
                v2[1] = var1_1.getRequestURI().getRawQuery();
                v2[0] = var6_4;
                var13_8 = r_.a(v2);
                var14_9 = false;
                var15_10 = null;
                for (Pair var17_12 : var13_8) {
                    try {
                        try {
                            v3 = ((String)var17_12.getFirst()).equals("code");
                        }
                        catch (MatchException v4) {
                            throw new RuntimeException(v4);
                        }
                        if (v3) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v5) {
                        throw new RuntimeException(v5);
                    }
                    v6 = new Object[2];
                    v6[1] = (String)var17_12.getSecond();
                    v6[0] = var8_5;
                    this.a(v6);
                    var14_9 = true;
                    try {
                        break;
                    }
                    catch (MatchException v7) {
                        try {
                            throw new RuntimeException(v7);
                        }
                        catch (MatchException v8) {
                            throw new RuntimeException(v8);
                        }
                    }
lbl_1000:
                    // 1 sources

                    {
                        v9 = ((String)var17_12.getFirst()).equals("error_description");
                    }
                    try {
                        if (!v9) continue;
                        v10 = (String)var17_12.getSecond();
                    }
                    catch (MatchException v11) {
                        throw new RuntimeException(v11);
                    }
                    var15_10 = v10;
                }
                try {
                    if (!var14_9) {
                    }
                    // pseudo: GOTO lbl105
                }
                catch (MatchException v12) {
                    try {
                        throw new RuntimeException(v12);
                    }
                    catch (MatchException v13) {
                        throw new RuntimeException(v13);
                    }
                }
                {
                    v14 = Boze.a;
                    v15 = "Microsoft authorization failed: {}";
                    v16 = var15_10 == null ? "No authorization code returned" : var15_10;
                }
                try {
                    v14.error(v15, (Object)v16);
                }
                catch (MatchException v17) {
                    try {
                        throw new RuntimeException(v17);
                    }
                    catch (MatchException v18) {
                        throw new RuntimeException(v18);
                    }
                }
                {
                    if (r_.b == null) break block29;
                }
                r_.b.accept(null);
            }
            v19 = new Object[3];
            v19[2] = var4_3;
            v19[1] = "Authentication failed";
            v19[0] = var1_1;
            this.b(v19);
            try {
                break block28;
lbl105:
                // 1 sources

                v20 = new Object[3];
                v20[2] = var4_3;
                v20[1] = "Please close this page";
                v20[0] = var1_1;
                this.b(v20);
            }
            catch (MatchException v21) {
                throw new RuntimeException(v21);
            }
        }
        v22 = new Object[1];
        v22[0] = var10_6;
        r_.c(v22);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = l = a ^ l;
        long l11 = l10 ^ 0xA5B0B29BB1CL;
        long l12 = l10 ^ 0x3DB985D71C46L;
        long l13 = l10 ^ 0x67C33AD57023L;
        long l14 = l10 ^ 0x7D6EB0D33F74L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = "https://login.live.com/oauth20_token.srf";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "client_id=2cd47301-d033-4784-8f9c-a616ff9070ec&code=" + string + "&grant_type=authorization_code&redirect_uri=http://127.0.0.1:30222";
        objectArray3[0] = l11;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l14;
        objectArray4[0] = sa_.class;
        Object object = uc_.b(objectArray2).d(objectArray3).a(objectArray4);
        CallSite callSite = StringDecryptor.a("r", (long)1973681058685025207L, (long)l);
        Object object2 = object;
        if (callSite == false) {
            block6: {
                try {
                    if (((wd_)object2).a()) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = l13;
                objectArray5[1] = object;
                objectArray5[0] = "authorization code exchange";
                r_.d(objectArray5);
                r_.b.accept(null);
                return;
            }
            object2 = ((wd_)object).bX();
        }
        sa_ sa_2 = (sa_)object2;
        r_.b.accept(sa_2.b);
    }

    private void b(Object[] objectArray) {
        HttpExchange httpExchange = (HttpExchange)objectArray[0];
        String string = (String)objectArray[1];
        ((Long)objectArray[2]).longValue();
        OutputStream outputStream = httpExchange.getResponseBody();
        httpExchange.sendResponseHeaders((int)e, string.length());
        outputStream.write(string.getBytes(StandardCharsets.UTF_8));
        outputStream.flush();
        outputStream.close();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x6727798C26DFL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -16105615644805605L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String a(byte[] byArray) {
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

