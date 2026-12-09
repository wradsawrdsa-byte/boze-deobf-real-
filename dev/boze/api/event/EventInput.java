/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.event;

import dev.boze.api.event.CancellableEvent;
import dev.boze.client.Module;

public class EventInput {
    private static final EventInput INSTANCE;
    public boolean forward;
    public boolean backward;
    public boolean left;
    public boolean right;
    public boolean jumping;
    public boolean sneaking;
    private static final long a;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static EventInput get(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        EventInput eventInput;
        block5: {
            boolean bl7;
            block7: {
                block6: {
                    long l = a ^ 0x1BBF5C2FDC9AL;
                    EventInput.INSTANCE.forward = bl;
                    EventInput.INSTANCE.backward = bl2;
                    EventInput.INSTANCE.left = bl3;
                    EventInput.INSTANCE.right = bl4;
                    EventInput.INSTANCE.jumping = bl5;
                    EventInput.INSTANCE.sneaking = bl6;
                    Module[] moduleArray = CancellableEvent.b();
                    try {
                        eventInput = INSTANCE;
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
                        if (!Module.t()) break block6;
                    }
                    bl7 = false;
                    break block7;
                }
                bl7 = true;
            }
            Module.r((boolean)bl7);
        }
        return eventInput;
    }

    static {
        a = 19754681485922L;
        INSTANCE = new EventInput();
    }
}

