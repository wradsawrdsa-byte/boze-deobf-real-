/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.BozeInstance;
import dev.boze.api.event.EventShader;
import dev.boze.api.render.ClientColor;
import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eg_;
import dev.boze.client.gR;
import dev.boze.client.j_;
import dev.boze.client.nF;
import dev.boze.client.nH;
import dev.boze.client.q1;
import dev.boze.client.q3;
import dev.boze.client.q7;
import dev.boze.client.qF;
import dev.boze.client.qG;
import dev.boze.client.qH;
import dev.boze.client.qI;
import dev.boze.client.qJ;
import dev.boze.client.qK;
import dev.boze.client.qL;
import dev.boze.client.qS;
import dev.boze.client.qX;
import dev.boze.client.qY;
import dev.boze.client.qg_;
import dev.boze.client.qs_;
import dev.boze.client.uq_;
import java.lang.invoke.CallSite;

public class qM {
    public static qF a;
    public static qF b;
    public static qF c;
    public static qF d;
    public static qI e;
    public static qI f;
    public static qJ g;
    public static qJ h;
    public static qK i;
    public static qK j;
    public static qL k;
    public static qL l;
    public static boolean m;
    public static boolean n;
    public static boolean o;
    public static boolean p;
    public static boolean q;
    private static final long r;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block7: {
                block5: {
                    l = (Long)objectArray[0];
                    long l10 = l = r ^ l;
                    long l11 = l10 ^ 0x4E94E77533FDL;
                    long l12 = l10 ^ 0x72B3CA90FA3FL;
                    long l13 = l10 ^ 0x5EE5C95B02CBL;
                    long l14 = l10 ^ 0x71E3ABCEEBE9L;
                    long l15 = l10 ^ 0x6002D1CE2477L;
                    long l16 = l10 ^ 0x5F350E969DC0L;
                    long l17 = l10 ^ 0x424A42D36BA9L;
                    a = new qF(l13, qg_.r);
                    b = new qF(l13, qg_.s);
                    c = new qG(qg_.r, l14);
                    CallSite callSite = StringDecryptor.a("r", (long)4160783024710945569L, (long)l);
                    d = new qH(l16, qg_.s);
                    e = new qI(qg_.x, l17, qg_.z);
                    f = new qI(qg_.y, l17, qg_.A);
                    g = new qJ(qg_.x, qg_.z, l11);
                    h = new qJ(qg_.y, qg_.A, l11);
                    i = new qK(qg_.x, qg_.z, l12);
                    j = new qK(qg_.y, qg_.A, l12);
                    k = new qL(qg_.x, l15, qg_.z);
                    qM.l = new qL(qg_.y, l15, qg_.A);
                    if (callSite == false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)4299072267315699745L, (long)l) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block7;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)4284861453473430007L, (long)l);
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        Object object;
        long l = (Long)objectArray[0];
        long l10 = l = r ^ l;
        long l11 = l10 ^ 0x761E71ACA6D4L;
        long l12 = l10 ^ 0x141DC71C2B0CL;
        long l13 = l10 ^ 0x1A7CFA3AAFF6L;
        long l14 = l10 ^ 0x7910608506CFL;
        long l15 = l10 ^ 0x2AB38BA921CAL;
        CallSite callSite = StringDecryptor.a("r", (long)844717117903419686L, (long)l);
        Boze.d.post(gR.a(new Object[0]));
        CallSite callSite2 = callSite;
        n = false;
        o = false;
        Object object2 = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)628330765608164830L, (long)l), (Object)new Object[0], (long)602358311597981640L, (long)l).iterator();
        while (object2.hasNext()) {
            object = (j_)object2.next();
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            n |= object.a(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l14;
            o |= object.b(objectArray3);
        }
        object2 = EventShader.get();
        BozeInstance.INSTANCE.post(object2);
        object = ((EventShader)object2).getColors().iterator();
        while (true) {
            block46: {
                boolean bl;
                ClientColor clientColor;
                if (object.hasNext()) {
                    clientColor = (ClientColor)object.next();
                    bl = clientColor instanceof eg_;
                }
                if (n) {
                    qF qF2;
                    try {
                        qF2 = a;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (qF2 != null) {
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l15;
                        a.b(objectArray4);
                    }
                }
                if (o) {
                    qF qF3;
                    try {
                        qF3 = b;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (qF3 != null) {
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l15;
                        b.b(objectArray5);
                    }
                }
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l12;
                p = StringDecryptor.a("\u00fd", (Object)nF.x, (Object)objectArray6, (long)639418160850622188L, (long)l);
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l13;
                q = StringDecryptor.a("\u00fd", (Object)nF.x, (Object)objectArray7, (long)760073220979957086L, (long)l);
                if (p) {
                    qF qF4;
                    try {
                        qF4 = c;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (qF4 != null) {
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l15;
                        c.b(objectArray8);
                    }
                }
                if (q) {
                    qF qF5;
                    try {
                        qF5 = d;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (qF5 != null) {
                        Object[] objectArray9 = new Object[1];
                        objectArray9[0] = l15;
                        d.b(objectArray9);
                    }
                }
                return;
                if (!bl) continue;
                eg_ eg_2 = (eg_)clientColor;
                try {
                    if (eg_2.a(new Object[0]) instanceof qs_) {
                    }
                    break block46;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                o = true;
                continue;
            }
            n = true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] objectArray) {
        block21: {
            qF qF2;
            long l;
            block20: {
                long l10 = (Long)objectArray[0];
                l = (l10 = r ^ l10) ^ 0x1678BB75699L;
                CallSite callSite = StringDecryptor.a("r", (long)4272806444163402195L, (long)l10);
                boolean bl = n;
                if (callSite == false) {
                    block19: {
                        try {
                            if (!bl) break block19;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        qF qF3 = a;
                        if (qF3 != null) {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l;
                            a.g(objectArray2);
                        }
                    }
                    bl = o;
                }
                if (!bl) break block21;
                try {
                    qF2 = b;
                    if (callSite != false) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (qF2 == null) break block21;
                qF2 = b;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            qF2.g(objectArray3);
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        block74: {
            qF qF2;
            CallSite callSite;
            CallSite callSite2;
            boolean bl;
            long l;
            block64: {
                boolean bl2;
                CallSite callSite3;
                block73: {
                    block63: {
                        CallSite callSite4;
                        block72: {
                            long l10;
                            block62: {
                                nH nH2;
                                block71: {
                                    CallSite callSite5;
                                    long l11;
                                    block70: {
                                        block61: {
                                            nH nH3;
                                            block69: {
                                                Object object;
                                                block67: {
                                                    block68: {
                                                        block60: {
                                                            long l12;
                                                            block66: {
                                                                block59: {
                                                                    long l13;
                                                                    block65: {
                                                                        block58: {
                                                                            l10 = (Long)objectArray[0];
                                                                            long l14 = l10 = r ^ l10;
                                                                            l11 = l14 ^ 0x1AC45657C4CBL;
                                                                            l = l14 ^ 0x7C534D60C596L;
                                                                            l13 = l14 ^ 0x1FD024CA2454L;
                                                                            l12 = l14 ^ 0x5959772FDCAL;
                                                                            callSite3 = StringDecryptor.a("r", (long)5869099190091342828L, (long)l10);
                                                                            object = n;
                                                                            if (callSite3 != false) break block65;
                                                                            if (object) {
                                                                            }
                                                                            break block58;
                                                                            qF qF3 = a;
                                                                            if (qF3 != null) {
                                                                                Object[] objectArray2 = new Object[1];
                                                                                objectArray2[0] = l13;
                                                                                a.h(objectArray2);
                                                                            }
                                                                            break block58;
                                                                            if (true) { // pseudo catch (MatchException matchException)
                                                                                throw matchException;
                                                                            }
                                                                        }
                                                                        object = o;
                                                                    }
                                                                    if (callSite3 != false) break block66;
                                                                    if (object) {
                                                                    }
                                                                    break block59;
                                                                    qF qF4 = b;
                                                                    if (qF4 != null) {
                                                                        Object[] objectArray3 = new Object[1];
                                                                        objectArray3[0] = l13;
                                                                        b.h(objectArray3);
                                                                    }
                                                                    break block59;
                                                                    if (true) { // pseudo catch (MatchException matchException)
                                                                        throw matchException;
                                                                    }
                                                                }
                                                                Object[] objectArray4 = new Object[1];
                                                                objectArray4[0] = l11;
                                                                object = StringDecryptor.a("\u00fd", (Object)nH.x, (Object)objectArray4, (long)5956658657764702893L, (long)l10);
                                                            }
                                                            if (callSite3 != false) break block67;
                                                            if (!object) {
                                                            }
                                                            break block60;
                                                            Object[] objectArray5 = new Object[1];
                                                            objectArray5[0] = l12;
                                                            CallSite callSite6 = StringDecryptor.a("\u00fd", (Object)nF.x, (Object)objectArray5, (long)5869263276465384436L, (long)l10);
                                                            if (callSite6 == false) break block68;
                                                            break block60;
                                                            if (true) { // pseudo catch (MatchException matchException)
                                                                throw matchException;
                                                            }
                                                        }
                                                        object = true;
                                                        break block67;
                                                    }
                                                    object = 0;
                                                }
                                                bl = object;
                                                nH3 = nH.x;
                                                if (callSite3 == false) {
                                                    Object[] objectArray6 = new Object[1];
                                                    objectArray6[0] = l11;
                                                    if (StringDecryptor.a("\u00fd", (Object)nH3, (Object)objectArray6, (long)5956658657764702893L, (long)l10) != false) {
                                                    }
                                                    break block61;
                                                    nH3 = nH.x;
                                                    break block69;
                                                    if (true) { // pseudo catch (MatchException matchException)
                                                        throw matchException;
                                                    }
                                                }
                                            }
                                            callSite5 = StringDecryptor.a("\u00fd", (Object)nH3, (Object)new Object[0], (long)6032765354683392510L, (long)l10);
                                            break block70;
                                        }
                                        callSite5 = StringDecryptor.a("\u00fd", (Object)nF.x, (Object)new Object[0], (long)5960139433921168499L, (long)l10);
                                    }
                                    callSite2 = callSite5;
                                    nH2 = nH.x;
                                    if (callSite3 == false) {
                                        Object[] objectArray7 = new Object[1];
                                        objectArray7[0] = l11;
                                        if (StringDecryptor.a("\u00fd", (Object)nH2, (Object)objectArray7, (long)5956658657764702893L, (long)l10) != false) {
                                        }
                                        break block62;
                                        nH2 = nH.x;
                                        break block71;
                                        if (true) { // pseudo catch (MatchException matchException)
                                            throw matchException;
                                        }
                                    }
                                }
                                callSite4 = StringDecryptor.a("\u00fd", (Object)nH2, (Object)new Object[0], (long)5973942988615996157L, (long)l10);
                                break block72;
                            }
                            callSite4 = StringDecryptor.a("\u00fd", (Object)nF.x, (Object)new Object[0], (long)5843812916777839238L, (long)l10);
                        }
                        callSite = callSite4;
                        bl2 = n;
                        if (callSite3 != false) break block73;
                        if (bl2) {
                        }
                        break block63;
                        qF qF5 = a;
                        if (qF5 != null) {
                            Object[] objectArray8 = new Object[4];
                            objectArray8[3] = Float.valueOf((float)callSite);
                            objectArray8[2] = Float.valueOf((float)callSite2);
                            objectArray8[1] = bl;
                            objectArray8[0] = l;
                            a.j(objectArray8);
                        }
                        break block63;
                        if (true) { // pseudo catch (MatchException matchException)
                            throw matchException;
                        }
                    }
                    bl2 = o;
                }
                if (!bl2) break block74;
                qF2 = b;
                if (callSite3 != false) break block64;
                if (qF2 == null) break block74;
                qF2 = b;
                break block64;
                if (true) { // pseudo catch (MatchException matchException)
                    throw matchException;
                }
            }
            Object[] objectArray9 = new Object[4];
            objectArray9[3] = Float.valueOf((float)callSite);
            objectArray9[2] = Float.valueOf((float)callSite2);
            objectArray9[1] = bl;
            objectArray9[0] = l;
            qF2.j(objectArray9);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void e(Object[] objectArray) {
        block43: {
            qF qF2;
            CallSite callSite;
            CallSite callSite2;
            boolean bl;
            long l;
            block42: {
                long l10 = (Long)objectArray[0];
                long l11 = l10 = r ^ l10;
                l = l11 ^ 0x7299F1EC96B8L;
                long l12 = l11 ^ 0x111A9846777AL;
                long l13 = l11 ^ 0xB5F2BFEAEE4L;
                CallSite callSite3 = StringDecryptor.a("r", (long)24281884895493146L, (long)l10);
                Object object = p;
                if (callSite3 != false) {
                    block39: {
                        try {
                            if (!object) break block39;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        qF qF3 = c;
                        if (qF3 != null) {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l12;
                            c.h(objectArray2);
                        }
                    }
                    object = q;
                }
                if (callSite3 != false) {
                    block40: {
                        try {
                            if (!object) break block40;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        qF qF4 = d;
                        if (qF4 != null) {
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l12;
                            d.h(objectArray3);
                        }
                    }
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l13;
                    object = StringDecryptor.a("\u00fd", (Object)nF.x, (Object)objectArray4, (long)170504638904842458L, (long)l10);
                }
                bl = object;
                callSite2 = StringDecryptor.a("\u00fd", (Object)nF.x, (Object)new Object[0], (long)115024266850146141L, (long)l10);
                callSite = StringDecryptor.a("\u00fd", (Object)nF.x, (Object)new Object[0], (long)159713033754360232L, (long)l10);
                boolean bl2 = p;
                if (callSite3 != false) {
                    block41: {
                        try {
                            if (!bl2) break block41;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        qF qF5 = c;
                        if (qF5 != null) {
                            Object[] objectArray5 = new Object[4];
                            objectArray5[3] = Float.valueOf((float)callSite);
                            objectArray5[2] = Float.valueOf((float)callSite2);
                            objectArray5[1] = bl;
                            objectArray5[0] = l;
                            c.j(objectArray5);
                        }
                    }
                    bl2 = q;
                }
                if (!bl2) break block43;
                try {
                    qF2 = d;
                    if (callSite3 == false) break block42;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (qF2 == null) break block43;
                qF2 = d;
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = Float.valueOf((float)callSite);
            objectArray6[2] = Float.valueOf((float)callSite2);
            objectArray6[1] = bl;
            objectArray6[0] = l;
            qF2.j(objectArray6);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void f(Object[] objectArray) {
        int n;
        int n10;
        int n11;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        int n12;
        int n13;
        block78: {
            qL qL2;
            long l15;
            block77: {
                CallSite callSite;
                block76: {
                    qK qK2;
                    long l16;
                    block75: {
                        block74: {
                            qJ qJ2;
                            long l17;
                            block73: {
                                block72: {
                                    qI qI2;
                                    long l18;
                                    block71: {
                                        block70: {
                                            qF qF2;
                                            long l19;
                                            block69: {
                                                long l20 = (Long)objectArray[0];
                                                n13 = (Integer)objectArray[1];
                                                n12 = (Integer)objectArray[2];
                                                long l21 = l20 = r ^ l20;
                                                l18 = l21 ^ 0x7B99AAC00301L;
                                                l19 = l21 ^ 0x7B99AAC00301L;
                                                l14 = l21 ^ 0x1A99BC89D877L;
                                                l13 = l21 ^ 0x74E28EF86A1L;
                                                l16 = l21 ^ 0x7B99AAC00301L;
                                                l12 = l21 ^ 0x5583E8CC997AL;
                                                l11 = l21 ^ 0x3E8FC09A491CL;
                                                l17 = l21 ^ 0x7B99AAC00301L;
                                                l15 = l21 ^ 0x7B99AAC00301L;
                                                l10 = l21 ^ 0x78C68639B4D8L;
                                                l = l21 ^ 0x69F6BA846579L;
                                                long l22 = l21 ^ 0x21D9DF81333EL;
                                                n11 = (int)(l22 >>> 32);
                                                n10 = (int)(l22 << 32 >>> 48);
                                                n = (int)(l22 << 48 >>> 48);
                                                callSite = StringDecryptor.a("r", (long)4477165880518380733L, (long)l20);
                                                qF2 = a;
                                                if (callSite == false) {
                                                    block62: {
                                                        try {
                                                            if (qF2 == null) break block62;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        Object[] objectArray2 = new Object[3];
                                                        objectArray2[2] = l19;
                                                        objectArray2[1] = n12;
                                                        objectArray2[0] = n13;
                                                        a.e(objectArray2);
                                                    }
                                                    qF2 = b;
                                                }
                                                if (callSite == false) {
                                                    block63: {
                                                        try {
                                                            if (qF2 == null) break block63;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        Object[] objectArray3 = new Object[3];
                                                        objectArray3[2] = l19;
                                                        objectArray3[1] = n12;
                                                        objectArray3[0] = n13;
                                                        b.e(objectArray3);
                                                    }
                                                    qF2 = c;
                                                }
                                                if (callSite == false) {
                                                    block64: {
                                                        try {
                                                            if (qF2 == null) break block64;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        Object[] objectArray4 = new Object[3];
                                                        objectArray4[2] = l19;
                                                        objectArray4[1] = n12;
                                                        objectArray4[0] = n13;
                                                        c.e(objectArray4);
                                                    }
                                                    qF2 = d;
                                                }
                                                if (callSite != false) break block69;
                                                if (qF2 == null) break block70;
                                                qF2 = d;
                                            }
                                            Object[] objectArray5 = new Object[3];
                                            objectArray5[2] = l19;
                                            objectArray5[1] = n12;
                                            objectArray5[0] = n13;
                                            qF2.e(objectArray5);
                                        }
                                        qI2 = e;
                                        if (callSite == false) {
                                            block65: {
                                                try {
                                                    if (qI2 == null) break block65;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                Object[] objectArray6 = new Object[3];
                                                objectArray6[2] = l18;
                                                objectArray6[1] = n12;
                                                objectArray6[0] = n13;
                                                e.e(objectArray6);
                                            }
                                            qI2 = f;
                                        }
                                        if (callSite != false) break block71;
                                        if (qI2 == null) break block72;
                                        qI2 = f;
                                    }
                                    Object[] objectArray7 = new Object[3];
                                    objectArray7[2] = l18;
                                    objectArray7[1] = n12;
                                    objectArray7[0] = n13;
                                    qI2.e(objectArray7);
                                }
                                qJ2 = g;
                                if (callSite == false) {
                                    block66: {
                                        try {
                                            if (qJ2 == null) break block66;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        Object[] objectArray8 = new Object[3];
                                        objectArray8[2] = l17;
                                        objectArray8[1] = n12;
                                        objectArray8[0] = n13;
                                        g.e(objectArray8);
                                    }
                                    qJ2 = h;
                                }
                                if (callSite != false) break block73;
                                if (qJ2 == null) break block74;
                                qJ2 = h;
                            }
                            Object[] objectArray9 = new Object[3];
                            objectArray9[2] = l17;
                            objectArray9[1] = n12;
                            objectArray9[0] = n13;
                            qJ2.e(objectArray9);
                        }
                        qK2 = i;
                        if (callSite == false) {
                            block67: {
                                try {
                                    if (qK2 == null) break block67;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray10 = new Object[3];
                                objectArray10[2] = l16;
                                objectArray10[1] = n12;
                                objectArray10[0] = n13;
                                i.e(objectArray10);
                            }
                            qK2 = j;
                        }
                        if (callSite != false) break block75;
                        if (qK2 == null) break block76;
                        qK2 = j;
                    }
                    Object[] objectArray11 = new Object[3];
                    objectArray11[2] = l16;
                    objectArray11[1] = n12;
                    objectArray11[0] = n13;
                    qK2.e(objectArray11);
                }
                qL2 = k;
                if (callSite == false) {
                    block68: {
                        try {
                            if (qL2 == null) break block68;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray12 = new Object[3];
                        objectArray12[2] = l15;
                        objectArray12[1] = n12;
                        objectArray12[0] = n13;
                        k.e(objectArray12);
                    }
                    qL2 = qM.l;
                }
                if (callSite != false) break block77;
                if (qL2 == null) break block78;
                qL2 = qM.l;
            }
            Object[] objectArray13 = new Object[3];
            objectArray13[2] = l15;
            objectArray13[1] = n12;
            objectArray13[0] = n13;
            qL2.e(objectArray13);
        }
        Object[] objectArray14 = new Object[3];
        objectArray14[2] = l;
        objectArray14[1] = n12;
        objectArray14[0] = n13;
        qX.a(new Object[0]).e(objectArray14);
        Object[] objectArray15 = new Object[5];
        objectArray15[4] = n12;
        objectArray15[3] = n13;
        objectArray15[2] = (int)((char)n);
        objectArray15[1] = n10;
        objectArray15[0] = n11;
        qS.a.b(objectArray15);
        Object[] objectArray16 = new Object[3];
        objectArray16[2] = l12;
        objectArray16[1] = n12;
        objectArray16[0] = n13;
        q1.t(objectArray16);
        Object[] objectArray17 = new Object[3];
        objectArray17[2] = n12;
        objectArray17[1] = l14;
        objectArray17[0] = n13;
        q7.w(objectArray17);
        Object[] objectArray18 = new Object[3];
        objectArray18[2] = n12;
        objectArray18[1] = l10;
        objectArray18[0] = n13;
        q3.e(objectArray18);
        Object[] objectArray19 = new Object[3];
        objectArray19[2] = l13;
        objectArray19[1] = n12;
        objectArray19[0] = n13;
        qY.e(objectArray19);
        Object[] objectArray20 = new Object[3];
        objectArray20[2] = n12;
        objectArray20[1] = n13;
        objectArray20[0] = l11;
        uq_.g(objectArray20);
    }

    static {
        r = 72634424412470L;
    }
}

