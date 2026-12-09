/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.rN;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class la_
extends Module {
    public static final la_ x;
    private final BooleanOption y;
    public final BooleanOption z;
    public final rN A;
    private static final long B;
    private static final Map E;

    private la_() {
        long l = B ^ 0x219B2E15488AL;
        long l10 = l ^ 0x7AE3E86BDECBL;
        super("Media", "Hide players' names/skins", ModuleCategory.Client, l10);
        this.y = new BooleanOption("NameProtect", true, "Hide player's names in nametags");
        this.z = new BooleanOption("SkinProtect", true, "Hide player's skins");
        this.A = new rN("Usernames", "Protected names/skins");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(Object[] objectArray) {
        String string;
        block20: {
            String string2;
            block19: {
                string2 = (String)objectArray[0];
                long l = (Long)objectArray[1];
                l = B ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)-8281680568525000373L, (long)l);
                Object object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-8107141247816718624L, (long)l);
                if (callSite != false) {
                    try {
                        if (object == false) break block19;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = la_.x.y.a();
                }
                if (callSite != false) {
                    try {
                        if (object == false) break block19;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = la_.x.A.a(new Object[0]).isEmpty();
                }
                if (object == false) {
                    String string3 = string2.toLowerCase(Locale.ROOT);
                    for (Map.Entry entry : la_.x.A.a(new Object[0]).entrySet()) {
                        int n;
                        String string4 = (String)entry.getKey();
                        string = string3;
                        if (callSite == false) break block20;
                        Object object2 = n = string.indexOf(string4);
                        if (l > 0L) {
                            if (object2 != -1) {
                                String string5;
                                block21: {
                                    StringBuilder stringBuilder = new StringBuilder();
                                    int n10 = 0;
                                    while (n != -1) {
                                        stringBuilder.append(string2, n10, n);
                                        stringBuilder.append((String)entry.getValue());
                                        n10 = n + string4.length();
                                        string5 = string3;
                                        if (l > 0L) {
                                            n = string5.indexOf(string4, n10);
                                            continue;
                                        }
                                        break block21;
                                    }
                                    stringBuilder.append(string2, n10, string2.length());
                                    string2 = stringBuilder.toString();
                                    string5 = string2.toLowerCase(Locale.ROOT);
                                }
                                string3 = string5;
                            }
                            object2 = callSite;
                        }
                        if (object2 != 0) continue;
                    }
                }
            }
            string = string2;
        }
        return string;
    }

    static {
        B = 49201346336653L;
        E = new HashMap(13);
        x = new la_();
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

