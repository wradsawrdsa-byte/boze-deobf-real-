package dev.boze.api.internal.interfaces;

import dev.boze.api.render.ClientColor;

public interface IChat {
   void sendMsg(String var1, String var2);

   void sendWarning(String var1, String var2);

   void sendError(String var1, String var2);

   void sendMsg(String var1, ClientColor var2, String var3, String var4);

   void sendWarning(String var1, ClientColor var2, String var3, String var4);

   void sendError(String var1, ClientColor var2, String var3, String var4);

   String getCommandPrefix();
}
