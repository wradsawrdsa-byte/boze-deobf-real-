package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.PlayerInfo;

public class eY extends ek_ {
   private static final long f = 80032668758724L;
   private static final Map i = new HashMap(13);

   public eY() {
      super("namemc", "NameMC", "Open NameMC search for a player", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var4 = (LiteralArgumentBuilder)var1[1];
      var4.then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eY.c>", fN.a(new Object[0])}).executes(var0 -> {
         long var1x = f ^ 4551123759304L;
         long var3 = var1x ^ 63406950372811L;
         long var5 = var1x ^ 115928850818456L;
         long var7 = var1x ^ 68296119873405L;
         long var9 = var1x ^ 131155167160014L;

         try {
            PlayerInfo var11 = fN.a(new Object[]{var5, var0});
            String var12 = var11.getProfile().name();
            String var13 = "https://namemc.com/search?q=" + var12;
            sX.b(new Object[]{var13, var7});
            ChatUtility.d(new Object[]{var9, "NameMC", "Opening NameMC search for (highlight)%s", new Object[]{var12}});
         } catch (Exception var14) {
            ChatUtility.h(new Object[]{"Failed to open NameMC search", var3, new Object[0]});
         }

         return 1;
      }));
   }

   private static String a(byte[] var0) {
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
