/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.util.UndashedUuid;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dC;
import dev.boze.client.k1;
import dev.boze.client.r3;
import dev.boze.client.r8;
import dev.boze.client.r_;
import dev.boze.client.sQ;
import dev.boze.client.se_;
import dev.boze.client.ub_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.User;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class r5
extends r3 {
    private volatile boolean e;
    private static final long f = 10097669465158L;
    private static final Map n = new HashMap(13);

    public r5(String string) {
        super(dC.Microsoft, string);
    }

    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x55345CD40946L;
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = false;
            bl = this.a(objectArray2) != null;
        }
        catch (IllegalStateException illegalStateException) {
            throw StringDecryptor.a("r", (Object)illegalStateException, (long)-1208404334930254642L, (long)l);
        }
        return bl;
    }

    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x5EE129FB5E3DL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = true;
        return this.c(objectArray2);
    }

    /*
     * Loose catch block
     */
    private boolean c(Object[] objectArray) {
        String string;
        long l;
        block6: {
            long l102;
            block7: {
                boolean bl = (Boolean)objectArray[0];
                long l11 = (Long)objectArray[1];
                long l12 = l11 = f ^ l11;
                long l13 = l12 ^ 0x57CE25FB3A7BL;
                l102 = l12 ^ 0x7D8F6BAC2E1EL;
                l = l12 ^ 0x2632D692E13BL;
                long l14 = l12 ^ 0x62E232D8F8DFL;
                CallSite callSite = StringDecryptor.a("r", (long)2061667592421407816L, (long)l11);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l13;
                super.b(objectArray2);
                CallSite callSite2 = callSite;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l14;
                objectArray3[0] = bl;
                string = this.a(objectArray3);
                if (callSite2 != false) break block6;
                {
                    if (true) { // pseudo catch (IllegalStateException illegalStateException)
                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)2207842981790897495L, (long)l11);
                    }
                }
                try {
                    if (string != null) break block7;
                    return false;
                }
                catch (IllegalStateException illegalStateException) {
                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)2207842981790897495L, (long)l11);
                }
            }
            try {
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l102;
                this.c.a(objectArray4);
            }
            catch (IllegalStateException illegalStateException) {
                // empty catch block
            }
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = new User(this.c.a, UndashedUuid.fromStringLenient(this.c.b), string, Optional.empty(), Optional.empty());
        r5.a(objectArray5);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] objectArray) {
        boolean bl;
        r5 r52;
        long l;
        block5: {
            r5 r53;
            long l10;
            long l11;
            long l12;
            block6: {
                String string = (String)objectArray[0];
                l12 = (Long)objectArray[1];
                long l13 = l12 = f ^ l12;
                long l14 = l13 ^ 0x1F14B298B023L;
                l11 = l13 ^ 0x3571C92668A1L;
                long l15 = l13 ^ 0x7C12C70DD983L;
                l = l13 ^ 0x32F122EB2A86L;
                l10 = l13 ^ 0x3B8D605083C8L;
                r52 = new r5(string);
                CallSite callSite = StringDecryptor.a("r", (long)-3964973090753042387L, (long)l12);
                try {
                    r53 = r52;
                    bl = false;
                    if (callSite != false) break block5;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)-3835163330601516750L, (long)l12);
                    }
                    catch (IllegalStateException illegalStateException2) {
                        throw StringDecryptor.a("r", (Object)illegalStateException2, (long)-3835163330601516750L, (long)l12);
                    }
                }
                {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l14;
                    objectArray2[0] = bl;
                    if (r53.c(objectArray2)) break block6;
                }
                this.e = false;
                Boze.a.error("Microsoft login failed after interactive authentication triggered by {}", (Object)this.a());
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = new Object[0];
                objectArray3[1] = l15;
                objectArray3[0] = "Microsoft login failed. Check the log for details.";
                ChatUtility.h(objectArray3);
                return;
            }
            ((r8)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-3782842590956939641L, (long)l12))).b(new Object[]{r52});
            k1.x.y.d(new Object[]{r52.a()});
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l10;
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = ((r8)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-3782842590956939641L, (long)l12))).a(objectArray4);
            objectArray5[2] = "accounts";
            objectArray5[1] = Boze.c;
            objectArray5[0] = l11;
            sQ.e(objectArray5);
            r53 = this;
            bl = false;
        }
        r53.e = bl;
        Boze.a.info("Microsoft login succeeded for {}", (Object)r52.a());
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = new Object[0];
        objectArray6[2] = r52.a();
        objectArray6[1] = "Logged into Microsoft account %s.";
        objectArray6[0] = l;
        ChatUtility.d(objectArray6);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] objectArray) {
        block8: {
            se_ se_2;
            block9: {
                long l = (Long)objectArray[0];
                se_2 = (se_)objectArray[1];
                l = f ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)3829612690711926257L, (long)l);
                try {
                    if (callSite != false) break block8;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw StringDecryptor.a("r", (Object)illegalStateException, (long)3970717802536140014L, (long)l);
                    }
                    catch (IllegalStateException illegalStateException2) {
                        try {
                            throw StringDecryptor.a("r", (Object)illegalStateException2, (long)3970717802536140014L, (long)l);
                        }
                        catch (IllegalStateException illegalStateException3) {
                            throw StringDecryptor.a("r", (Object)illegalStateException3, (long)3970717802536140014L, (long)l);
                        }
                    }
                }
                {
                    if (se_2.b == null || se_2.b.isBlank()) break block9;
                }
                this.b = se_2.b;
            }
            this.c.a = se_2.d;
            this.c.b = se_2.c;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        boolean bl;
        block5: {
            long l = f ^ 0x43BAAF950C38L;
            CallSite callSite = StringDecryptor.a("r", (long)8014510637269562254L, (long)l);
            try {
                bl = object instanceof r5;
                if (callSite == false) return bl;
            }
            catch (IllegalStateException illegalStateException) {
                try {
                    throw StringDecryptor.a("r", (Object)illegalStateException, (long)7853293141454694152L, (long)l);
                }
                catch (IllegalStateException illegalStateException2) {
                    throw StringDecryptor.a("r", (Object)illegalStateException2, (long)7853293141454694152L, (long)l);
                }
            }
            if (bl) break block5;
            return false;
        }
        bl = ((r5)object).b.equals(this.b);
        return bl;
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

