/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.mA;
import dev.boze.client.r1;
import java.util.HashMap;
import java.util.Map;

public class eK
extends ek_ {
    private static final long f = 78281866763540L;
    private static final Map i = new HashMap(13);

    public eK() {
        super("drop", "Drop", "Drops your inventory, same as the inventory Drop button", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l;
            long l10;
            block5: {
                int n;
                long l11;
                long l12 = l11 = f ^ 0x639D3EFF048BL;
                long l13 = l12 ^ 0x78E254AD9587L;
                l10 = l12 ^ 0x40E193529ABBL;
                l = l12 ^ 0x14637816144AL;
                int n10 = eU.e();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l13;
                    n = r1.a(objectArray);
                    if (n10 != 0) return n;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (n != 0) break block5;
                return 1;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Dropping inventory";
            this.d(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            mA.x.z(objectArray2);
            return 1;
        });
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

