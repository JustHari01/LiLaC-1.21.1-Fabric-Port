package opekope2.lilac.impl.tick

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.minecraft.client.world.ClientWorld

object ClientTickNotifier : ClientTickEvents.EndWorldTick {
    override fun onEndTick(world: ClientWorld) = TickNotifier.onWorldTick(world)

    fun register() {
        ClientTickEvents.END_WORLD_TICK.register(this)
    }
}
