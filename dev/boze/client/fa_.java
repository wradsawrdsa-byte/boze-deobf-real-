/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ek_;
import dev.boze.client.le_;
import dev.boze.client.rK;
import dev.boze.client.rR;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class fa_
extends ek_ {
    private static final Map i = new HashMap(13);

    public fa_() {
        super("config", "Config", "Manage configs", new String[]{"configs"});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l10 = l;
        long l11 = l10 ^ 0x2FB790C662C2L;
        long l12 = l10 ^ 0x2FB790C662C2L;
        Iterator iterator = StringDecryptor.a("\u00fd", (Object)le_.x, (Object)new Object[0], (long)4562460769986225770L, (long)l).iterator();
        CallSite callSite = StringDecryptor.a("r", (long)4406267816643464015L, (long)l);
        while (iterator.hasNext()) {
            CallSite callSite2;
            block11: {
                block12: {
                    boolean bl;
                    Option option;
                    block9: {
                        Option option2;
                        block10: {
                            option = (Option)iterator.next();
                            bl = option instanceof rR;
                            if (callSite == false) break block9;
                            if (!bl) break block10;
                            rR rR2 = (rR)option;
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = literalArgumentBuilder;
                            objectArray2[0] = l11;
                            rR2.g(objectArray2);
                            callSite2 = callSite;
                            if (l < 0L) break block11;
                            if (callSite2 != false) break block12;
                        }
                        try {
                            option2 = option;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = option2 instanceof rK;
                    }
                    if (bl) {
                        rK rK2 = (rK)option;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = literalArgumentBuilder;
                        objectArray3[0] = l12;
                        rK2.g(objectArray3);
                    }
                }
                callSite2 = callSite;
            }
            if (callSite2 != false) continue;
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

