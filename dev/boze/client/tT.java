/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dJ;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.gr_;
import dev.boze.client.j9;
import dev.boze.client.tS;
import dev.boze.client.tU;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tT
implements j9,
MinecraftAccess {
    public List a = new ArrayList();
    private final List b = new ArrayList();
    private static final long c = 138128764169943L;
    private static final Map f = new HashMap(13);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(f0 f02) {
        int n;
        long l;
        block9: {
            long l10 = c ^ 0x5E6863BB9632L;
            l = l10 ^ 0x67E84B314FB2L;
            n = tS.b();
            try {
                if (f02.g == dJ.Release) return;
            }
            catch (MatchException matchException) {
                try {
                    throw tT.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw tT.a((Exception)matchException2);
                }
            }
            if (tT.l.gui.screen() == null) break block9;
            return;
        }
        for (tS tS2 : this.a) {
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = f02.d;
                objectArray[1] = true;
                objectArray[0] = l;
                if (tS2.a(objectArray)) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw tT.a((Exception)matchException);
            }
            if (n != 0) continue;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(f1 f12) {
        int n;
        long l;
        block6: {
            long l10 = c ^ 0x20169482D913L;
            l = l10 ^ 0x1996BC080093L;
            n = tS.c();
            try {
                if (f12.f == dJ.Release) return;
            }
            catch (MatchException matchException) {
                try {
                    throw tT.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw tT.a((Exception)matchException2);
                }
            }
            if (tT.l.gui.screen() == null) break block6;
            return;
        }
        for (tS tS2 : this.a) {
            Object[] objectArray = new Object[3];
            objectArray[2] = f12.d;
            objectArray[1] = false;
            objectArray[0] = l;
            tS2.a(objectArray);
            if (n == 0) continue;
        }
    }

    @EventHandler
    private void a(gr_ gr_2) {
        ArrayList<Object> arrayList;
        int n;
        int n10;
        int n11;
        block20: {
            long l = c ^ 0x51CACF70C320L;
            long l10 = l ^ 0x1E69E524D89AL;
            n11 = (int)(l10 >>> 48);
            n10 = (int)(l10 << 16 >>> 32);
            n = (int)(l10 << 48 >>> 48);
            int n12 = tS.b();
            try {
                if (this.b.isEmpty()) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw tT.a((Exception)matchException);
            }
            arrayList = null;
            Iterator iterator = this.b.iterator();
            while (iterator.hasNext()) {
                tU tU2;
                block19: {
                    tU2 = (tU)iterator.next();
                    try {
                        try {
                            if (--tU2.c > 0) continue;
                        }
                        catch (MatchException matchException) {
                            throw tT.a((Exception)matchException);
                        }
                        iterator.remove();
                    }
                    catch (MatchException matchException) {
                        throw tT.a((Exception)matchException);
                    }
                    try {
                        if (arrayList != null) break block19;
                    }
                    catch (MatchException matchException) {
                        throw tT.a((Exception)matchException);
                    }
                    arrayList = new ArrayList<Object>();
                }
                arrayList.add(tU2);
            }
            try {
                if (arrayList != null) break block20;
            }
            catch (MatchException matchException) {
                throw tT.a((Exception)matchException);
            }
            return;
        }
        for (tU tU3 : arrayList) {
            try {
                if (tT.l.player == null) {
                    continue;
                }
            }
            catch (MatchException matchException) {
                throw tT.a((Exception)matchException);
            }
            try {
                if (!tU3.a.c) {
                    continue;
                }
            }
            catch (MatchException matchException) {
                throw tT.a((Exception)matchException);
            }
            if (!this.a.contains(tU3.a)) continue;
            Object[] objectArray = new Object[4];
            objectArray[3] = n;
            objectArray[2] = n10;
            objectArray[1] = (int)((char)n11);
            objectArray[0] = tU3.b;
            tU3.a.b(objectArray);
        }
    }

    public void a(Object[] objectArray) {
        tS tS2 = (tS)objectArray[0];
        int n = (Integer)objectArray[1];
        int n10 = (Integer)objectArray[2];
        this.b.add(new tU(tS2, n, Math.max(1, n10)));
    }

    @Override
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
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

