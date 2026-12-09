/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.option;

import com.google.gson.JsonObject;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.option.Option;
import dev.boze.client.Module;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class RangeSliderOption
extends Option {
    private final double[] value;
    private final double[] defaultValue;
    public final double min;
    public final double max;
    public final double step;
    private static final long a = 74069158221293L;
    private static final Map f = new HashMap(13);

    public RangeSliderOption(BaseModule baseModule, String string, String string2, double d, double d9, double d10, double d11, double d12) {
        super(baseModule, string, string2);
        this.min = d10;
        this.max = d11;
        this.step = d12;
        this.value = new double[]{Mth.clamp(d, d10, d11), Mth.clamp(d9, d10, d11)};
        this.defaultValue = (double[])this.value.clone();
    }

    public RangeSliderOption(BaseModule baseModule, String string, String string2, double d, double d9, double d10, double d11, double d12, Option option) {
        long l = a ^ 0x240254561DBDL;
        int n = Option.c();
        super(baseModule, string, string2, option);
        this.min = d10;
        this.max = d11;
        int n10 = n;
        try {
            this.step = d12;
            this.value = new double[]{Mth.clamp(d, d10, d11), Mth.clamp(d9, d10, d11)};
            this.defaultValue = (double[])this.value.clone();
            if (Module.t()) {
                Option.b((int)(++n10));
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    public RangeSliderOption(BaseModule baseModule, String string, String string2, double d, double d9, double d10, double d11, double d12, BooleanSupplier booleanSupplier) {
        this(baseModule, string, string2, d, d9, d10, d11, d12, booleanSupplier, null);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public RangeSliderOption(BaseModule baseModule, String string, String string2, double d, double d9, double d10, double d11, double d12, BooleanSupplier booleanSupplier, Option option) {
        block5: {
            boolean bl;
            block7: {
                block6: {
                    long l = a ^ 0x7D74273E3862L;
                    super(baseModule, string, string2, booleanSupplier, option);
                    this.min = d10;
                    this.max = d11;
                    this.step = d12;
                    this.value = new double[]{Mth.clamp(d, d10, d11), Mth.clamp(d9, d10, d11)};
                    int n = Option.c();
                    try {
                        this.defaultValue = (double[])this.value.clone();
                        if (n == 0) break block5;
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
                        if (!Module.u()) break block6;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            Module.r((boolean)bl);
        }
    }

    public double[] getValue() {
        return this.value;
    }

    public double[] setValue(double[] dArray) {
        this.set(0, dArray[0]);
        this.set(1, dArray[1]);
        return this.value;
    }

    public double set(int n, double d) {
        this.value[n] = Mth.clamp(d, this.min, this.max);
        return this.value[n];
    }

    public int minIndex() {
        double d;
        block2: {
            block3: {
                long l = a ^ 0x771A2EE87403L;
                int n = Option.b();
                try {
                    double d9 = this.value[0] - this.value[1];
                    d = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                    if (n == 0) break block2;
                    if (d > 0) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                d = 0.0;
                break block2;
            }
            d = 1.0;
        }
        return (int)d;
    }

    public int maxIndex() {
        double d;
        block2: {
            block3: {
                long l = a ^ 0xBE995791CFBL;
                int n = Option.b();
                try {
                    double d9 = this.value[0] - this.value[1];
                    d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                    if (n == 0) break block2;
                    if (d <= 0) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                d = 0.0;
                break block2;
            }
            d = 1.0;
        }
        return (int)d;
    }

    public double getMin() {
        return this.value[this.minIndex()];
    }

    public double getMax() {
        return this.value[this.maxIndex()];
    }

    public double[] reset() {
        this.value[0] = this.defaultValue[0];
        this.value[1] = this.defaultValue[1];
        return this.value;
    }

    @Override
    public JsonObject toJson() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("value0", this.value[0]);
        jsonObject.addProperty("value1", this.value[1]);
        return jsonObject;
    }

    public double[] fromJson(JsonObject jsonObject) {
        this.value[0] = jsonObject.get("value0").getAsDouble();
        this.value[1] = jsonObject.get("value1").getAsDouble();
        return this.value;
    }

    // removed duplicate method

    @Override
    public Object setValue(Object object) {
        return this.setValue((double[])object);
    }

    // removed duplicate method

    @Override
    // removed duplicate method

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

