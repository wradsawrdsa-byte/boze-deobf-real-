package dev.boze.api.internal.interfaces;

import java.util.List;

public interface IFriends {
   boolean isFriend(String var1);

   boolean addFriend(String var1);

   void delFriend(String var1);

   List getFriends();
}
