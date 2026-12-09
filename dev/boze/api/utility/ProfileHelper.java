package dev.boze.api.utility;

import dev.boze.api.internal.Instances;

public final class ProfileHelper {
   public static String getSelectedProfile(ProfileHelper$ProfileCategory var0) {
      return Instances.getProfiles().getSelectedProfile(var0);
   }

   public static String[] getAvailableProfiles(ProfileHelper$ProfileCategory var0) {
      return Instances.getProfiles().getAvailableProfiles(var0);
   }
}
