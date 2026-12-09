package dev.boze.client.mixin;

import com.mojang.authlib.minecraft.UserApiService;
import java.net.Proxy;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import net.minecraft.client.gui.screens.social.RemoteFriendListUpdateHandler;
import net.minecraft.client.multiplayer.ProfileKeyPairManager;
import net.minecraft.client.multiplayer.chat.report.ReportingContext;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.server.Services;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Minecraft.class)
public interface MinecraftClientAccessor {
   @Invoker("getFps")
   int callGetCurrentFps();

   @Accessor("proxy")
   Proxy getProxy();

   @Accessor("rightClickDelay")
   void setItemUseCooldown(int var1);

   @Accessor("rightClickDelay")
   int getItemUseCooldown();

   @Accessor("missTime")
   int getMissTime();

   @Invoker
   boolean callStartAttack();

   @Invoker("startUseItem")
   void callDoItemUse();

   @Invoker("pick")
   void callPick(float var1);

   @Mutable
   @Accessor("user")
   void setSession(User var1);

   @Mutable
   @Accessor("profileKeyPairManager")
   void setProfileKeys(ProfileKeyPairManager var1);

   @Mutable
   @Accessor("userApiService")
   void setUserApiService(UserApiService var1);

   @Mutable
   @Accessor("skinManager")
   void setSkinProvider(SkinManager var1);

   @Mutable
   @Accessor("playerSocialManager")
   void setSocialInteractionsManager(PlayerSocialManager var1);

   @Accessor("remoteFriendListUpdateHandler")
   RemoteFriendListUpdateHandler getRemoteFriendListUpdateHandler();

   @Mutable
   @Accessor("remoteFriendListUpdateHandler")
   void setRemoteFriendListUpdateHandler(RemoteFriendListUpdateHandler var1);

   @Mutable
   @Accessor("reportingContext")
   void setAbuseReportContext(ReportingContext var1);

   @Mutable
   @Accessor("profileFuture")
   void setGameProfileFuture(CompletableFuture var1);

   @Mutable
   @Accessor("services")
   void setApiServices(Services var1);
}
