package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerData.Type;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.resources.language.I18n;

public class mn_ extends Module {
   public static final mn_ x = new mn_();
   public final DoubleOption y;
   public static Button z;
   public static double A = 5.0;
   private static final long B = 41013858705725L;
   private static final Map E = new HashMap(13);

   public mn_() {
      long var1 = B ^ 140014150310593L;
      long var3 = var1 ^ 50429617519152L;
      super("AutoReconnect", "Automatically reconnect to servers", ModuleCategory.Misc, var3);
      this.y = new DoubleOption("Delay", 5.0, 0.0, 300.0, 0.1, "Delay for reconnecting in seconds");
   }

   public static String c(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = B ^ var1;
      String var3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mn_.c>";
      if (StringDecryptor.a("ý", x, new Object[0], -4318708512153735795L, var1)) {
         var3 = var3 + " " + String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/mn_.c>", A);
      }

      return var3;
   }

   public static void a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = B ^ var1;
      ServerData var4 = StringDecryptor.a("r", new Object[0], 2428704259767809234L, var1).e.a;
      String var10000 = StringDecryptor.a("r", 2562776242980741567L, var1);
      String var5 = var4.ip;
      String var3 = var10000;

      label20: {
         try {
            if (var3 == null) {
               return;
            }

            if (!var5.contains(":")) {
               break label20;
            }
         } catch (MatchException var6) {
            throw var6;
         }

         var5 = var5.substring(0, var5.indexOf(":"));
      }

      ConnectScreen.startConnecting(
         new TitleScreen(),
         Minecraft.getInstance(),
         ServerAddress.parseString(StringDecryptor.a("r", new Object[0], 2428704259767809234L, var1).e.a.ip),
         new ServerData(
            I18n.get("<UNRESOLVED_ZKM_STRING:dev/boze/client/mn_.a>"), StringDecryptor.a("r", new Object[0], 2428704259767809234L, var1).e.a.ip, Type.OTHER
         ),
         false,
         null
      );
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
