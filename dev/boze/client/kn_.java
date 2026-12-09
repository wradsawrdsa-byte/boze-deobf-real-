/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kk_;
import dev.boze.client.lK;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class kn_
extends kk_ {
    public static final kn_ U;
    private final BooleanOption V;
    private static final long W;
    private static final Map ab;

    public kn_() {
        long l;
        long l10 = l = W ^ 0x60C955DBAC2FL;
        long l11 = l10 ^ 0x33901F4C69ECL;
        long l12 = l10 ^ 0x6C79D649DBBFL;
        super("CrystalSpeed", l12, "Graphs your crystal place speed");
        this.V = new BooleanOption("OnlyWhenAC", true, "Only graph when AutoCrystal is enabled");
        Object[] objectArray = new Object[2];
        objectArray[1] = true;
        objectArray[0] = l11;
        this.K.a(objectArray);
    }

    @EventHandler
    public void a(RotationEvent rotationEvent) {
        long l;
        long l10 = l = W ^ 0x54EBA04BDB32L;
        long l11 = l10 ^ 0x460F458BAD8DL;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x28A4D3E0ADDFL;
        if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
            return;
        }
        if (lK.x.m(new Object[0])) {
            Object[] objectArray = new Object[3];
            objectArray[2] = n11;
            objectArray[1] = (int)((short)n10);
            objectArray[0] = n;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = (double)StringDecryptor.a("\u00fd", (Object)lK.x, (Object)objectArray, (long)-6084219495222462732L, (long)l);
            this.a(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        long l10 = l ^ 0L;
        CallSite callSite = StringDecryptor.a("r", (long)-8960940766659596656L, (long)l);
        kn_ kn_2 = this;
        if (callSite == null) {
            block16: {
                try {
                    if (!kn_2.V.a().booleanValue()) break block16;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)lK.x, (Object)new Object[0], (long)-9153350769590687387L, (long)l);
                if (callSite2 != false) break block16;
                if (!(kn_.l.gui.screen() instanceof wo)) return;
                if (!wo.j.k) {
                    return;
                }
            }
            kn_2 = this;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = guiGraphicsExtractor;
        objectArray2[0] = l10;
        super.b(objectArray2);
        if (StringDecryptor.a("r", (long)-9050990776155940372L, (long)l) == false) return;
        StringDecryptor.a("r", "agtt2b", (long)-9143800709396919552L, (long)l);
    }

    static {
        W = 95932175119748L;
        ab = new HashMap(13);
        U = new kn_();
    }

    private static String d(byte[] byArray) {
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

