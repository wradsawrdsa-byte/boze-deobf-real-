/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.v3;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Style;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class q5 {
    public final List a = new ArrayList();
    public List b = new ArrayList();
    public final StringBuilder c = new StringBuilder();
    public Style d = null;
    private static final long e = 130726682977431L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        Style style = (Style)objectArray[0];
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = e ^ l) ^ 0x3E6024548AD0L;
        CallSite callSite = StringDecryptor.a("r", (long)3710924785241334903L, (long)l);
        Style style2 = this.d;
        if (callSite != null) {
            block8: {
                try {
                    if (style2 != null) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.d = style;
            }
            style2 = style;
        }
        if (StringDecryptor.a("\u00fd", (Object)style2, (Object)this.d, (long)3507800709423772768L, (long)l) == false) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            this.b(objectArray2);
            this.d = style;
        }
        this.c.appendCodePoint(n);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        Object v3 = null;
        block7: {
            long l = (Long)objectArray[0];
            l = e ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-2506091653453559248L, (long)l);
            q5 q52 = this;
            if (callSite != null) {
                try {
                    if (q52.c.length() <= 0) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                q52 = this;
            }
            q52.b.add(new v3(this.c.toString(), this.d == null ? Style.EMPTY : this.d));
            this.c.setLength(0);
        }
    }

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = e ^ l) ^ 0xECDAE00EA33L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        this.b(objectArray2);
        this.a.add(this.b);
        this.b = new ArrayList();
        this.d = null;
    }

    // removed duplicate method
}

