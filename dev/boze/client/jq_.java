package dev.boze.client;

import java.util.LinkedHashMap;

public class jq_ {
   public static final jp_ a = new jp_();
   public static final LinkedHashMap b = new LinkedHashMap();

   public static jp_ a(Object[] var0) {
      String var1 = (String)var0[0];
      return b.computeIfAbsent(var1, var0x -> new jp_());
   }
}
