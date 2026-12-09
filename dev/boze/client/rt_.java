/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.api.render.ClientColorBinding;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dA;
import dev.boze.client.fG;
import dev.boze.client.k5;
import dev.boze.client.qq_;
import dev.boze.client.qv_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rt_
extends Option
implements ClientColorBinding {
    private dA n;
    public boolean o;
    private qv_ p;
    public final qq_ q;
    public final float r;
    public final float s;
    private static final long u = 60481648114333L;
    private static final Map B;

    public rt_(String string, qv_ qv_2, String string2) {
        super(string, string2);
        this.n = dA.ALL;
        this.o = false;
        this.p = qv_2.a(new Object[0]);
        this.q = qv_2.b;
        this.r = qv_2.c;
        this.s = qv_2.d;
        this.p.b.a(new Object[]{this});
    }

    public rt_(String string, qv_ qv_2, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = dA.ALL;
        this.o = false;
        this.p = qv_2.a(new Object[0]);
        this.q = qv_2.b;
        this.r = qv_2.c;
        this.s = qv_2.d;
        this.p.b.a(new Object[]{this});
    }

    public rt_(long l, String string, qv_ qv_2, String string2, Option option) {
        long l10 = (l = u ^ l) ^ 0x255A9BF0EE13L;
        super(string, string2, option, l10);
        this.n = dA.ALL;
        this.o = false;
        this.p = qv_2.a(new Object[0]);
        this.q = qv_2.b;
        this.r = qv_2.c;
        this.s = qv_2.d;
        this.p.b.a(new Object[]{this});
    }

    public rt_(long l, String string, qv_ qv_2, String string2, BooleanSupplier booleanSupplier, Option option) {
        long l10 = (l = u ^ l) ^ 0x6E6E7AFC8C32L;
        super(string, string2, l10, booleanSupplier, option);
        this.n = dA.ALL;
        this.o = false;
        this.p = qv_2.a(new Object[0]);
        this.q = qv_2.b;
        this.r = qv_2.c;
        this.s = qv_2.d;
        this.p.b.a(new Object[]{this});
    }

    public void h(Object[] objectArray) {
        dA dA2 = (dA)((Object)objectArray[0]);
        this.n = dA2;
    }

    public dA a(Object[] objectArray) {
        return this.n;
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        long l;
        LiteralArgumentBuilder literalArgumentBuilder;
        block5: {
            long l10 = (Long)objectArray[0];
            literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
            l = l10 ^ 0x6EB618ECFFC3L;
            CallSite callSite = StringDecryptor.a("r", (long)6702912528979433688L, (long)l10);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = fG.a(new Object[0]);
            objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rt_.g>";
            literalArgumentBuilder.then(((ArgumentBuilder)rt_.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rt_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rt_.g>"})).then(((ArgumentBuilder)rt_.a(objectArray3)).executes(commandContext -> {
                long l = u ^ 0x47FB851824B3L;
                long l10 = l ^ 0x3C767279293EL;
                String string = commandContext.getArgument("color", String.class);
                HashMap hashMap = k5.x.y;
                synchronized (hashMap) {
                    qq_ qq_2 = (qq_)k5.x.y.get(string);
                    Object[] objectArray = new Object[2];
                    objectArray[1] = new qv_(string, qq_2, this.a((Object[])new Object[0]).c, this.a((Object[])new Object[0]).d);
                    objectArray[0] = l10;
                    this.c(objectArray);
                }
                return 1;
            }))));
            CallSite callSite2 = callSite;
            boolean bl = this.o;
            if (callSite2 != false) return bl;
            try {
                if (!bl) break block5;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = FloatArgumentType.floatArg(0.0f, 1.0f);
            objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rt_.g>";
            literalArgumentBuilder.then(((ArgumentBuilder)rt_.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rt_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rt_.g>"})).then(((ArgumentBuilder)rt_.a(objectArray5)).executes(commandContext -> {
                float f;
                this.a((Object[])new Object[0]).c = f = FloatArgumentType.getFloat(commandContext, "opacity");
                return 1;
            }))));
            return true;
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = FloatArgumentType.floatArg(0.0f, 1.0f);
        objectArray7[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rt_.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rt_.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rt_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rt_.g>"})).then(((ArgumentBuilder)rt_.a(objectArray7)).executes(commandContext -> {
            float f;
            this.a((Object[])new Object[0]).c = f = FloatArgumentType.getFloat(commandContext, "fill");
            return 1;
        }))));
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = FloatArgumentType.floatArg(0.0f, 1.0f);
        objectArray9[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rt_.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rt_.a(new Object[]{((String)this.a(objectArray8)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rt_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rt_.g>"})).then(((ArgumentBuilder)rt_.a(objectArray9)).executes(commandContext -> {
            float f;
            this.a((Object[])new Object[0]).d = f = FloatArgumentType.getFloat(commandContext, "outline");
            return 1;
        }))));
        return true;
    }

    // removed duplicate method

    @Override
    public qv_ b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = u ^ l) ^ 0x60B01061552FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this;
        objectArray2[0] = l10;
        this.p.b.b(objectArray2);
        this.q.a(new Object[]{this});
        this.p = new qv_("_default", this.q, this.r, this.s);
        return this.p;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public qv_ c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        qv_ qv_2 = (qv_)objectArray[1];
        long l10 = (l = u ^ l) ^ 0x15E96A135BDL;
        CallSite callSite = StringDecryptor.a("r", (long)678079291686400913L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this;
        objectArray2[0] = l10;
        this.p.b.b(objectArray2);
        CallSite callSite2 = callSite;
        this.p = qv_2;
        this.p.b.a(new Object[]{this});
        rt_ rt_2 = this;
        if (callSite2 != false) {
            block6: {
                try {
                    if (rt_2.h == null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.h.accept(this.p);
            }
            rt_2 = this;
        }
        return rt_2.p;
    }

    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public qv_ d(Object[] objectArray) {
        block10: {
            CompoundTag compoundTag;
            block11: {
                String string;
                long l;
                block12: {
                    long l10 = (Long)objectArray[0];
                    compoundTag = (CompoundTag)objectArray[1];
                    long l11 = l10 = u ^ l10;
                    l = l11 ^ 0x56AF7B117BF2L;
                    long l12 = l11 ^ 0x3741FDD11B60L;
                    CallSite callSite = StringDecryptor.a("r", (long)-3890100345669349410L, (long)l10);
                    if (callSite != false) break block10;
                    if (!compoundTag.getString("color").isPresent()) break block11;
                    string = compoundTag.getString("color").get();
                    if (!string.startsWith("_default")) break block12;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l12;
                    this.b(objectArray2);
                    this.p.c = compoundTag.getFloatOr("fillOpacity", this.p.c);
                    this.p.d = compoundTag.getFloatOr("outlineOpacity", this.p.d);
                    return this.p;
                }
                HashMap hashMap = k5.x.y;
                synchronized (hashMap) {
                    qq_ qq_2 = (qq_)k5.x.y.get(string);
                    if (qq_2 != null) {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = new qv_(string, qq_2, this.p.c, this.p.d);
                        objectArray3[0] = l;
                        this.c(objectArray3);
                    }
                }
            }
            this.p.c = compoundTag.getFloatOr("fillOpacity", this.p.c);
            this.p.d = compoundTag.getFloatOr("outlineOpacity", this.p.d);
        }
        return this.p;
    }

    @Override
    public void onClientColorDeleted() {
        long l = u ^ 0x18616395DE89L;
        long l10 = l ^ 0x2021234B396L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.b(objectArray);
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    static {
        long l = u ^ 0x250935BC3611L;
        B = new HashMap(13);
        rt_.a((boolean)false);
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

