/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.internal.Instances;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.StringDecryptor;
import dev.boze.client.jA;
import dev.boze.client.jB;
import dev.boze.client.jC;
import dev.boze.client.jD;
import dev.boze.client.jF;
import dev.boze.client.jH;
import dev.boze.client.jI;
import dev.boze.client.jK;
import dev.boze.client.jM;
import dev.boze.client.jO;
import dev.boze.client.jQ;
import dev.boze.client.jR;
import dev.boze.client.ju_;
import dev.boze.client.jv_;
import dev.boze.client.jw_;
import dev.boze.client.jx_;
import dev.boze.client.jy_;
import dev.boze.client.jz_;
import java.lang.invoke.CallSite;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

public class jE {
    private static final long a = 41196313701782L;
    private static final Map d = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    l = (Long)objectArray[0];
                    long l10 = (l = a ^ l) ^ 0xA6E399F7FD3L;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l10;
                    objectArray2[1] = new jx_();
                    objectArray2[0] = "capes";
                    jE.b(objectArray2);
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l10;
                    objectArray3[1] = new ChatUtility();
                    objectArray3[0] = "chat";
                    jE.b(objectArray3);
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = l10;
                    objectArray4[1] = new jz_();
                    objectArray4[0] = "entities";
                    jE.b(objectArray4);
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = l10;
                    objectArray5[1] = new jA();
                    objectArray5[0] = "friends";
                    jE.b(objectArray5);
                    Object[] objectArray6 = new Object[3];
                    objectArray6[2] = l10;
                    objectArray6[1] = new jI();
                    objectArray6[0] = "math";
                    jE.b(objectArray6);
                    Object[] objectArray7 = new Object[3];
                    objectArray7[2] = l10;
                    objectArray7[1] = new jQ();
                    objectArray7[0] = "world";
                    jE.b(objectArray7);
                    Object[] objectArray8 = new Object[3];
                    objectArray8[2] = l10;
                    objectArray8[1] = new jR();
                    objectArray8[0] = "worldRender";
                    jE.b(objectArray8);
                    Object[] objectArray9 = new Object[3];
                    objectArray9[2] = l10;
                    objectArray9[1] = new jB();
                    objectArray9[0] = "hudRender";
                    jE.b(objectArray9);
                    CallSite callSite = StringDecryptor.a("r", (long)656967815004122248L, (long)l);
                    Object[] objectArray10 = new Object[3];
                    objectArray10[2] = l10;
                    objectArray10[1] = new jO();
                    objectArray10[0] = "textRender";
                    jE.b(objectArray10);
                    Object[] objectArray11 = new Object[3];
                    objectArray11[2] = l10;
                    objectArray11[1] = new jw_();
                    objectArray11[0] = "billboard";
                    jE.b(objectArray11);
                    Object[] objectArray12 = new Object[3];
                    objectArray12[2] = l10;
                    objectArray12[1] = new jC();
                    objectArray12[0] = "input";
                    jE.b(objectArray12);
                    Object[] objectArray13 = new Object[3];
                    objectArray13[2] = l10;
                    objectArray13[1] = new jD();
                    objectArray13[0] = "interaction";
                    jE.b(objectArray13);
                    Object[] objectArray14 = new Object[3];
                    objectArray14[2] = l10;
                    objectArray14[1] = new jF();
                    objectArray14[0] = "inventory";
                    jE.b(objectArray14);
                    Object[] objectArray15 = new Object[3];
                    objectArray15[2] = l10;
                    objectArray15[1] = new jH();
                    objectArray15[0] = "json";
                    jE.b(objectArray15);
                    Object[] objectArray16 = new Object[3];
                    objectArray16[2] = l10;
                    objectArray16[1] = ModuleRegistry.a;
                    objectArray16[0] = "modules";
                    jE.b(objectArray16);
                    Object[] objectArray17 = new Object[3];
                    objectArray17[2] = l10;
                    objectArray17[1] = new jM();
                    objectArray17[0] = "rayCasting";
                    jE.b(objectArray17);
                    CallSite callSite2 = callSite;
                    Object[] objectArray18 = new Object[3];
                    objectArray18[2] = l10;
                    objectArray18[1] = new jv_();
                    objectArray18[0] = "autoMine";
                    jE.b(objectArray18);
                    Object[] objectArray19 = new Object[3];
                    objectArray19[2] = l10;
                    objectArray19[1] = new ju_();
                    objectArray19[0] = "autoCrystal";
                    jE.b(objectArray19);
                    Object[] objectArray20 = new Object[3];
                    objectArray20[2] = l10;
                    objectArray20[1] = new jK();
                    objectArray20[0] = "profiles";
                    jE.b(objectArray20);
                    Object[] objectArray21 = new Object[3];
                    objectArray21[2] = l10;
                    objectArray21[1] = new jy_();
                    objectArray21[0] = "colors";
                    jE.b(objectArray21);
                    if (callSite2 != null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)698652138542977594L, (long)l) == false) break block5;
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
            StringDecryptor.a("r", (boolean)bl, (long)679377042796579820L, (long)l);
        }
    }

    private static void b(Object[] objectArray) {
        String string = (String)objectArray[0];
        Object object = objectArray[1];
        ((Long)objectArray[2]).longValue();
        try {
            Field field = Instances.class.getDeclaredField(string);
            field.setAccessible(true);
            field.set(null, object);
        }
        catch (IllegalAccessException | NoSuchFieldException reflectiveOperationException) {
            Boze.a.error("Failed to initialize Boze instances, exiting");
            Minecraft.getInstance().exitWorldAndClose();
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

