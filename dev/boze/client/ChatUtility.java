/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client;

import dev.boze.api.internal.interfaces.IChat;
import dev.boze.api.render.ClientColor;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.k4;
import dev.boze.client.mixininterfaces.IChatHud;
import dev.boze.client.qx_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import org.jetbrains.annotations.Nullable;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ChatUtility
implements MinecraftAccess,
IChat {
    private static Component a;
    public static GuiMessageTag b;
    private static final long d;
    private static final Map g;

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
                    l = d ^ l;
                    a = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", "<UNRESOLVED_ZKM_STRING:dev/boze/client/ChatUtility.a>", (long)5353747482426350369L, (long)l), (Object)StringDecryptor.a("\u00fd", (Object)Style.EMPTY, (int)0, (long)5393446774545435619L, (long)l), (long)5385704425536875696L, (long)l);
                    b = new GuiMessageTag(0, null, (Component)((Object)StringDecryptor.a("r", "<UNRESOLVED_ZKM_STRING:dev/boze/client/ChatUtility.a>", (long)5353747482426350369L, (long)l)), "<UNRESOLVED_ZKM_STRING:dev/boze/client/ChatUtility.a>");
                    CallSite callSite = StringDecryptor.a("r", (long)5214302048521113425L, (long)l);
                    if (StringDecryptor.a("r", (long)5377697893442228521L, (long)l) == false) break block6;
                    try {
                        if (callSite == false) break block5;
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
            StringDecryptor.a("r", (boolean)bl, (long)5412283166629546560L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        String string;
        block9: {
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = d ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-3555447112518124361L, (long)l);
            try {
                if (ChatUtility.l.isSameThread()) break block9;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            String string2 = string;
            ChatUtility.l.execute(() -> {
                long l = d ^ 0x7E8D988344B6L;
                long l10 = l ^ 0x36E565C789F0L;
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = string2;
                ChatUtility.b(objectArray);
            });
            return;
        }
        ChatUtility.l.gui.hud.getChat().addRecentChat(string);
        if (string.startsWith("/")) {
            ChatUtility.l.player.connection.sendCommand(string.substring(1));
            return;
        }
        ChatUtility.l.player.connection.sendChat(string);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    public static void c(Object[] objectArray) {
        String string = (String)objectArray[0];
        Object[] objectArray2 = (Object[])objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = d ^ l) ^ 0x32E6FEEED92FL;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = objectArray2;
        objectArray3[2] = l10;
        objectArray3[1] = string;
        objectArray3[0] = ChatFormatting.GRAY;
        ChatUtility.k(objectArray3);
    }

    public static void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        Object[] objectArray2 = (Object[])objectArray[3];
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x7CB8E0BCDDD5L;
        long l12 = l10 ^ 0x252598929A34L;
        long l13 = l10 ^ 0x5E154B5089E2L;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l12;
        objectArray4[0] = 255;
        ChatUtility.a(0, string, (Style)((Object)StringDecryptor.a("\u00fd", (Object)Style.EMPTY, (int)qx_.j.b.a(objectArray3).g(objectArray4), (long)7315318674727625919L, (long)l)), ChatFormatting.GRAY, string2, objectArray2, l13);
    }

    public static void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        String string = (String)objectArray[2];
        String string2 = (String)objectArray[3];
        Object[] objectArray2 = (Object[])objectArray[4];
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x121A1911538FL;
        long l12 = l10 ^ 0x4B87613F146EL;
        long l13 = l10 ^ 0x30B7B2FD07B8L;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l12;
        objectArray4[0] = 255;
        ChatUtility.a(n, string, (Style)((Object)StringDecryptor.a("\u00fd", (Object)Style.EMPTY, (int)qx_.j.b.a(objectArray3).g(objectArray4), (long)-1450346884298806555L, (long)l)), ChatFormatting.GRAY, string2, objectArray2, l13);
    }

    public static void f(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        Object[] objectArray2 = (Object[])objectArray[2];
        long l10 = (l = d ^ l) ^ 0x4C73E214B42FL;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = objectArray2;
        objectArray3[2] = l10;
        objectArray3[1] = string;
        objectArray3[0] = ChatFormatting.YELLOW;
        ChatUtility.k(objectArray3);
    }

    public static void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        Object[] objectArray2 = (Object[])objectArray[3];
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x41BD84AD73AFL;
        long l12 = l10 ^ 0x1820FC83344EL;
        long l13 = l10 ^ 0x63102F412798L;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l12;
        objectArray4[0] = 255;
        ChatUtility.a(0, string, (Style)((Object)StringDecryptor.a("\u00fd", (Object)Style.EMPTY, (int)qx_.j.b.a(objectArray3).g(objectArray4), (long)-3747269119507281211L, (long)l)), ChatFormatting.YELLOW, string2, objectArray2, l13);
    }

    public static void h(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        Object[] objectArray2 = (Object[])objectArray[2];
        long l10 = (l = d ^ l) ^ 0x448D9B052CBCL;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = objectArray2;
        objectArray3[2] = l10;
        objectArray3[1] = string;
        objectArray3[0] = ChatFormatting.RED;
        ChatUtility.k(objectArray3);
    }

    public static void i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        Object[] objectArray2 = (Object[])objectArray[3];
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x1A31C9528A24L;
        long l12 = l10 ^ 0x43ACB17CCDC5L;
        long l13 = l10 ^ 0x389C62BEDE13L;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l12;
        objectArray4[0] = 255;
        ChatUtility.a(0, string, (Style)((Object)StringDecryptor.a("\u00fd", (Object)Style.EMPTY, (int)qx_.j.b.a(objectArray3).g(objectArray4), (long)3635633168532747086L, (long)l)), ChatFormatting.RED, string2, objectArray2, l13);
    }

    public static void j(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        Component component = (Component)objectArray[2];
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x641C55633A43L;
        long l12 = l10 ^ 0x3D812D4D7DA2L;
        long l13 = l10 ^ 0x2941D5338F26L;
        int n = (int)(l13 >>> 56);
        int n10 = (int)(l13 << 8 >>> 32);
        int n11 = (int)(l13 << 40 >>> 40);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l12;
        objectArray3[0] = 255;
        ChatUtility.a(0, string, (byte)n, (Style)((Object)StringDecryptor.a("\u00fd", (Object)Style.EMPTY, (int)qx_.j.b.a(objectArray2).g(objectArray3), (long)-9073870104483855575L, (long)l)), n10, n11, component);
    }

    public static void k(Object[] objectArray) {
        ChatFormatting chatFormatting = (ChatFormatting)((Object)objectArray[0]);
        String string = (String)objectArray[1];
        long l = (Long)objectArray[2];
        Object[] objectArray2 = (Object[])objectArray[3];
        long l10 = (l = d ^ l) ^ 0x2DBA09E5D367L;
        ChatUtility.a(0, null, null, chatFormatting, string, objectArray2, l10);
    }

    public static void a(int n, @Nullable String string, @Nullable Style style, ChatFormatting chatFormatting, String string2, Object[] objectArray, long l) {
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x3AEF754B98ACL;
        long l12 = l10 ^ 0x6A7338403AC9L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l11;
        objectArray2[2] = objectArray;
        objectArray2[1] = chatFormatting;
        objectArray2[0] = string2;
        ChatUtility.a(n, string, l12, style, ChatUtility.a(objectArray2), chatFormatting);
    }

    public static void a(int n, @Nullable String string, @Nullable long l, @Nullable Style style, String string2, ChatFormatting chatFormatting) {
        long l10 = (l = d ^ l) ^ 0x58313FCDB9BL;
        int n10 = (int)(l10 >>> 56);
        int n11 = (int)(l10 << 8 >>> 32);
        int n12 = (int)(l10 << 40 >>> 40);
        CallSite callSite = StringDecryptor.a("r", string2, (long)-3009807211467602090L, (long)l);
        StringDecryptor.a("\u00fd", (Object)callSite, (Object)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)callSite, (long)-2894750175750286608L, (long)l), (Object)((Object)chatFormatting), (long)-2892533793480583047L, (long)l), (long)-2969405895707627321L, (long)l);
        ChatUtility.a(n, string, (byte)n10, style, n11, n12, (Component)((Object)callSite));
    }

    public static void a(int n, @Nullable String string, @Nullable byte by, @Nullable Style style, int n10, int n11, Component component) {
        long l = ((long)by << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ d;
        long l10 = l ^ 0x3F1862DED660L;
        if (!ChatUtility.l.isSameThread()) {
            Component component2 = component;
            Style style2 = style;
            String string2 = string;
            int n12 = n;
            ChatUtility.l.execute(() -> {
                long l = d ^ 0x58A5F29794E8L;
                long l10 = l ^ 0x52E1C98A189AL;
                int n10 = (int)(l10 >>> 56);
                int n11 = (int)(l10 << 8 >>> 32);
                int n12 = (int)(l10 << 40 >>> 40);
                ChatUtility.a(n12, string2, (byte)n10, style2, n11, n12, component2);
            });
            return;
        }
        if (ChatUtility.l.level == null) {
            return;
        }
        CallSite callSite = StringDecryptor.a("r", "", (long)-8602869197368010255L, (long)l);
        StringDecryptor.a("\u00fd", (Object)callSite, (Object)ChatUtility.a(new Object[0]), (long)-8457486799045117714L, (long)l);
        if (string != null) {
            Object[] objectArray = new Object[3];
            objectArray[2] = style;
            objectArray[1] = l10;
            objectArray[0] = string;
            StringDecryptor.a("\u00fd", (Object)callSite, (Object)ChatUtility.c(objectArray), (long)-8457486799045117714L, (long)l);
        }
        StringDecryptor.a("\u00fd", (Object)callSite, (Object)component, (long)-8457486799045117714L, (long)l);
        ((IChatHud)((Object)ChatUtility.l.gui.hud.getChat())).boze$addMessage((Component)((Object)callSite), n);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(long l, @Nullable int n, @Nullable String string, @Nullable Style style, String string2) {
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x171F7B5A25EDL;
        long l12 = l10 ^ 0x66C9E993084FL;
        CallSite callSite = StringDecryptor.a("r", (long)-131182413918893006L, (long)l);
        Minecraft minecraft = ChatUtility.l;
        if (callSite == false) {
            block14: {
                try {
                    if (minecraft.isSameThread()) break block14;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                String string3 = string2;
                Style style2 = style;
                String string4 = string;
                int n10 = n;
                ChatUtility.l.execute(() -> {
                    long l = d ^ 0x4A4359121885L;
                    long l10 = l ^ 0x73D1D56BE546L;
                    ChatUtility.a(l10, n10, string4, style2, string3);
                });
                return;
            }
            minecraft = ChatUtility.l;
        }
        if (minecraft.level == null) {
            return;
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = l12;
        objectArray[2] = new Object[0];
        objectArray[1] = ChatFormatting.GRAY;
        objectArray[0] = string2;
        CallSite callSite2 = StringDecryptor.a("r", ChatUtility.a(objectArray), (long)-491653370833098688L, (long)l);
        CallSite callSite3 = StringDecryptor.a("r", "", (long)-491653370833098688L, (long)l);
        StringDecryptor.a("\u00fd", (Object)callSite3, (Object)ChatUtility.a(new Object[0]), (long)-355279392647657121L, (long)l);
        if (callSite == false) {
            block15: {
                try {
                    if (string == null) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = style;
                objectArray2[1] = string;
                objectArray2[0] = l11;
                StringDecryptor.a("\u00fd", (Object)callSite3, (Object)ChatUtility.a(objectArray2), (long)-355279392647657121L, (long)l);
            }
            StringDecryptor.a("\u00fd", (Object)callSite3, (Object)callSite2, (long)-355279392647657121L, (long)l);
            ((IChatHud)((Object)ChatUtility.l.gui.hud.getChat())).boze$addMessage((Component)((Object)callSite3), n);
        }
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(int n, String string, int n10, @Nullable String string2, ChatFormatting chatFormatting, long l, String string3, Object[] objectArray) {
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x3DF13143713DL;
        long l12 = l10 ^ 0x5C72D3B2389AL;
        long l13 = l10 ^ 0x6FC84AE1EFAFL;
        long l14 = l10 ^ 0x5EFAB9C7F7BL;
        long l15 = l10 ^ 0x57F60D6ADEA3L;
        CallSite callSite = StringDecryptor.a("r", (long)-8692042444528257728L, (long)l);
        Minecraft minecraft = ChatUtility.l;
        if (callSite == false) {
            block11: {
                try {
                    if (minecraft.isSameThread()) break block11;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = objectArray;
                String string4 = string3;
                ChatFormatting chatFormatting2 = chatFormatting;
                String string5 = string2;
                int n11 = n10;
                String string6 = string;
                int n12 = n;
                ChatUtility.l.execute(() -> {
                    long l = d ^ 0x7B869F0F7CAEL;
                    long l10 = l ^ 0x192CCBA6F81FL;
                    ChatUtility.a(n12, string6, n11, string5, chatFormatting2, l10, string4, objectArray2);
                });
                return;
            }
            minecraft = ChatUtility.l;
        }
        if (minecraft.level == null) {
            return;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l11;
        objectArray3[2] = objectArray;
        objectArray3[1] = chatFormatting;
        objectArray3[0] = string3;
        CallSite callSite2 = StringDecryptor.a("r", ChatUtility.a(objectArray3), (long)-9196613334339759822L, (long)l);
        StringDecryptor.a("\u00fd", (Object)callSite2, (Object)StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)callSite2, (long)-9099561937544821612L, (long)l), (Object)((Object)chatFormatting), (long)-9097355380012839395L, (long)l), (long)-9174226348368255325L, (long)l);
        CallSite callSite3 = StringDecryptor.a("r", "", (long)-9196613334339759822L, (long)l);
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = n10;
        objectArray4[1] = l13;
        objectArray4[0] = string;
        StringDecryptor.a("\u00fd", (Object)callSite3, (Object)ChatUtility.b(objectArray4), (long)-9051231952863481811L, (long)l);
        if (callSite == false) {
            if (string2 != null) {
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l12;
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = l14;
                objectArray6[0] = 255;
                CallSite callSite4 = StringDecryptor.a("\u00fd", (Object)Style.EMPTY, (int)qx_.j.b.a(objectArray5).g(objectArray6), (long)-9166484019760266768L, (long)l);
                Object[] objectArray7 = new Object[3];
                objectArray7[2] = callSite4;
                objectArray7[1] = l15;
                objectArray7[0] = string2;
                StringDecryptor.a("\u00fd", (Object)callSite3, (Object)ChatUtility.c(objectArray7), (long)-9051231952863481811L, (long)l);
            }
            StringDecryptor.a("\u00fd", (Object)callSite3, (Object)callSite2, (long)-9051231952863481811L, (long)l);
            ((IChatHud)((Object)ChatUtility.l.gui.hud.getChat())).boze$addMessage((Component)((Object)callSite3), n);
        }
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    @Override
    public void sendMsg(String string, String string2) {
        long l = d ^ 0x3090E43EA0FDL;
        long l10 = l ^ 0x72F08399C103L;
        Object[] objectArray = new Object[4];
        objectArray[3] = new Object[0];
        objectArray[2] = string2;
        objectArray[1] = string;
        objectArray[0] = l10;
        ChatUtility.d(objectArray);
    }

    @Override
    public void sendWarning(String string, String string2) {
        long l = d ^ 0x635B77119461L;
        long l10 = l ^ 0x1C3E74A75BE5L;
        Object[] objectArray = new Object[4];
        objectArray[3] = new Object[0];
        objectArray[2] = string2;
        objectArray[1] = string;
        objectArray[0] = l10;
        ChatUtility.g(objectArray);
    }

    @Override
    public void sendError(String string, String string2) {
        long l = d ^ 0x5E4C74860097L;
        long l10 = l ^ 0x7AA53ACF3698L;
        Object[] objectArray = new Object[4];
        objectArray[3] = new Object[0];
        objectArray[2] = string2;
        objectArray[1] = string;
        objectArray[0] = l10;
        ChatUtility.i(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void sendMsg(String string, ClientColor clientColor, String string2, String string3) {
        int n;
        String string4;
        int n10;
        long l;
        block7: {
            ClientColor clientColor2;
            block5: {
                block6: {
                    long l10 = d ^ 0x6303A6D1AB6AL;
                    l = l10 ^ 0x1A9F2782FDBL;
                    boolean bl = ChatUtility.c();
                    try {
                        n10 = 0;
                        string4 = string;
                        clientColor2 = clientColor;
                        if (bl) break block5;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw ChatUtility.a((Exception)matchException);
                        }
                        catch (MatchException matchException2) {
                            throw ChatUtility.a((Exception)matchException2);
                        }
                    }
                    {
                        if (clientColor2 != null) break block6;
                    }
                    n = -7046189;
                    break block7;
                }
                clientColor2 = clientColor;
            }
            n = clientColor2.getPacked();
        }
        ChatUtility.a(n10, string4, n, string2, ChatFormatting.GRAY, l, string3, new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void sendWarning(String string, ClientColor clientColor, String string2, String string3) {
        int n;
        String string4;
        int n10;
        long l;
        block7: {
            ClientColor clientColor2;
            block5: {
                block6: {
                    long l10 = d ^ 0x22A12E9A1F6FL;
                    l = l10 ^ 0x400B7A339BDEL;
                    boolean bl = ChatUtility.b();
                    try {
                        n10 = 0;
                        string4 = string;
                        clientColor2 = clientColor;
                        if (!bl) break block5;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw ChatUtility.a((Exception)matchException);
                        }
                        catch (MatchException matchException2) {
                            throw ChatUtility.a((Exception)matchException2);
                        }
                    }
                    {
                        if (clientColor2 != null) break block6;
                    }
                    n = -7046189;
                    break block7;
                }
                clientColor2 = clientColor;
            }
            n = clientColor2.getPacked();
        }
        ChatUtility.a(n10, string4, n, string2, ChatFormatting.YELLOW, l, string3, new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void sendError(String string, ClientColor clientColor, String string2, String string3) {
        int n;
        String string4;
        int n10;
        long l;
        block7: {
            ClientColor clientColor2;
            block5: {
                block6: {
                    long l10 = d ^ 0x68A81807F721L;
                    l = l10 ^ 0xA024CAE7390L;
                    boolean bl = ChatUtility.c();
                    try {
                        n10 = 0;
                        string4 = string;
                        clientColor2 = clientColor;
                        if (bl) break block5;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw ChatUtility.a((Exception)matchException);
                        }
                        catch (MatchException matchException2) {
                            throw ChatUtility.a((Exception)matchException2);
                        }
                    }
                    {
                        if (clientColor2 != null) break block6;
                    }
                    n = -7046189;
                    break block7;
                }
                clientColor2 = clientColor;
            }
            n = clientColor2.getPacked();
        }
        ChatUtility.a(n10, string4, n, string2, ChatFormatting.RED, l, string3, new Object[0]);
    }

    @Override
    public String getCommandPrefix() {
        return k4.x.y.b(new Object[0]);
    }

    public static void l(Object[] objectArray) {
        List list = (List)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = d ^ l) ^ 0x4019C9F50E8EL;
        long l11 = l10 >>> 16;
        int n = (int)(l10 << 48 >>> 48);
        ChatUtility.a(l11, null, list, (short)n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(@Nullable long var0, @Nullable String var2_1, List var3_2, short var4_3) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        Object var11_9 = null;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_10 = null;
        String var15_11 = null;
        Object var16_12 = null;
        Object var17_13 = null;
        String var18_14 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block42: {
            block40: {
                block38: {
                    block39: {
                        v0 = var5_4 = (var0 << 16 | (long)var4_3 << 48 >>> 48) ^ ChatUtility.d;
                        var7_5 = v0 ^ 103285533917291L;
                        var9_6 = v0 ^ 111568377497341L;
                        var12_7 = 40;
                        var13_8 = new StringBuilder();
                        var11_9 = StringDecryptor.a("r", (long)-6574810737694235700L, (long)var5_4);
                        var14_10 = 0;
                        block30: for (String var16_12 : var3_2) {
                            block37: {
                                block41: {
                                    block36: {
                                        try {
                                            if (var14_10 <= 0) break block36;
                                        }
                                        catch (MatchException v1) {
                                            throw v1;
                                        }
                                        catch (MatchException v2) {
                                            throw v2;
                                        }
                                        v3 = var16_12.length() + 2;
                                        break block41;
                                    }
                                    v3 = var16_12.length();
                                }
                                var17_13 = v3;
                                try {
                                    if (var14_10 <= 0) break block37;
                                }
                                catch (MatchException v4) {
                                    throw v4;
                                }
                                catch (MatchException v5) {
                                    throw v5;
                                }
                                if (var14_10 + var17_13 > var12_7) break block38;
                            }
lbl33:
                            // 2 sources

                            while (true) {
                                if (var14_10 > 0) {
                                    var13_8.append("(default), ");
                                }
                                var13_8.append("(highlight)").append(var16_12);
                                var14_10 += (var14_10 > 0 ? 2 : 0) + var16_12.length();
                                continue block30;
                                break;
                            }
                        }
                        if (var14_10 <= 0) return;
                        var15_11 = " - " + String.valueOf(var13_8);
                        try {
                            if (var2_1 == null) break block39;
                        }
                        catch (MatchException v6) {
                            throw v6;
                        }
                        catch (MatchException v7) {
                            throw v7;
                        }
                        v8 = new Object[4];
                        v8[3] = new Object[0];
                        v8[2] = var15_11;
                        v8[1] = var2_1;
                        v8[0] = var9_6;
                        ChatUtility.d(v8);
                        return;
                    }
                    v9 = new Object[3];
                    v9[2] = var7_5;
                    v9[1] = new Object[0];
                    v9[0] = var15_11;
                    ChatUtility.c(v9);
                    return;
                }
                var18_14 = " - " + String.valueOf(var13_8);
                try {
                    if (var2_1 != null) {
                    }
                    break block40;
                }
                catch (MatchException v10) {
                    throw v10;
                }
                catch (MatchException v11) {
                    throw v11;
                }
                catch (MatchException v12) {
                    throw v12;
                }
                v13 = new Object[4];
                v13[3] = new Object[0];
                v13[2] = var18_14;
                v13[1] = var2_1;
                v13[0] = var9_6;
                ChatUtility.d(v13);
                break block42;
            }
            v14 = new Object[3];
            v14[2] = var7_5;
            v14[1] = new Object[0];
            v14[0] = var18_14;
            ChatUtility.c(v14);
        }
        var13_8 = new StringBuilder();
        var14_10 = 0;
        // pseudo: while (true)
    }

    static {
        d = 133870847952188L;
        long l = d ^ 0x3518DA43E10L;
        g = new HashMap(13);
        ChatUtility.b((boolean)true);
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

