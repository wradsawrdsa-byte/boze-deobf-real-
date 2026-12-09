package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.core.BlockPos;

public class oC implements MinecraftAccess, j3 {
   public final BooleanOption a;
   public final rI b;
   private final ModeOption c;
   private final Option[] d;
   private static final long e = 101481448393998L;
   private static final Map h = new HashMap(13);

   public oC() {
      long var1 = e ^ 107156607442039L;
      long var3 = var1 ^ 85339475107421L;
      long var5 = var1 ^ 132254251222426L;
      super();
      this.a = new BooleanOption("AntiCrawl", false, "Whether or not to enable anti crawl");
      this.b = new rI(var3, "Bind", tl_.a(new Object[0]), "The bind to toggle anti crawl (optional)", this.a);
      this.c = new ModeOption(
         "HeadBlock",
         aL.Off,
         "Mines the block at your head if phased while standing\nPrevents potential crawl trapping\n - Off: Don't mine it\n - On: Always mine it\n - Smart: Only mine it if feet block is being mined by enemy\n",
         var5,
         this.a
      );
      this.d = new Option[]{this.a, this.b, this.c};
   }

   @Override
   public Option[] a(Object[] var1) {
      return this.d;
   }

   public oG a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = e ^ var2;
      long var4 = var2 ^ 120287019256467L;
      long var6 = var2 ^ 23114867100711L;

      try {
         if (l.player.isVisuallySwimming()) {
            return StringDecryptor.a("ý", 
               new vn_(BlockPos.containing(l.player.position().add(0.0, 1.0, 0.0)), false),
               (Function<BlockPos, Boolean>)var0 -> l.player.isVisuallySwimming(),
               6483349952305310494L,
               var2
            );
         }
      } catch (MatchException var12) {
         throw var12;
      }

      if (this.c.a() != aL.Off) {
         BlockPos var8 = BlockPos.containing(l.player.getEyePosition());

         try {
            if (!StringDecryptor.a("r", new Object[]{var4, var8}, 6379409813939594832L, var2)) {
               return null;
            }

            if (this.c.a() != aL.Smart) {
               return StringDecryptor.a("ý", 
                  new vn_(var8, false),
                  (Function<BlockPos, Boolean>)var0 -> BlockPos.containing(l.player.getEyePosition()).equals(var0),
                  6483349952305310494L,
                  var2
               );
            }
         } catch (MatchException var13) {
            throw var13;
         }

         BlockPos var9 = BlockPos.containing(l.player.position());
         vd_ var10000 = vd_.a;
         Object[] var10004 = new Object[]{null, true};
         var10004[0] = var6;
         HashMap var10 = var10000.a(var10004);

         try {
            return !var10.containsKey(var9)
               ? null
               : StringDecryptor.a("ý", 
                  new vn_(var8, false),
                  (Function<BlockPos, Boolean>)var0 -> BlockPos.containing(l.player.getEyePosition()).equals(var0),
                  6483349952305310494L,
                  var2
               );
         } catch (MatchException var11) {
            throw var11;
         }
      } else {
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
