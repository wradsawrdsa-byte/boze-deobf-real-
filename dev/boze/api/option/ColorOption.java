/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.option;

import com.google.gson.JsonObject;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.option.ColorOption$Value;
import dev.boze.api.option.Option;
import dev.boze.api.render.ClientColor;
import dev.boze.api.render.ClientColorBinding;
import dev.boze.api.render.ColorMaker;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BooleanSupplier;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ColorOption
extends Option
implements ClientColorBinding {
    private ColorOption$Value value;
    private final ColorOption$Value defaultValue;
    private final boolean singleOpacity;
    private static final long c = 111614320285424L;
    private static final Map i = new HashMap(13);

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f) {
        this(baseModule, string, string2, clientColor, f, f, true, () -> true, null);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, Option option) {
        this(baseModule, string, string2, clientColor, f, f, true, () -> true, option);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, float f5) {
        this(baseModule, string, string2, clientColor, f, f5, false, () -> true, null);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, float f5, Option option) {
        this(baseModule, string, string2, clientColor, f, f5, false, () -> true, option);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, BooleanSupplier booleanSupplier) {
        this(baseModule, string, string2, clientColor, f, f, true, booleanSupplier, null);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, BooleanSupplier booleanSupplier, Option option) {
        this(baseModule, string, string2, clientColor, f, f, true, booleanSupplier, option);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, float f5, BooleanSupplier booleanSupplier) {
        this(baseModule, string, string2, clientColor, f, f5, false, booleanSupplier, null);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, float f5, BooleanSupplier booleanSupplier, Option option) {
        this(baseModule, string, string2, clientColor, f, f5, false, booleanSupplier, option);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, float f5, boolean bl) {
        this(baseModule, string, string2, clientColor, f, f5, bl, () -> true, null);
    }

    private ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, float f5, boolean bl, BooleanSupplier booleanSupplier, Option option) {
        super(baseModule, string, string2, booleanSupplier, option);
        Objects.requireNonNull(clientColor, "Default color cannot be null");
        this.singleOpacity = bl;
        this.defaultValue = new ColorOption$Value("_default", clientColor.copy(), f, f5, bl);
        this.value = this.defaultValue.copy();
        if (this.value.color != null) {
            this.value.color.choose(this);
        }
    }

    @Override
    public ColorOption$Value getValue() {
        return this.value;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ColorOption$Value setValue(ColorOption$Value colorOption$Value) {
        float f;
        String string;
        block43: {
            String string2;
            String string3;
            block42: {
                block41: {
                    block40: {
                        block39: {
                            ColorOption$Value colorOption$Value2;
                            block38: {
                                long l = c ^ 0x57E294E5B900L;
                                int n = Option.b();
                                try {
                                    colorOption$Value2 = colorOption$Value;
                                    if (n == 0) return colorOption$Value2;
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw new RuntimeException(matchException);
                                    }
                                    catch (MatchException matchException2) {
                                        try {
                                            throw new RuntimeException(matchException2);
                                        }
                                        catch (MatchException matchException3) {
                                            try {
                                                throw new RuntimeException(matchException3);
                                            }
                                            catch (MatchException matchException4) {
                                                throw new RuntimeException(matchException4);
                                            }
                                        }
                                    }
                                }
                                {
                                    if (colorOption$Value2 == null) break block38;
                                    if (colorOption$Value.color != null) break block39;
                                }
                            }
                            colorOption$Value2 = this.value;
                            return colorOption$Value2;
                        }
                        try {
                            try {
                                if (this.value == null) break block40;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException5) {
                                try {
                                    throw new RuntimeException(matchException5);
                                }
                                catch (MatchException matchException6) {
                                    throw new RuntimeException(matchException6);
                                }
                            }
                        }
                        {
                            if (this.value.color == null) break block40;
                        }
                        this.value.color.unchoose(this);
                    }
                    try {
                        try {
                            if (colorOption$Value.name != null) break block41;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        string3 = "_default";
                        break block42;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                string3 = colorOption$Value.name;
            }
            string = string3;
            try {
                string2 = string;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException7) {
                    throw new RuntimeException(matchException7);
                }
            }
            {
                if (string2.startsWith("_default")) break block43;
            }
            try {
                if (ColorMaker.get(string) == null) {
                    return this.value;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        float f5 = colorOption$Value.fillOpacity;
        try {
            f = this.singleOpacity ? f5 : colorOption$Value.outlineOpacity;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        float f10 = f;
        this.value = new ColorOption$Value(string, colorOption$Value.color.copy(), f5, f10, this.singleOpacity);
        this.value.color.choose(this);
        return this.value;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ColorOption$Value reset() {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        long var1_1 = 0L;
        Object var3_2 = null;
        block19: {
            block17: {
                block18: {
                    var1_1 = ColorOption.c ^ 11257639525982L;
                    var3_2 = Option.b();
                    try {
                        v0 = this.value;
                        if (var3_2 == 0) break block17;
                    }
                    catch (MatchException v1) {
                        try {
                            throw new RuntimeException(v1);
                        }
                        catch (MatchException v2) {
                            try {
                                throw new RuntimeException(v2);
                            }
                            catch (MatchException v3) {
                                try {
                                    throw new RuntimeException(v3);
                                }
                                catch (MatchException v4) {
                                    throw new RuntimeException(v4);
                                }
                            }
                        }
                    }
                    {
                        if (v0 == null) break block18;
                        // pseudo: if (this.value.color == null) goto lbl31
                    }
lbl_1000:
                    // 1 sources

                    {
                        this.value.color.unchoose(this);
                    }
                }
                v0 = this.value = this.defaultValue.copy();
            }
            try {
                if (var3_2 == 0) break block19;
                v5 = v0.color;
            }
            catch (MatchException v6) {
                throw new RuntimeException(v6);
            }
            try {
                if (v5 != null) {
                    this.value.color.choose(this);
                }
            }
            catch (MatchException v7) {
                throw new RuntimeException(v7);
            }
            v0 = this.value;
        }
        return v0;
    }

    public boolean isSingleOpacity() {
        return this.singleOpacity;
    }

    public ColorOption$Value getDefaultValue() {
        return this.defaultValue.copy();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public JsonObject toJson() {
        JsonObject jsonObject;
        block9: {
            String string;
            block10: {
                String string2;
                int n;
                block11: {
                    ColorOption$Value colorOption$Value;
                    block7: {
                        block8: {
                            long l = c ^ 0x4127A628639EL;
                            jsonObject = new JsonObject();
                            n = Option.b();
                            try {
                                colorOption$Value = this.value;
                                if (n == 0) break block7;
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
                                if (colorOption$Value.name != null) break block8;
                            }
                            string2 = "_default";
                            break block11;
                        }
                        colorOption$Value = this.value;
                    }
                    string2 = colorOption$Value.name;
                }
                string = string2;
                try {
                    if (n == 0) break block9;
                    if (!string.startsWith("_default")) break block10;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                string = "_default";
            }
            jsonObject.addProperty("selection", string);
            jsonObject.addProperty("fillOpacity", Float.valueOf(this.value.fillOpacity));
            jsonObject.addProperty("outlineOpacity", Float.valueOf(this.value.outlineOpacity));
        }
        return jsonObject;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ColorOption$Value fromJson(JsonObject jsonObject) {
        float f;
        ColorOption$Value colorOption$Value;
        block42: {
            ColorOption$Value colorOption$Value2;
            ClientColor clientColor;
            String string;
            float f5;
            float f10;
            String string2;
            int n;
            block40: {
                block41: {
                    float f11;
                    float f12;
                    block45: {
                        block39: {
                            String string3;
                            JsonObject jsonObject2;
                            block38: {
                                float f13;
                                block44: {
                                    block37: {
                                        String string4;
                                        JsonObject jsonObject3;
                                        block36: {
                                            String string5;
                                            block43: {
                                                block35: {
                                                    String string6;
                                                    JsonObject jsonObject4;
                                                    block34: {
                                                        block32: {
                                                            block33: {
                                                                long l = c ^ 0x408B0336CBC7L;
                                                                n = Option.c();
                                                                try {
                                                                    jsonObject4 = jsonObject;
                                                                    if (n != 0) break block32;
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
                                                                    if (jsonObject4 != null) break block33;
                                                                    return this.value;
                                                                }
                                                            }
                                                            jsonObject4 = jsonObject;
                                                        }
                                                        try {
                                                            string6 = "selection";
                                                            if (n != 0) break block34;
                                                        }
                                                        catch (MatchException matchException) {
                                                            try {
                                                                throw new RuntimeException(matchException);
                                                            }
                                                            catch (MatchException matchException3) {
                                                                throw new RuntimeException(matchException3);
                                                            }
                                                        }
                                                        {
                                                            if (!jsonObject4.has(string6)) break block35;
                                                        }
                                                        jsonObject4 = jsonObject;
                                                        string6 = "selection";
                                                    }
                                                    string5 = jsonObject4.get(string6).getAsString();
                                                    break block43;
                                                }
                                                string5 = "_default";
                                            }
                                            string2 = string5;
                                            try {
                                                jsonObject3 = jsonObject;
                                                string4 = "fillOpacity";
                                                if (n != 0) break block36;
                                            }
                                            catch (MatchException matchException) {
                                                try {
                                                    throw new RuntimeException(matchException);
                                                }
                                                catch (MatchException matchException4) {
                                                    throw new RuntimeException(matchException4);
                                                }
                                            }
                                            {
                                                if (!jsonObject3.has(string4)) break block37;
                                            }
                                            jsonObject3 = jsonObject;
                                            string4 = "fillOpacity";
                                        }
                                        f13 = jsonObject3.get(string4).getAsFloat();
                                        break block44;
                                    }
                                    f13 = this.value.fillOpacity;
                                }
                                f10 = f13;
                                try {
                                    jsonObject2 = jsonObject;
                                    string3 = "outlineOpacity";
                                    if (n != 0) break block38;
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw new RuntimeException(matchException);
                                    }
                                    catch (MatchException matchException5) {
                                        throw new RuntimeException(matchException5);
                                    }
                                }
                                {
                                    if (!jsonObject2.has(string3)) break block39;
                                }
                                jsonObject2 = jsonObject;
                                string3 = "outlineOpacity";
                            }
                            f12 = jsonObject2.get(string3).getAsFloat();
                            break block45;
                        }
                        f12 = this.value.outlineOpacity;
                    }
                    f5 = f12;
                    try {
                        string = string2;
                        if (n != 0) break block40;
                        if (!string.startsWith("_default")) break block41;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    ColorOption$Value colorOption$Value3 = this.reset();
                    try {
                        ColorOption$Value colorOption$Value4 = colorOption$Value3;
                        f11 = f10;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException6) {
                            throw new RuntimeException(matchException6);
                        }
                    }
                    {
                        colorOption$Value4.fillOpacity = f11;
                        colorOption$Value3.outlineOpacity = this.singleOpacity ? f10 : f5;
                    }
                    return colorOption$Value3;
                }
                string = string2;
            }
            if ((clientColor = ColorMaker.get(string)) != null) return this.setValue(new ColorOption$Value(string2, clientColor, f10, f5, this.singleOpacity));
            colorOption$Value = this.reset();
            try {
                colorOption$Value2 = colorOption$Value;
                f = f10;
                if (n != 0) break block42;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException7) {
                    throw new RuntimeException(matchException7);
                }
            }
            {
                colorOption$Value2.fillOpacity = f;
                colorOption$Value2 = colorOption$Value;
                f = this.singleOpacity ? f10 : f5;
            }
        }
        colorOption$Value2.outlineOpacity = f;
        return colorOption$Value;
    }

    @Override
    public void onClientColorDeleted() {
        this.reset();
    }

    // removed duplicate method

    @Override
    public Object setValue(Object object) {
        return this.setValue((ColorOption$Value)object);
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

