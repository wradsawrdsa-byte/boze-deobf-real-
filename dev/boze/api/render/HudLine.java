package dev.boze.api.render;

import java.util.List;

public class HudLine {
   private final List texts;

   public HudLine(List texts) {
      this.texts = textsx;
   }

   public static HudLine of(HudText[] var0) {
      return new HudLine(List.of(var0));
   }
}
