/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.ChatUtility;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.k9;
import dev.boze.client.tF;
import dev.boze.client.vb_;
import dev.boze.client.wb_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class tM {
    public static final tM a;
    private final Map b = new ConcurrentHashMap();
    private final AtomicInteger c = new AtomicInteger(1);
    private static final long d;
    private static final Map g;

    private tM() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            JsonObject jsonObject = (JsonObject)objectArray[1];
            long l10 = l = d ^ l;
            long l11 = l10 ^ 0x3AA0F94F2866L;
            long l12 = l10 ^ 0x148FBDB9BFC7L;
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = "?";
            objectArray2[2] = "from";
            objectArray2[1] = l11;
            objectArray2[0] = jsonObject;
            String string = tM.a(objectArray2);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = "shared";
            objectArray3[2] = "name";
            objectArray3[1] = l11;
            objectArray3[0] = jsonObject;
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l12;
            objectArray4[1] = "x";
            objectArray4[0] = jsonObject;
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l12;
            objectArray5[1] = "y";
            objectArray5[0] = jsonObject;
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = l12;
            objectArray6[1] = "z";
            objectArray6[0] = jsonObject;
            Object[] objectArray7 = new Object[4];
            objectArray7[3] = "overworld";
            objectArray7[2] = "dim";
            objectArray7[1] = l11;
            objectArray7[0] = jsonObject;
            Object[] objectArray8 = new Object[4];
            objectArray8[3] = "";
            objectArray8[2] = "ip";
            objectArray8[1] = l11;
            objectArray8[0] = jsonObject;
            vb_ vb_2 = new vb_(tM.a(objectArray3), tM.a(objectArray4), tM.a(objectArray5), tM.a(objectArray6), tM.a(objectArray7), tM.a(objectArray8));
            CallSite callSite = StringDecryptor.a("r", (long)6602648049448583842L, (long)l);
            int n = this.c.getAndIncrement();
            this.b.put(n, new wb_(string, vb_2));
            String string2 = k9.x.y.b(new Object[0]);
            try {
                int n10 = n;
                String string3 = string2;
                vb_ vb_3 = vb_2;
                String string4 = string;
                Minecraft.getInstance().execute(() -> {
                    Object object;
                    String string3;
                    int n10;
                    int n11;
                    int n12;
                    String string4;
                    String string5;
                    long l;
                    long l10;
                    block7: {
                        String string6;
                        block5: {
                            block6: {
                                long l11;
                                long l12 = l11 = d ^ 0x36AB759E2030L;
                                l10 = l12 ^ 0x560EAB8A7F98L;
                                l = l12 ^ 0xC4037AF521AL;
                                Module[] moduleArray = tF.b();
                                try {
                                    string5 = string4;
                                    string4 = vb_2.a;
                                    n12 = vb_2.b;
                                    n11 = vb_2.c;
                                    n10 = vb_2.d;
                                    string3 = vb_2.e.replace("_", " ");
                                    string6 = vb_2.f;
                                    if (moduleArray == null) break block5;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    try {
                                        throw tM.a((NumberFormatException)numberFormatException);
                                    }
                                    catch (NumberFormatException numberFormatException2) {
                                        throw tM.a((NumberFormatException)numberFormatException2);
                                    }
                                }
                                {
                                    if (!string6.isEmpty()) break block6;
                                }
                                object = "";
                                break block7;
                            }
                            string6 = vb_2.f;
                        }
                        object = " on " + string6;
                    }
                    String string7 = object;
                    String string8 = string3;
                    int n13 = n10;
                    int n14 = n11;
                    int n15 = n12;
                    String string9 = string4;
                    Object[] objectArray = new Object[4];
                    objectArray[3] = l;
                    objectArray[2] = string3 + "/waypoint accept " + n10;
                    objectArray[1] = ChatFormatting.GREEN;
                    objectArray[0] = "[Accept]";
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = l;
                    objectArray2[2] = string3 + "/waypoint deny " + n10;
                    objectArray2[1] = ChatFormatting.RED;
                    objectArray2[0] = "[Deny]";
                    MutableComponent mutableComponent = Component.literal(string5 + " shared waypoint '" + string9 + "' (X" + n15 + " Y" + n14 + " Z" + n13 + " in " + string8 + string7 + ") ").withStyle(ChatFormatting.AQUA).append(tM.a(objectArray)).append(Component.literal(" ")).append(tM.a(objectArray2));
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = mutableComponent;
                    objectArray3[1] = l10;
                    objectArray3[0] = "IRC";
                    ChatUtility.j(objectArray3);
                });
                if (callSite != null) break block5;
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw StringDecryptor.a("r", (Object)numberFormatException, (long)6528492396242386935L, (long)l);
                }
                catch (NumberFormatException numberFormatException2) {
                    throw StringDecryptor.a("r", (Object)numberFormatException2, (long)6528492396242386935L, (long)l);
                }
            }
            {
                StringDecryptor.a("r", (StringDecryptor.a("r", (long)6498380201667307674L, (long)l) == false ? 1 : 0) != 0, (long)6615497651067836751L, (long)l);
            }
        }
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    public void b(Object[] objectArray) {
        this.b.clear();
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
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
    // removed duplicate method

    static {
        d = 74355282959612L;
        g = new HashMap(13);
        a = new tM();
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

