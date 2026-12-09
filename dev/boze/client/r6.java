/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService
 */
package dev.boze.client;

import com.mojang.authlib.Environment;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import de.florianmichael.waybackauthlib.WaybackAuthLib;
import dev.boze.client.ChatUtility;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dC;
import dev.boze.client.r3;
import java.util.Optional;
import net.minecraft.client.User;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class r6
extends r3 {
    private static final Environment e = new Environment("http://sessionserver.thealtening.com", "http://authserver.thealtening.com", "https://api.mojang.com", "The Altening");
    private static final YggdrasilAuthenticationService f = new YggdrasilAuthenticationService(l.getProxy(), e);
    private WaybackAuthLib g = null;

    public r6(String string) {
        super(dC.Altening, string);
    }

    @Override
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x4A5905A0DF87L;
        long l12 = l10 ^ 0x5DFF1799FC7FL;
        long l13 = l10 ^ 0x2116FFA1D228L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        this.g = this.a(objectArray2);
        try {
            this.g.logIn();
            this.c.a = this.g.getCurrentProfile().name();
            this.c.b = this.g.getCurrentProfile().id().toString();
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            this.c.a(objectArray3);
            return true;
        }
        catch (Exception exception) {
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = new Object[]{exception};
            objectArray4[1] = l12;
            objectArray4[0] = "Error while logging in with TheAltening";
            ChatUtility.h(objectArray4);
            return false;
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean b(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object var10_6 = null;
        Object var11_7 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block6: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2;
            var4_3 = v0 ^ 68063897466781L;
            var6_4 = v0 ^ 125331229498176L;
            var8_5 = v0 ^ 60903909046104L;
            var10_6 = StringDecryptor.a("r", (long)2818480163080567722L, (long)var2_2);
            v1 = this.g;
            if (var10_6 == false) { /* pseudo: GOTO lbl28 */ }
            {
                if (true) { // pseudo catch (Exception v2)
                    throw v2;
                }
            }
            if (v1 != null) break block6;
            return false;
        }
        v4 = new Object[2];
        v4[1] = var8_5;
        v4[0] = r6.f;
        r6.b(v4);
        try {
            v1 = this.g;
lbl28:
            // 2 sources

            v1.logIn();
            v5 = new Object[2];
            v5[1] = var6_4;
            v5[0] = new User(this.g.getCurrentProfile().name(), this.g.getCurrentProfile().id(), this.g.getAccessToken(), Optional.empty(), Optional.empty());
            r6.a(v5);
            return true;
        }
        catch (Exception var11_7) {
            v6 = new Object[3];
            v6[2] = new Object[]{var11_7};
            v6[1] = var4_3;
            v6[0] = "Error while logging in with TheAltening";
            ChatUtility.h(v6);
            return false;
        }
    }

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

