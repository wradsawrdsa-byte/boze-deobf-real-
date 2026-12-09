/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonObject;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.d4;
import dev.boze.client.j9;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.CallSite;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uG
implements j9,
MinecraftAccess {
    public String a = "";
    public int b = 0;
    public boolean c = false;
    public String d = "";
    public String e = "";
    public d4 f = d4.UNCHECKED;
    public long g = 0L;
    private static final long i = 24541447351185L;
    private static final Map m;

    public String a(Object[] objectArray) {
        return this.a + ":" + this.b;
    }

    /*
     * Loose catch block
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
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - void declaration
     */
    @Override
    // removed duplicate method

    /*
     * Unable to fully structure code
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
    public boolean equals(Object object) {
        boolean bl;
        int n;
        block24: {
            Object object2;
            block22: {
                block23: {
                    Object object3;
                    block20: {
                        block21: {
                            long l = i ^ 0x44402A43E238L;
                            n = uG.c();
                            try {
                                object3 = this;
                                if (n == 0) break block20;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw uG.a((Exception)matchException);
                                }
                                catch (MatchException matchException2) {
                                    throw uG.a((Exception)matchException2);
                                }
                            }
                            {
                                if (object3 != object) break block21;
                                return true;
                            }
                        }
                        object3 = object;
                    }
                    try {
                        if (object3 == null) return false;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw uG.a((Exception)matchException);
                        }
                        catch (MatchException matchException3) {
                            try {
                                throw uG.a((Exception)matchException3);
                            }
                            catch (MatchException matchException4) {
                                throw uG.a((Exception)matchException4);
                            }
                        }
                    }
                    {
                        object2 = this.getClass();
                        if (n == 0) break block22;
                        if (object2 == object.getClass()) break block23;
                        return false;
                    }
                }
                object2 = object;
            }
            uG uG2 = (uG)object2;
            try {
                bl = this.b;
                if (n == 0) break block24;
            }
            catch (MatchException matchException) {
                try {
                    throw uG.a((Exception)matchException);
                }
                catch (MatchException matchException5) {
                    throw uG.a((Exception)matchException5);
                }
            }
            {
                if (bl != uG2.b) return false;
            }
            bl = Objects.equals(this.a, uG2.a);
        }
        try {
            if (n == 0) return bl;
            if (!bl) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw uG.a((Exception)matchException);
        }
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    static {
        long l = i ^ 0x7165333C8134L;
        m = new HashMap(13);
        uG.b((int)0);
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

