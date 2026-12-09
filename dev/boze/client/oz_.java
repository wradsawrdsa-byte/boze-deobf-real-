/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.aI;
import dev.boze.client.aJ;
import dev.boze.client.aK;
import dev.boze.client.d5;
import dev.boze.client.j3;
import dev.boze.client.lK;
import dev.boze.client.rI;
import dev.boze.client.s_;
import dev.boze.client.tl_;
import dev.boze.client.tp_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oz_
implements MinecraftAccess,
j3 {
    public static boolean a;
    private final ModeOption b;
    public final ModeOption c;
    public final FloatOption d;
    public final FloatOption e;
    public final FloatOption f;
    public final FloatOption g;
    public final rI h;
    public final FloatOption i;
    public final BooleanOption j;
    public final BooleanOption k;
    public final ModeOption m;
    public final FloatOption n;
    public final FloatOption o;
    public final BooleanOption p;
    private final Option[] q;
    private final lK r;
    private List s;
    private static final long u;
    private static final Map x;
    private static final long B;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = u ^ l;
            if (!lK.z) return;
            if (oz_.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/oz_.a>" + oz_.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oz_.a>" + string);
    }

    public oz_(lK lK2, long l) {
        long l10 = l = u ^ l;
        long l11 = l10 ^ 0x5078D42D57B2L;
        long l12 = l10 ^ 0x65ADA69E0C75L;
        long l13 = l10 ^ 0x9ED9F60DECDL;
        long l14 = l10 ^ 0x246F02CC5C6L;
        int n = (int)(l14 >>> 32);
        int n10 = (int)(l14 << 32 >>> 48);
        int n11 = (int)(l14 << 48 >>> 48);
        long l15 = l10 ^ 0x208CD924198DL;
        this.b = new ModeOption("Targeting", aI.Optimal, "Algorithm for selecting targets\nOptimal is the best, but uses more CPU, proportional to the number of targets\n - Optimal: Selects the best target based on damage\n - Exposure: Selects the target most in the open (least cover)\n - Distance: Selects the closest target\n - Health: Selects the lowest health target");
        this.c = new ModeOption("Prediction", aJ.Semi, "Prediction (extrapolation) mode\n - Off: No prediction\n - Semi: Predict for damage calculations\n - Full: Predict for damage and entity collision", l11, (Option)this.b);
        this.d = new FloatOption("MinDamage", 6.0f, 0.0f, 20.0f, n, 0.1f, "Minimum amount of damage for placing crystals", (short)n10, this.b, n11);
        this.e = new FloatOption("LethalHP", 4.0f, 0.0f, 20.0f, n, 0.1f, "Health at which to ignore min damage (face-place)", (short)n10, this.b, n11);
        this.f = new FloatOption("ArmorPct", 0.05f, 0.0f, 1.0f, n, 0.01f, "Armor piece percentage at which to ignore min damage\nA.k.a. ArmorBreaker\nSet to 0 to disable\n", (short)n10, this.b, n11);
        this.g = new FloatOption("TradeOff", 0.0f, 0.0f, 10.0f, n, 0.1f, "Max amount of damage to sacrifice to maintain max speed\nAt 0, higher damage is always prioritized\n0 is recommended if you don't care about CPS, but only DPS\nhttps://minecraft.wiki/w/Damage#Invulnerability_timer\n", (short)n10, this.b, n11);
        this.h = new rI(l12, "Override", tl_.a(new Object[0]), "Bind to override ignore min damage", (Option)this.b);
        this.i = new FloatOption("OverrideMinDmg", 0.1f, 0.0f, 4.0f, n, 0.1f, "Minimum amount of damage for ignore mode, when:\n - Health below LethalHP\n - Armor below ArmorPct\n - Override bind pressed\n", (short)n10, this.b, n11);
        this.j = new BooleanOption("Economize", false, l15, "Economize on crystals when face-placing", (Option)this.b);
        this.k = new BooleanOption("NoNakeds", false, l15, "Don't place crystals on naked targets\nWon't apply to those holding crystals\n", (Option)this.b);
        this.m = new ModeOption("Safety", aK.Combined, "Safety mode for placing and breaking crystals\n - MaxSelfDmg: Don't place/break if self damage is above max self damage\n - Balance: Don't place/break if self damage is above target damage * balance\n - Combined: Use both\n");
        this.n = new FloatOption("MaxSelfDmg", 12.0f, 0.0f, 20.0f, 0.1f, "Maximum amount of self damage for placing/breaking crystals", () -> {
            boolean bl;
            long l = u ^ 0x6A1DA5A94752L;
            try {
                bl = this.m.a() != aK.Balance;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, l13, this.m);
        this.o = new FloatOption("Balance", 0.5f, 0.0f, 1.0f, 0.05f, "Balance between self and target damage", () -> {
            boolean bl;
            long l = u ^ 0x26757FC654D0L;
            try {
                bl = this.m.a() != aK.MaxSelfDmg;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, l13, this.m);
        this.p = new BooleanOption("Sacrifice", false, l15, "Ignore safety and self-popping to pop/kill target\nSo if damage to target is above their health, it will place regardless of self damage", (Option)this.m);
        this.q = new Option[]{this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n, this.o, this.p};
        this.s = new ArrayList();
        this.r = lK2;
    }

    @Override
    // removed duplicate method

    // removed duplicate method

    /*
     * Exception decompiling
     */
    public void b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [44[CATCHBLOCK], 43[CATCHBLOCK]], but top level block is 14[TRYBLOCK]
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
    // removed duplicate method
    // removed duplicate method

    /*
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

    private double b(LivingEntity livingEntity) {
        long l = u ^ 0x7B33322B8C5FL;
        long l10 = l ^ 0x582DC62FBE0BL;
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = livingEntity;
            objectArray[1] = true;
            objectArray[0] = l10;
            if (s_.b(objectArray)) {
                return 0.0;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return this.r.T.a(new Object[0]).floatValue() - livingEntity.distanceTo(oz_.l.player);
    }

    private static /* synthetic */ Float lambda$updateTargets$2(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.distanceTo(oz_.l.player));
    }

    private static /* synthetic */ double lambda$updateTargets$1(LivingEntity livingEntity) {
        return livingEntity.getHealth() + livingEntity.getAbsorptionAmount();
    }

    private static /* synthetic */ Float lambda$updateTargets$0(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.distanceTo(oz_.l.player));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        u = 25874772826316L;
        long l = u ^ 0x25EC87A09685L;
        x = new HashMap(13);
        oz_.b((int)0);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -3110007079338143192L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                B = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = false;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

