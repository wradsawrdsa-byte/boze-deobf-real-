package dev.boze.api.internal.interfaces;

import dev.boze.api.utility.cape.CapeSource;

public interface ICapes {
   void addSource(CapeSource var1);

   void removeSource(CapeSource var1);

   String[] getSources();
}
