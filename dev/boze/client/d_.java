/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.BindOption;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.Module;
import dev.boze.client.Option;
import dev.boze.client.ef_;
import dev.boze.client.jS;
import dev.boze.client.rI;
import dev.boze.client.tl_;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class d_
extends BindOption
implements jS {
    private final rI a;
    private static final long e = 65467330345845L;

    public d_(ClientModule clientModule, rI rI2) {
        super((BaseModule)clientModule, rI2.a, rI2.b, rI2.a(new Object[0]).a(new Object[0]), rI2.a(new Object[0]).c(new Object[0]));
        this.a = rI2;
    }

    @Override
    public Bind getValue() {
        boolean bl;
        Bind bind;
        Bind bind2;
        long l = e ^ 0x1E8F1C314998L;
        tl_ tl_2 = this.a.a(new Object[0]);
        try {
            Bind bind3;
            bind2 = bind3;
            bind = bind3;
            bl = !tl_2.c(new Object[0]);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        bind2(bl, tl_2.a(new Object[0]));
        return bind;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Bind setValue(Bind bind) {
        Bind bind2;
        boolean bl;
        tl_ tl_2;
        tl_ tl_3;
        long l = e ^ 0x522003B444E8L;
        String string = ef_.a();
        try {
            tl_ tl_4;
            tl_3 = tl_4;
            tl_2 = tl_4;
            bl = !bind.isButton();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        tl_3(bl, bind.getBind());
        tl_ tl_5 = tl_2;
        try {
            this.a.c(new Object[]{tl_5});
            bind2 = this.getValue();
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
            Module.r((!Module.t() ? 1 : 0) != 0);
        }
        return bind2;
    }

    @Override
    public Bind reset() {
        this.a.b(new Object[0]);
        return this.getValue();
    }

    @Override
    public void setBind(Bind bind) {
        boolean bl;
        tl_ tl_2;
        tl_ tl_3;
        long l = e ^ 0x135688A8A04L;
        String string = ef_.a();
        try {
            tl_ tl_4;
            tl_3 = tl_4;
            tl_2 = tl_4;
            bl = !bind.isButton();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        tl_3(bl, bind.getBind());
        tl_ tl_5 = tl_2;
        try {
            this.a.c(new Object[]{tl_5});
            if (!Module.u()) {
                ef_.b("b004R");
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    public void setBind(int n, boolean bl) {
        boolean bl2;
        tl_ tl_2;
        tl_ tl_3;
        long l = e ^ 0x71F2925E9B4CL;
        try {
            tl_ tl_4;
            tl_3 = tl_4;
            tl_2 = tl_4;
            bl2 = !bl;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        tl_3(bl2, n);
        tl_ tl_5 = tl_2;
        this.a.c(new Object[]{tl_5});
    }

    @Override
    public int getBind() {
        return this.a.a(new Object[0]).a(new Object[0]);
    }

    @Override
    public boolean isButton() {
        boolean bl;
        long l = e ^ 0x637BAE208350L;
        String string = ef_.a();
        try {
            bl = this.a.a(new Object[0]).c(new Object[0]);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    @Override
    public boolean isParent() {
        long l = e ^ 0x1D2B4D8B4BCFL;
        long l10 = l ^ 0x24121AB1AF36L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        return this.a.a(objectArray);
    }

    @Override
    public rI a(Object[] objectArray) {
        return this.a;
    }

    // removed duplicate method

    @Override
    public Object setValue(Object object) {
        return this.setValue((Bind)object);
    }

    // removed duplicate method

    // removed duplicate method
}

