package dev.boze.client;

import java.lang.invoke.CallSite;

/** Read-only stand-in for the encrypted-string bootstrap, so the decompiled tree can compile. */
public final class StringDecryptor {
    public static CallSite a(String tag, Object... args) {
        throw new UnsupportedOperationException("encrypted site");
    }
}
