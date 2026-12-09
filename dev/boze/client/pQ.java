/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.n4;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pQ {
    private final BlockPos.MutableBlockPos a;
    private ChunkAccess b;
    private static final long c = 71387824629967L;
    private static final Map f = new HashMap(13);

    public pQ(n4 n42) {
        Objects.requireNonNull(n42);
        this.a = new BlockPos.MutableBlockPos();
        this.b = null;
    }

    /*
     * Exception decompiling
     */
    public IntSet a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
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
    private boolean b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        int n11 = (Integer)objectArray[3];
        long l10 = (l = c ^ l) ^ 0x105CDD09E577L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l10;
        objectArray2[2] = n11;
        objectArray2[1] = n10;
        objectArray2[0] = n;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8985794849637161469L, (long)l);
        CallSite callSite2 = StringDecryptor.a("r", (long)-9211410566354990159L, (long)l);
        boolean bl = ((BlockBehaviour.BlockStateBase)((Object)callSite)).isAir();
        if (callSite2 != false) {
            try {
                if (bl) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = ((BlockBehaviour.BlockStateBase)((Object)callSite)).getFluidState().isEmpty();
        }
        CallSite callSite3 = callSite2;
        if (l > 0L) {
            if (callSite3 != false) {
                try {
                    if (!bl) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = ((BlockBehaviour.BlockStateBase)((Object)callSite)).getCollisionShape(MinecraftAccess.l.level, this.a.set(n, n10, n11)).isEmpty();
            }
            callSite3 = callSite2;
        }
        if (callSite3 == false) return bl;
        if (bl) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean c(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        int n;
        int n10;
        int n11;
        block12: {
            CallSite callSite2;
            block10: {
                block11: {
                    long l = (Long)objectArray[0];
                    n11 = (Integer)objectArray[1];
                    n10 = (Integer)objectArray[2];
                    n = (Integer)objectArray[3];
                    long l10 = (l = c ^ l) ^ 0x72D7215A7538L;
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = l10;
                    objectArray2[2] = n;
                    objectArray2[1] = n10;
                    objectArray2[0] = n11;
                    callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)1370054961760843340L, (long)l);
                    callSite2 = StringDecryptor.a("r", (long)1181381740798811134L, (long)l);
                    bl = ((BlockBehaviour.BlockStateBase)((Object)callSite)).isAir();
                    if (callSite2 == false) break block10;
                    if (!bl) break block11;
                    return true;
                }
                bl = ((BlockBehaviour.BlockStateBase)((Object)callSite)).getFluidState().isEmpty();
            }
            if (callSite2 == false) return bl;
            if (bl) break block12;
            return false;
        }
        bl = ((BlockBehaviour.BlockStateBase)((Object)callSite)).getCollisionShape(MinecraftAccess.l.level, this.a.set(n11, n10, n)).isEmpty();
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int n11 = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        long l10 = l = c ^ l;
        long l11 = l10 ^ 0x3CAC1EC28850L;
        long l12 = l10 ^ 0x5E27E291181FL;
        CallSite callSite = StringDecryptor.a("r", (long)-6866579146025293010L, (long)l);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = n11;
        objectArray2[2] = l11;
        objectArray2[1] = n10 - 1;
        objectArray2[0] = n;
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6663045617358049422L, (long)l);
        if (callSite != false) {
            try {
                if (callSite2 == false) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = n11;
            objectArray3[2] = n10;
            objectArray3[1] = n;
            objectArray3[0] = l12;
            callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6760006920664867647L, (long)l);
        }
        CallSite callSite3 = callSite;
        if (l >= 0L) {
            if (callSite3 != false) {
                try {
                    if (callSite2 == false) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = n11;
                objectArray4[2] = n10 + 2;
                objectArray4[1] = n;
                objectArray4[0] = l12;
                callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-6760006920664867647L, (long)l);
            }
            callSite3 = callSite;
        }
        if (callSite3 == false) return (boolean)callSite2;
        try {
            if (callSite2 != false) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = n11;
        objectArray5[2] = n10 + 1;
        objectArray5[1] = n;
        objectArray5[0] = l12;
        callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-6760006920664867647L, (long)l);
        return (boolean)callSite2;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}

