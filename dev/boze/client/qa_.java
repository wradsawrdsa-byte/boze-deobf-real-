/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.nM;
import dev.boze.client.p9;
import java.lang.invoke.CallSite;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qa_
implements MinecraftAccess {
    private static float a;
    private static float b;
    private boolean c = false;
    private float d = 0.0f;
    private float e = 0.0f;
    private float f = 0.0f;
    private float g = 0.0f;
    public static final qa_ h;
    private static final long i;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        float f;
        float f5;
        float f10;
        block25: {
            float f11;
            float f12;
            block24: {
                block23: {
                    long l = (Long)objectArray[0];
                    CallSite callSite = StringDecryptor.a("r", (long)1739298438515320594L, (long)(l = i ^ l));
                    if (callSite != null) return;
                    try {
                        if (qa_.l.player != null) break block23;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    this.b(new Object[0]);
                    return;
                }
                if (!nM.x.ak.a().booleanValue()) {
                    this.d = 0.0f;
                    this.e = 0.0f;
                    this.f = 0.0f;
                    this.g = 0.0f;
                    this.c = false;
                    return;
                }
                f12 = qa_.l.player.getYRot();
                f11 = qa_.l.player.getXRot();
                try {
                    if (this.c) break block24;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                a = f12;
                b = f11;
                this.c = true;
                return;
            }
            float f13 = Mth.wrapDegrees(f12 - a);
            float f14 = f11 - b;
            a = f12;
            b = f11;
            f10 = (float)(p9.a / 1000.0);
            f10 = Math.min(f10, 0.05f);
            try {
                if (f10 <= 0.0f) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            float f15 = nM.x.al.a(new Object[0]).floatValue();
            f5 = nM.x.am.a(new Object[0]).floatValue();
            f = nM.x.an.a(new Object[0]).floatValue();
            try {
                this.f += -f13 * f15 * 2.0f;
                if (!nM.x.ao.a().booleanValue()) break block25;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.g += -f14 * f15 * 2.0f;
        }
        float f16 = 150.0f * f;
        float f17 = f5 * 2.0f * (float)Math.sqrt(f16);
        float f18 = -f16 * this.d - f17 * this.f;
        float f19 = -f16 * this.e - f17 * this.g;
        this.f += f18 * f10;
        this.g += f19 * f10;
        this.d += this.f * f10;
        this.e += this.g * f10;
        float f20 = 50.0f;
        this.d = Mth.clamp(this.d, -f20, f20);
        this.e = Mth.clamp(this.e, -f20, f20);
    }

    // removed duplicate method

    public float b(Object[] objectArray) {
        return this.e;
    }

    // removed duplicate method

    static {
        i = 26869531568646L;
        a = 0.0f;
        b = 0.0f;
        h = new qa_();
    }
}

