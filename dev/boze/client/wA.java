/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.qq_;
import dev.boze.client.wz;
import java.lang.invoke.CallSite;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class wA
extends SubmitNodeStorage {
    public static final wA a;
    private static final Identifier b;
    private static final Identifier c;
    private boolean d;
    public qq_ e;
    public float f;
    public int[] g;
    public final Map h = new WeakHashMap();
    private static final long i;

    private wA() {
    }

    public void a(Object[] objectArray) {
        this.d = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    public void b(Object[] objectArray) {
        qq_ qq_2 = (qq_)objectArray[0];
        this.e = qq_2;
    }

    public void c(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        this.f = f;
    }

    @Override
    public SubmitNodeCollection order(int n10) {
        return this.submitsPerOrder.computeIfAbsent(n10, n -> new wz(this));
    }
    // removed duplicate method

    static {
        i = 112730876442332L;
        a = new wA();
        b = Identifier.withDefaultNamespace("textures/map/map_background.png");
        c = Identifier.withDefaultNamespace("textures/map/map_background_checkerboard.png");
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

