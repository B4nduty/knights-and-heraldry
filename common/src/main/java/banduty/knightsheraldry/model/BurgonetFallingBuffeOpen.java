package banduty.knightsheraldry.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.LivingEntity;

public class BurgonetFallingBuffeOpen extends HumanoidModel<LivingEntity> {
	private final ModelPart armorHead;

	public BurgonetFallingBuffeOpen(ModelPart root) {
		super(root);
		this.armorHead = root.getChild("armorHead");
	}

	public static LayerDefinition getTexturedModelData() {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(CubeDeformation.NONE, 0f);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition armorHead = partdefinition.addOrReplaceChild("armorHead", CubeListBuilder.create().texOffs(104, 35).addBox(-1.0F, -10.0F, -2.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(104, 33).addBox(-1.0F, -8.0F, 4.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 4).addBox(-4.0F, -5.5F, -7.4142F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(80, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.6F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bevor = armorHead.addOrReplaceChild("bevor", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.8205F, -6.9509F, 0.48F, 0.0F, 0.0F));

		PartDefinition cube_r1 = bevor.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(120, 11).addBox(0.5F, -4.5F, -0.1F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(118, 9).addBox(0.5F, -4.5F, -0.2F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(116, 0).mirror().addBox(0.0F, -5.0F, 0.0F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 3.875F, -1.0745F, 0.0F, -0.3491F, 0.0F));

		PartDefinition cube_r2 = bevor.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(120, 11).addBox(-4.5F, -4.5F, -0.1F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(118, 9).addBox(-4.5F, -4.5F, -0.2F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(116, 0).addBox(-5.0F, -5.0F, 0.0F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.875F, -1.0745F, 0.0F, 0.3491F, 0.0F));

		PartDefinition cube_r3 = bevor.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(116, 0).mirror().addBox(0.0F, -1.0F, 0.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.125F, -1.3245F, 0.0F, -0.3491F, 0.0F));

		PartDefinition cube_r4 = bevor.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(116, 0).addBox(-5.0F, -1.0F, 0.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.125F, -1.3245F, 0.0F, 0.3491F, 0.0F));

		PartDefinition bevor2 = armorHead.addOrReplaceChild("bevor2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.7283F, -7.0F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r5 = bevor2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(116, 6).mirror().addBox(0.0F, -2.0F, 0.0F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition cube_r6 = bevor2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(116, 6).addBox(-5.0F, -2.0F, 0.0F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.3491F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
		this.armorHead.copyFrom(this.head);
		this.armorHead.render(poseStack, buffer, packedLight, packedOverlay, color);
	}
}