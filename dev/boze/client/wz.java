/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.StringDecryptor;
import dev.boze.client.qj_;
import dev.boze.client.qm_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.vU;
import dev.boze.client.wA;
import dev.boze.client.wk;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class wz
extends SubmitNodeCollection {
    public final wA a;
    private static final long b = 31404488384062L;
    private static final Map e = new HashMap(13);

    public wz(wA wA2) {
        wA wA3 = wA2;
        Objects.requireNonNull(wA3);
        this.a = wA3;
    }

    private int a(Object[] objectArray) {
        int n;
        block10: {
            long l;
            qt_ qt_2;
            block11: {
                CallSite callSite;
                long l10;
                block8: {
                    block9: {
                        block6: {
                            block7: {
                                qt_2 = (qt_)objectArray[0];
                                long l11 = (Long)objectArray[1];
                                long l12 = l11 = b ^ l11;
                                l10 = l12 ^ 0x5E9A6B281EBAL;
                                l = l12 ^ 0x5F26749F5167L;
                                callSite = StringDecryptor.a("r", (long)-5804721756918427584L, (long)l11);
                                n = this.a.e instanceof qs_;
                                if (callSite != null) break block6;
                                if (n == 0) break block7;
                                int n10 = (int)(qt_2.a(new Object[0]) * 255.0f);
                                int n11 = (int)(qt_2.b(new Object[0]) * 255.0f);
                                int n12 = 255;
                                int n13 = (int)(qt_2.c(new Object[0]) * 255.0f);
                                Object[] objectArray2 = new Object[5];
                                objectArray2[4] = l10;
                                objectArray2[3] = n13;
                                objectArray2[2] = n12;
                                objectArray2[1] = n11;
                                objectArray2[0] = n10;
                                return qt_.e(objectArray2);
                            }
                            float f = this.a.f - 0.0f;
                            n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                        }
                        if (callSite != null) break block8;
                        if (n <= 0) break block9;
                        int n14 = (int)((float)qt_2.d + (float)(255 - qt_2.d) * this.a.f);
                        int n15 = (int)((float)qt_2.e + (float)(255 - qt_2.e) * this.a.f);
                        int n16 = (int)((float)qt_2.f + (float)(255 - qt_2.f) * this.a.f);
                        Object[] objectArray3 = new Object[5];
                        objectArray3[4] = l10;
                        objectArray3[3] = 255;
                        objectArray3[2] = n16;
                        objectArray3[1] = n15;
                        objectArray3[0] = n14;
                        return qt_.e(objectArray3);
                    }
                    float f = this.a.f - 0.0f;
                    n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                }
                if (callSite != null) break block10;
                if (n >= 0) break block11;
                int n17 = Math.max(0, (int)((float)qt_2.d * (1.0f + this.a.f)));
                int n18 = Math.max(0, (int)((float)qt_2.e * (1.0f + this.a.f)));
                int n19 = Math.max(0, (int)((float)qt_2.f * (1.0f + this.a.f)));
                Object[] objectArray4 = new Object[5];
                objectArray4[4] = l10;
                objectArray4[3] = 255;
                objectArray4[2] = n19;
                objectArray4[1] = n18;
                objectArray4[0] = n17;
                return qt_.e(objectArray4);
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l;
            objectArray5[0] = 255;
            n = qt_2.g(objectArray5);
        }
        return n;
    }

    public void submitShadow(PoseStack poseStack, float f, List list) {
    }

    @Override
    public void submitNameTag(PoseStack poseStack, @Nullable Vec3 vec3, int n, Component component, boolean bl, int n10, CameraRenderState cameraRenderState) {
    }

    @Override
    public void submitText(PoseStack poseStack, float f, float f5, FormattedCharSequence formattedCharSequence, boolean bl, Font.DisplayMode displayMode, int n, int n10, int n11, int n12) {
    }

    @Override
    public void submitFlame(PoseStack poseStack, EntityRenderState entityRenderState, Quaternionf quaternionf) {
    }

    @Override
    public void submitLeash(PoseStack poseStack, EntityRenderState.LeashState leashState) {
    }

    public void submitModel(Model model, Object object, PoseStack poseStack, RenderType renderType, int n, int n10, int n11, @Nullable TextureAtlasSprite textureAtlasSprite, int n12, @Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
        long l;
        long l10 = l = b ^ 0x2B8DBE0B0E8L;
        long l11 = l10 ^ 0x20EFB1A4D2FDL;
        long l12 = l10 ^ 0x3ADB504A1A45L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = this.a.e.a(objectArray);
        int n13 = this.a(objectArray2);
        this.a.a(new Object[0]);
        super.submitModel(model, object, poseStack, renderType, n, n10, n13, textureAtlasSprite, n13, crumblingOverlay);
    }

    @Override
    public void submitModelPart(ModelPart modelPart, PoseStack poseStack, RenderType renderType, int n, int n10, @Nullable TextureAtlasSprite textureAtlasSprite, int n11, @Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlay, int n12) {
        long l;
        long l10 = l = b ^ 0x22131198681AL;
        long l11 = l10 ^ 0x447BDC0A0FL;
        long l12 = l10 ^ 0x1A709A32C2B7L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = this.a.e.a(objectArray);
        int n13 = this.a(objectArray2);
        this.a.a(new Object[0]);
        super.submitModelPart(modelPart, poseStack, renderType, n, n10, textureAtlasSprite, n13, crumblingOverlay, n13);
    }

    @Override
    public void submitMovingBlock(PoseStack poseStack, MovingBlockRenderState movingBlockRenderState, int n) {
    }

    public void submitBlockModel(PoseStack poseStack, RenderType renderType, List list, int[] nArray, int n, int n10, int n11) {
        long l;
        long l10 = l = b ^ 0x326F4A480821L;
        long l11 = l10 ^ 0x1038200C6A34L;
        long l12 = l10 ^ 0xA0CC1E2A28CL;
        long l13 = l10 ^ 0x6714CCF338A7L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = this.a.e.a(objectArray);
        int n12 = this.a(objectArray2);
        this.a.a(new Object[0]);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l13;
        objectArray3[0] = list;
        super.submitBlockModel(poseStack, renderType, this.a(objectArray3), new int[]{n12}, n, n10, n12);
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void submitItem(PoseStack poseStack, ItemDisplayContext itemDisplayContext, int n, int n10, int n11, int[] nArray, List list, ItemStackRenderState.FoilType foilType) {
        long l;
        long l10;
        long l11;
        block13: {
            int n12;
            block12: {
                wA wA2;
                long l12;
                long l13 = l12 = b ^ 0x95BB3CC4E21L;
                l11 = l13 ^ 0x4183AE4C5B1FL;
                l10 = l13 ^ 0x2B0CD9882C34L;
                l = l13 ^ 0x31383866E48CL;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = this.a.e.a(objectArray);
                n12 = this.a(objectArray2);
                String string = qj_.b();
                try {
                    wA2 = this.a;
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
                    if (wA2.g == null) break block12;
                    if (this.a.g[0] == n12) break block13;
                }
            }
            this.a.g = new int[]{n12, n12, n12, n12};
        }
        this.a.a(new Object[0]);
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = this.a.e.a(objectArray);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l11;
        objectArray4[0] = list;
        super.submitItem(poseStack, itemDisplayContext, n, n10, this.a(objectArray3), this.a.g, this.b(objectArray4), foilType);
    }

    private List b(Object[] objectArray) {
        wk wk2;
        List list = (List)objectArray[0];
        long l = (Long)objectArray[1];
        l = b ^ l;
        wk wk3 = wk2;
        wk wk4 = wk2;
        wz wz2 = this;
        List list2 = list != null ? list : List.of();
        wk3(wz2, list2);
        return wk4;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    @Override
    public void submitCustomGeometry(PoseStack poseStack, RenderType renderType, SubmitNodeCollector.CustomGeometryRenderer customGeometryRenderer) {
        long l;
        long l10 = l = b ^ 0x26BC5F85CC3CL;
        long l11 = l10 ^ 0x4974427129DCL;
        long l12 = l10 ^ 0x4EB35C1AE29L;
        long l13 = l10 ^ 0x1EDFD42F6691L;
        Object[] objectArray = new Object[2];
        objectArray[1] = renderType;
        objectArray[0] = l11;
        RenderType renderType2 = wA.a(objectArray);
        try {
            if (renderType2 == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l13;
        objectArray3[0] = this.a.e.a(objectArray2);
        int n = this.a(objectArray3);
        this.a.a(new Object[0]);
        int n10 = n;
        SubmitNodeCollector.CustomGeometryRenderer customGeometryRenderer2 = customGeometryRenderer;
        super.submitCustomGeometry(poseStack, renderType2, (pose, vertexConsumer) -> customGeometryRenderer2.render(pose, new vU(vertexConsumer, n10)));
    }

    @Override
    public void submitQuadParticleGroup(QuadParticleRenderState quadParticleRenderState) {
    }
}

