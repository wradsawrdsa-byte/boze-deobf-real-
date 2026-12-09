import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public final class MapNames {
   private static final Map<String, String> NAMES = new HashMap<>();

   private MapNames() {
   }

   public static Class<?> forName(String var0) throws ClassNotFoundException {
      String var1 = translate(var0);
      if (var1.equals(var0) && System.getProperty("names.debug") != null) {
         System.err.println("UNMAPPED " + var0);
         new Throwable().printStackTrace(System.err);
      }

      return Class.forName(var1);
   }

   public static String translate(String var0) {
      int var1 = 0;

      while (var1 < var0.length() && var0.charAt(var1) == '[') {
         var1++;
      }

      if (var1 > 0) {
         String var2 = var0.substring(var1);
         if (var2.startsWith("L") && var2.endsWith(";")) {
            String var3 = var2.substring(1, var2.length() - 1).replace('/', '.');
            String var4 = NAMES.getOrDefault(var3, var3);
            return var0.substring(0, var1) + "L" + var4 + ";";
         } else {
            return var0;
         }
      } else {
         return NAMES.getOrDefault(var0, var0);
      }
   }

   static {
      try (InputStream var0 = MapNames.class.getClassLoader().getResourceAsStream("name-map.tsv")) {
         if (var0 == null) {
            throw new IllegalStateException("name-map.tsv is not on the classpath");
         }

         BufferedReader var1 = new BufferedReader(new InputStreamReader(var0, "UTF-8"));

         String var2;
         while ((var2 = var1.readLine()) != null) {
            String[] var3 = var2.replace("\r", "").split("\t");
            if (var3.length == 2 && !var3[0].equals("old")) {
               NAMES.put(var3[0], var3[1]);
            }
         }
      } catch (Exception var6) {
         throw new ExceptionInInitializerError(var6);
      }
   }
}
