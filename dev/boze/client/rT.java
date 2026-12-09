/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rT
extends Option
implements MinecraftAccess {
    private Map n = new LinkedHashMap();
    private final Map o = new HashMap();
    private static final long p = 7081918758338L;
    private static final Map s = new HashMap(13);

    public rT(String string, String string2) {
        super(string, string2);
    }

    @Override
    public Item a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return (Item)this.n.get(n);
    }

    public boolean h(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return this.n.containsKey(n);
    }

    // removed duplicate method

    public boolean i(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        l = p ^ l;
        boolean bl = this.n.remove(n) != null;
        return bl;
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    public Map b(Object[] objectArray) {
        this.n.clear();
        return this.n;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l10 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rT.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rT.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rT.g>"})).executes(commandContext -> {
            ArrayList arrayList;
            long l;
            long l10 = l = p ^ 0x36BA68458F13L;
            long l11 = l10 ^ 0x33E350F91085L;
            long l12 = l10 ^ 0x2E0A90835E60L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = new Object[0];
            objectArray[0] = "Saved slots: " + this.n.size();
            ChatUtility.c(objectArray);
            ArrayList arrayList2 = arrayList = new ArrayList();
            this.n.forEach((n, item) -> {
                long l = p ^ 0x4202E16A3516L;
                long l10 = l ^ 0xA93A591F3BEL;
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = (int)n;
                arrayList2.add(rT.b(objectArray) + ": " + item.getDefaultInstance().getHoverName().getString());
            });
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = arrayList;
            ChatUtility.l(objectArray2);
            return 1;
        })));
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rT.a(new Object[]{((String)this.a(objectArray3)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rT.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rT.g>"})).executes(commandContext -> {
            long l = p ^ 0x99B0907D924L;
            long l10 = l ^ 0xCC231BB46B2L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all saved slots...";
            ChatUtility.c(objectArray);
            this.b(new Object[0]);
            return 1;
        })));
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Map c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        l = p ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)62867097692944935L, (long)l);
        if (compoundTag.getList("Slots").isEmpty()) {
            return this.n;
        }
        this.n.clear();
        Iterator iterator = compoundTag.getListOrEmpty("Slots").iterator();
        while (iterator.hasNext()) {
            Item item;
            String string;
            CompoundTag compoundTag3;
            int n;
            Tag tag = (Tag)iterator.next();
            if (!(tag instanceof CompoundTag) || (n = (compoundTag3 = (CompoundTag)tag).getIntOr("Slot", -1)) < 0 || n > 35 || (string = compoundTag3.getStringOr("Item", "")).isEmpty()) continue;
            try {
                item = BuiltInRegistries.ITEM.getValue(Identifier.parse(string));
            }
            catch (Exception exception) {
                continue;
            }
            if (item == null || item == Items.AIR) continue;
            this.n.put(n, item);
        }
        return this.n;
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

    private static String b(byte[] byArray) {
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

