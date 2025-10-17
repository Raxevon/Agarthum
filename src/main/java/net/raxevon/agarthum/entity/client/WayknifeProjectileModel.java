/*package net.raxevon.agarthum.entity.client;

import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.raxevon.agarthum.Agarthum;
import net.raxevon.agarthum.entity.custom.WayknifeProjectileEntity;

public class WayknifeProjectileModel extends EntityModel<WayknifeProjectileEntity> {
    public static final EntityModelLayer WAYKNIFE = new EntityModelLayer(Identifier.of(Agarthum.MOD_ID, "wayknife"), "main");
    private final ModelPart bone;
    public WayknifeProjectileModel(ModelPart root) {
        this.bone = root.getChild("bone");
    }


    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData bone = modelPartData.addChild("bone", ModelPartBuilder.create().uv(5, 2).cuboid(-8.15F, -2.2F, 8.25F, 0.325F, 2.125F, 0.55F, new Dilation(0.0F))
                .uv(0, 6).cuboid(-8.2F, -0.25F, 8.15F, 0.425F, 0.25F, 0.7F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.1F, -7.1F, 7.95F, 0.225F, 5.025F, 0.85F, new Dilation(0.0F))
                .uv(3, 6).cuboid(-8.1F, -7.5F, 8.4F, 0.225F, 1.1F, 0.4F, new Dilation(0.0F))
                .uv(2, 0).cuboid(-8.125F, -3.075F, 7.325F, 0.275F, 0.475F, 0.3F, new Dilation(0.0F)), ModelTransform.pivot(8.0F, 24.0F, -8.0F));

        ModelPartData cube_r1 = bone.addChild("cube_r1", ModelPartBuilder.create().uv(3, 4).cuboid(-0.425F, -0.525F, -0.4F, 0.375F, 0.775F, 0.325F, new Dilation(0.0F)), ModelTransform.of(-7.75F, -2.275F, 7.9F, 0.3927F, 0.0F, 0.0F));

        ModelPartData cube_r2 = bone.addChild("cube_r2", ModelPartBuilder.create().uv(3, 0).cuboid(-0.475F, -0.275F, 0.575F, 0.475F, 0.275F, 1.55F, new Dilation(0.0F)), ModelTransform.of(-7.75F, -1.45F, 7.0F, 0.3927F, 0.0F, 0.0F));

        ModelPartData cube_r3 = bone.addChild("cube_r3", ModelPartBuilder.create().uv(3, 2).cuboid(-0.125F, -0.675F, 0.275F, 0.225F, 1.1F, 0.35F, new Dilation(0.0F)), ModelTransform.of(-7.975F, -7.6F, 8.05F, -0.7854F, 0.0F, 0.0F));
        return TexturedModelData.of(modelData, 8, 8);
    }
    @Override
    public void setAngles(WayknifeProjectileEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }


    @Override
    public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, int color) {
        bone.render(matrices, vertexConsumer, light, overlay, color);
    }
}*/