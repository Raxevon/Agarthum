/*package net.raxevon.agarthum.entity.client;


import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.raxevon.agarthum.Agarthum;
import net.raxevon.agarthum.entity.custom.WayknifeProjectileEntity;

public class WayknifeProjectileRenderer extends EntityRenderer<WayknifeProjectileEntity> {
    protected WayknifeProjectileModel model;

    public WayknifeProjectileRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
        this.model = new WayknifeProjectileModel(ctx.getPart(WayknifeProjectileModel.WAYKNIFE));
    }

    @Override
    public void render(WayknifeProjectileEntity entity, float yaw, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light){
        matrices.push();

        if(!entity.isGrounded()){
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(MathHelper.lerp(tickDelta, entity.prevYaw, entity.getYaw())));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(entity.getRemderingRotation() * 5f));
            matrices.translate(0,-1.0f, 0);

        }else{
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(entity.groundedOffset.getY()));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(entity.groundedOffset.getX()));
            matrices.translate(0, -1.0f, 0);
        }

        VertexConsumer vertexconsumer = ItemRenderer.getDirectItemGlintConsumer(vertexConsumers,
                this.model.getLayer(Identifier.of(Agarthum.MOD_ID, "textures/entity/wayknife/wayknife.png")), false, false);
        this.model.render(matrices, vertexconsumer, light, OverlayTexture.DEFAULT_UV);

        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(WayknifeProjectileEntity entity) {
        return Identifier.of(Agarthum.MOD_ID, "textures/entity/wayknife/wayknife.png");
    }
}*/
