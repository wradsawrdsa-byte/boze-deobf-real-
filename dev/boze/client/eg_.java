/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.render.ClientColor;
import dev.boze.api.render.ClientColorBinding;
import dev.boze.client.Module;
import dev.boze.client.qq_;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class eg_
extends ClientColor {
    private final String a;
    private final qq_ c;
    private static final long e = 54698732575469L;
    private static final Map h;

    public eg_(String string, qq_ qq_2, long l) {
        long l10 = (l = e ^ l) ^ 0x4B935902C054L;
        int n = (int)(l10 >>> 56);
        int n10 = (int)(l10 << 8 >>> 32);
        int n11 = (int)(l10 << 40 >>> 40);
        Object[] objectArray = new Object[5];
        objectArray[4] = qq_2;
        objectArray[3] = string;
        objectArray[2] = n11;
        objectArray[1] = n10;
        objectArray[0] = (int)((byte)n);
        this.a = this.a(objectArray);
        this.c = qq_2;
    }

    @Override
    public String getIdentifier() {
        return this.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ClientColor copy() {
        eg_ eg_2;
        block5: {
            boolean bl;
            block7: {
                block6: {
                    long l = e ^ 0xA852FF0E43BL;
                    long l10 = l ^ 0x3E09FDFB68A8L;
                    Module[] moduleArray = eg_.a();
                    try {
                        eg_2 = new eg_(this.a, this.c, l10);
                        if (moduleArray == null) break block5;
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
                        if (!Module.u()) break block6;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            Module.r((boolean)bl);
        }
        return eg_2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void choose(ClientColorBinding clientColorBinding) {
        long l = e ^ 0x49558A0CAAECL;
        try {
            if (this.c == null) return;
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
            if (clientColorBinding == null) return;
        }
        this.c.a(new Object[]{clientColorBinding});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void unchoose(ClientColorBinding clientColorBinding) {
        long l = e ^ 0x3777F161B22L;
        long l10 = l ^ 0x481B945079FFL;
        try {
            if (this.c == null) return;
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
            if (clientColorBinding == null) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = clientColorBinding;
        objectArray[0] = l10;
        this.c.b(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void delete() {
        block6: {
            qq_ qq_2;
            long l;
            block5: {
                long l10 = e ^ 0x66FF8169F733L;
                l = l10 ^ 0x55D76A492406L;
                Module[] moduleArray = eg_.a();
                try {
                    qq_2 = this.c;
                    if (moduleArray != null) break block5;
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
                    if (qq_2 == null) break block6;
                }
                qq_2 = this.c;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            qq_2.c(objectArray);
        }
    }

    public qq_ a(Object[] objectArray) {
        return this.c;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int getRed() {
        int n;
        Module[] moduleArray;
        block18: {
            block19: {
                qq_ qq_2;
                long l;
                block16: {
                    block17: {
                        qq_ qq_3;
                        block14: {
                            block15: {
                                long l10 = e ^ 0x16C42D9841A1L;
                                l = l10 ^ 0x19A32005A767L;
                                moduleArray = eg_.a();
                                try {
                                    qq_3 = this.c;
                                    if (moduleArray != null) break block14;
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw new RuntimeException(matchException);
                                    }
                                    catch (MatchException matchException2) {
                                        throw new RuntimeException(matchException2);
                                    }
                                }
                                if (qq_3 != null) break block15;
                                return 0;
                            }
                            qq_3 = this.c;
                        }
                        qq_2 = qq_3;
                        try {
                            n = qq_2 instanceof qt_;
                            if (moduleArray != null) break block16;
                            if (n == 0) break block17;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        qt_ qt_2 = (qt_)qq_2;
                        return qt_2.d;
                    }
                    qq_2 = this.c;
                    n = qq_2 instanceof qr_;
                }
                try {
                    if (moduleArray != null) break block18;
                    if (n == 0) break block19;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                qr_ qr_2 = (qr_)qq_2;
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                return qr_2.a((Object[])objectArray).d;
            }
            n = this.c instanceof qs_;
        }
        try {
            if (moduleArray != null) return n;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        if (n == 0) return 0;
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int getGreen() {
        int n;
        Module[] moduleArray;
        block18: {
            block19: {
                qq_ qq_2;
                long l;
                block16: {
                    block17: {
                        qq_ qq_3;
                        block14: {
                            block15: {
                                long l10 = e ^ 0x64600BE3632L;
                                l = l10 ^ 0x9210D23D0F4L;
                                moduleArray = eg_.a();
                                try {
                                    qq_3 = this.c;
                                    if (moduleArray != null) break block14;
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw new RuntimeException(matchException);
                                    }
                                    catch (MatchException matchException2) {
                                        throw new RuntimeException(matchException2);
                                    }
                                }
                                if (qq_3 != null) break block15;
                                return 0;
                            }
                            qq_3 = this.c;
                        }
                        qq_2 = qq_3;
                        try {
                            n = qq_2 instanceof qt_;
                            if (moduleArray != null) break block16;
                            if (n == 0) break block17;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        qt_ qt_2 = (qt_)qq_2;
                        return qt_2.e;
                    }
                    qq_2 = this.c;
                    n = qq_2 instanceof qr_;
                }
                try {
                    if (moduleArray != null) break block18;
                    if (n == 0) break block19;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                qr_ qr_2 = (qr_)qq_2;
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                return qr_2.a((Object[])objectArray).e;
            }
            n = this.c instanceof qs_;
        }
        try {
            if (moduleArray != null) return n;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        if (n == 0) return 0;
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int getBlue() {
        int n;
        Module[] moduleArray;
        block18: {
            block19: {
                qq_ qq_2;
                long l;
                block16: {
                    block17: {
                        qq_ qq_3;
                        block14: {
                            block15: {
                                long l10 = e ^ 0x39983A534DFAL;
                                l = l10 ^ 0x36FF37CEAB3CL;
                                moduleArray = eg_.a();
                                try {
                                    qq_3 = this.c;
                                    if (moduleArray != null) break block14;
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw new RuntimeException(matchException);
                                    }
                                    catch (MatchException matchException2) {
                                        throw new RuntimeException(matchException2);
                                    }
                                }
                                if (qq_3 != null) break block15;
                                return 0;
                            }
                            qq_3 = this.c;
                        }
                        qq_2 = qq_3;
                        try {
                            n = qq_2 instanceof qt_;
                            if (moduleArray != null) break block16;
                            if (n == 0) break block17;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        qt_ qt_2 = (qt_)qq_2;
                        return qt_2.f;
                    }
                    qq_2 = this.c;
                    n = qq_2 instanceof qr_;
                }
                try {
                    if (moduleArray != null) break block18;
                    if (n == 0) break block19;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                qr_ qr_2 = (qr_)qq_2;
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                return qr_2.a((Object[])objectArray).f;
            }
            n = this.c instanceof qs_;
        }
        try {
            if (moduleArray != null) return n;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        if (n == 0) return 0;
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int getPacked() {
        int n;
        Module[] moduleArray;
        block18: {
            block19: {
                qq_ qq_2;
                long l;
                long l10;
                block16: {
                    block17: {
                        qq_ qq_3;
                        block14: {
                            block15: {
                                long l11;
                                long l12 = l11 = e ^ 0xB4BC2D0C712L;
                                l10 = l12 ^ 0x42CCF4D21D4L;
                                l = l12 ^ 0x5DB1B7636635L;
                                moduleArray = eg_.a();
                                try {
                                    qq_3 = this.c;
                                    if (moduleArray != null) break block14;
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw new RuntimeException(matchException);
                                    }
                                    catch (MatchException matchException2) {
                                        throw new RuntimeException(matchException2);
                                    }
                                }
                                if (qq_3 != null) break block15;
                                return 0;
                            }
                            qq_3 = this.c;
                        }
                        qq_2 = qq_3;
                        try {
                            n = qq_2 instanceof qt_;
                            if (moduleArray != null) break block16;
                            if (n == 0) break block17;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        qt_ qt_2 = (qt_)qq_2;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l;
                        objectArray[0] = 255;
                        return qt_2.g(objectArray);
                    }
                    qq_2 = this.c;
                    n = qq_2 instanceof qr_;
                }
                try {
                    if (moduleArray != null) break block18;
                    if (n == 0) break block19;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                qr_ qr_2 = (qr_)qq_2;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = 255;
                return qr_2.a(objectArray).g(objectArray2);
            }
            n = this.c instanceof qs_;
        }
        try {
            if (moduleArray != null) return n;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        if (n == 0) return 0;
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        long l = e ^ 0x6484F3CB88DL;
        h = new HashMap(13);
        eg_.b(null);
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

