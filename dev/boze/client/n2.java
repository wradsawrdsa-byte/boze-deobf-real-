/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.gT;
import dev.boze.client.nY;
import dev.boze.client.pM;
import dev.boze.client.qV;
import dev.boze.client.qX;
import dev.boze.client.qk_;
import dev.boze.client.qr_;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rE;
import dev.boze.client.rt_;
import dev.boze.client.t_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class n2
extends Module {
    public static final n2 x;
    private final rE y;
    private final BooleanOption z;
    private final BooleanOption A;
    public final FloatOption B;
    private final BooleanOption C;
    private final rt_ D;
    private final BooleanOption E;
    public final qV F;
    private final List G;
    public qk_ H;
    public qk_ I;
    private static final long J;
    private static final Map M;

    private n2() {
        long l = J ^ 0x1CE43D82E4D6L;
        long l10 = l ^ 0x1CC6514246B3L;
        super("Trails", "Shows fading trails behind players", ModuleCategory.Render, l10);
        this.y = new rE("Range", new int[]{0, 150}, 0, 250, 1, "Range to render trails within");
        this.z = new BooleanOption("Self", false, "Render trails for yourself");
        this.A = new BooleanOption("Invisibles", true, "Render trails for invisible players");
        this.B = new FloatOption("FadeTime", 1.0f, 0.1f, 10.0f, 0.1f, "Fade time in seconds");
        this.C = new BooleanOption("Shader", false, "Apply line bloom effect\nThickness in Shader module controls bloom strength\n");
        this.D = new rt_("Color", qx_.j, "Color for trails");
        this.E = new BooleanOption("MapColors", false, "Map changing colors to trail progress not time", () -> this.D.a((Object[])new Object[0]).b instanceof qr_);
        this.F = new qV(Vector3d::new);
        this.G = new ArrayList();
        this.D.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gT gT2) {
        long l;
        long l10;
        block39: {
            block38: {
                boolean bl;
                long l11;
                long l12;
                long l13;
                long l14;
                long l15;
                block37: {
                    n2 n22;
                    long l16;
                    long l17 = l16 = J ^ 0x3D9FAD1DDE78L;
                    l15 = l17 ^ 0x2BDFC6829C13L;
                    long l18 = l17 ^ 0x163793E871C9L;
                    l10 = l17 ^ 0x26F8A3137D95L;
                    long l19 = l17 ^ 0x3A177D09CC7CL;
                    l = l17 ^ 0x1E82A706655AL;
                    l14 = l17 ^ 0x51D69796F89EL;
                    l13 = l17 ^ 0x86C5F39A64AL;
                    l12 = l17 ^ 0x4090D07443FAL;
                    l11 = l17 ^ 0x5ADB49CF8CE3L;
                    int n = di_.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l18;
                        if (!r1.a(objectArray)) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        n22 = this;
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
                        if (n22.H != null) break block37;
                    }
                    this.H = new qk_(false, l19, false);
                }
                for (pM pM2 : this.G) {
                    Entity entity;
                    try {
                        entity = n2.l.level.getEntity(pM2.c);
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
                        if (entity != null) continue;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l13;
                    pM2.a(objectArray);
                }
                for (Entity entity : n2.l.level.entitiesForRendering()) {
                    Entity entity2;
                    n2 n23;
                    Entity entity3;
                    n2 n24;
                    int n;
                    try {
                        try {
                            n = entity.tickCount;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException4) {
                            try {
                                throw new RuntimeException(matchException4);
                            }
                            catch (MatchException matchException5) {
                                throw new RuntimeException(matchException5);
                            }
                        }
                    }
                    {
                        if (n <= 1) continue;
                        n24 = this;
                        entity3 = entity;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l15;
                    objectArray[0] = entity3;
                    boolean bl2 = n24.a(objectArray);
                    try {
                        if (!bl2) continue;
                        n23 = this;
                        entity2 = entity;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    double d = gT2.e;
                    Entity entity4 = entity2;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = d;
                    objectArray2[1] = entity4;
                    objectArray2[0] = l11;
                    n23.a(objectArray2);
                }
                try {
                    bl = this.C.a();
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (!bl) break block38;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l12;
                    objectArray[0] = (int)nY.x.I.a(new Object[0]);
                    qX.e(objectArray);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l14;
                    this.I = qX.a(objectArray3);
                    break block39;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException6) {
                        throw new RuntimeException(matchException6);
                    }
                }
            }
            this.I = null;
        }
        Iterator<Object> iterator = this.G.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = gT2.b;
                this.H.c(objectArray);
                return;
            }
            pM pM3 = (pM)iterator.next();
            try {
                Object[] objectArray = new Object[4];
                objectArray[3] = l10;
                objectArray[2] = (boolean)this.E.a();
                objectArray[1] = this.D.a(new Object[0]);
                objectArray[0] = gT2;
                pM3.c(objectArray);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Entity entity = (Entity)objectArray[1];
        double d = (Double)objectArray[2];
        long l10 = l = J ^ l;
        long l11 = l10 ^ 0x44E403E70356L;
        long l12 = l10 ^ 0x5E08874B25A2L;
        Object object = null;
        CallSite callSite = StringDecryptor.a("r", (long)6233801625792023262L, (long)l);
        Object object2 = this.G.iterator();
        while (object2.hasNext()) {
            pM pM2;
            pM pM3 = pM2 = (pM)object2.next();
            if (callSite == false) {
                try {
                    if (pM3.c != entity.getId()) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                pM3 = pM2;
            }
            object = pM3;
            break;
        }
        Object object3 = object;
        if (callSite == false) {
            if (object3 == null) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)6206925934470504491L, (long)l);
                ((pM)object).c = entity.getId();
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            object3 = this.F.a(objectArray3);
        }
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = d;
        objectArray4[1] = entity;
        objectArray4[0] = (Vector3d)object3;
        object2 = t_.b(objectArray4);
        StringDecryptor.a("\u00fd", (Object)object, (Object)new Object[]{object2}, (long)6076794775438813483L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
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
    // removed duplicate method

    static {
        J = 131826479489961L;
        M = new HashMap(13);
        x = new n2();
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

