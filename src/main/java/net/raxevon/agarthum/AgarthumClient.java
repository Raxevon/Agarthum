package net.raxevon.agarthum;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.raxevon.agarthum.entity.ModEntities;



public class AgarthumClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        //EntityModelLayerRegistry.registerModelLayer(WayknifeProjectileModel.WAYKNIFE, WayknifeProjectileModel::getTexturedModelData);
        //EntityRendererRegistry.register(ModEntities.WAYKNIFE, WayknifeProjectileRenderer::new);

    }
}
