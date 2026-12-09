/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix3x2fStack;

public class qe_
implements MinecraftAccess {
    public static boolean a;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        ItemStack itemStack = (ItemStack)objectArray[2];
        int n = (Integer)objectArray[3];
        int n10 = (Integer)objectArray[4];
        float f = ((Float)objectArray[5]).floatValue();
        boolean bl = (Boolean)objectArray[6];
        boolean bl2 = (Boolean)objectArray[7];
        l = b ^ l;
        Matrix3x2fStack matrix3x2fStack = guiGraphicsExtractor.pose();
        matrix3x2fStack.pushMatrix();
        matrix3x2fStack.scale(f, f);
        CallSite callSite = StringDecryptor.a("r", (long)-3256873081310859780L, (long)l);
        int n11 = (int)((float)n / f);
        int n12 = (int)((float)n10 / f);
        guiGraphicsExtractor.item(itemStack, n11, n12);
        CallSite callSite2 = callSite;
        if (callSite2 == null) {
            block15: {
                block16: {
                    try {
                        if (!bl) break block15;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    boolean bl3 = bl2;
                    if (bl3) break block16;
                    a = true;
                }
                guiGraphicsExtractor.itemDecorations(qe_.l.font, itemStack, n11, n12, null);
                if (!bl2) {
                    a = false;
                }
            }
            matrix3x2fStack.popMatrix();
        }
    }

    public static void b(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        ItemStack itemStack = (ItemStack)objectArray[1];
        int n = (Integer)objectArray[2];
        int n10 = (Integer)objectArray[3];
        long l = (Long)objectArray[4];
        float f = ((Float)objectArray[5]).floatValue();
        boolean bl = (Boolean)objectArray[6];
        long l10 = (l = b ^ l) ^ 0x56CF42ACB3B1L;
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = true;
        objectArray2[6] = bl;
        objectArray2[5] = Float.valueOf(f);
        objectArray2[4] = n10;
        objectArray2[3] = n;
        objectArray2[2] = itemStack;
        objectArray2[1] = guiGraphicsExtractor;
        objectArray2[0] = l10;
        qe_.a(objectArray2);
    }

    static {
        b = 7998017785272L;
        a = false;
    }
}

