package dev.boze.api.internal.interfaces;

import dev.boze.api.utility.ProfileHelper$ProfileCategory;

public interface IProfiles {
   String getSelectedProfile(ProfileHelper$ProfileCategory var1);

   String[] getAvailableProfiles(ProfileHelper$ProfileCategory var1);
}
