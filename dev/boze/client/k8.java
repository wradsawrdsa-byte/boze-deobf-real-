/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.gy_;
import dev.boze.client.l8;
import dev.boze.client.rC;
import dev.boze.client.uT;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class k8
extends Module {
    public static final k8 x;
    private rC y;
    private static final long z;
    private static final Map C;

    public k8() {
        long l;
        long l10 = l = z ^ 0x6F4364A136BL;
        long l11 = l10 ^ 0x7B1DA8298D2L;
        long l12 = l10 ^ 0x7C6793335B34L;
        super("Friends", "Friend system", ModuleCategory.Client, l12);
        this.y = new rC("Friends", new ArrayList(), "Friended players");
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
    public static boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = z ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-6816681042725467710L, (long)l);
        try {
            bl = k8.x.y.a(new Object[0]).contains(new uT(string));
            if (callSite != false) return bl;
        }
        catch (MatchException matchException) {
            try {
                throw StringDecryptor.a("r", (Object)matchException, (long)-6883181028988897190L, (long)l);
            }
            catch (MatchException matchException2) {
                throw StringDecryptor.a("r", (Object)matchException2, (long)-6883181028988897190L, (long)l);
            }
        }
        {
            if (bl) return false;
        }
        k8.x.y.a(new Object[0]).add(new uT(string));
        Boze.d.post(gy_.a(new Object[]{string}));
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        boolean bl;
        uT uT2 = (uT)objectArray[0];
        long l = (Long)objectArray[1];
        l = z ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-287349177055783769L, (long)l);
        try {
            bl = k8.x.y.a(new Object[0]).contains(uT2);
            if (callSite != false) return bl;
        }
        catch (MatchException matchException) {
            try {
                throw StringDecryptor.a("r", (Object)matchException, (long)-207325468514589377L, (long)l);
            }
            catch (MatchException matchException2) {
                throw StringDecryptor.a("r", (Object)matchException2, (long)-207325468514589377L, (long)l);
            }
        }
        {
            if (bl) return false;
        }
        k8.x.y.a(new Object[0]).add(uT2);
        Boze.d.post(gy_.a(new Object[]{uT2.a()}));
        return true;
    }

    // removed duplicate method

    public static boolean c(Object[] objectArray) {
        uT uT2 = (uT)objectArray[0];
        return k8.x.y.a(new Object[0]).remove(uT2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_10 = null;
        long var1_2 = 0L;
        Object var3_1 = null;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var6_5 = null;
        Object var7_6 = null;
        Object var8_7 = null;
        Object var9_8 = null;
        Object var9_9 = null;
        block29: {
            block27: {
                block28: {
                    block26: {
                        var3_1 = (Entity)var0[0];
                        var1_2 = (Long)var0[1];
                        v0 = (var1_2 = k8.z ^ var1_2) ^ 123749125935932L;
                        var4_3 = (int)(v0 >>> 32);
                        var5_4 = (int)(v0 << 32 >>> 56);
                        var6_5 = (int)(v0 << 40 >>> 40);
                        var7_6 = StringDecryptor.a("r", (long)-6451576573360501037L, (long)var1_2);
                        v1 /* !! */  = var3_1 instanceof Player;
                        if (var7_6 != false) break block26;
                        {
                            if (true) { // pseudo catch (IllegalAccessError v2)
                                throw StringDecryptor.a("r", (Object)v2, (long)-6382961118834278581L, (long)var1_2);
                            }
                            // pseudo: try [egrp 1[TRYBLOCK] [3 : 80->98)] {
lbl18:
                            // 1 sources

                            if (!v1 /* !! */ ) {
                                return false;
                            }
                        }
lbl21:
                        // 1 sources

                        if (true) { // pseudo catch (IllegalAccessError v3)
                            throw StringDecryptor.a("r", (Object)v3, (long)-6382961118834278581L, (long)var1_2);
                        }
                        v1 /* !! */  = StringDecryptor.a("\u00fd", (Object)l8.x, (Object)new Object[0], (long)-6345585521373704590L, (long)var1_2);
                    }
                    if (var7_6 != false) break block27;
                    {
                        if (true) { // pseudo catch (IllegalAccessError v4)
                            throw StringDecryptor.a("r", (Object)v4, (long)-6382961118834278581L, (long)var1_2);
                        }
                        // pseudo: try [egrp 3[TRYBLOCK] [7 : 129->145)] {
lbl31:
                        // 1 sources

                        if (!v1 /* !! */ ) break block28;
                    }
lbl_1000:
                    // 1 sources

                    {
                        if (true) { // pseudo catch (IllegalAccessError v5)
                            throw StringDecryptor.a("r", (Object)v5, (long)-6382961118834278581L, (long)var1_2);
                        }
                        // pseudo: try [egrp 4[TRYBLOCK] [10 : 145->222)] {
lbl36:
                        // 1 sources

                        v6 = new Object[4];
                        v6[3] = var6_5;
                        v6[2] = (int)((byte)var5_4);
                        v6[1] = var4_3;
                        v6[0] = (Player)var3_1;
                        v1 /* !! */  = StringDecryptor.a("r", (Object)v6, (long)-6401090382490747021L, (long)var1_2);
                        v7 = var7_6;
                        if (var1_2 > 0L) {
                            if (v7 != false) break block27;
                        }
                        // pseudo: GOTO lbl60
                    }
lbl_1000:
                    // 1 sources

                    {
                        if (true) { // pseudo catch (IllegalAccessError v8)
                            throw StringDecryptor.a("r", (Object)v8, (long)-6382961118834278581L, (long)var1_2);
                        }
                        // pseudo: try [egrp 5[TRYBLOCK] [13 : 222->240)] {
lbl50:
                        // 1 sources

                        if (v1 /* !! */ ) {
                            return true;
                        }
                    }
lbl53:
                    // 1 sources

                    if (true) { // pseudo catch (IllegalAccessError v9)
                        throw StringDecryptor.a("r", (Object)v9, (long)-6382961118834278581L, (long)var1_2);
                    }
                }
                v1 /* !! */  = StringDecryptor.a("\u00fd", (Object)k8.x, (Object)new Object[0], (long)-6345585521373704590L, (long)var1_2);
            }
            try {
                v7 = var7_6;
lbl60:
                // 2 sources

                if (v7 != false) return v1 /* !! */ ;
                if (v1 /* !! */ ) break block29;
                return false;
            }
            catch (IllegalAccessError v10) {
                throw StringDecryptor.a("r", (Object)v10, (long)-6382961118834278581L, (long)var1_2);
            }
        }
        var8_7 = null;
        try {
            var8_7 = StringDecryptor.a("\u00fd", (Object)var3_1.getName(), (long)-6497907238262365979L, (long)var1_2);
        }
        catch (IllegalAccessError var9_8) {
            return false;
        }
        var9_9 = k8.x.y.a(new Object[0]).iterator();
        do {
            if (var9_9.hasNext() == false) return false;
            var10_10 = (uT)var9_9.next();
            try {
                v11 = var10_10.a().equalsIgnoreCase((String)var8_7);
                v12 = var7_6;
                if (var1_2 >= 0L) {
                    if (v12 != false) return v11;
                }
                // pseudo: GOTO lbl89
            }
            catch (IllegalAccessError v13) {
                try {
                    throw StringDecryptor.a("r", (Object)v13, (long)-6382961118834278581L, (long)var1_2);
                }
                catch (IllegalAccessError v14) {
                    throw StringDecryptor.a("r", (Object)v14, (long)-6382961118834278581L, (long)var1_2);
                }
            }
            {
                v12 = var7_6;
lbl89:
                // 2 sources

                if (v12 != false) return v15;
            }
            if (!v11) continue;
            return true;
        } while (var7_6 == false);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean e(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        long var1_2 = 0L;
        String var3_1 = null;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var6_5 = null;
        block15: {
            block16: {
                var3_1 = (String)var0[0];
                var1_2 = (Long)var0[1];
                var1_2 = k8.z ^ var1_2;
                var4_3 = StringDecryptor.a("r", (long)-8224816254489988735L, (long)var1_2);
                try {
                    if (var3_1 == null) return false;
                }
                catch (MatchException v0) {
                    try {
                        throw StringDecryptor.a("r", (Object)v0, (long)-8128040121731410157L, (long)var1_2);
                    }
                    catch (MatchException v1) {
                        try {
                            throw StringDecryptor.a("r", (Object)v1, (long)-8128040121731410157L, (long)var1_2);
                        }
                        catch (MatchException v2) {
                            throw StringDecryptor.a("r", (Object)v2, (long)-8128040121731410157L, (long)var1_2);
                        }
                    }
                }
                {
                    v3 = k8.x;
                    if (var4_3 == false) break block15;
                    if (StringDecryptor.a("\u00fd", (Object)v3, (Object)new Object[0], (long)-8090787467969714646L, (long)var1_2) != false) break block16;
                    return false;
                }
            }
            v3 = k8.x;
        }
        var5_4 = v3.y.a(new Object[0]).iterator();
        do {
            if (var5_4.hasNext() == false) return false;
            var6_5 = (uT)var5_4.next();
            try {
                v4 = var6_5.a().equalsIgnoreCase(var3_1);
                v5 = var4_3;
                if (var1_2 >= 0L) {
                    if (v5 == false) return v4;
                }
                // pseudo: GOTO lbl41
            }
            catch (MatchException v6) {
                try {
                    throw StringDecryptor.a("r", (Object)v6, (long)-8128040121731410157L, (long)var1_2);
                }
                catch (MatchException v7) {
                    throw StringDecryptor.a("r", (Object)v7, (long)-8128040121731410157L, (long)var1_2);
                }
            }
            {
                v5 = var4_3;
lbl41:
                // 2 sources

                if (v5 == false) return v8;
            }
            if (!v4) continue;
            return true;
        } while (var4_3 != false);
        return false;
    }
    // removed duplicate method

    static {
        z = 14658585135507L;
        C = new HashMap(13);
        x = new k8();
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

