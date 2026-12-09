/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.ChatUtility;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.lX;
import java.util.HashMap;
import java.util.Map;

public class ew_
extends ek_ {
    private static final long f = 81077799833617L;
    private static final Map i = new HashMap(13);

    public ew_() {
        super("cheststealer", "ChestStealer", "Manage ChestStealer filter list", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ew_.c>";
        literalArgumentBuilder.then(ew_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ew_.c>"}).then(ew_.a(objectArray2).executes(this::lambda$build$0)));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = StringArgumentType.greedyString();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ew_.c>";
        literalArgumentBuilder.then(ew_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ew_.c>"}).then(ew_.a(objectArray3).executes(this::lambda$build$1)));
        literalArgumentBuilder.then(ew_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ew_.c>"}).executes(commandContext -> {
            long l;
            long l10 = l = f ^ 0x79C7B2B3D757L;
            long l11 = l10 ^ 0x543410B74462L;
            long l12 = l10 ^ 0x2EBACC402BF7L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = new Object[0];
            objectArray[0] = "Names: " + lX.x.H.a(new Object[0]).size();
            this.d(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = lX.x.H.a(new Object[0]);
            ChatUtility.l(objectArray2);
            return 1;
        }));
        literalArgumentBuilder.then(ew_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ew_.c>"}).executes(commandContext -> {
            long l = f ^ 0x14BEEAE7DC1L;
            long l10 = l ^ 0x2CB84CAAEEF4L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all names...";
            this.d(objectArray);
            lX.x.H.b(new Object[0]);
            return 1;
        }));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$1(CommandContext var1_1) {
        block7: {
            v0 = var2_2 = ew_.f ^ 131143562251626L;
            var4_3 = v0 ^ 99736110882399L;
            var6_4 = v0 ^ 98640309389701L;
            var9_5 = StringArgumentType.getString(var1_1, "name");
            var8_6 = eU.e();
            try {
                if (var8_6 != 0) break block7;
            }
            catch (MatchException v1) {
                try {
                    throw new RuntimeException(v1);
                }
                catch (MatchException v2) {
                    throw new RuntimeException(v2);
                }
            }
            {
                if (!lX.x.H.i(new Object[]{var9_5})) { /* pseudo: GOTO lbl31 */ }
            }
            v3 = new Object[3];
            v3[2] = var4_3;
            v3[1] = new Object[0];
            v3[0] = "Removed " + var9_5;
            this.d(v3);
        }
        try {
            if (var8_6 == 0) return 1;
lbl31:
            // 2 sources

            v4 = new Object[3];
            v4[2] = var6_4;
            v4[1] = new Object[0];
            v4[0] = "Name not found!";
            this.f(v4);
            return 1;
        }
        catch (MatchException v5) {
            throw new RuntimeException(v5);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block7: {
            v0 = var2_2 = ew_.f ^ 11651507914627L;
            var4_3 = v0 ^ 43342427133110L;
            var6_4 = v0 ^ 40031546164076L;
            var8_5 = v0 ^ 103769180690124L;
            var11_6 = StringArgumentType.getString(var1_1, "name");
            var10_7 = eU.e();
            try {
                if (var10_7 != 0) break block7;
            }
            catch (MatchException v1) {
                try {
                    throw new RuntimeException(v1);
                }
                catch (MatchException v2) {
                    throw new RuntimeException(v2);
                }
            }
            {
                v3 = new Object[2];
                v3[1] = var8_5;
                v3[0] = var11_6;
                if (!lX.x.H.h(v3)) { /* pseudo: GOTO lbl36 */ }
            }
            v4 = new Object[3];
            v4[2] = var4_3;
            v4[1] = new Object[0];
            v4[0] = "Added " + var11_6;
            this.d(v4);
        }
        try {
            if (var10_7 == 0) return 1;
lbl36:
            // 2 sources

            v5 = new Object[3];
            v5[2] = var6_4;
            v5[1] = new Object[0];
            v5[0] = "Name not found!";
            this.f(v5);
            return 1;
        }
        catch (MatchException v6) {
            throw new RuntimeException(v6);
        }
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

