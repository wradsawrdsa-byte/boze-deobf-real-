/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.context.SuggestionContext;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.boze.client.Boze;
import dev.boze.client.fQ;
import dev.boze.client.k4;
import dev.boze.client.k9;
import java.lang.invoke.LambdaMetafactory;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={CommandSuggestions.class})
public abstract class CommandSuggestorMixin {
    @Shadow
    private ParseResults currentParse;
    @Shadow
    @Final
    public EditBox input;
    @Shadow
    @Final
    public Minecraft minecraft;
    @Shadow
    public boolean keepSuggestions;
    @Shadow
    private CompletableFuture pendingSuggestions;
    @Shadow
    private CommandSuggestions.SuggestionsList suggestions;
    @Shadow
    @Final
    private Font font;
    @Shadow
    @Final
    private List commandUsage;
    @Shadow
    private int commandUsagePosition;
    @Shadow
    private int commandUsageWidth;
    private static final long a = 28690388326456L;

    @Shadow
    public abstract void showSuggestions(boolean var1);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"updateCommandInfo"}, at={@At(value="INVOKE", target="Lcom/mojang/brigadier/StringReader;canRead()Z", remap=false)}, cancellable=true)
    public void onRefresh(CallbackInfo callbackInfo, @Local(name={"reader"}) StringReader stringReader) {
        block18: {
            block16: {
                block17: {
                    long l = a ^ 0x5D7800293E1L;
                    String string = k9.x.y.b(new Object[0]) + "/";
                    try {
                        if (!stringReader.canRead(string.length())) break block16;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw CommandSuggestorMixin.a((Throwable)matchException);
                        }
                        catch (MatchException matchException2) {
                            try {
                                throw CommandSuggestorMixin.a((Throwable)matchException2);
                            }
                            catch (MatchException matchException3) {
                                throw CommandSuggestorMixin.a((Throwable)matchException3);
                            }
                        }
                    }
                    {
                        if (!stringReader.getString().startsWith(string, stringReader.getCursor())) break block16;
                        stringReader.setCursor(stringReader.getCursor() + string.length());
                        if (this.minecraft.player != null) break block17;
                        return;
                    }
                }
                this.suggestFrom(fQ.a, stringReader);
                callbackInfo.cancel();
                return;
            }
            String string = k4.c(new Object[0]);
            int n = string.length();
            try {
                if (!stringReader.canRead(n)) return;
            }
            catch (MatchException matchException) {
                try {
                    throw CommandSuggestorMixin.a((Throwable)matchException);
                }
                catch (MatchException matchException4) {
                    try {
                        throw CommandSuggestorMixin.a((Throwable)matchException4);
                    }
                    catch (MatchException matchException5) {
                        throw CommandSuggestorMixin.a((Throwable)matchException5);
                    }
                }
            }
            {
                if (!stringReader.getString().startsWith(string, stringReader.getCursor())) return;
                stringReader.setCursor(stringReader.getCursor() + n);
                if (this.minecraft.player != null) break block18;
                return;
            }
        }
        this.suggestFrom(Boze.a(new Object[0]).a(new Object[0]), stringReader);
        callbackInfo.cancel();
    }

    /*
     * Unable to fully structure code
     */
    @Unique
    private void suggestFrom(CommandDispatcher var1_1, StringReader var2_2) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        long var3_3 = 0L;
        Object var5_4 = null;
        Object var5_5 = null;
        Object var6_8 = null;
        Object var7_7 = null;
        Object var8_6 = null;
        block13: {
            block14: {
                var3_3 = CommandSuggestorMixin.a ^ 75111407418253L;
                try {
                    if (this.currentParse == null) {
                        this.currentParse = var1_1.parse(var2_2, Boze.a(new Object[0]).a(new Object[0]));
                    }
                }
                catch (Throwable v0) {
                    throw CommandSuggestorMixin.a((Throwable)v0);
                }
                var5_4 = this.input.getCursorPosition();
                if (var5_4 < 1) break block13;
                {
                    if (true) { // pseudo catch (Throwable v1)
                        throw CommandSuggestorMixin.a((Throwable)v1);
                    }
                }
                if (this.suggestions != null) {
                    break block14;
                }
                // pseudo: GOTO lbl33
            }
            try {
                try {
                    block15: {
                        if (this.keepSuggestions) break block13;
                        break block15;
                        if (true) { // pseudo catch (Throwable v2)
                            throw CommandSuggestorMixin.a((Throwable)v2);
                        }
                    }
                    this.pendingSuggestions = var1_1.getCompletionSuggestions(this.currentParse, var5_4);
                    var8_6 = var5_4;
                    var7_7 = var1_1;
                    var6_8 = this;
                    // pseudo: this.pendingSuggestions.thenRun((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$suggestFrom$0(com.mojang.brigadier.CommandDispatcher int ), ()V)((CommandSuggestorMixin)var6_8, (CommandDispatcher)var7_7, (int)var8_6));
                }
                catch (Throwable v3) {
                    throw CommandSuggestorMixin.a((Throwable)v3);
                }
            }
            catch (Throwable var5_5) {
                Boze.a.warn("[Boze] [IRC] Suggestion generation failed: {}", (Object)var5_5.toString());
            }
        }
    }

    @Unique
    private void bozeUpdateUsageHint(CommandDispatcher commandDispatcher, int n) {
        block9: {
            long l = a ^ 0x2F156ED77542L;
            try {
                block8: {
                    SuggestionContext suggestionContext = this.currentParse.getContext().findSuggestionContext(n);
                    Map<CommandNode<SharedSuggestionProvider>, String> map = commandDispatcher.getSmartUsage(suggestionContext.parent, Boze.a(new Object[0]).a(new Object[0]));
                    this.commandUsage.clear();
                    for (Map.Entry<CommandNode<SharedSuggestionProvider>, String> object : map.entrySet()) {
                        try {
                            if (object.getKey() instanceof LiteralCommandNode) continue;
                            this.commandUsage.add(FormattedCharSequence.forward(object.getValue(), CommandSuggestions.USAGE_FORMAT));
                        }
                        catch (Throwable throwable) {
                            throw CommandSuggestorMixin.a((Throwable)throwable);
                        }
                    }
                    int n10 = 0;
                    for (FormattedCharSequence formattedCharSequence : this.commandUsage) {
                        n10 = Math.max(n10, this.font.width(formattedCharSequence));
                    }
                    try {
                        this.commandUsageWidth = n10;
                        if (this.commandUsage.isEmpty()) break block8;
                        this.commandUsagePosition = Mth.clamp(this.input.getScreenX(suggestionContext.startPos), 0, this.input.getScreenX(0) + this.input.getInnerWidth() - this.commandUsageWidth);
                        break block9;
                    }
                    catch (Throwable throwable) {
                        throw CommandSuggestorMixin.a((Throwable)throwable);
                    }
                }
                this.commandUsagePosition = 0;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private /* synthetic */ void lambda$suggestFrom$0(CommandDispatcher commandDispatcher, int n) {
        if (this.pendingSuggestions.isDone()) {
            this.bozeUpdateUsageHint(commandDispatcher, n);
            this.showSuggestions(false);
        }
    }
}

