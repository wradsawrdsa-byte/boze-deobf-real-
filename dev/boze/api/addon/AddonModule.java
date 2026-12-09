/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.addon;

import com.google.gson.JsonObject;
import dev.boze.api.BozeInstance;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.event.EventModuleToggle;
import dev.boze.api.option.BindOption;
import dev.boze.api.option.Option;
import dev.boze.api.utility.config.Serializable;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.Module;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class AddonModule
implements Serializable,
BaseModule {
    private final String name;
    private String description;
    private String title;
    private boolean state;
    private final BindOption bind;
    public final ArrayList options;
    private boolean visible;
    private boolean notify;
    private boolean onlyWhileHolding;
    private static int[] b;
    private static final long a;
    private static final Map e;

    public AddonModule(String string, String string2) {
        long l = a ^ 0x298862B16EF5L;
        this.options = new ArrayList();
        this.visible = true;
        this.notify = false;
        this.onlyWhileHolding = false;
        this.name = string;
        this.description = string2;
        this.title = string;
        int[] nArray = AddonModule.b();
        try {
            this.state = false;
            this.bind = new BindOption(this, "Bind", "Keybind for " + string);
            if (Module.t()) {
                AddonModule.b(new int[3]);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    @Override
    public void setTitle(String string) {
        this.title = string;
    }

    @Override
    public String getDescription() {
        return this.description;
    }

    @Override
    public void setDescription(String string) {
        this.description = string;
    }

    @Override
    public boolean getState() {
        return this.state;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean setState(boolean bl) {
        block13: {
            block12: {
                boolean bl2;
                block11: {
                    boolean bl3;
                    long l = a ^ 0x51BF82C86F52L;
                    int[] nArray = AddonModule.b();
                    try {
                        bl3 = bl;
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
                        if (bl3 != this.state) break block11;
                        return false;
                    }
                }
                try {
                    bl2 = this.state = bl;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (!bl2) break block12;
                    this.onEnable();
                    BozeInstance.INSTANCE.subscribe(this);
                    break block13;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            BozeInstance.INSTANCE.unsubscribe(this);
            this.onDisable();
        }
        BozeInstance.INSTANCE.post(EventModuleToggle.get(this));
        return true;
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    @Override
    public Bind getBind() {
        return this.bind.getValue();
    }

    @Override
    public void setBind(Bind bind) {
        this.bind.setBind(bind);
    }

    @Override
    public String getArrayListInfo() {
        return "";
    }

    @Override
    public boolean isVisible() {
        return this.visible;
    }

    @Override
    public void setVisible(boolean bl) {
        this.visible = bl;
    }

    @Override
    public boolean shouldNotify() {
        return this.notify;
    }

    @Override
    public void setNotify(boolean bl) {
        this.notify = bl;
    }

    @Override
    public boolean isOnlyWhileHolding() {
        return this.onlyWhileHolding;
    }

    @Override
    public void setOnlyWhileHolding(boolean bl) {
        this.onlyWhileHolding = bl;
    }

    @Override
    public List getOptions() {
        return this.options;
    }

    public BindOption getBindOption() {
        return this.bind;
    }

    @Override
    public JsonObject toJson() {
        long l = a ^ 0x5FDB34CC1AE1L;
        int[] nArray = AddonModule.b();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("title", this.title);
        jsonObject.addProperty("state", this.state);
        jsonObject.addProperty("visible", this.visible);
        int[] nArray2 = nArray;
        jsonObject.addProperty("notify", this.notify);
        jsonObject.addProperty("onlyWhileHolding", this.onlyWhileHolding);
        for (Option option : this.options) {
            try {
                jsonObject.add(option.name, option.toJson());
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        return jsonObject;
    }

    @Override
    public AddonModule fromJson(JsonObject jsonObject) {
        long l = a ^ 0x74232514FE21L;
        int[] nArray = AddonModule.b();
        this.title = jsonObject.get("title").getAsString();
        this.setState(jsonObject.get("state").getAsBoolean());
        this.visible = jsonObject.get("visible").getAsBoolean();
        int[] nArray2 = nArray;
        this.notify = jsonObject.get("notify").getAsBoolean();
        this.onlyWhileHolding = jsonObject.get("onlyWhileHolding").getAsBoolean();
        for (Option option : this.options) {
            option.fromJson(jsonObject.get(option.name).getAsJsonObject());
        }
        return this;
    }

    @Override
    // removed duplicate method

    public static void b(int[] nArray) {
        b = nArray;
    }

    public static int[] b() {
        return b;
    }

    static {
        a = 135788227325839L;
        long l = a ^ 0x2DCADE27383CL;
        e = new HashMap(13);
        AddonModule.b(null);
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

