package dev.boze.api.event;

import net.minecraft.network.protocol.Packet;

public class EventPacket$Receive extends EventPacket {
   public final Packet packet;

   public EventPacket$Receive(Packet var1) {
      this.packet = var1;
   }

   @Override
   public Packet getPacket() {
      return this.packet;
   }
}
