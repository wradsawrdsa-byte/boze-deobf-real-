/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.fV;
import dev.boze.client.mx_;
import dev.boze.client.s9;
import dev.boze.client.uf_;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.advancements.AdvancementsScreen;
import net.minecraft.network.protocol.game.ServerboundSeenAdvancementsPacket;
import net.minecraft.resources.Identifier;

public class ug_
implements MinecraftAccess {
    public static final ug_ a;
    public int b;
    public final Identifier[] c = new Identifier[]{Identifier.parse("minecraft:story/root"), Identifier.parse("minecraft:recipes/root"), Identifier.parse("minecraft:nether/root"), Identifier.parse("minecraft:adventure/root"), Identifier.parse("minecraft:end/root"), Identifier.parse("minecraft:husbandry/root")};
    public final long[] d = new long[6];
    public int e = 0;
    public boolean f = false;
    private static final long g;
    private static final Map j;

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(fV var1_1) {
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PostPlayerTickEvent var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        block37: {
            block36: {
                var2_2 = ug_.g ^ 30447230823449L;
                var4_3 = var2_2 ^ 24910965795474L;
                var6_4 = uf_.b();
                try {
                    v0 = mx_.x.m(new Object[0]);
                }
                catch (MatchException v1) {
                    try {
                        throw ug_.a((Exception)v1);
                    }
                    catch (MatchException v2) {
                        try {
                            throw ug_.a((Exception)v2);
                        }
                        catch (MatchException v3) {
                            throw ug_.a((Exception)v3);
                        }
                    }
                }
                {
                    if (!v0) { /* pseudo: GOTO lbl70 */ }
                    v4 = ug_.l.gui.screen() instanceof AdvancementsScreen;
                }
                try {
                    if (!v4) {
                    }
                    // pseudo: GOTO lbl70
                }
                catch (MatchException v5) {
                    try {
                        throw ug_.a((Exception)v5);
                    }
                    catch (MatchException v6) {
                        try {
                            throw ug_.a((Exception)v6);
                        }
                        catch (MatchException v7) {
                            throw ug_.a((Exception)v7);
                        }
                    }
                }
                {
                    if (this.f) break block36;
                }
                ug_.l.player.connection.send(new ServerboundSeenAdvancementsPacket(ServerboundSeenAdvancementsPacket.Action.OPENED_TAB, Identifier.parse("minecraft:abc")));
                this.f = true;
            }
            try {
                ug_.l.player.connection.send(new ServerboundSeenAdvancementsPacket(ServerboundSeenAdvancementsPacket.Action.OPENED_TAB, this.c[this.e]));
                this.d[this.e] = System.currentTimeMillis();
                v8 = ++this.e;
            }
            catch (MatchException v9) {
                throw ug_.a((Exception)v9);
            }
            try {
                if (v8 != 6) return;
                v10 = this;
            }
            catch (MatchException v11) {
                throw ug_.a((Exception)v11);
            }
            try {
                v10.e = 0;
                return;
lbl70:
                // 2 sources

                v12 = ug_.l;
            }
            catch (MatchException v13) {
                throw ug_.a((Exception)v13);
            }
            try {
                v14 = v12.getCurrentServer();
            }
            catch (MatchException v15) {
                try {
                    throw ug_.a((Exception)v15);
                }
                catch (MatchException v16) {
                    throw ug_.a((Exception)v16);
                }
            }
            {
                if (v14 == null) break block37;
            }
            try {
                v17 = ug_.l.getCurrentServer().ip;
            }
            catch (MatchException v18) {
                try {
                    throw ug_.a((Exception)v18);
                }
                catch (MatchException v19) {
                    throw ug_.a((Exception)v19);
                }
            }
            {
                if (v17 == null) break block37;
            }
            v20 = ug_.l.getCurrentServer().ip;
            try {
                if (v20.contains("2b2t.org")) {
                    return;
                }
            }
            catch (MatchException v21) {
                throw ug_.a((Exception)v21);
            }
        }
        v22 = new Object[2];
        v22[1] = var4_3;
        v22[0] = ug_.l.player;
        this.b = s9.b(v22);
    }

    static {
        g = 122137553793804L;
        j = new HashMap(13);
        a = new ug_();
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

