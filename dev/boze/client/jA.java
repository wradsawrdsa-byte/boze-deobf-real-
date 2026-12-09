package dev.boze.client;

import dev.boze.api.internal.interfaces.IFriends;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class jA implements IFriends {
   private static final long a = 128989692795718L;

   @Override
   public boolean isFriend(String var1) {
      long var2 = a ^ 139547550359965L;
      long var4 = var2 ^ 101574385842784L;
      return StringDecryptor.a("r", new Object[]{var1, var4}, -5101694130691882565L, var2);
   }

   @Override
   public boolean addFriend(String var1) {
      long var2 = a ^ 116992071801867L;
      long var4 = var2 ^ 45270962153663L;
      return StringDecryptor.a("r", new Object[]{var4, var1}, 103206364154846562L, var2);
   }

   @Override
   public void delFriend(String var1) {
      long var2 = a ^ 84670151493483L;
      StringDecryptor.a("r", new Object[]{var1}, 1788275737270134302L, var2);
   }

   @Override
   public List getFriends() {
      long var1 = a ^ 77266621953803L;
      long var10000 = 7557716138128838004L;
      String[] var8 = ModuleRegistry.b();
      ArrayList var4 = new ArrayList();
      Iterator var5 = StringDecryptor.a("r", new Object[0], 7513536317602036137L, var1).iterator();
      String[] var3 = var8;

      while (true) {
         if (!var5.hasNext()) {
            var9 = var4;
            break;
         }

         uT var6 = (uT)var5.next();

         try {
            var9 = var4;
            if (var3 == null) {
               break;
            }

            var4.add(var6.a());
         } catch (MatchException var7) {
            long var10001 = 7703199864251749425L;
            throw a(var7);
         }
      }

      return var9;
   }
}
