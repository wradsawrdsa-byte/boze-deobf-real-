/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.tt_;
import dev.boze.client.tv_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.inventory.ContainerInput;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tu_ {
    public ContainerInput a = null;
    public boolean b = false;
    private int c = -1;
    private int d = -1;
    public int e = 0;
    private boolean f = false;
    private static final long g = 92255146287919L;
    private static final Map j = new HashMap(13);

    public tu_ a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        this.c = n;
        return this;
    }

    public tu_ b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l10 = (l = g ^ l) ^ 0x2D3F39433A08L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = n;
        return this.a(new Object[]{tv_.a(objectArray2)});
    }

    public tu_ c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l10 = (l = g ^ l) ^ 0x38EA600E262CL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 9 + n;
        objectArray2[0] = l10;
        return this.b(objectArray2);
    }

    public tu_ d(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = g ^ l) ^ 0x76B1E5698812L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 36 + (3 - n);
        objectArray2[0] = l10;
        return this.b(objectArray2);
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    public void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l10 = (l = g ^ l) ^ 0x78A2868778EDL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 36 + (3 - n);
        objectArray2[0] = l10;
        this.b(objectArray2);
    }

    public void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l10 = (l = g ^ l) ^ 0x554AA7EB8D42L;
        this.c = this.d = n;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        this.g(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        boolean bl;
        long l;
        block46: {
            block47: {
                long l10 = (Long)objectArray[0];
                l = (l10 = g ^ l10) ^ 0x554AA7EB8D42L;
                bl = MinecraftAccess.l.player.containerMenu.getCarried().isEmpty();
                CallSite callSite = StringDecryptor.a("r", (long)7223361869046246878L, (long)l10);
                try {
                    if (this.a == null) break block46;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                tu_ tu_2 = this;
                if (tu_2.c == -1) break block46;
                tu_ tu_3 = this;
                if (tu_3.d == -1) break block46;
                tu_ tu_4 = tt_.a;
                if (tu_4.a != ContainerInput.SWAP) break block47;
                MinecraftAccess.l.gameMode.handleContainerInput(MinecraftAccess.l.player.containerMenu.containerId, this.c, this.d, ContainerInput.SWAP, MinecraftAccess.l.player);
                break block46;
            }
            this.h(new Object[]{this.c});
            if (this.b) {
                this.h(new Object[]{this.d});
            }
        }
        ContainerInput containerInput = this.a;
        boolean bl2 = this.b;
        int n = this.c;
        int n10 = this.d;
        this.a = null;
        this.b = false;
        this.c = -1;
        this.d = -1;
        this.e = 0;
        if (this.f) return;
        if (!bl) return;
        try {
            if (containerInput != ContainerInput.PICKUP) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl2) return;
        try {
            if (n == -1) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n11 = n10;
        if (n11 == -1) return;
        if (MinecraftAccess.l.player.containerMenu.getCarried().isEmpty()) return;
        this.f = true;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = n;
        objectArray2[0] = l;
        tt_.c(new Object[0]).f(objectArray2);
        this.f = false;
    }

    private void h(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        MinecraftAccess.l.gameMode.handleContainerInput(MinecraftAccess.l.player.containerMenu.containerId, n, this.e, this.a, MinecraftAccess.l.player);
    }
}

