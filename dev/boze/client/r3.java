/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.yggdrasil.ProfileResult
 *  com.mojang.authlib.yggdrasil.ServicesKeyType
 *  com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService
 */
package dev.boze.client;

import com.google.gson.JsonObject;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.authlib.yggdrasil.ServicesKeyType;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dC;
import dev.boze.client.j9;
import dev.boze.client.mixin.FileCacheAccessor;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.mixin.PlayerSkinProviderAccessor;
import dev.boze.client.r7;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import net.minecraft.client.User;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import net.minecraft.client.gui.screens.social.RemoteFriendListUpdateHandler;
import net.minecraft.client.multiplayer.ProfileKeyPairManager;
import net.minecraft.client.multiplayer.chat.report.ReportEnvironment;
import net.minecraft.client.multiplayer.chat.report.ReportingContext;
import net.minecraft.client.renderer.texture.SkinTextureDownloader;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.server.Services;
import net.minecraft.util.SignatureValidator;
import net.minecraft.util.Util;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class r3
implements j9,
MinecraftAccess {
    public dC a;
    public String b;
    public final r7 c;
    private static final long h = 128277518808306L;
    private static final Map m;

    public r3(dC dC2, String string) {
        this.a = dC2;
        this.b = string;
        this.c = new r7();
    }

    public abstract boolean a(Object[] var1);

    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x37644BDD3758L;
        YggdrasilAuthenticationService yggdrasilAuthenticationService = new YggdrasilAuthenticationService(r3.l.getProxy());
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = yggdrasilAuthenticationService;
        r3.b(objectArray2);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String a() {
        String string;
        block5: {
            long l = h ^ 0x7C9C45853813L;
            CallSite callSite = StringDecryptor.a("r", (long)-3865050974288500088L, (long)l);
            string = this.c.a;
            if (callSite != false) return string;
            if (!string.isEmpty()) break block5;
            return this.b;
        }
        string = this.c.a;
        return string;
    }

    public dC a(Object[] objectArray) {
        return this.a;
    }

    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - void declaration
     */
    // removed duplicate method

    @Override
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static /* synthetic */ ProfileResult lambda$setSession$0() {
        return l.services().sessionService().fetchProfile(l.getUser().getProfileId(), true);
    }

    static {
        long l = h ^ 0x1093DD046235L;
        m = new HashMap(13);
        StringDecryptor.a("r", (int)0, (long)-7839793850083923803L, (long)l);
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

