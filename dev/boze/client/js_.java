/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.BozeInstance;
import dev.boze.api.event.EventBind;
import dev.boze.api.event.EventHudRender;
import dev.boze.api.event.EventPacket$Receive;
import dev.boze.api.event.EventPacket$Send;
import dev.boze.api.event.EventWorldRender;
import dev.boze.api.utility.interaction.Interaction;
import dev.boze.api.utility.interaction.InteractionMode;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a__;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gH;
import dev.boze.client.gS;
import dev.boze.client.gT;
import dev.boze.client.uK;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.orbit.EventHandler;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class js_
implements MinecraftAccess {
    private static final List a;
    private static final List b;
    private static int c;
    private static InteractionMode d;
    private static final long f;

    /*
     * Exception decompiling
     */
    @EventHandler(priority=4)
    public static void a(RotationEvent var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 18[SWITCH]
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler(priority=4)
    public static void a(gH gH2) {
        long l;
        block5: {
            long l10 = f ^ 0x2A71D2ECC989L;
            l = l10 ^ 0x94D172CDC9CL;
            String[] stringArray = js_.b();
            try {
                if (stringArray == null) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (gH2.b != a__.Vanilla) break block5;
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = a;
        objectArray[1] = InteractionMode.NCP;
        objectArray[0] = l;
        js_.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = b;
        objectArray2[1] = InteractionMode.Grim;
        objectArray2[0] = l;
        js_.a(objectArray2);
        c = -1;
        d = null;
    }

    @EventHandler
    public static void a(gT gT2) {
        BozeInstance.INSTANCE.post(EventWorldRender.get(gT2.b, gT2.c, gT2.e));
    }

    @EventHandler
    public static void a(gS gS2) {
        BozeInstance.INSTANCE.post(EventHudRender.get(gS2.b, gS2.e));
    }

    @EventHandler
    public static void a(fW fW2) {
        long l = f ^ 0x67BF06937CBL;
        EventPacket$Send eventPacket$Send = new EventPacket$Send(fW2.c);
        try {
            BozeInstance.INSTANCE.post(eventPacket$Send);
            if (eventPacket$Send.isCancelled()) {
                fW2.b(new Object[]{true});
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler
    public static void a(fV fV2) {
        long l = f ^ 0x7107DAE30DAAL;
        EventPacket$Receive eventPacket$Receive = new EventPacket$Receive(fV2.c);
        try {
            BozeInstance.INSTANCE.post(eventPacket$Receive);
            if (eventPacket$Receive.isCancelled()) {
                fV2.b(new Object[]{true});
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler
    public static void a(f0 f02) {
        long l = f ^ 0x3FDCC8781827L;
        long l10 = l ^ 0x3E6E8464B20FL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        EventBind eventBind = EventBind.get(f02.d, f02.g.a(objectArray), false, f02.e);
        String[] stringArray = js_.b();
        try {
            BozeInstance.INSTANCE.post(eventBind);
            if (eventBind.isCancelled()) {
                f02.b(new Object[]{true});
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (Module.t()) {
                js_.b((String[])new String[2]);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler
    public static void a(f1 f12) {
        long l = f ^ 0x5318B1DA9CAAL;
        long l10 = l ^ 0x52AAFDC63682L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        EventBind eventBind = EventBind.get(f12.d, f12.f.a(objectArray), true, 0);
        try {
            BozeInstance.INSTANCE.post(eventBind);
            if (eventBind.isCancelled()) {
                f12.b(new Object[]{true});
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    private static int a(Object[] objectArray) {
        List list = (List)objectArray[0];
        long l = (Long)objectArray[1];
        l = f ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)7059013683381988122L, (long)l);
        for (int i = 0; i < list.size(); ++i) {
            boolean bl = ((Interaction)list.get(i)).shouldRotate();
            if (!bl) continue;
            return i;
        }
        return -1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        f = 10548380969646L;
        long l = f ^ 0x6566A261C8A4L;
        a = new ArrayList();
        b = new ArrayList();
        js_.b((String[])new String[2]);
        c = -1;
        d = null;
    }
}

