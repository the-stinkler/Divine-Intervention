package net.mcreator.thedivineintervention.client.model;

import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelchicken<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_divine_intervention", "modelchicken"), "main");
	public final ModelPart body;
	public final ModelPart wing1;
	public final ModelPart wing0;
	public final ModelPart head;
	public final ModelPart comb;
	public final ModelPart beak;
	public final ModelPart leg0;
	public final ModelPart leg1;
	public final ModelPart aracnolegs;
	public final ModelPart aracnolegs3;
	public final ModelPart aracnolegs2;
	public final ModelPart aracnolegs4;

	public Modelchicken(ModelPart root) {
		this.body = root.getChild("body");
		this.wing1 = this.body.getChild("wing1");
		this.wing0 = this.body.getChild("wing0");
		this.head = root.getChild("head");
		this.comb = this.head.getChild("comb");
		this.beak = this.head.getChild("beak");
		this.leg0 = root.getChild("leg0");
		this.leg1 = root.getChild("leg1");
		this.aracnolegs = root.getChild("aracnolegs");
		this.aracnolegs3 = root.getChild("aracnolegs3");
		this.aracnolegs2 = root.getChild("aracnolegs2");
		this.aracnolegs4 = root.getChild("aracnolegs4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 9).addBox(-3.0F, -4.0F, -3.0F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, 1.5708F, 0.0F, 0.0F));
		PartDefinition wing1 = body.addOrReplaceChild("wing1", CubeListBuilder.create().texOffs(24, 13).addBox(0.0F, 0.0F, -3.0F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -3.0F, 0.0F));
		PartDefinition wing0 = body.addOrReplaceChild("wing0", CubeListBuilder.create().texOffs(24, 13).addBox(-1.0F, 0.0F, -3.0F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -3.0F, 0.0F));
		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -8.0F, -2.0F, 4.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 15.0F, -4.0F, 0.3762F, 0.1153F, -0.2835F));
		PartDefinition comb = head.addOrReplaceChild("comb", CubeListBuilder.create().texOffs(14, 4).addBox(-1.0F, -4.0F, -3.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition beak = head.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(14, 0).addBox(-2.0F, -6.0F, -4.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition leg0 = partdefinition.addOrReplaceChild("leg0", CubeListBuilder.create(), PartPose.offset(-2.0F, 19.0F, 1.0F));
		PartDefinition leg0_r1 = leg0.addOrReplaceChild("leg0_r1", CubeListBuilder.create().texOffs(26, 0).addBox(-3.0F, -5.0F, -2.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 2.0F, -1.0F, 0.0F, 0.5236F, 0.0F));
		PartDefinition leg1 = partdefinition.addOrReplaceChild("leg1", CubeListBuilder.create(), PartPose.offset(1.0F, 19.0F, 1.0F));
		PartDefinition leg1_r1 = leg1.addOrReplaceChild("leg1_r1", CubeListBuilder.create().texOffs(26, 0).addBox(0.0F, -5.0F, -2.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, -1.0F, 0.0F, -0.3054F, 0.0F));
		PartDefinition aracnolegs = partdefinition.addOrReplaceChild("aracnolegs", CubeListBuilder.create(), PartPose.offset(0.0F, 15.0F, -4.0F));
		PartDefinition cube_r1 = aracnolegs.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(42, 4).addBox(0.0F, -2.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, 4.0F, 3.0F, 0.0F, 0.0F, -0.3054F));
		PartDefinition cube_r2 = aracnolegs.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(42, 4).addBox(0.0F, -2.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0873F));
		PartDefinition cube_r3 = aracnolegs.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(42, 4).addBox(0.0F, -2.0F, -1.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.0F, 0.0F, 3.0F, 0.0F, 0.0F, -0.6109F));
		PartDefinition cube_r4 = aracnolegs.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(41, 6).addBox(0.0F, -2.0F, -1.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.4363F));
		PartDefinition aracnolegs3 = partdefinition.addOrReplaceChild("aracnolegs3", CubeListBuilder.create(), PartPose.offset(1.0F, 15.0F, -1.0F));
		PartDefinition cube_r5 = aracnolegs3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(42, 4).addBox(0.0F, -2.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, 4.0F, 3.0F, 0.0F, 0.0F, -0.3054F));
		PartDefinition cube_r6 = aracnolegs3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(42, 4).addBox(0.0F, -2.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0873F));
		PartDefinition cube_r7 = aracnolegs3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(42, 4).addBox(0.0F, -2.0F, -1.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.0F, 0.0F, 3.0F, 0.0F, 0.0F, -0.6109F));
		PartDefinition cube_r8 = aracnolegs3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(41, 6).addBox(0.0F, -2.0F, -1.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.4363F));
		PartDefinition aracnolegs2 = partdefinition.addOrReplaceChild("aracnolegs2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 15.0F, 2.0F, -3.1324F, 0.0837F, -3.0977F));
		PartDefinition cube_r9 = aracnolegs2.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(42, 4).addBox(0.0F, -2.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, 4.0F, 3.0F, 0.0F, 0.0F, -0.3054F));
		PartDefinition cube_r10 = aracnolegs2.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(42, 4).addBox(0.0F, -2.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0873F));
		PartDefinition cube_r11 = aracnolegs2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(42, 4).addBox(0.0F, -2.0F, -1.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.0F, 0.0F, 3.0F, 0.0F, 0.0F, -0.6109F));
		PartDefinition cube_r12 = aracnolegs2.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(41, 6).addBox(0.0F, -2.0F, -1.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.4363F));
		PartDefinition aracnolegs4 = partdefinition.addOrReplaceChild("aracnolegs4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0F, 15.0F, 5.0F, -3.1324F, 0.0837F, -3.0977F));
		PartDefinition cube_r13 = aracnolegs4.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(42, 4).addBox(0.0F, -2.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, 4.0F, 3.0F, 0.0F, 0.0F, -0.3054F));
		PartDefinition cube_r14 = aracnolegs4.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(42, 4).addBox(0.0F, -2.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0873F));
		PartDefinition cube_r15 = aracnolegs4.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(42, 4).addBox(0.0F, -2.0F, -1.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.0F, 0.0F, 3.0F, 0.0F, 0.0F, -0.6109F));
		PartDefinition cube_r16 = aracnolegs4.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(41, 6).addBox(0.0F, -2.0F, -1.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.4363F));
		return LayerDefinition.create(meshdefinition, 64, 32);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg0.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		aracnolegs.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		aracnolegs3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		aracnolegs2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		aracnolegs4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
