/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fC;
import dev.boze.client.j9;
import dev.boze.client.tT;
import dev.boze.client.tl_;
import dev.boze.client.uQ;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import org.meteordev.starscript.Script;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tS
implements j9,
MinecraftAccess {
    public String a = "";
    public tl_ b = tl_.a(new Object[0]);
    public boolean c = true;
    public List d = new ArrayList(1);
    private static final long f = 82561989818346L;
    private static final Map i;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        long l10;
        block19: {
            long l11;
            int n;
            boolean bl2;
            block20: {
                Minecraft minecraft;
                block18: {
                    l10 = (Long)objectArray[0];
                    bl2 = (Boolean)objectArray[1];
                    n = (Integer)objectArray[2];
                    long l12 = l10 = f ^ l10;
                    l11 = l12 ^ 0x4909D7DF76E1L;
                    l = l12 ^ 0x2FEE45A5595FL;
                    callSite = StringDecryptor.a("r", (long)288849691458149034L, (long)l10);
                    try {
                        minecraft = tS.l;
                        if (callSite != false) break block18;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw StringDecryptor.a("r", (Object)numberFormatException, (long)571425280929387986L, (long)l10);
                        }
                        catch (NumberFormatException numberFormatException2) {
                            throw StringDecryptor.a("r", (Object)numberFormatException2, (long)571425280929387986L, (long)l10);
                        }
                    }
                    {
                        if (minecraft.player == null) return false;
                    }
                    minecraft = tS.l;
                }
                try {
                    if (minecraft.gui.screen() != null) return false;
                }
                catch (NumberFormatException numberFormatException) {
                    try {
                        throw StringDecryptor.a("r", (Object)numberFormatException, (long)571425280929387986L, (long)l10);
                    }
                    catch (NumberFormatException numberFormatException3) {
                        try {
                            throw StringDecryptor.a("r", (Object)numberFormatException3, (long)571425280929387986L, (long)l10);
                        }
                        catch (NumberFormatException numberFormatException4) {
                            throw StringDecryptor.a("r", (Object)numberFormatException4, (long)571425280929387986L, (long)l10);
                        }
                    }
                }
                {
                    bl = this.c;
                    if (callSite != false) break block19;
                    if (bl) break block20;
                    return false;
                }
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = n;
            objectArray2[1] = bl2;
            objectArray2[0] = l11;
            bl = this.b.b(objectArray2);
        }
        try {
            if (callSite != false) return bl;
        }
        catch (NumberFormatException numberFormatException) {
            try {
                throw StringDecryptor.a("r", (Object)numberFormatException, (long)571425280929387986L, (long)l10);
            }
            catch (NumberFormatException numberFormatException5) {
                throw StringDecryptor.a("r", (Object)numberFormatException5, (long)571425280929387986L, (long)l10);
            }
        }
        {
            if (!bl) return false;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        this.a(objectArray3);
        return true;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int n11 = (Integer)objectArray[2];
        int n12 = (Integer)objectArray[3];
        long l10 = l = ((long)n10 << 48 | (long)n11 << 32 >>> 16 | (long)n12 << 48 >>> 48) ^ f;
        long l11 = l10 ^ 0x75A47DD554F3L;
        long l12 = l10 ^ 0x688BCB0FF25DL;
        long l13 = l10 ^ 0x48BC86BE8AFDL;
        long l14 = l10 ^ 0x64D30515BFF3L;
        long l15 = l10 ^ 0x3F9FA674C1F4L;
        long l16 = l10 ^ 0x1D63F3BA4323L;
        long l17 = l10 ^ 0x7FB1784C883FL;
        int n13 = n;
        CallSite callSite = StringDecryptor.a("r", (long)-4163501574367815536L, (long)l);
        while (n13 < this.d.size()) {
            String string = (String)this.d.get(n13);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = string;
            objectArray2[0] = l11;
            Script script = uQ.a(objectArray2);
            if (script != null) {
                Object[] objectArray3 = new Object[5];
                objectArray3[4] = n13 + 1;
                objectArray3[3] = "";
                objectArray3[2] = l14;
                objectArray3[1] = this.a;
                objectArray3[0] = script;
                String string2 = uQ.j(objectArray3);
                if (string2 != null && !string2.isBlank()) {
                    CallSite callSite2 = StringDecryptor.a("r", (Object)new Object[0], (long)-4294019247314532257L, (long)l);
                    if (string2.startsWith((String)((Object)callSite2))) {
                        String string3 = string2.substring(((String)((Object)callSite2)).length());
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = string3;
                        objectArray4[0] = l12;
                        if (tS.b(objectArray4)) {
                            Object[] objectArray5 = new Object[3];
                            objectArray5[2] = n13 + 1;
                            objectArray5[1] = l16;
                            objectArray5[0] = string3;
                            Integer n14 = this.a(objectArray5);
                            if (n14 != null) {
                                Object[] objectArray6 = new Object[3];
                                objectArray6[2] = (int)n14;
                                objectArray6[1] = n13 + 1;
                                objectArray6[0] = this;
                                ((tT)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-4045322080469731564L, (long)l))).a(objectArray6);
                                return;
                            }
                        } else {
                            try {
                                ((fC)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-4305410311390052666L, (long)l))).b(new Object[]{string3});
                            }
                            catch (Exception exception) {}
                        }
                    } else {
                        String string4;
                        try {
                            string4 = string2;
                        }
                        catch (Exception exception) {
                            throw exception;
                        }
                        catch (Exception exception) {
                            throw exception;
                        }
                        Object[] objectArray7 = new Object[2];
                        objectArray7[1] = string4;
                        objectArray7[0] = l15;
                        if (!ChatUtility.a(objectArray7)) {
                            boolean bl;
                            Object[] objectArray8;
                            String string5;
                            String string6;
                            try {
                                string6 = "Macro";
                                string5 = "Skipped line %d of '%s' - too long (%d chars, max %d)";
                                Object[] objectArray9 = new Object[4];
                                objectArray9[0] = n13 + 1;
                                objectArray9[1] = this.a;
                                objectArray9[2] = string2.length();
                                Object[] objectArray10 = objectArray9;
                                objectArray8 = objectArray9;
                                int n15 = 3;
                                bl = string2.startsWith("/");
                            }
                            catch (Exception exception) {
                                throw exception;
                            }
                            catch (Exception exception) {
                                throw exception;
                            }
                            objectArray10[n15] = bl ? 32500 : 256;
                            Object[] objectArray11 = objectArray8;
                            String string7 = string5;
                            String string8 = string6;
                            Object[] objectArray12 = new Object[4];
                            objectArray12[3] = objectArray11;
                            objectArray12[2] = string7;
                            objectArray12[1] = string8;
                            objectArray12[0] = l17;
                            ChatUtility.g(objectArray12);
                        } else {
                            Object[] objectArray13 = new Object[2];
                            objectArray13[1] = l13;
                            objectArray13[0] = string2;
                            ChatUtility.b(objectArray13);
                        }
                    }
                }
            }
            ++n13;
        }
        return;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     */
    // removed duplicate method

    public String a() {
        return this.a;
    }

    @Override
    // removed duplicate method

    /*
     * WARNING - void declaration
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        Object object2;
        block15: {
            block16: {
                Object object3;
                int n;
                block13: {
                    block14: {
                        long l = f ^ 0x569E9276C55L;
                        n = tS.b();
                        try {
                            object3 = this;
                            if (n == 0) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            try {
                                throw tS.a((Exception)numberFormatException);
                            }
                            catch (NumberFormatException numberFormatException2) {
                                throw tS.a((Exception)numberFormatException2);
                            }
                        }
                        {
                            if (object3 != object) break block14;
                            return true;
                        }
                    }
                    object3 = object;
                }
                try {
                    if (object3 == null) return false;
                }
                catch (NumberFormatException numberFormatException) {
                    try {
                        throw tS.a((Exception)numberFormatException);
                    }
                    catch (NumberFormatException numberFormatException3) {
                        try {
                            throw tS.a((Exception)numberFormatException3);
                        }
                        catch (NumberFormatException numberFormatException4) {
                            throw tS.a((Exception)numberFormatException4);
                        }
                    }
                }
                {
                    object2 = this.getClass();
                    if (n == 0) break block15;
                    if (object2 == object.getClass()) break block16;
                    return false;
                }
            }
            object2 = object;
        }
        tS tS2 = (tS)object2;
        return Objects.equals(this.a, tS2.a);
    }

    public int hashCode() {
        return Objects.hash(this.a);
    }

    static {
        long l = f ^ 0x56CA22BA3FD5L;
        i = new HashMap(13);
        tS.c((int)90);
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

