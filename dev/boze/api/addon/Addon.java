/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.addon;

import com.google.gson.JsonObject;
import dev.boze.api.Globals;
import dev.boze.api.addon.AddonDispatcher;
import dev.boze.api.addon.AddonModule;
import dev.boze.api.client.module.ClientModuleExtension;
import dev.boze.api.utility.config.JsonTools;
import dev.boze.api.utility.config.Serializable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class Addon
implements Serializable {
    public final String id;
    public final String name;
    public final String description;
    public final String version;
    public final ArrayList modules = new ArrayList();
    public final ArrayList extensions = new ArrayList();
    public final AddonDispatcher dispatcher;
    private String category = null;
    private static final long a = 32225107757228L;
    private static final Map d = new HashMap(13);

    public Addon(String string, String string2, String string3, String string4) {
        this(string, string2, string3, string4, new AddonDispatcher());
    }

    public Addon(String string, String string2, String string3, String string4, AddonDispatcher addonDispatcher) {
        this.id = string;
        this.name = string2;
        this.description = string3;
        this.version = string4;
        this.dispatcher = addonDispatcher;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void createCategory(String string) {
        block5: {
            Addon addon;
            long l = a ^ 0x5EBBFA90155DL;
            int[] nArray = AddonModule.b();
            try {
                addon = this;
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
                if (addon.category != null) break block5;
            }
            this.category = string;
        }
    }

    public String getCategory() {
        return this.category;
    }

    public abstract boolean initialize();

    public void load() {
        JsonTools.loadObject(this, "config", this);
    }

    public void postInitialize() {
    }

    public void shutdown() {
        JsonTools.saveObject(this, "config", this);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public File getDir() {
        File file;
        long l = a ^ 0x32784CAEA798L;
        File file2 = new File(Globals.getAddonDir(), this.id);
        int[] nArray = AddonModule.b();
        try {
            file = file2;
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
            if (file.exists()) return file2;
        }
        file2.mkdir();
        return file2;
    }

    @Override
    public JsonObject toJson() {
        JsonObject jsonObject;
        JsonObject jsonObject2;
        block9: {
            long l = a ^ 0x39EA63D83DC2L;
            jsonObject2 = new JsonObject();
            jsonObject2.addProperty("id", this.id);
            jsonObject2.addProperty("name", this.name);
            jsonObject2.addProperty("description", this.description);
            int[] nArray = AddonModule.b();
            jsonObject2.addProperty("version", this.version);
            int[] nArray2 = nArray;
            try {
                if (this.modules.isEmpty()) break block9;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            jsonObject = new JsonObject();
            for (Serializable serializable : this.modules) {
                try {
                    jsonObject.add(((AddonModule)serializable).getName(), ((AddonModule)serializable).toJson());
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            jsonObject2.add("modules", jsonObject);
        }
        if (!this.extensions.isEmpty()) {
            jsonObject = new JsonObject();
            for (Serializable serializable : this.extensions) {
                try {
                    jsonObject.add(((ClientModuleExtension)serializable).parent.getName(), ((ClientModuleExtension)serializable).toJson());
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            jsonObject2.add("extensions", jsonObject);
        }
        return jsonObject2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Addon fromJson(JsonObject jsonObject) {
        block28: {
            String string;
            JsonObject jsonObject2;
            boolean bl;
            String string2;
            JsonObject jsonObject3;
            block27: {
                boolean bl2;
                boolean bl3;
                long l = a ^ 0x42DF2282CB24L;
                int[] nArray = AddonModule.b();
                try {
                    bl3 = jsonObject.has("modules");
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw new RuntimeException(matchException2);
                        }
                        catch (MatchException matchException3) {
                            throw new RuntimeException(matchException3);
                        }
                    }
                }
                {
                    if (!bl3) break block27;
                    bl2 = jsonObject.get("modules").isJsonObject();
                }
                if (bl2) {
                    jsonObject3 = jsonObject.getAsJsonObject("modules");
                    for (Serializable serializable : this.modules) {
                        boolean bl4;
                        string2 = ((AddonModule)serializable).getName();
                        try {
                            bl4 = jsonObject3.has(string2);
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException4) {
                                throw new RuntimeException(matchException4);
                            }
                        }
                        {
                            if (!bl4) continue;
                        }
                        ((AddonModule)serializable).fromJson(jsonObject3.getAsJsonObject(string2));
                    }
                }
            }
            try {
                try {
                    if (!jsonObject.has("extensions")) break block28;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException5) {
                    throw new RuntimeException(matchException5);
                }
            }
            {
                bl = jsonObject.get("extensions").isJsonObject();
            }
            try {
                if (!bl) break block28;
                jsonObject2 = jsonObject;
                string = "extensions";
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            jsonObject3 = jsonObject2.getAsJsonObject(string);
            for (Serializable serializable : this.extensions) {
                string2 = ((ClientModuleExtension)serializable).parent.getName();
                try {
                    if (!jsonObject3.has(string2)) continue;
                    ((ClientModuleExtension)serializable).fromJson(jsonObject3.getAsJsonObject(string2));
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
        }
        return this;
    }

    @Override
    // removed duplicate method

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

