package dev.boze.api.event;

import net.minecraft.network.protocol.Packet;

public class EventPacket$Send extends EventPacket {
   public final Packet packet;

   public EventPacket$Send(Packet var1) {
      this.packet = var1;
   }

   @Override
   public Packet getPacket() {
      return this.packet;
   }
}
