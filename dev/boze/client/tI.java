/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.tG;
import dev.boze.client.tL;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class tI {
    public static final tI a;
    private final Set b = new CopyOnWriteArraySet();
    private volatile String c = null;
    private static final long d;
    private static final Map g;

    private tI() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = d ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)1714770838433189583L, (long)l);
        String string2 = string;
        if (callSite != null) {
            if (string2 == null) return;
            string2 = string;
        }
        boolean bl = string2.isEmpty();
        if (callSite != null) {
            try {
                if (bl) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = "?".equals(string);
        }
        if (callSite == null) return;
        try {
            if (bl) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        bl = this.b.add(string);
    }

    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        String string;
        long l;
        long l10;
        block17: {
            long l11;
            block16: {
                block15: {
                    long l12 = (Long)objectArray[0];
                    long l13 = l12 = d ^ l12;
                    l10 = l13 ^ 0x18970FD85662L;
                    l11 = l13 ^ 0x4AC4FB74D88CL;
                    l = l13 ^ 0x593CBC7DB2A3L;
                    CallSite callSite = StringDecryptor.a("r", (long)3317009973968271115L, (long)l12);
                    if (callSite == null) return;
                    try {
                        if (!tG.a.b(new Object[0])) break block15;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (tL.a.a(new Object[0])) break block16;
                }
                this.c = null;
                return;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            string = tI.a(objectArray2);
            try {
                if (this.c != null) break block17;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.c = string;
            return;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = string;
        objectArray3[1] = l10;
        objectArray3[0] = this.c;
        if (tI.b(objectArray3)) return;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = "party leave";
        objectArray4[0] = l;
        tG.a.f(objectArray4);
        this.c = null;
    }

    public void c(Object[] objectArray) {
        this.b.clear();
        this.c = null;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private void d(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string3 = string;
        this.b.removeIf(string2 -> string2.equalsIgnoreCase(string3));
    }

    // removed duplicate method

    static {
        d = 104368802379287L;
        g = new HashMap(13);
        a = new tI();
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

