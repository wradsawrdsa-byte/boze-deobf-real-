/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.state.gui.GuiRenderState;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class qf_ {
    private static GuiRenderState a;
    private static GuiRenderer b;
    private static GuiGraphicsExtractor c;
    private static SubmitNodeStorage d;
    private static FeatureRenderDispatcher e;
    private static final long f;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = f ^ l;
        if (b == null) return false;
        if (c == null) return false;
        return true;
    }

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void b(Object[] objectArray) {
        Minecraft minecraft;
        block5: {
            minecraft = (Minecraft)objectArray[0];
            long l = (Long)objectArray[1];
            l = f ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-6806904890961600840L, (long)l);
            if (callSite != null) return;
            if (b != null) break block5;
            return;
        }
        c = new GuiGraphicsExtractor(minecraft, a, 0, 0);
    }

    // removed duplicate method

    public static void c(Object[] objectArray) {
        GuiRenderer guiRenderer;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                GpuBufferSlice gpuBufferSlice = (GpuBufferSlice)objectArray[1];
                l = f ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)151458422486334763L, (long)l);
                guiRenderer = b;
                if (callSite != null) break block2;
                if (guiRenderer != null) break block3;
                return;
            }
            b.render();
            guiRenderer = b;
        }
        guiRenderer.endFrame();
        qf_.d.submitsPerOrder.clear();
    }

    static {
        f = 107105006626084L;
    }
}

