/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.internal.interfaces.IProfiles;
import dev.boze.api.utility.ProfileHelper$ProfileCategory;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.StringDecryptor;
import dev.boze.client.jL;
import dev.boze.client.le_;
import dev.boze.client.sY;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashSet;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class jK
implements IProfiles {
    private static final long a = 46025210012851L;
    private static final long b;

    /*
     * Unable to fully structure code
     */
    @Override
    public String getSelectedProfile(ProfileHelper$ProfileCategory var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_5 = null;
        Object var7_4 = null;
        var2_2 = jK.a ^ 90530714914645L;
        var4_3 = var2_2 ^ 116175325417706L;
        var7_4 = "";
        var6_5 = ModuleRegistry.b();
        try {
            if (var6_5 != null) {
            }
            // pseudo: GOTO lbl19
        }
        catch (MatchException v0) {
            throw new RuntimeException(v0);
        }
        {
            // pseudo: switch (jL.a[var1_1.ordinal()])
        }
        // 1 sources

        {
            { // case 1:
                var7_4 = le_.x.y.b(new Object[0]);
lbl19:
                // 2 sources

                if (var6_5 != null) break;
            }
lbl20:
            // 2 sources

            { // case 2:
                var7_4 = le_.x.z.b(new Object[0]);
                if (var6_5 != null) break;
            }
lbl23:
            // 2 sources

            { // case 3:
                var7_4 = le_.x.A.b(new Object[0]);
                if (var6_5 != null) break;
            }
lbl26:
            // 2 sources

            { // case 4:
                var7_4 = le_.x.B.b(new Object[0]);
            }
        }
lbl28:
        // 5 sources

        v1 = new Object[2];
        v1[1] = var4_3;
        v1[0] = var7_4;
        return this.a(v1);
    }

    @Override
    public String[] getAvailableProfiles(ProfileHelper$ProfileCategory profileHelper$ProfileCategory) {
        String[] stringArray;
        block10: {
            HashSet hashSet;
            long l = a ^ 0x1D810730750AL;
            long l10 = l ^ 0x267E792A2AB5L;
            String[] stringArray2 = ModuleRegistry.b();
            switch (profileHelper$ProfileCategory) {
                case MAIN: {
                    hashSet = sY.b;
                    if (stringArray2 != null) break;
                }
                case VISUALS: {
                    hashSet = sY.c;
                    if (stringArray2 != null) break;
                }
                case BINDS: {
                    hashSet = sY.d;
                    if (stringArray2 != null) break;
                }
                case CLIENT: {
                    hashSet = sY.e;
                    if (stringArray2 != null) break;
                }
                default: {
                    hashSet = new HashSet();
                }
            }
            String[] stringArray3 = new String[hashSet.size()];
            int n = 0;
            for (String string : hashSet) {
                try {
                    stringArray = stringArray3;
                    if (stringArray2 != null) {
                        int n10 = n++;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l10;
                        objectArray[0] = string;
                        stringArray[n10] = this.a(objectArray);
                        continue;
                    }
                    break block10;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            stringArray = stringArray3;
        }
        return stringArray;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = a ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)6561865746319556230L, (long)l);
        String string2 = string;
        if (callSite == null) return string2;
        try {
            if (string2 == null) return "";
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl = string.isEmpty();
        if (bl) {
            return "";
        }
        int n = string.lastIndexOf((int)b);
        try {
            if (n == -1) return string;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (n == string.length() - 1) return string;
        return string.substring(n + 1);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x3EDFC9E98A54L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -4141151160703169314L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

