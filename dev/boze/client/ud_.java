/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dQ;
import dev.boze.client.sK;
import dev.boze.client.uc_;
import dev.boze.client.wd_;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.invoke.CallSite;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ud_ {
    private HttpRequest.Builder a;
    private dQ b;
    private static final long c = 99880491850489L;
    private static final Map f = new HashMap(13);

    public ud_(dQ dQ2, String string, long l) {
        long l10 = (l = c ^ l) ^ 0x6054DA71E6BL;
        try {
            this.a = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (long)592997474317904590L, (long)l), (Object)new URI(string), (long)797002703171039967L, (long)l), (Object)"User-Agent", (Object)"Boze", (long)824700876273666516L, (long)l);
            this.b = dQ2;
        }
        catch (URISyntaxException uRISyntaxException) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = uRISyntaxException;
            sK.a(objectArray);
        }
    }

    public ud_ a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = c ^ l;
        StringDecryptor.a("\u00fd", (Object)this.a, (Object)"Authorization", (Object)("Bearer " + string), (long)-7340913002665387846L, (long)l);
        return this;
    }

    public ud_ b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        l = c ^ l;
        StringDecryptor.a("\u00fd", (Object)this.a, (Object)string, (Object)string2, (long)-2607709501347849878L, (long)l);
        return this;
    }

    public ud_ c(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = c ^ l;
        StringDecryptor.a("\u00fd", (Object)this.a, (Object)"Content-Type", (Object)"text/plain", (long)-143642363818328924L, (long)l);
        StringDecryptor.a("\u00fd", (Object)this.a, (Object)this.b.name(), (Object)StringDecryptor.a("r", string, (long)-15262524591341948L, (long)l), (long)-269779454975142963L, (long)l);
        this.b = null;
        return this;
    }

    /*
     * WARNING - void declaration
     */
    public ud_ d(Object[] objectArray) {
        Object var5_5 = null;
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = c ^ l;
        StringDecryptor.a("\u00fd", (Object)this.a, (Object)"Content-Type", (Object)"application/x-www-form-urlencoded", (long)4121529043153255319L, (long)l);
        CallSite callSite = StringDecryptor.a("r", (long)4041076837325034544L, (long)l);
        StringDecryptor.a("\u00fd", (Object)this.a, (Object)this.b.name(), (Object)StringDecryptor.a("r", string, (long)4105862310972144055L, (long)l), (long)4283697129344587006L, (long)l);
        this.b = null;
        CallSite callSite2 = callSite;
        ud_ ud_2 = this;
        if (StringDecryptor.a("r", (long)4051108098906514352L, (long)l) != false) {
            // pseudo: void var5_5;
            StringDecryptor.a("r", (int)(++var5_5), (long)4144702112337975368L, (long)l);
        }
        return ud_2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ud_ e(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    String string = (String)objectArray[0];
                    l = (Long)objectArray[1];
                    l = c ^ l;
                    StringDecryptor.a("\u00fd", (Object)this.a, (Object)"Content-Type", (Object)"application/json", (long)3534395323208037289L, (long)l);
                    CallSite callSite = StringDecryptor.a("r", (long)3470838220501441550L, (long)l);
                    StringDecryptor.a("\u00fd", (Object)this.a, (Object)this.b.name(), (Object)StringDecryptor.a("r", string, (long)3514172226585735561L, (long)l), (long)3696490842605149376L, (long)l);
                    this.b = null;
                    CallSite callSite2 = callSite;
                    if (callSite2 != false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)3460524126974831502L, (long)l) == false) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    catch (RuntimeException runtimeException) {
                        throw runtimeException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)3520123734865818200L, (long)l);
        }
        return this;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Loose catch block
     */
    // removed duplicate method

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

