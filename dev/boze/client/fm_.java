/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.resolver.ServerAddress;

public class fm_
extends ek_ {
    private static final long f = 10988971173816L;
    private static final Map i = new HashMap(13);

    public fm_() {
        super("server", "Server", "See server info", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(this::lambda$build$0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block17: {
            v0 = var2_2 = fm_.f ^ 112463780666115L;
            var4_3 = v0 ^ 9872898091077L;
            var6_4 = v0 ^ 13165508870047L;
            var8_5 = eU.a();
            v1 = fm_.l;
            if (var8_5 == 0) break block17;
            {
                if (true) { // pseudo catch (UnknownHostException v2)
                    throw fm_.a((UnknownHostException)v2);
                }
                // pseudo: try [egrp 1[TRYBLOCK] [3 : 43->100)] {
lbl17:
                // 1 sources

                if (v1.hasSingleplayerServer()) {
                    v3 = new Object[3];
                    v3[2] = var4_3;
                    v3[1] = new Object[0];
                    v3[0] = "You're not connected to a server";
                    this.f(v3);
                }
            }
lbl25:
            // 1 sources

            if (true) { // pseudo catch (UnknownHostException v4)
                throw fm_.a((UnknownHostException)v4);
            }
            v1 = fm_.l;
        }
        var9_6 = v1.getCurrentServer();
        if (var8_5 == 0) return 1;
        {
            if (true) { // pseudo catch (UnknownHostException v5)
                throw fm_.a((UnknownHostException)v5);
            }
            // pseudo: try [egrp 3[TRYBLOCK] [7 : 123->179)] {
lbl40:
            // 1 sources

            if (var9_6 == null) {
                v6 = new Object[3];
                v6[2] = var4_3;
                v6[1] = new Object[0];
                v6[0] = "Couldn't get current server info";
                this.f(v6);
                return 1;
            }
        }
lbl49:
        // 1 sources

        if (true) { // pseudo catch (UnknownHostException v7)
            throw fm_.a((UnknownHostException)v7);
        }
        var10_7 = "";
        try {
            var10_7 = InetAddress.getByName(var9_6.ip).getHostAddress();
        }
        catch (UnknownHostException var11_8) {
            var10_7 = var9_6.ip;
        }
        try {
            v8 = new Object[3];
            v8[2] = var6_4;
            v8[1] = new Object[0];
            v8[0] = "IP: " + var10_7;
            this.d(v8);
            v9 = this;
            v10 = "Port: " + ServerAddress.parseString(var9_6.ip).getPort();
            v11 = new Object[]{};
        }
        catch (UnknownHostException v12) {
            try {
                throw fm_.a((UnknownHostException)v12);
            }
            catch (UnknownHostException v13) {
                throw fm_.a((UnknownHostException)v13);
            }
        }
        {
            v14 = new Object[3];
            v14[2] = var6_4;
            v14[1] = v11;
            v14[0] = v10;
            v9.d(v14);
            if (fm_.l.getConnection().serverBrand() == null) return 1;
        }
        v15 = new Object[3];
        v15[2] = var6_4;
        v15[1] = new Object[]{};
        v15[0] = "Brand: " + fm_.l.getConnection().serverBrand();
        this.d(v15);
        return 1;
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

