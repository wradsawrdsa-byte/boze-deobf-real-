package dev.boze.client;

public class wc_ {
   private final double bQ;
   private final double bR;
   private final double bS;
   private final double bT;
   private final double bU;
   private final double bV;

   public wc_(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
      this.bQ = minX;
      this.bR = minY;
      this.bS = minZ;
      this.bT = maxX;
      this.bU = maxY;
      this.bV = maxZ;
   }
}
