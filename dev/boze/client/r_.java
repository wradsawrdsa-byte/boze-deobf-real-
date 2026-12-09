/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import com.sun.net.httpserver.HttpServer;
import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.sK;
import dev.boze.client.sa_;
import dev.boze.client.sb_;
import dev.boze.client.sd_;
import dev.boze.client.se_;
import dev.boze.client.sf_;
import dev.boze.client.sg_;
import dev.boze.client.sh_;
import dev.boze.client.ub_;
import dev.boze.client.uc_;
import dev.boze.client.wd_;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.util.Util;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class r_ {
    private static volatile HttpServer a;
    public static volatile Consumer b;
    private static final long c;
    private static final Map f;

    public static String a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "https://login.live.com/oauth20_authorize.srf?client_id=2cd47301-d033-4784-8f9c-a616ff9070ec&response_type=code&redirect_uri=http://127.0.0.1:30222&scope=XboxLive.signin%20offline_access&prompt=select_account";
    }

    // removed duplicate method

    public static void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Consumer consumer = (Consumer)objectArray[1];
        long l10 = (l = c ^ l) ^ 0x24AAD3584086L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = true;
        objectArray2[1] = l10;
        objectArray2[0] = consumer;
        r_.a(objectArray2);
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}
