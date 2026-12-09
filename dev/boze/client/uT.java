/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.uX;

public class uT {
    private final String a;
    private static final long b = 58713155154040L;

    public uT(String string) {
        this.a = string;
    }

    public String a() {
        return this.a;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        Object object2;
        block5: {
            block6: {
                long l = b ^ 0x73A8658241FFL;
                String[] stringArray = uX.b();
                try {
                    object2 = object;
                    if (stringArray != null) break block5;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (object2 instanceof uT) break block6;
                return false;
            }
            object2 = object;
        }
        uT uT2 = (uT)object2;
        return uT2.a.equals(this.a);
    }
}

