/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import java.io.File;
import java.lang.invoke.CallSite;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class r0 {
    private static final long a = 34960973420067L;
    private static final Map d = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static File a(Object[] objectArray) {
        long l;
        block42: {
            String string;
            String string2;
            CallSite callSite;
            block40: {
                long l10;
                block41: {
                    boolean bl;
                    String string3;
                    block44: {
                        block45: {
                            String string4;
                            block46: {
                                block39: {
                                    block38: {
                                        long l11 = (Long)objectArray[0];
                                        long l12 = l11 = a ^ l11;
                                        l10 = l12 ^ 0x2140C2BC0626L;
                                        l = l12 ^ 0x3F2C50C1D353L;
                                        string3 = System.getProperty("os.name").toLowerCase(Locale.ROOT);
                                        callSite = StringDecryptor.a("r", (long)6177047261660040772L, (long)l11);
                                        bl = string3.contains("win");
                                        if (callSite != null) break block44;
                                        if (!bl) break block45;
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = "APPDATA";
                                        objectArray2[0] = l10;
                                        String string5 = r0.b(objectArray2);
                                        try {
                                            if (string5.isEmpty()) break block38;
                                            return Paths.get(string5, "Boze").toFile();
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                    }
                                    Object[] objectArray3 = new Object[2];
                                    objectArray3[1] = "USERPROFILE";
                                    objectArray3[0] = l10;
                                    String string6 = r0.b(objectArray3);
                                    try {
                                        if (string6.isEmpty()) break block39;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    string4 = string6;
                                    break block46;
                                }
                                string4 = System.getProperty("user.home", "");
                            }
                            String string7 = string4;
                            return Paths.get(string7, "AppData", "Boze").toFile();
                        }
                        bl = string3.contains("mac");
                    }
                    if (callSite == null) {
                        if (bl) {
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l;
                            String string8 = r0.a(objectArray4);
                            return Paths.get(string8, "Library", "Application Support", "Boze").toFile();
                        }
                        bl = string3.contains("nix");
                    }
                    if (!bl) {
                        try {
                            string2 = string3;
                            if (callSite != null) break block40;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (string2.contains("nux")) break block41;
                        String string9 = string3;
                        if (!string9.contains("aix")) break block42;
                    }
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "XDG_DATA_HOME";
                objectArray5[0] = l10;
                string2 = r0.b(objectArray5);
            }
            String string10 = string = string2;
            if (callSite == null) {
                block43: {
                    try {
                        if (string10.isEmpty()) break block43;
                        return Paths.get(string, "boze").toFile();
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l;
                string10 = r0.a(objectArray6);
            }
            String string11 = string10;
            return Paths.get(string11, ".local", "share", "boze").toFile();
        }
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l;
        String string = r0.a(objectArray7);
        return Paths.get(string, ".boze").toFile();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static String b(Object[] objectArray) {
        String string;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                String string2 = (String)objectArray[1];
                l = a ^ l;
                String string3 = System.getenv(string2);
                CallSite callSite = StringDecryptor.a("r", (long)-8810033408302309823L, (long)l);
                string = string3;
                if (callSite != null) break block2;
                if (string == null) break block3;
                string = string3;
                break block2;
            }
            string = "";
        }
        return string;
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

