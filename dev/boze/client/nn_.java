/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ct_;
import dev.boze.client.dJ;
import dev.boze.client.f0;
import dev.boze.client.th_;
import dev.boze.client.tk_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nn_
extends Module {
    public static final nn_ x;
    private final BooleanOption y;
    private final BooleanOption z;
    private final BooleanOption A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private static final long F;
    private static final Map I;

    public nn_() {
        long l = F ^ 0x3782A52D5DD7L;
        long l10 = l ^ 0x4B1785E6188CL;
        super("NullBinds", "Only the most recently pressed key in each movement pair is active", ModuleCategory.Movement, l10);
        this.y = new BooleanOption("Forward", true, "Only the most recently pressed of forward/backward is active");
        this.z = new BooleanOption("Sideways", true, "Only the most recently pressed of left/right is active");
        this.A = new BooleanOption("Restore", false, "When the active key is released, resume the opposite key if it's still held");
        this.p = true;
    }

    @Override
    public void l() {
        block5: {
            long l = F ^ 0x7FD357008517L;
            long l10 = l ^ 0x1074304AAAF9L;
            String string = ct_.b();
            try {
                try {
                    if (nn_.l.options != null) {
                    }
                    break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = this.B;
                objectArray[1] = l10;
                objectArray[0] = nn_.l.options.keyUp;
                this.a(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = this.C;
                objectArray2[1] = l10;
                objectArray2[0] = nn_.l.options.keyDown;
                this.a(objectArray2);
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = this.D;
                objectArray3[1] = l10;
                objectArray3[0] = nn_.l.options.keyLeft;
                this.a(objectArray3);
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = this.E;
                objectArray4[1] = l10;
                objectArray4[0] = nn_.l.options.keyRight;
                this.a(objectArray4);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        boolean bl;
        KeyMapping keyMapping;
        block14: {
            long l;
            block15: {
                block13: {
                    keyMapping = (KeyMapping)objectArray[0];
                    long l10 = (Long)objectArray[1];
                    boolean bl2 = (Boolean)objectArray[2];
                    l = (l10 = F ^ l10) ^ 0x6089BB01C917L;
                    CallSite callSite = StringDecryptor.a("r", (long)2990653862376130160L, (long)l10);
                    bl = bl2;
                    if (callSite != null) {
                        try {
                            if (!bl) break block13;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = keyMapping.isUnbound();
                    }
                    if (callSite == null) break block14;
                    if (!bl) break block15;
                }
                return;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = tk_.a(new Object[]{keyMapping});
            bl = th_.a(objectArray2);
        }
        if (bl) {
            keyMapping.setDown(true);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f0 f02) {
        boolean bl;
        long l;
        block11: {
            boolean bl2;
            long l10 = F ^ 0x7867D1DB75DCL;
            l = l10 ^ 0x1C7D5B83031AL;
            String string = ct_.b();
            try {
                if (nn_.l.options == null) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                bl2 = this.y.a();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            {
                if (!bl2) break block11;
            }
            Object[] objectArray = new Object[5];
            objectArray[4] = l;
            objectArray[3] = true;
            objectArray[2] = nn_.l.options.keyDown;
            objectArray[1] = nn_.l.options.keyUp;
            objectArray[0] = f02;
            this.b(objectArray);
        }
        try {
            bl = this.z.a();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (bl) {
            Object[] objectArray = new Object[5];
            objectArray[4] = l;
            objectArray[3] = false;
            objectArray[2] = nn_.l.options.keyRight;
            objectArray[1] = nn_.l.options.keyLeft;
            objectArray[0] = f02;
            this.b(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        dJ dJ2;
        dJ dJ3;
        KeyMapping keyMapping;
        long l;
        long l10;
        boolean bl;
        f0 f02;
        block80: {
            CallSite callSite;
            KeyMapping keyMapping2;
            CallSite callSite2;
            long l11;
            long l12;
            block79: {
                boolean bl2;
                boolean bl3;
                KeyMapping keyMapping3;
                KeyMapping keyMapping4;
                block73: {
                    CallSite callSite3;
                    boolean bl4;
                    block70: {
                        block71: {
                            f02 = (f0)objectArray[0];
                            keyMapping4 = (KeyMapping)objectArray[1];
                            keyMapping3 = (KeyMapping)objectArray[2];
                            bl = (Boolean)objectArray[3];
                            l10 = (Long)objectArray[4];
                            long l13 = l10 = F ^ l10;
                            l12 = l13 ^ 0x6B345613903FL;
                            l = l13 ^ 0xB1D7A9A46D8L;
                            l11 = l13 ^ 0x10C977CE58B2L;
                            callSite2 = StringDecryptor.a("r", (long)8117989473662672728L, (long)l10);
                            boolean bl5 = keyMapping4.isUnbound();
                            if (callSite2 != null) {
                                try {
                                    if (bl5) return;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl5 = keyMapping3.isUnbound();
                            }
                            if (callSite2 != null) {
                                if (bl5) {
                                    return;
                                }
                                bl5 = keyMapping4.matches(f02.f);
                            }
                            bl3 = bl5;
                            bl4 = keyMapping3.matches(f02.f);
                            bl2 = bl3;
                            if (callSite2 != null) {
                                block69: {
                                    try {
                                        if (bl2) break block69;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    bl2 = bl4;
                                    callSite3 = callSite2;
                                    if (l10 < 0L) break block70;
                                    if (callSite3 == null) break block71;
                                    if (!bl2) {
                                        return;
                                    }
                                }
                                bl2 = bl3;
                            }
                        }
                        callSite3 = callSite2;
                    }
                    if (callSite3 != null) {
                        block72: {
                            try {
                                if (!bl2) break block72;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bl2 = bl4;
                            if (l10 < 0L || callSite2 == null) break block73;
                            if (bl2) {
                                return;
                            }
                        }
                        bl2 = bl3;
                    }
                }
                keyMapping = bl2 ? keyMapping4 : keyMapping3;
                keyMapping2 = bl3 ? keyMapping3 : keyMapping4;
                dJ3 = f02.g;
                dJ2 = dJ.Press;
                callSite = callSite2;
                if (l10 <= 0L) break block79;
                if (callSite != null) {
                    block74: {
                        try {
                            if (dJ3 != dJ2) break block74;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        keyMapping2.setDown(false);
                        Object[] objectArray2 = new Object[4];
                        objectArray2[3] = true;
                        objectArray2[2] = bl;
                        objectArray2[1] = l11;
                        objectArray2[0] = keyMapping2;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8258441581978951826L, (long)l10);
                        Object[] objectArray3 = new Object[4];
                        objectArray3[3] = false;
                        objectArray3[2] = bl;
                        objectArray3[1] = l11;
                        objectArray3[0] = keyMapping;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)8258441581978951826L, (long)l10);
                        if (callSite2 != null) return;
                    }
                    dJ3 = f02.g;
                    dJ2 = dJ.Release;
                }
                if (l10 <= 0L) break block80;
                callSite = callSite2;
            }
            if (callSite != null) {
                block75: {
                    KeyMapping keyMapping5;
                    block78: {
                        CallSite callSite4;
                        Object object;
                        block76: {
                            block77: {
                                try {
                                    if (dJ3 != dJ2) break block75;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray4 = new Object[4];
                                objectArray4[3] = false;
                                objectArray4[2] = bl;
                                objectArray4[1] = l11;
                                objectArray4[0] = keyMapping;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)8258441581978951826L, (long)l10);
                                object = this.A.a();
                                callSite4 = callSite2;
                                if (l10 <= 0L) break block76;
                                if (callSite4 == null) break block77;
                                if (!object) return;
                                Object[] objectArray5 = new Object[3];
                                objectArray5[2] = l;
                                objectArray5[1] = bl;
                                objectArray5[0] = keyMapping2;
                                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)8318792868117874010L, (long)l10);
                            }
                            callSite4 = callSite2;
                        }
                        if (callSite4 != null) {
                            try {
                                if (!object) return;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            keyMapping5 = keyMapping2;
                            if (l10 < 0L || callSite2 == null) break block78;
                            Object[] objectArray6 = new Object[2];
                            objectArray6[1] = l12;
                            objectArray6[0] = tk_.a(new Object[]{keyMapping5});
                            object = th_.a(objectArray6);
                        }
                        if (!object) return;
                        keyMapping5 = keyMapping2;
                    }
                    keyMapping5.setDown(true);
                    Object[] objectArray7 = new Object[4];
                    objectArray7[3] = false;
                    objectArray7[2] = bl;
                    objectArray7[1] = l11;
                    objectArray7[0] = keyMapping2;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)8258441581978951826L, (long)l10);
                    if (callSite2 != null) return;
                }
                dJ3 = f02.g;
                dJ2 = dJ.Repeat;
            }
        }
        if (dJ3 != dJ2) return;
        try {
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = l;
            objectArray8[1] = bl;
            objectArray8[0] = keyMapping;
            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)8318792868117874010L, (long)l10) == false) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        f02.b(new Object[]{true});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        boolean var5_5 = false;
        boolean var6_4 = false;
        Object var7_6 = null;
        block19: {
            block20: {
                block18: {
                    var4_2 = (KeyMapping)var1_1[0];
                    var2_3 = (Long)var1_1[1];
                    var6_4 = (Boolean)var1_1[2];
                    var5_5 = (Boolean)var1_1[3];
                    var2_3 = nn_.F ^ var2_3;
                    var7_6 = StringDecryptor.a("r", (long)-6012868515546479747L, (long)var2_3);
                    if (!var6_4) break block20;
                    try {
                        if (var2_3 > 0L) {
                            if (var4_2 != nn_.l.options.keyUp) break block18;
                        }
                        // pseudo: GOTO lbl27
                    }
                    catch (MatchException v0) {
                        throw v0;
                    }
                    catch (MatchException v1) {
                        throw v1;
                    }
                    this.B = var5_5;
                    if (var7_6 != null) return;
                }
                this.C = var5_5;
lbl27:
                // 2 sources

                if (var7_6 != null) return;
            }
            if (var2_3 <= 0L) return;
            if (var4_2 != nn_.l.options.keyLeft) break block19;
            this.D = var5_5;
            if (var7_6 != null) return;
        }
        this.E = var5_5;
    }

    static {
        F = 12448735200407L;
        I = new HashMap(13);
        x = new nn_();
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

