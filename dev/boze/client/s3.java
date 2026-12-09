/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lN;
import dev.boze.client.od_;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class s3 {
    private final FileWriter a;
    private static final long b = 68167086690065L;
    private static final Map e = new HashMap(13);

    public s3(FileWriter fileWriter) {
        this.a = fileWriter;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    l = (Long)objectArray[0];
                    long l10 = (l = b ^ l) ^ 0x4D0590804222L;
                    int n = (int)(l10 >>> 48);
                    int n10 = (int)(l10 << 16 >>> 32);
                    int n11 = (int)(l10 << 48 >>> 48);
                    CallSite callSite = StringDecryptor.a("r", (long)-5410859348541380601L, (long)l);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "# Features";
                    this.e(objectArray2);
                    Object[] objectArray3 = new Object[4];
                    objectArray3[3] = (int)((short)n11);
                    objectArray3[2] = n10;
                    objectArray3[1] = ModuleCategory.Combat;
                    objectArray3[0] = (int)((char)n);
                    this.b(objectArray3);
                    Object[] objectArray4 = new Object[4];
                    objectArray4[3] = (int)((short)n11);
                    objectArray4[2] = n10;
                    objectArray4[1] = ModuleCategory.Misc;
                    objectArray4[0] = (int)((char)n);
                    this.b(objectArray4);
                    CallSite callSite2 = callSite;
                    Object[] objectArray5 = new Object[4];
                    objectArray5[3] = (int)((short)n11);
                    objectArray5[2] = n10;
                    objectArray5[1] = ModuleCategory.Movement;
                    objectArray5[0] = (int)((char)n);
                    this.b(objectArray5);
                    Object[] objectArray6 = new Object[4];
                    objectArray6[3] = (int)((short)n11);
                    objectArray6[2] = n10;
                    objectArray6[1] = ModuleCategory.Legit;
                    objectArray6[0] = (int)((char)n);
                    this.b(objectArray6);
                    Object[] objectArray7 = new Object[4];
                    objectArray7[3] = (int)((short)n11);
                    objectArray7[2] = n10;
                    objectArray7[1] = ModuleCategory.Render;
                    objectArray7[0] = (int)((char)n);
                    this.b(objectArray7);
                    Object[] objectArray8 = new Object[4];
                    objectArray8[3] = (int)((short)n11);
                    objectArray8[2] = n10;
                    objectArray8[1] = ModuleCategory.Hud;
                    objectArray8[0] = (int)((char)n);
                    this.b(objectArray8);
                    Object[] objectArray9 = new Object[4];
                    objectArray9[3] = (int)((short)n11);
                    objectArray9[2] = n10;
                    objectArray9[1] = ModuleCategory.Graph;
                    objectArray9[0] = (int)((char)n);
                    this.b(objectArray9);
                    Object[] objectArray10 = new Object[4];
                    objectArray10[3] = (int)((short)n11);
                    objectArray10[2] = n10;
                    objectArray10[1] = ModuleCategory.Client;
                    objectArray10[0] = (int)((char)n);
                    this.b(objectArray10);
                    if (callSite2 != null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)-5307352629213237808L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-5294048028236467194L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        block11: {
            int n = (Integer)objectArray[0];
            ModuleCategory moduleCategory = (ModuleCategory)((Object)objectArray[1]);
            int n10 = (Integer)objectArray[2];
            int n11 = (Integer)objectArray[3];
            long l = ((long)n << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
            long l10 = l ^ 0x54D4D5D21426L;
            CallSite callSite = StringDecryptor.a("r", (long)4169124813734569268L, (long)l);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = new Object[0];
            objectArray2[0] = "<details class=\"module-category-details\">";
            this.e(objectArray2);
            CallSite callSite2 = callSite;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = new Object[]{moduleCategory.toString()};
            objectArray3[0] = "<summary class=\"module-category\">%s</summary>";
            this.e(objectArray3);
            for (Module module : ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)4214539453871501083L, (long)l))).a) {
                Module module2;
                if (callSite2 == null) break block11;
                try {
                    module2 = module;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (module2.g != moduleCategory) {
                    continue;
                }
                if (module instanceof lN) continue;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = module;
                objectArray4[0] = l10;
                this.c(objectArray4);
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = new Object[0];
            objectArray5[0] = "\n</details>";
            this.e(objectArray5);
        }
    }

    private void c(Object[] objectArray) {
        block8: {
            CallSite callSite;
            long l;
            Module module;
            long l10;
            block6: {
                String string;
                block7: {
                    l10 = (Long)objectArray[0];
                    module = (Module)objectArray[1];
                    l = (l10 = b ^ l10) ^ 0x291A646B43DL;
                    CallSite callSite2 = StringDecryptor.a("r", (long)-2095055882319249917L, (long)l10);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "<details class=\"module-details\">";
                    this.e(objectArray2);
                    callSite = callSite2;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = new Object[]{module.c};
                    objectArray3[0] = "<summary class=\"module\">%s</summary>";
                    this.e(objectArray3);
                    string = module.e;
                    if (callSite == null) break block6;
                    if (!string.contains("\n")) break block7;
                    string = string.substring(0, string.indexOf("\n"));
                }
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = new Object[]{string};
                objectArray4[0] = "\n%s\n";
                this.e(objectArray4);
            }
            Iterator iterator = StringDecryptor.a("\u00fd", (Object)module, (Object)new Object[0], (long)-2150447399115687149L, (long)l10).iterator();
            while (iterator.hasNext()) {
                Option option = (Option)iterator.next();
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l;
                objectArray5[0] = option;
                this.d(objectArray5);
                if (callSite != null) {
                    continue;
                }
                break block8;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = new Object[0];
            objectArray6[0] = "\n</details>";
            this.e(objectArray6);
        }
    }

    private void d(Object[] objectArray) {
        block10: {
            String string;
            int n;
            Option option;
            block11: {
                Option option2;
                CallSite callSite;
                block8: {
                    block9: {
                        block6: {
                            block7: {
                                option = (Option)objectArray[0];
                                long l = (Long)objectArray[1];
                                l = b ^ l;
                                n = 0;
                                callSite = StringDecryptor.a("r", (long)-7367639776352090833L, (long)l);
                                option2 = option.e;
                                if (callSite == null) break block6;
                                if (option2 == null) break block7;
                                ++n;
                            }
                            option2 = option.g;
                        }
                        if (callSite == null) break block8;
                        if (option2 == null) break block9;
                        ++n;
                    }
                    option2 = option;
                }
                string = option2.b;
                if (callSite == null) break block10;
                if (!string.contains("\n")) break block11;
                string = string.substring(0, string.indexOf("\n"));
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = new Object[]{option.a, string};
            objectArray2[0] = "    ".repeat(n) + "- %s: %s";
            this.e(objectArray2);
        }
    }

    private void e(Object[] objectArray) {
        String string = (String)objectArray[0];
        Object[] objectArray2 = (Object[])objectArray[1];
        try {
            this.a.write(String.format(string, objectArray2) + "\n");
        }
        catch (IOException iOException) {
            // empty catch block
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

