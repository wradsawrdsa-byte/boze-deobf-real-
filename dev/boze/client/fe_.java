/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ek_;
import dev.boze.client.od_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;

public class fe_
extends ek_ {
    private static final long f = 60116659354049L;
    private static final Map i = new HashMap(13);

    public fe_() {
        super("relog", "Relog", "Disconnect and reconnect to the server", new String[]{"reconnect"});
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l = f ^ 0x5F6F141214ECL;
            long l10 = l ^ 0x4020F926559L;
            Object[] objectArray = new Object[2];
            objectArray[1] = 0.0;
            objectArray[0] = l10;
            this.g(objectArray);
            return 1;
        });
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = DoubleArgumentType.doubleArg(0.0, 60.0);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fe_.c>";
        literalArgumentBuilder.then(fe_.a(objectArray2).executes(commandContext -> {
            long l = f ^ 0x237E53F3F352L;
            long l10 = l ^ 0x7813487382E7L;
            double d = DoubleArgumentType.getDouble(commandContext, "delay");
            Object[] objectArray = new Object[2];
            objectArray[1] = d;
            objectArray[0] = l10;
            this.g(objectArray);
            return 1;
        }));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        ServerAddress serverAddress;
        ServerData serverData;
        ClientPacketListener clientPacketListener;
        double d;
        long l;
        block47: {
            ServerData serverData2;
            long l10;
            block46: {
                CallSite callSite;
                long l11;
                block49: {
                    block45: {
                        ServerData serverData3;
                        block48: {
                            block44: {
                                l = (Long)objectArray[0];
                                d = (Double)objectArray[1];
                                long l12 = l = f ^ l;
                                l11 = l12 ^ 0x3C203F1E654BL;
                                l10 = l12 ^ 0x3F23DCF1B291L;
                                serverData2 = fe_.l.getCurrentServer();
                                callSite = StringDecryptor.a("r", (long)8481767889244865500L, (long)l);
                                ServerData serverData4 = serverData2;
                                if (callSite != false) {
                                    block43: {
                                        try {
                                            if (serverData4 == null) break block43;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        ServerData serverData5 = serverData2;
                                        if (serverData5.ip == null) break block43;
                                        ServerData serverData6 = serverData2;
                                        if (!serverData6.ip.isEmpty()) break block44;
                                    }
                                    serverData4 = ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)8403740232761958854L, (long)l))).e.a;
                                }
                                serverData2 = serverData4;
                            }
                            serverData3 = serverData2;
                            if (callSite == false) break block48;
                            if (serverData3 == null) break block45;
                            serverData3 = serverData2;
                        }
                        String string = serverData3.ip;
                        if (callSite != false) {
                            try {
                                if (string == null) break block45;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            string = serverData2.ip;
                        }
                        if (!string.isEmpty()) break block49;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l11;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "No server info available to reconnect to.";
                    this.f(objectArray2);
                    return;
                }
                clientPacketListener = fe_.l.getConnection();
                if (callSite == false) return;
                try {
                    if (clientPacketListener != null) break block46;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l11;
                objectArray3[1] = new Object[0];
                objectArray3[0] = "Not connected to a server.";
                this.f(objectArray3);
                return;
            }
            serverData = serverData2;
            serverAddress = ServerAddress.parseString(serverData2.ip);
            try {
                if (!(d > 0.0)) break block47;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l10;
            objectArray4[1] = new Object[]{d};
            objectArray4[0] = "Relogging in %.1fs...";
            this.d(objectArray4);
        }
        StringDecryptor.a("\u00fd", (Object)clientPacketListener.getConnection(), (Object)StringDecryptor.a("r", "Relogging...", (long)8456397954027562038L, (long)l), (long)8555224363076358709L, (long)l);
        StringDecryptor.a("\u00fd", (Object)clientPacketListener.getConnection(), (long)8582310730321768126L, (long)l);
        StringDecryptor.a("\u00fd", (Object)clientPacketListener.getConnection(), (long)8368763878084086490L, (long)l);
        if (d <= 0.0) {
            ConnectScreen.startConnecting(new TitleScreen(), fe_.l, serverAddress, serverData, false, null);
            return;
        }
        long l13 = (long)(d * 1000.0);
        ServerData serverData7 = serverData;
        ServerAddress serverAddress2 = serverAddress;
        long l14 = l13;
        Thread thread = new Thread(() -> {
            try {
                Thread.sleep(l14);
            }
            catch (InterruptedException interruptedException) {
                return;
            }
            ServerData serverData2 = serverData7;
            ServerAddress serverAddress2 = serverAddress2;
            fe_.l.execute(() -> ConnectScreen.startConnecting(new TitleScreen(), l, serverAddress2, serverData2, false, null));
        });
        thread.setName("Boze-Relog");
        thread.setDaemon(true);
        thread.start();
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

