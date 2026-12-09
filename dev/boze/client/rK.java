/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.Option;
import dev.boze.client.dF;
import dev.boze.client.fJ;
import dev.boze.client.le_;
import dev.boze.client.sQ;
import dev.boze.client.sY;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rK
extends Option {
    private static final long n = 4593426835177L;
    private static final Map q = new HashMap(13);

    public rK(String string, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
    }

    @Override
    public String b(Object[] objectArray) {
        return "";
    }

    @Override
    public String c(Object[] objectArray) {
        return "";
    }

    private void h(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = n ^ l) ^ 0x47720710564AL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - Legacy";
        objectArray2[0] = l10;
        ChatUtility.d(objectArray2);
    }

    private void i(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = n ^ l) ^ 0x120CF22F55CAL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - Legacy";
        objectArray2[0] = l10;
        ChatUtility.i(objectArray2);
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l10 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rK.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rK.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rK.g>"})).executes(commandContext -> {
            long l = n ^ 0x74A8E11A9D60L;
            long l10 = l ^ 0x87BBDFB2FE8L;
            boolean bl = Option.h();
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = "Legacy Configs: " + sY.a.size();
            this.h(objectArray);
            boolean bl2 = bl;
            for (String string : sY.a) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = " - (highlight)" + string;
                this.h(objectArray2);
                if (bl2) continue;
            }
            return 1;
        })));
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l10;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = fJ.a(new Object[0]);
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rK.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rK.a(new Object[]{((String)this.a(objectArray3)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rK.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rK.g>"})).then(((ArgumentBuilder)rK.a(objectArray4)).executes(commandContext -> {
            String string;
            long l;
            long l10;
            long l11;
            long l12;
            block5: {
                int n;
                long l13;
                long l14 = l13 = n ^ 0xD2974594FBFL;
                l12 = l14 ^ 0x54ECD4BC8ADL;
                long l15 = l14 ^ 0x420DF469A946L;
                l11 = l14 ^ 0x389001FC3C3L;
                l10 = l14 ^ 0x92F1EA276BCL;
                l = l14 ^ 0x71FA28B8FD37L;
                Object[] objectArray = new Object[2];
                objectArray[1] = "config";
                objectArray[0] = commandContext;
                string = fJ.a(objectArray);
                boolean bl = Option.g();
                try {
                    n = sY.a.contains(string);
                    if (bl) return n;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                {
                    if (n != 0) break block5;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l15;
                objectArray2[0] = "Config (highlight)" + string + "(default) doesn't exist";
                this.i(objectArray2);
                return 1;
            }
            String string2 = "v2.main." + string;
            String string3 = "v2.visuals." + string;
            String string4 = "v2.binds." + string;
            String string5 = "v2.client." + string;
            le_.x.y.d(new Object[]{string2});
            le_.x.z.d(new Object[]{string3});
            le_.x.A.d(new Object[]{string4});
            le_.x.B.d(new Object[]{string5});
            Object[] objectArray = new Object[3];
            objectArray[2] = dF.PROFILE;
            objectArray[1] = string;
            objectArray[0] = l11;
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = true;
            objectArray3[1] = l10;
            objectArray3[0] = sQ.a(objectArray);
            Boze.a(new Object[0]).a(objectArray3);
            Object[] objectArray4 = new Object[6];
            objectArray4[5] = string5;
            objectArray4[4] = string4;
            objectArray4[3] = l12;
            objectArray4[2] = string3;
            objectArray4[1] = string2;
            objectArray4[0] = false;
            sY.f(objectArray4);
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l;
            objectArray5[0] = "Migrated config " + string;
            this.h(objectArray5);
            return 1;
        }))));
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l10;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = fJ.a(new Object[0]);
        objectArray6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rK.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rK.a(new Object[]{((String)this.a(objectArray5)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rK.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rK.g>"})).then(((ArgumentBuilder)rK.a(objectArray6)).executes(commandContext -> {
            String string;
            long l;
            long l10;
            block5: {
                int n;
                long l11;
                long l12 = l11 = n ^ 0x7A05014A15FDL;
                l10 = l12 ^ 0x8C132B9CDF7L;
                long l13 = l12 ^ 0x3521817AF304L;
                l = l12 ^ 0x6D65DABA775L;
                Object[] objectArray = new Object[2];
                objectArray[1] = "config";
                objectArray[0] = commandContext;
                string = fJ.a(objectArray);
                boolean bl = Option.g();
                try {
                    n = sY.a.contains(string);
                    if (bl) return n;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                {
                    if (n != 0) break block5;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l13;
                objectArray2[0] = "Config (highlight)" + string + "(default) doesn't exist";
                this.i(objectArray2);
                return 1;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = dF.PROFILE;
            objectArray[1] = string;
            objectArray[0] = l10;
            sQ.g(objectArray);
            sY.a.remove(string);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = "Deleted config (highlight)" + string;
            this.h(objectArray3);
            return 1;
        }))));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return compoundTag;
    }

    public String d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        return "";
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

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

