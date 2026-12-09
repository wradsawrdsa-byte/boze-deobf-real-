/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import java.io.File;

public class sR {
    private static final long a = 110856556610933L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static File a(Object[] objectArray) {
        File file = (File)objectArray[0];
        String string2 = (String)objectArray[1];
        String string = (String)objectArray[2];
        long l = (Long)objectArray[3];
        l = a ^ l;
        if (file == null) return null;
        if (string2 == null) return null;
        if (string2.isEmpty()) {
            return null;
        }
        File file2 = new File(file, string2 + string);
        try {
            String string3 = file.getCanonicalPath() + File.separator;
            if (!file2.getCanonicalPath().startsWith(string3)) return null;
            File file3 = file2;
            return file3;
        }
        catch (Exception exception) {
            return null;
        }
    }
}

