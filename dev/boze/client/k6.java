package dev.boze.client;

import java.util.HashMap;
import java.util.Map;

public class k6 extends Module {
   public static final k6 x = new k6();
   public final rA y;
   public final rA z;
   public final rA A;
   public final rB B;
   public final ModeOption C;
   public final FloatOption D;
   public final FloatOption E;
   public final rt_ F;
   private static final long G = 105297263684898L;
   private static final Map J = new HashMap(13);

   public k6() {
      long var1 = G ^ 93536458872189L;
      long var3 = var1 ^ 112597377791428L;
      long var5 = var1 ^ 24418974967235L;
      long var7 = var1 ^ 137512372877715L;
      super("Fonts", "Choose fonts for client", ModuleCategory.Client, var7);
      this.y = new rA("GuiFont", "lexend", "Font to use for Gui", du_.GUI);
      this.z = new rA("HudFont", "lexend", "Font to use HUD", du_.HUD);
      this.A = new rA("WorldFont", "lexend", "Font to use for world renders (Nametags/etc.)", du_.WORLD);
      this.B = new rB("VanillaFont", "vanilla", "Font for Minecraft's text (chat, menus, etc.)\nSet to vanilla to use the default font");
      this.C = new ModeOption(
         "Shadow", q__.Mod, "Font shadow - toggleable in individual modules\n - Mod: Modify text color for shadow\n - Color: Use custom color for shadow\n"
      );
      this.D = new FloatOption("Opacity", 0.25F, 0.0F, 1.0F, 0.01F, "Opacity modifier for shadow", () -> {
         long var1x = G ^ 108215340165403L;

         try {
            if (this.C.a() == q__.Mod) {
               return true;
            }
         } catch (MatchException var3x) {
            long var10001x = -8656080732072648318L;
            throw a(var3x);
         }

         return false;
      }, var5, this.C);
      this.E = new FloatOption("Lightness", 0.75F, 0.0F, 1.0F, 0.01F, "Lightness modifier for shadow", () -> {
         long var1x = G ^ 110510391201982L;

         try {
            if (this.C.a() == q__.Mod) {
               return true;
            }
         } catch (MatchException var3x) {
            long var10001x = -109658115854526425L;
            throw a(var3x);
         }

         return false;
      }, var5, this.C);
      this.F = new rt_(var3, "Color", qx_.q, "Shadow color", () -> {
         long var1x = G ^ 66219031778216L;

         try {
            if (this.C.a() == q__.Color) {
               return true;
            }
         } catch (MatchException var3x) {
            long var10001x = -4797404262654944463L;
            throw a(var3x);
         }

         return false;
      }, this.C);
      Object[] var10001 = new Object[0];
      long var10002 = -257364790761450037L;
      this.h(var10001);
      Object[] var10003 = new Object[]{new Option[]{this.C}};
      var10002 = -268929080978964060L;
      this.j(var10003);
   }

   @Override
   public boolean n(Object[] var1) {
      // pseudo: var1[0];
      // pseudo: var1[1];
      this.b = false;
      return false;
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
