package dev.boze.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.boze.api.addon.Addon;
import dev.boze.api.internal.interfaces.IJson;
import dev.boze.api.utility.config.Serializable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class jH implements IJson {
   private static final Map d = new HashMap(13);

   @Override
   public boolean saveObject(Addon var1, String var2, Serializable var3) {
      GsonBuilder var6 = new GsonBuilder();
      Gson var7 = var6.setPrettyPrinting().create();

      FileWriter var8;
      try {
         var8 = new FileWriter(new File(var1.getDir(), var2 + ".json"));
      } catch (IOException var15) {
         return false;
      }

      try {
         JsonParser var9 = new JsonParser();
         JsonElement var10 = var9.parse(var3.toJson().toString());
         String var11 = var7.toJson(var10);
         var8.write(var11);
      } catch (IOException var14) {
         try {
            var8.flush();
            var8.close();
         } catch (IOException var12) {
         }

         return false;
      }

      try {
         var8.flush();
         var8.close();
         return true;
      } catch (IOException var13) {
         return false;
      }
   }

   @Override
   public Serializable loadObject(Addon var1, String var2, Serializable var3) {
      try {
         JsonParser var6 = new JsonParser();
         FileReader var7 = new FileReader(new File(var1.getDir(), var2 + ".json"));
         JsonObject var8 = (JsonObject)var6.parse(var7);
         var3.fromJson(var8);
         return var3;
      } catch (Exception var9) {
         return null;
      }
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
