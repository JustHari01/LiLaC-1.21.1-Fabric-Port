package opekope2.lilac.impl

import net.fabricmc.api.ClientModInitializer
import opekope2.lilac.impl.mc_1_19_4.resource.loading.ResourceLoader
import opekope2.lilac.impl.tick.ClientTickNotifier

object LilacClient : ClientModInitializer {
    override fun onInitializeClient() {
        ClientTickNotifier.register()
        ResourceLoader.onInitializeClient()
    }
}
