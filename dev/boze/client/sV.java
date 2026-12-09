/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lc_;
import dev.boze.client.t__;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sV {
    private static boolean a;
    private static final long b;
    private static final Map e;

    public static void a(Object[] objectArray) {
        a = true;
    }

    public static void b(Object[] objectArray) {
        a = false;
    }

    // removed duplicate method

    /*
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
    public static boolean c(Object[] objectArray) {
        String string = (String)objectArray[0];
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l = b ^ l;
        long l11 = l10 ^ 0x205B459E3354L;
        long l12 = l10 ^ 0x7FFF6C2A50A3L;
        CallSite callSite = StringDecryptor.a("r", (long)194697096799981495L, (long)l);
        Object object = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)new Object[0], (long)282167169901147899L, (long)l);
        if (callSite != false) {
            block10: {
                try {
                    if (object == false) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                CompoundTag compoundTag2 = compoundTag;
                if (compoundTag2 != null) {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = compoundTag;
                    objectArray2[0] = l12;
                    String string2 = sV.b(objectArray2);
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = string2;
                    objectArray3[1] = l11;
                    objectArray3[0] = string;
                    return sV.f(objectArray3);
                }
            }
            object = true;
        }
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        CompoundTag compoundTag = (CompoundTag)objectArray[2];
        long l10 = l = b ^ l;
        long l11 = l10 ^ 0x7C50F934AC10L;
        long l12 = l10 ^ 0x55752BBD5310L;
        CallSite callSite = StringDecryptor.a("r", (long)-7106669982550844617L, (long)l);
        Object object = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)new Object[0], (long)-7156737126139778625L, (long)l);
        if (callSite == false) {
            block10: {
                try {
                    if (object == false) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                CompoundTag compoundTag2 = compoundTag;
                if (compoundTag2 != null) {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l12;
                    objectArray2[0] = compoundTag;
                    String string2 = sV.a(objectArray2);
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = string2;
                    objectArray3[1] = l11;
                    objectArray3[0] = string;
                    return sV.f(objectArray3);
                }
            }
            object = true;
        }
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean e(Object[] objectArray) {
        long l;
        int n;
        long l10;
        CompoundTag compoundTag;
        String string;
        block12: {
            Object object;
            block11: {
                Module module = (Module)objectArray[0];
                long l11 = (Long)objectArray[1];
                string = (String)objectArray[2];
                compoundTag = (CompoundTag)objectArray[3];
                long l12 = l11 = b ^ l11;
                l10 = l12 ^ 0x684F44FBA3DBL;
                long l13 = l12 ^ 0x430A9AA6C8EFL;
                n = (int)(l13 >>> 32);
                l = l13 << 32 >>> 32;
                CallSite callSite = StringDecryptor.a("r", (long)-7878170884996918020L, (long)l11);
                object = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)new Object[0], (long)-7825781021015955852L, (long)l11);
                if (callSite != false) return (boolean)object;
                try {
                    if (object == false) break block11;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (compoundTag == null) break block11;
                if (module == lc_.x) break block12;
            }
            object = true;
            return (boolean)object;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = n;
        objectArray2[0] = compoundTag;
        String string2 = sV.c(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = string2;
        objectArray3[1] = l10;
        objectArray3[0] = string;
        return sV.f(objectArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean f(Object[] objectArray) {
        String string;
        long l;
        String string2;
        String string3;
        block12: {
            String string4;
            CallSite callSite;
            block10: {
                long l10;
                block11: {
                    string3 = (String)objectArray[0];
                    l10 = (Long)objectArray[1];
                    string2 = (String)objectArray[2];
                    l = (l10 = b ^ l10) ^ 0x61834C72D458L;
                    callSite = StringDecryptor.a("r", (long)7019059061702683756L, (long)l10);
                    string4 = string2;
                    if (callSite == false) break block10;
                    if (string4 != null) break block11;
                    return true;
                }
                string4 = ((Enum)((Object)StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)new Object[0], (long)7004835542578356480L, (long)l10))).name();
            }
            string = string4;
            boolean bl = string2.equalsIgnoreCase(string);
            if (callSite == false) return bl;
            if (!bl) break block12;
            return true;
        }
        String string5 = string;
        String string6 = string2;
        String string7 = string3;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = "Refused to load (highlight)" + string7 + "(default): it selects mode (highlight)" + string6 + "(default), but mode is locked to (highlight)" + string5 + "(default). Use (highlight).unlock(default) first.";
        objectArray2[1] = "Mode Lock";
        objectArray2[0] = l;
        ChatUtility.i(objectArray2);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    static {
        b = 42495317135503L;
        e = new HashMap(13);
        a = false;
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

