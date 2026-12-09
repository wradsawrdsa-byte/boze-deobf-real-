/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.nx_;
import dev.boze.client.s_;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class cV
extends Enum {
    public static final cV Off;
    public static final cV Always;
    public static final cV InBlocks;
    public static final cV InBlocksS;
    public static final cV OnlyStill;
    private static final cV[] a;
    private static final long b;

    public static cV[] values() {
        return (cV[])a.clone();
    }

    public static cV valueOf(String string) {
        return Enum.valueOf(cV.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private cV() {
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        block67: {
            CallSite callSite2;
            block68: {
                cV cV2;
                cV cV3;
                long l;
                long l10;
                block70: {
                    CallSite callSite3;
                    block69: {
                        block61: {
                            block62: {
                                l10 = (Long)objectArray[0];
                                long l11 = l10 = b ^ l10;
                                l = l11 ^ 0x63C2B0245E52L;
                                long l12 = l11 ^ 0x4DCE8F2311A7L;
                                long l13 = l11 ^ 0x30883F9BBE30L;
                                callSite2 = StringDecryptor.a("r", (long)-3113802013927949511L, (long)l10);
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l13;
                                CallSite callSite4 = StringDecryptor.a("\u00fd", (Object)nx_.x, (Object)objectArray2, (long)-2988161489804431674L, (long)l10);
                                if (callSite2 != null) {
                                    try {
                                        if (callSite4 == false) return false;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l12;
                                    callSite4 = StringDecryptor.a("\u00fd", (Object)nx_.x, (Object)objectArray3, (long)-3012077111191934044L, (long)l10);
                                }
                                if (callSite4 == false) return false;
                                try {
                                    cV3 = this;
                                    cV2 = Always;
                                    callSite3 = callSite2;
                                    if (l10 <= 0L) break block61;
                                    if (callSite3 == null) break block62;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (cV3 == cV2) return true;
                                cV3 = this;
                                cV2 = InBlocks;
                            }
                            callSite3 = callSite2;
                        }
                        if (l10 <= 0L) break block69;
                        if (callSite3 != null) {
                            block63: {
                                try {
                                    if (cV3 != cV2) break block63;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl = MinecraftAccess.l.level.noCollision(MinecraftAccess.l.player.getBoundingBox());
                                if (callSite2 == null) return bl;
                                if (!bl) return true;
                            }
                            cV3 = this;
                            cV2 = InBlocksS;
                        }
                        if (l10 < 0L) break block70;
                        callSite3 = callSite2;
                    }
                    if (callSite3 != null) {
                        block64: {
                            CallSite callSite5;
                            block65: {
                                block66: {
                                    try {
                                        if (cV3 != cV2) break block64;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    bl = MinecraftAccess.l.level.noCollision(MinecraftAccess.l.player.getBoundingBox());
                                    callSite5 = callSite2;
                                    if (l10 < 0L) break block65;
                                    if (callSite5 == null) break block66;
                                    if (bl) break block64;
                                    Object[] objectArray4 = new Object[1];
                                    objectArray4[0] = l;
                                    bl = s_.j(objectArray4);
                                }
                                callSite5 = callSite2;
                            }
                            if (l10 >= 0L) {
                                if (callSite5 != null) {
                                    try {
                                        if (!bl) break block64;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    bl = s_.i(new Object[0]);
                                }
                                callSite5 = callSite2;
                            }
                            if (callSite5 == null) return bl;
                            try {
                                if (bl) return true;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                        }
                        cV3 = this;
                        cV2 = OnlyStill;
                    }
                }
                if (cV3 != cV2) return false;
                try {
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l;
                    bl = s_.j(objectArray5);
                    callSite = callSite2;
                    if (l10 <= 0L) break block67;
                    if (callSite == null) break block68;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!bl) return false;
                bl = s_.i(new Object[0]);
            }
            callSite = callSite2;
        }
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    }

    // removed duplicate method

    static {
        b = 11715582884951L;
        long l = b ^ 0x1A285F65AA24L;
        Off = new cV("Off", 0);
        Always = new cV("Always", 1);
        InBlocks = new cV("InBlocks", 2);
        InBlocksS = new cV("InBlocksS", 3);
        OnlyStill = new cV("OnlyStill", 4);
        a = cV.a(new Object[0]);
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

