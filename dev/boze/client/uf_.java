package dev.boze.client;

import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ClientWorldAccessor;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.multiplayer.prediction.PredictiveAction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;

public class uf_ implements MinecraftAccess {
   private static final long a = 138582648927126L;

   public static ServerboundUseItemPacket a(Object[] var0) {
      InteractionHand var3 = (InteractionHand)var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      long var4 = var1 ^ 82790700226863L;
      long var6 = var1 ^ 134280762065663L;

      try {
         if (!StringDecryptor.a("r", new Object[]{var4}, -802087295121490992L, var1)) {
            return null;
         }
      } catch (MatchException var9) {
         throw StringDecryptor.a("r", var9, -655111157728412649L, var1);
      }

      InteractionHand var8 = var3;
      return (ServerboundUseItemPacket)a(
         new Object[]{
            (PredictiveAction)var1x -> new ServerboundUseItemPacket(
               var8, var1x, ((ClientPlayerEntityAccessor)l.player).getLastYawClient(), ((ClientPlayerEntityAccessor)l.player).getLastPitchClient()
            ),
            var6
         }
      );
   }

   public static ServerboundUseItemOnPacket a(Object[] var0) {
      long var2 = (Long)var0[0];
      InteractionHand var4 = (InteractionHand)var0[1];
      BlockHitResult var1 = (BlockHitResult)var0[2];
      var2 = a ^ var2;
      long var5 = var2 ^ 85173567158981L;
      long var7 = var2 ^ 136458080772373L;

      try {
         if (!StringDecryptor.a("r", new Object[]{var5}, 1672084378066098234L, var2)) {
            return null;
         }
      } catch (MatchException var11) {
         throw StringDecryptor.a("r", var11, 1513937232464060413L, var2);
      }

      BlockHitResult var10 = var1;
      InteractionHand var9 = var4;
      return (ServerboundUseItemOnPacket)a(new Object[]{(PredictiveAction)var2x -> new ServerboundUseItemOnPacket(var9, var10, var2x), var7});
   }

   public static ServerboundPlayerActionPacket a(Object[] var0) {
      Action var3 = (Action)var0[0];
      BlockPos var2 = (BlockPos)var0[1];
      long var4 = (Long)var0[2];
      Direction var1 = (Direction)var0[3];
      var4 = a ^ var4;
      long var6 = var4 ^ 137257853943224L;
      Direction var10 = var1;
      BlockPos var9 = var2;
      Action var8 = var3;
      return (ServerboundPlayerActionPacket)a(new Object[]{(PredictiveAction)var3x -> new ServerboundPlayerActionPacket(var8, var9, var10, var3x), var6});
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static Packet a(Object[] var0) {
      PredictiveAction var3 = (PredictiveAction)var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      int var10000 = StringDecryptor.a("r", -4156014314881005764L, var1);
      BlockStatePredictionHandler var5 = ((ClientWorldAccessor)l.level).callGetPendingUpdateManager().startPredicting();
      int var4 = var10000;

      try {
         int var6 = var5.currentSequence();
         Packet var13 = var3.predict(var6);
         l.player.connection.send(var13);
         var5.close();
         return var13;
      } catch (Throwable var11) {
         label31: {
            label30: {
               try {
                  var14 = var5;
                  if (var4 != 0) {
                     break label30;
                  }

                  if (var5 == null) {
                     break label31;
                  }
               } catch (Throwable var10) {
                  throw StringDecryptor.a("r", var10, -4070805506965123714L, var1);
               }

               try {
                  var14 = var5;
               } catch (Throwable var9) {
                  var11.addSuppressed(var9);
                  break label31;
               }
            }

            try {
               var14.close();
            } catch (Throwable var8) {
               var11.addSuppressed(var8);
            }
         }

         Packet var7 = var3.predict(0);
         l.player.connection.send(var7);
         return var7;
      }
   }

   static {
      long var0 = a ^ 53853661778617L;
      long var10000 = -1945371035389359836L;
      if (c() == 0) {
         long var10001 = -1976906255206283940L;
         b(39);
      }
   }
}
