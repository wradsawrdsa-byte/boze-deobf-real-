/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.ChatUtility;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.nX;
import dev.boze.client.rc_;
import dev.boze.client.rd_;
import dev.boze.client.rf_;
import dev.boze.client.rg_;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;

public class fl_
extends ek_ {
    private static final long f = 50795068729501L;
    private static final Map i = new HashMap(13);

    public fl_() {
        super("search", "Search", "Manage Search blocks and entities", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = rc_.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>";
        literalArgumentBuilder.then(fl_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>"}).then(fl_.a(objectArray2).executes(commandContext -> {
            long l;
            long l10 = l = f ^ 0x653D8647A3E0L;
            long l11 = l10 ^ 0x3E4D9E579CBAL;
            long l12 = l10 ^ 0x2F41E7314859L;
            long l13 = l10 ^ 0x7D746525CFDBL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "block";
                objectArray[0] = commandContext;
                Block block = rc_.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l12;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Added " + block.getName().getString();
                this.d(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l13;
                objectArray3[0] = block.getName().getString();
                nX.x.y.h(objectArray3);
                nX.x.y.a();
                fl_.l.levelExtractor.allChanged();
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l11;
                objectArray[0] = "Block not found!";
                ChatUtility.h(objectArray);
                return 0;
            }
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = rd_.a(new Object[]{nX.x.y});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>";
        literalArgumentBuilder.then(fl_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>"}).then(fl_.a(objectArray3).executes(commandContext -> {
            long l;
            long l10 = l = f ^ 0x3F6B63B9573FL;
            long l11 = l10 ^ 0x751702CFBC86L;
            long l12 = l10 ^ 0x7614E1206B5CL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "block";
                objectArray[0] = commandContext;
                Block block = rd_.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l11;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Removed " + block.getName().getString();
                this.d(objectArray2);
                nX.x.y.i(new Object[]{block.getName().getString()});
                nX.x.y.a();
                fl_.l.levelExtractor.allChanged();
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l12;
                objectArray[1] = new Object[0];
                objectArray[0] = "Block not found!";
                this.f(objectArray);
                return 0;
            }
        })));
        literalArgumentBuilder.then(fl_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>"}).executes(commandContext -> {
            long l;
            long l10 = l = f ^ 0x4CD1600B660BL;
            long l11 = l10 ^ 0x6AD017D8DB2L;
            long l12 = l10 ^ 0x7C23DD8AE227L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = new Object[0];
            objectArray[0] = "Blocks: " + nX.x.y.a(new Object[0]).size();
            this.d(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = nX.x.y.a(new Object[0]).stream().map(block -> {
                long l = f ^ 0x146F0EFC77D4L;
                return block.getName().getString();
            }).toList();
            ChatUtility.l(objectArray2);
            return 1;
        }));
        literalArgumentBuilder.then(fl_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>"}).executes(commandContext -> {
            long l = f ^ 0x53489292AFEL;
            long l10 = l ^ 0x4F48E85FC147L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all blocks...";
            this.d(objectArray);
            nX.x.y.b(new Object[0]);
            fl_.l.levelExtractor.allChanged();
            return 1;
        }));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = rg_.a(new Object[0]);
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>";
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = rf_.a(new Object[]{nX.x.A});
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>";
        literalArgumentBuilder.then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)fl_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>"}).then(fl_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>"}).then(fl_.a(objectArray4).executes(commandContext -> {
            block5: {
                EntityType entityType;
                long l;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = f ^ 0x953C6203693L;
                    l10 = l12 ^ 0x5357E6506295L;
                    long l13 = l12 ^ 0x402C44B90AF0L;
                    l = l12 ^ 0x432FA756DD2AL;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "entity";
                    objectArray[0] = commandContext;
                    entityType = rg_.b(objectArray);
                    int n = eU.a();
                    try {
                        if (n == 0) break block5;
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
                        if (entityType != null) break block6;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l13;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Entity not found!";
                    this.f(objectArray2);
                    return 0;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "Added " + BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getPath();
                this.d(objectArray);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getPath();
                objectArray3[0] = l10;
                nX.x.A.h(objectArray3);
                nX.x.A.h(new Object[0]);
            }
            return 1;
        })))).then(fl_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>"}).then(fl_.a(objectArray5).executes(commandContext -> {
            block5: {
                EntityType entityType;
                long l;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = f ^ 0x18428B5E6D9AL;
                    long l13 = l12 ^ 0x513D09C751F9L;
                    l10 = l12 ^ 0x523EEA288623L;
                    l = l12 ^ 0x47B39F90FBD5L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "entity";
                    objectArray[0] = commandContext;
                    entityType = rf_.b(objectArray);
                    int n = eU.e();
                    try {
                        if (n != 0) break block5;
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
                        if (entityType != null) break block6;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l13;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Entity not found!";
                    this.f(objectArray2);
                    return 0;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l10;
                objectArray[1] = new Object[0];
                objectArray[0] = "Removed " + BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getPath();
                this.d(objectArray);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getPath();
                objectArray3[0] = l;
                nX.x.A.j(objectArray3);
                nX.x.A.h(new Object[0]);
            }
            return 1;
        })))).then(fl_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>"}).executes(commandContext -> {
            long l;
            long l10 = l = f ^ 0x18002A5C2F33L;
            long l11 = l10 ^ 0x527C4B2AC48AL;
            long l12 = l10 ^ 0x28F297DDAB1FL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = new Object[0];
            objectArray[0] = "Entities: " + nX.x.A.b(new Object[0]).size();
            this.d(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = nX.x.A.a(new Object[0]);
            ChatUtility.l(objectArray2);
            return 1;
        }))).then(fl_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fl_.c>"}).executes(commandContext -> {
            long l = f ^ 0x7DD967BA2189L;
            long l10 = l ^ 0x37A506CCCA30L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all entities...";
            this.d(objectArray);
            nX.x.A.c(new Object[0]);
            return 1;
        })));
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

