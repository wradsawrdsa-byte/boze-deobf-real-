/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.option.ColorOption;
import dev.boze.api.option.ColorOption$Value;
import dev.boze.client.StringDecryptor;
import dev.boze.client.hq_;
import dev.boze.client.iL;
import java.lang.invoke.CallSite;
import java.util.Objects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class hr_
extends hq_ {
    public final ColorOption g;

    public hr_(iL iL2, String string, double d, double d9, double d10, double d11, ColorOption colorOption) {
        this.g = colorOption;
        Objects.requireNonNull(iL2);
        super(string, d, d9, d10, d11);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            float f = ((Float)objectArray[1]).floatValue();
            this.g.getValue().fillOpacity = f;
            CallSite callSite = StringDecryptor.a("r", (long)1572985931663328675L, (long)l);
            ColorOption colorOption = this.g;
            if (callSite == false) {
                try {
                    if (!colorOption.isSingleOpacity()) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                colorOption = this.g;
            }
            colorOption.getValue().outlineOpacity = f;
        }
    }

    @Override
    public float a(Object[] objectArray) {
        return this.g.getValue().fillOpacity;
    }

    // removed duplicate method

    @Override
    public float c(Object[] objectArray) {
        return 1.0f;
    }

    @Override
    public float d(Object[] objectArray) {
        return 0.01f;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}

