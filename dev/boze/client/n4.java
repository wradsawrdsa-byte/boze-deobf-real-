/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.fV;
import dev.boze.client.g0;
import dev.boze.client.gT;
import dev.boze.client.gZ;
import dev.boze.client.gr_;
import dev.boze.client.j_;
import dev.boze.client.pQ;
import dev.boze.client.pR;
import dev.boze.client.qX;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.ub_;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class n4
extends Module
implements j_ {
    public static final n4 x;
    public final rt_ y;
    public final DoubleOption z;
    public final qX A;
    private final Long2ObjectMap B;
    private final Set C;
    private static final long D;
    private static final Map G;

    public n4() {
        long l = D ^ 0x2776429938AFL;
        long l10 = l ^ 0x3415742A8BA8L;
        super("Tunnels", "Shows tunnels in terrain", ModuleCategory.Render, l10);
        this.y = new rt_("Color", qx_.i, "Color for tunnel ESP");
        this.z = new DoubleOption("Height", 2.0, 0.0, 2.0, 0.1, "Height of ESP");
        this.A = new qX();
        this.B = new Long2ObjectOpenHashMap();
        this.C = ConcurrentHashMap.newKeySet();
    }

    private static int a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        ((Long)objectArray[2]).longValue();
        int n11 = (Integer)objectArray[3];
        return (n & 0) << 0 | (n10 & 0) << 0 | n11 & 0;
    }

    // removed duplicate method

    // removed duplicate method

    private static byte b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return (byte)(n & 0);
    }

    @Override
    public void l() {
        this.B.clear();
        this.C.clear();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @EventHandler
    private void a(gT gT2) {
        long l = D ^ 0x6A284E416AB2L;
        long l10 = l ^ 0x18B19F218014L;
        Long2ObjectMap long2ObjectMap = this.B;
        synchronized (long2ObjectMap) {
            int n = di_.b();
            for (pR pR2 : this.B.values()) {
                Object[] objectArray = new Object[2];
                objectArray[1] = gT2;
                objectArray[0] = l10;
                pR2.a(objectArray);
                if (n == 0) {
                    continue;
                }
                break;
            }
            return;
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    private void a(gr_ var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [22[WHILELOOP], 13[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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

    @EventHandler
    private void a(g0 g02) {
        long l = D ^ 0x24C6B69947F7L;
        long l10 = l ^ 0x293405835770L;
        Object[] objectArray = new Object[2];
        objectArray[1] = g02.a(new Object[0]);
        objectArray[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)3951750423920394477L, (long)l);
    }

    @EventHandler
    private void a(gZ gZ2) {
        long l = D ^ 0xE4D4FA4FAF2L;
        long l10 = l ^ 0x3BFFCBEEA75L;
        Object[] objectArray = new Object[2];
        objectArray[1] = gZ2.a(new Object[0]);
        objectArray[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-8371529143145464344L, (long)l);
    }

    @EventHandler
    private void a(fV fV2) {
        block6: {
            Packet packet;
            block5: {
                long l = D ^ 0x62E25BB85C3L;
                long l10 = l ^ 0xBDC96A19544L;
                packet = fV2.c;
                int n = di_.b();
                if (!(packet instanceof ClientboundBlockUpdatePacket)) break block5;
                ClientboundBlockUpdatePacket clientboundBlockUpdatePacket = (ClientboundBlockUpdatePacket)packet;
                Object[] objectArray = new Object[2];
                objectArray[1] = clientboundBlockUpdatePacket.getPos();
                objectArray[0] = l10;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-800705073672584487L, (long)l);
                break block6;
            }
            packet = fV2.c;
            boolean bl = packet instanceof ClientboundSectionBlocksUpdatePacket;
            if (bl) {
                ClientboundSectionBlocksUpdatePacket clientboundSectionBlocksUpdatePacket = (ClientboundSectionBlocksUpdatePacket)packet;
                clientboundSectionBlocksUpdatePacket.runUpdates((blockPos, blockState) -> {
                    long l = D ^ 0x1E87A0FE54BFL;
                    long l10 = l ^ 0x137513E44438L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = blockPos;
                    objectArray[0] = l10;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)2710967224610411429L, (long)l);
                });
            }
        }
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = D ^ l;
        Iterator iterator = this.C.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-4230997684577644845L, (long)l);
        while (iterator.hasNext()) {
            Object object;
            block11: {
                block12: {
                    Object object2;
                    block13: {
                        pR pR2;
                        pR pR3;
                        block14: {
                            pR pR4;
                            Long l10 = (Long)iterator.next();
                            Set<Object> set = this.C;
                            if (callSite != false) {
                                try {
                                    object = set.remove(l10);
                                    if (l < 0L) break block11;
                                    if (!object) break block12;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                set = this.B.get(l10);
                            }
                            pR3 = pR4 = (pR)((Object)set);
                            object2 = callSite;
                            if (l <= 0L) break block13;
                            if (object2 == false) break block14;
                            if (pR3 == null) break block12;
                            pR2 = pR4;
                        }
                        pR3 = pR2;
                        object2 = pR2.f + 1;
                    }
                    pR3.f = (int)object2;
                }
                object = callSite;
            }
            if (object) continue;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    private static /* synthetic */ boolean lambda$onTick$0(pR pR2) {
        boolean bl;
        block2: {
            block3: {
                long l = D ^ 0x7E05D75CE370L;
                int n = di_.c();
                bl = pR2.g;
                if (n == 0) break block2;
                if (bl) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    static {
        D = 110657215689419L;
        G = new HashMap(13);
        x = new n4();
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

