package dev.boze.api.event;

import net.minecraft.network.protocol.Packet;

public abstract class EventPacket extends CancellableEvent {
   public abstract Packet getPacket();
}
