/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dC;
import dev.boze.client.r3;
import java.lang.invoke.CallSite;
import java.util.Optional;
import net.minecraft.client.User;
import net.minecraft.core.UUIDUtil;

public class r4
extends r3 {
    private static final long e = 105305468664711L;

    public r4(String string) {
        super(dC.Cracked, string);
    }

    @Override
    public boolean a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.c.a = this.b;
        return true;
    }

    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0L;
        long l12 = l10 ^ 0x2A414E571465L;
        long l13 = l10 ^ 0x71FCF369DB40L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        super.b(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        this.c.a(objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l13;
        objectArray4[0] = new User(this.b, UUIDUtil.createOfflinePlayerUUID(this.b), "", Optional.empty(), Optional.empty());
        r4.a(objectArray4);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        boolean bl;
        block5: {
            long l = e ^ 0x3E7AFEF72A4DL;
            CallSite callSite = StringDecryptor.a("r", (long)6302784482601482147L, (long)l);
            bl = object instanceof r4;
            if (callSite != false) return bl;
            if (bl) break block5;
            return false;
        }
        bl = ((r4)object).a().equals(this.a());
        return bl;
    }
}

