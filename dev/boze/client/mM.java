/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.cb_;
import dev.boze.client.dB;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.rO;
import dev.boze.client.ue_;
import java.lang.reflect.Modifier;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mM
extends Module {
    public static final mM x;
    private static final DateTimeFormatter y;
    public final ModeOption z;
    public final rO A;
    public final ModeOption B;
    public final rO C;
    private static final long D;

    private mM() {
        long l = D ^ 0x683549A585B4L;
        long l10 = l ^ 0x92510CE073EL;
        super("PacketLogger", "Logs packets to the game log.", ModuleCategory.Misc, l10);
        this.z = new ModeOption("Incoming", cb_.All, "Logging mode for incoming packets.\n - Off: Don't log incoming packets\n - All: Log all incoming packets\n - Whitelist: Log only packets in the list\n - Blacklist: Log all packets except those in the list\nUse '.set packetlogger inpackets add <packet>' to add packets\nUse '.set packetlogger inpackets del <packet>' to remove packets\nUse '.set packetlogger inpackets list' to list all packets\n");
        this.A = new rO("InPackets", "Incoming packets to log/ignore.", dB.INCOMING, () -> {
            cb_ cb_2;
            Enum enum_;
            long l = D ^ 0x538B0964651FL;
            String string = b8.b();
            try {
                enum_ = this.z.a();
                cb_2 = cb_.Whitelist;
            }
            catch (MatchException matchException) {
                try {
                    throw mM.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw mM.a((Exception)matchException2);
                }
            }
            {
                if (enum_ == cb_2) return true;
            }
            try {
                if (this.z.a() != cb_.Blacklist) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw mM.a((Exception)matchException);
            }
        });
        this.B = new ModeOption("Outgoing", cb_.All, "Logging mode for outgoing packets.\n - Off: Don't log outgoing packets\n - All: Log all outgoing packets\n - Whitelist: Log only packets in the list\n - Blacklist: Log all packets except those in the list\nUse '.set packetlogger outpackets add <packet>' to add packets\nUse '.set packetlogger outpackets del <packet>' to remove packets\nUse '.set packetlogger outpackets list' to list all packets\n");
        this.C = new rO("OutPackets", "Outgoing packets to log/ignore.", dB.OUTGOING, () -> {
            cb_ cb_2;
            Enum enum_;
            long l = D ^ 0x1222D98F7CB6L;
            String string = b8.b();
            try {
                enum_ = this.B.a();
                cb_2 = cb_.Whitelist;
            }
            catch (MatchException matchException) {
                try {
                    throw mM.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw mM.a((Exception)matchException2);
                }
            }
            {
                if (enum_ == cb_2) return true;
            }
            try {
                if (this.B.a() != cb_.Blacklist) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw mM.a((Exception)matchException);
            }
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fW fW2) {
        block5: {
            mM mM2;
            long l;
            long l10 = l = D ^ 0x6B9A5B2077F1L;
            long l11 = l10 ^ 0x273A15C29C00L;
            long l12 = l10 ^ 0x32B89FEBDD79L;
            String string = b8.b();
            try {
                mM2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw mM.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw mM.a((Exception)matchException2);
                }
            }
            {
                Object[] objectArray = new Object[4];
                objectArray[3] = l12;
                objectArray[2] = fW2.c.getClass();
                objectArray[1] = this.C;
                objectArray[0] = (cb_)this.B.a();
                if (!mM2.a(objectArray)) break block5;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = "Outgoing";
            objectArray[0] = fW2.c;
            this.a(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fV fV2) {
        block5: {
            mM mM2;
            long l;
            long l10 = l = D ^ 0x5B0D413DB4CEL;
            long l11 = l10 ^ 0x17AD0FDF5F3FL;
            long l12 = l10 ^ 0x22F85F61E46L;
            String string = b8.b();
            try {
                mM2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw mM.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw mM.a((Exception)matchException2);
                }
            }
            {
                Object[] objectArray = new Object[4];
                objectArray[3] = l12;
                objectArray[2] = fV2.c.getClass();
                objectArray[1] = this.A;
                objectArray[0] = (cb_)this.z.a();
                if (!mM2.a(objectArray)) break block5;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = "Incoming";
            objectArray[0] = fV2.c;
            this.a(objectArray);
        }
    }

    /*
     * Exception decompiling
     */
    private boolean a(Object[] var1_1) {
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}
