/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.bN;
import dev.boze.client.bO;
import dev.boze.client.mn_;
import dev.boze.client.rL;
import dev.boze.client.tS;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mj_
extends Module {
    public static final mj_ x;
    private final BooleanOption y;
    private final BooleanOption z;
    private final DoubleOption A;
    private final ModeOption B;
    private final BooleanOption C;
    private final rL D;
    private final FloatOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final IntOption J;
    private final BooleanOption K;
    private final ModeOption L;
    private final BooleanOption M;
    private final IntOption N;
    private final BooleanOption O;
    private final IntOption P;
    private static final long Q;
    private static final Map T;

    public mj_() {
        long l;
        long l10 = l = Q ^ 0x615C9EB5026AL;
        long l11 = l10 ^ 0x10170F9FD2FCL;
        long l12 = l10 ^ 0x22A620A547D3L;
        long l13 = l10 ^ 0x994F85B46DEL;
        int n = (int)(l13 >>> 32);
        int n10 = (int)(l13 << 32 >>> 48);
        int n11 = (int)(l13 << 48 >>> 48);
        super("AutoDisconnect", "Automatically log out when at risk of dying", ModuleCategory.Misc, l12);
        this.y = new BooleanOption("AutoDisable", true, "Auto disable after disconnecting");
        this.z = new BooleanOption("DisableReconnect", false, "Disable AutoReconnect when auto-disconnecting\nWon't reconnect back into danger\n");
        this.A = new DoubleOption("ReconnectDelay", 0.0, 0.0, 600.0, 1.0, "Extra delay (seconds) added on top of AutoReconnect's delay\nApplied when auto-disconnecting\n", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = Q ^ 0x3F9578EC951BL;
                    String string = b8.b();
                    try {
                        if (this.z.a().booleanValue()) break block2;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.B = new ModeOption("Mode", bO.LogOut, "Mode of disconnection\n - LogOut: Disconnect normally\n - Macro: Run a macro\n - Both: Run a macro, then disconnect normally\n");
        this.C = new BooleanOption("Exploit", true, "Disconnect quicker using exploit", () -> {
            boolean bl;
            long l = Q ^ 0x27FD8AB0AAF3L;
            try {
                bl = this.B.a() != bO.Macro;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new rL("Macro", "Macro to run before disconnecting", () -> {
            boolean bl;
            long l = Q ^ 0x162A8C9D572DL;
            try {
                bl = this.B.a() != bO.LogOut;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.E = new FloatOption("Health", 10.0f, -0.5f, 22.0f, 0.1f, "Health at which to disconnect");
        this.F = new BooleanOption("Crystals", false, "Disconnect when lethal crystals are nearby");
        this.G = new BooleanOption("Beds", false, "Disconnect when lethal beds are nearby\nOnly scans in dimensions where beds explode (non-overworld)\n");
        this.H = new BooleanOption("Anchors", false, "Disconnect when lethal charged respawn anchors are nearby\nOnly scans in dimensions where anchors explode (non-nether)\n");
        this.I = new BooleanOption("Creepers", false, "Disconnect when creepers are nearby");
        this.J = new IntOption(n, (short)n10, "Range", 6, (char)n11, 1, 32, 1, "Range for creepers", this.I);
        this.K = new BooleanOption("Players", false, "Disconnect when un-friended players are nearby");
        this.L = new ModeOption("Filter", bN.Off, "Filter players by armor/crystals\n - Off: No filter\n - Armor: Only players with armor\n - Crystal: Only players holding crystals\n - Or: Players with armor OR holding crystals\n - Both: Players with armor AND holding crystals\n", l11, (Option)this.K);
        this.M = new BooleanOption("Totems", false, "Disconnect when at or below a totem count\n(Doesn't apply to Waypoints)\n");
        this.N = new IntOption("TotemCount", 1, 0, 10, 1, "Totem count threshold", this.M::a);
        this.O = new BooleanOption("Waypoints", false, "Disconnect when waypoints are nearby");
        this.P = new IntOption(n, (short)n10, "Range", 10, (char)n11, 5, 250, 5, "Range for waypoints", this.O);
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(PostPlayerTickEvent var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [106[CATCHBLOCK]], but top level block is 8[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        Item item;
        Item item2;
        int n;
        block11: {
            ItemStack itemStack;
            long l = (Long)objectArray[0];
            l = Q ^ l;
            n = 0;
            CallSite callSite = StringDecryptor.a("r", (long)8671362264837667449L, (long)l);
            int n10 = 0;
            block5: while (n10 < 0) {
                itemStack = mj_.l.player.getInventory().getItem(n10);
                do {
                    ItemStack itemStack2 = itemStack;
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 != null) {
                            try {
                                item2 = itemStack2.getItem();
                                item = Items.TOTEM_OF_UNDYING;
                                if (callSite == null) break block11;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (item2 == item) {
                                n += itemStack2.getCount();
                            }
                            ++n10;
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block5;
                    itemStack = mj_.l.player.getOffhandItem();
                } while (l <= 0L);
            }
            item2 = itemStack.getItem();
            item = Items.TOTEM_OF_UNDYING;
        }
        if (item2 == item) {
            n += mj_.l.player.getOffhandItem().getCount();
        }
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        Q = 57440568312949L;
        T = new HashMap(13);
        x = new mj_();
    }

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

