/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.client.module;

import com.google.gson.JsonObject;
import dev.boze.api.BozeInstance;
import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.Option;
import dev.boze.api.utility.config.Serializable;
import java.util.Iterator;
import java.util.List;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ClientModuleExtension
implements Serializable {
    public final ClientModule parent;
    private static final long a = 120575031175461L;

    public ClientModuleExtension(ClientModule clientModule) {
        this.parent = clientModule;
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    public final void enable() {
        BozeInstance.INSTANCE.subscribe(this);
        this.onEnable();
    }

    public final void disable() {
        this.onDisable();
        BozeInstance.INSTANCE.unsubscribe(this);
    }

    @Override
    public JsonObject toJson() {
        long l = a ^ 0x490D12271C4BL;
        JsonObject jsonObject = new JsonObject();
        String string = ClientModule.b();
        List list = this.parent.getExtensionOptions(this);
        for (Option option : list) {
            try {
                jsonObject.add(option.name, option.toJson());
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        return jsonObject;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ClientModuleExtension fromJson(JsonObject jsonObject) {
        long l = a ^ 0x3271A00A00B0L;
        List list = this.parent.getExtensionOptions(this);
        String string = ClientModule.b();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            JsonObject jsonObject2;
            Option option = (Option)iterator.next();
            try {
                jsonObject2 = jsonObject;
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
                if (!jsonObject2.has(option.name)) continue;
            }
            option.fromJson(jsonObject.get(option.name).getAsJsonObject());
        }
        return this;
    }

    // removed duplicate method
}

