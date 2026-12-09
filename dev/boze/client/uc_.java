package dev.boze.client;

import com.google.gson.Gson;
import java.net.http.HttpClient;

public class uc_ {
   public static final HttpClient a = HttpClient.newHttpClient();
   public static final Gson b = new Gson();
   private static final long c = 19786483884754L;

   public static ud_ a(Object[] var0) {
      long var2 = (Long)var0[0];
      String var1 = (String)var0[1];
      var2 = c ^ var2;
      long var4 = var2 ^ 33810910091420L;
      return new ud_(dQ.GET, var1, var4);
   }

   public static ud_ b(Object[] var0) {
      String var1 = (String)var0[0];
      long var2 = (Long)var0[1];
      var2 = c ^ var2;
      long var4 = var2 ^ 96603546154955L;
      return new ud_(dQ.POST, var1, var4);
   }

   static {
      long var0 = c ^ 139335886496737L;
      long var10000 = 403892339729326891L;
   }
}
