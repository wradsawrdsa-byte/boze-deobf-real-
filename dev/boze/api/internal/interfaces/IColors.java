package dev.boze.api.internal.interfaces;

import dev.boze.api.render.ClientColor;

public interface IColors {
   ClientColor getColor(String var1);

   ClientColor staticColor(String var1, int var2, int var3, int var4);

   ClientColor changingColor(String var1, boolean var2, boolean var3, float var4, int[] var5);

   ClientColor gradientColor(String var1, boolean var2, boolean var3, float var4, float var5, float var6, int[] var7);

   ClientColor registerColor(String var1, ClientColor var2);
}
