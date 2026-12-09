/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.Boze;
import dev.boze.client.Timer;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fV;
import dev.boze.client.gt_;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ServerboundCommandSuggestionPacket;

public class e8
extends ek_ {
    private final Timer f = new Timer();
    private static final long g = 122466926045639L;
    private static final Map k = new HashMap(13);

    public e8() {
        super("plugins", "Plugins", "Reveals server plugins by requesting command suggestions\nSome servers may block/flag this\n", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l = g ^ 0x31A863FA6ECDL;
            long l10 = l ^ 0x3A84A914042EL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Requesting suggestions...";
            this.d(objectArray);
            Boze.d.subscribe(this);
            e8.l.player.connection.send(new ServerboundCommandSuggestionPacket(0, "/"));
            this.f.a(new Object[0]);
            return 1;
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gt_ gt_2) {
        block6: {
            e8 e82;
            long l;
            block5: {
                long l10;
                long l11 = l10 = g ^ 0x159B98E078C3L;
                l = l11 ^ 0x1DB4B1E1C5FAL;
                long l12 = l11 ^ 0x652906E08761L;
                int n = eU.e();
                try {
                    e82 = this;
                    if (n != 0) break block5;
                }
                catch (MatchException matchException) {
                    try {
                        throw e8.a((Exception)matchException);
                    }
                    catch (MatchException matchException2) {
                        throw e8.a((Exception)matchException2);
                    }
                }
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = 5000.0;
                    objectArray[0] = l12;
                    if (!e82.f.a(objectArray)) break block6;
                }
                e82 = this;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Request timed out";
            e82.f(objectArray);
            Boze.d.unsubscribe(this);
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    private void a(fV var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

    private /* synthetic */ void lambda$onReadPacket$0(String string) {
        long l = g ^ 0x28ABA9605794L;
        long l10 = l ^ 0x2387638E3D77L;
        Object[] objectArray = new Object[3];
        objectArray[2] = l10;
        objectArray[1] = new Object[]{string};
        objectArray[0] = " - (highlight)%s";
        this.d(objectArray);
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

