/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.kt_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;

public class ku_
extends kt_ {
    public static final ku_ Q;
    private static final long R;
    private static final Map U;

    public ku_() {
        long l = R ^ 0x39F55DC68C5L;
        long l10 = l ^ 0x1FB87929F17FL;
        long l11 = l10 >>> 16;
        int n = (int)(l10 << 48 >>> 48);
        super(l11, "Biome", "Shows your current biome", (char)n);
    }

    @Override
    public String d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5975498557984654381L, (long)l);
    }

    @Override
    public String e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/ku_.e>";
    }

    private String f(Object[] objectArray) {
        BlockPos blockPos = ku_.l.player.blockPosition();
        Holder<Biome> holder = ku_.l.level.getBiome(blockPos);
        return holder.unwrap().map(resourceKey -> {
            long l = R ^ 0x2FA677534BCEL;
            long l10 = l ^ 0x27D1FD070B82L;
            Object[] objectArray = new Object[2];
            objectArray[1] = resourceKey.identifier().getPath();
            objectArray[0] = l10;
            return StringDecryptor.a("r", (Object)objectArray, (long)-57396403340900641L, (long)l);
        }, biome -> "Unknown");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String a(Object[] objectArray) {
        String string;
        block15: {
            long l = (Long)objectArray[0];
            String string2 = (String)objectArray[1];
            l = R ^ l;
            StringBuilder stringBuilder = new StringBuilder();
            boolean bl = true;
            CallSite callSite = StringDecryptor.a("r", (long)5028348571643928525L, (long)l);
            int n = 0;
            while (n < string2.length()) {
                CallSite callSite2;
                block18: {
                    block19: {
                        char c;
                        StringBuilder stringBuilder2;
                        block20: {
                            char c10;
                            block17: {
                                boolean bl2;
                                block16: {
                                    string = string2;
                                    if (callSite == null) break block15;
                                    c10 = string.charAt(n);
                                    if (l > 0L) {
                                        try {
                                            if (c10 != '\u0000') break block16;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        stringBuilder.append('\u0000');
                                        bl = true;
                                    }
                                    callSite2 = callSite;
                                    if (l <= 0L) break block18;
                                    if (callSite2 != null) break block19;
                                }
                                try {
                                    stringBuilder2 = stringBuilder;
                                    bl2 = bl;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (!bl2) break block17;
                                c = Character.toUpperCase(c10);
                                break block20;
                            }
                            c = c10;
                        }
                        stringBuilder2.append(c);
                        bl = false;
                    }
                    ++n;
                    callSite2 = callSite;
                }
                if (callSite2 != null) continue;
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    static {
        R = 32374717067635L;
        U = new HashMap(13);
        Q = new ku_();
    }

    private static String d(byte[] byArray) {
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

