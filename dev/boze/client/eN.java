/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.Boze;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fM;
import dev.boze.client.fV;
import dev.boze.client.gc_;
import dev.boze.client.ni_;
import dev.boze.client.nk_;
import dev.boze.client.us_;
import dev.boze.client.uv_;
import dev.boze.client.uw_;
import dev.boze.client.we_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.phys.Vec3;

public class eN
extends ek_ {
    private us_ f;
    private boolean g;
    private boolean h;
    private uw_ i = null;
    private static final long k = 1853832094382L;
    private static final Map o = new HashMap(13);

    public eN() {
        super("flyto", "FlyTo", "Flies to specified location", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = IntegerArgumentType.integer();
        objectArray2[0] = "X";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = IntegerArgumentType.integer();
        objectArray3[0] = "Y";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = IntegerArgumentType.integer();
        objectArray4[0] = "Z";
        literalArgumentBuilder.then(eN.a(objectArray2).then(eN.a(objectArray3).then(eN.a(objectArray4).executes(commandContext -> {
            long l = k ^ 0x6A5708350CDEL;
            long l10 = l ^ 0xE96D0FCFC95L;
            BlockPos blockPos = new BlockPos(commandContext.getArgument("X", Integer.class), commandContext.getArgument("Y", Integer.class), commandContext.getArgument("Z", Integer.class));
            Object[] objectArray = new Object[3];
            objectArray[2] = new we_(true, ni_.x.m(new Object[0]), nk_.x.m(new Object[0]), false);
            objectArray[1] = blockPos;
            objectArray[0] = l10;
            this.g(objectArray);
            return 1;
        }))));
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = fM.a(new Object[0]);
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eN.c>";
        literalArgumentBuilder.then(eN.a(objectArray5).executes(commandContext -> {
            long l;
            long l10 = l = k ^ 0xC558DB0FF56L;
            long l11 = l10 ^ 0x689455790F1DL;
            long l12 = l10 ^ 0x17B01C739BC4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = commandContext;
            objectArray[0] = l12;
            AbstractClientPlayer abstractClientPlayer = fM.a(objectArray);
            BlockPos blockPos = BlockPos.containing(abstractClientPlayer.position());
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = new we_(true, ni_.x.m(new Object[0]), nk_.x.m(new Object[0]), false);
            objectArray2[1] = blockPos;
            objectArray2[0] = l11;
            this.g(objectArray2);
            return 1;
        }));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        we_ we_2 = (we_)objectArray[2];
        long l10 = (l = k ^ l) ^ 0x52480C1D1BCL;
        long l11 = l10 >>> 8;
        int n = (int)(l10 << 56 >>> 56);
        CallSite callSite = StringDecryptor.a("r", (long)-843451483402223070L, (long)l);
        eN eN2 = this;
        if (callSite != false) {
            block6: {
                try {
                    if (!eN2.g) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Boze.d.unsubscribe(this);
                this.g = false;
                this.h = false;
            }
            this.i = null;
            this.f = new us_(blockPos, l11, we_2, (byte)n);
            this.g = true;
            eN2 = this;
        }
        eN2.h = true;
        Boze.d.subscribe(this);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        block17: {
            long l;
            block16: {
                boolean bl;
                long l10;
                long l11;
                block15: {
                    boolean bl2;
                    long l12;
                    long l13 = l12 = k ^ 0xFCE9B6897FAL;
                    l = l13 ^ 0x692C1EF661AAL;
                    l11 = l13 ^ 0x6C19EDD03820L;
                    long l14 = l13 ^ 0x682E8901F119L;
                    l10 = l13 ^ 0x6423702B1565L;
                    int n = eU.a();
                    try {
                        if (!this.h) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l14;
                    this.f.a(objectArray);
                    bl = this.f.q(new Object[0]);
                    try {
                        bl2 = bl;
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
                                throw new RuntimeException(matchException3);
                            }
                        }
                    }
                    {
                        if (bl2) break block15;
                        if (!this.f.r(new Object[0])) return;
                    }
                }
                try {
                    if (!bl) break block16;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l11;
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = 5.0;
                    objectArray2[2] = 3.0;
                    objectArray2[1] = this.f.b(objectArray);
                    objectArray2[0] = l10;
                    this.i = uv_.a(objectArray2);
                    this.f = null;
                    break block17;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Unable to find path";
            this.f(objectArray);
            Boze.d.unsubscribe(this);
        }
        this.h = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gc_ gc_2) {
        Vec3 vec3;
        block9: {
            uw_ uw_2;
            int n;
            long l;
            block8: {
                long l10 = k ^ 0x2A4B796F230L;
                l = l10 ^ 0x47457E396561L;
                n = eU.a();
                try {
                    uw_2 = this.i;
                    if (n == 0) break block8;
                    if (uw_2 == null) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                uw_2 = this.i;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            vec3 = uw_2.a(objectArray);
            try {
                if (n == 0) return;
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
                if (vec3 != null) break block9;
            }
            this.i = null;
            Boze.d.unsubscribe(this);
            return;
        }
        gc_2.e = vec3;
        eN.l.player.setDeltaMovement(Vec3.ZERO);
        gc_2.f = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        block8: {
            eN eN2;
            long l;
            block9: {
                long l10 = k ^ 0x20B0E03488FFL;
                l = l10 ^ 0x465265AA7EAFL;
                int n = eU.a();
                try {
                    if (!(fV2.c instanceof ClientboundPlayerPositionPacket)) break block8;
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
                            throw new RuntimeException(matchException3);
                        }
                    }
                }
                {
                    eN2 = this;
                    if (n == 0) break block9;
                    if (eN2.i == null) break block8;
                }
                this.i = null;
                Boze.d.unsubscribe(this);
                eN2 = this;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Path interrupted";
            eN2.f(objectArray);
        }
    }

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

