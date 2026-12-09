/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.StringDecryptor;
import dev.boze.client.qk_;
import java.lang.invoke.CallSite;
import net.minecraft.client.Camera;

public class gT {
    private static final gT a;
    public PoseStack b;
    public Camera c;
    public qk_ d;
    public float e;
    public double f;
    public double g;
    public double h;
    private static final long j;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static gT a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    PoseStack poseStack = (PoseStack)objectArray[0];
                    l = (Long)objectArray[1];
                    Camera camera = (Camera)objectArray[2];
                    qk_ qk_2 = (qk_)objectArray[3];
                    float f = ((Float)objectArray[4]).floatValue();
                    double d = (Double)objectArray[5];
                    double d9 = (Double)objectArray[6];
                    double d10 = (Double)objectArray[7];
                    l = j ^ l;
                    gT.a.b = poseStack;
                    gT.a.c = camera;
                    CallSite callSite = StringDecryptor.a("r", (long)-5969593514080202046L, (long)l);
                    gT.a.d = qk_2;
                    gT.a.e = f;
                    gT.a.f = d;
                    gT.a.g = d9;
                    gT.a.h = d10;
                    if (callSite == null) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)-5813820310265432871L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-5796532383747101425L, (long)l);
        }
        return a;
    }

    static {
        j = 37879783710156L;
        long l = j ^ 0x5CC460767EEAL;
        a = new gT();
        gT.b(null);
    }
}

