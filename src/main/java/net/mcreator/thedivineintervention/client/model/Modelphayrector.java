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
public class Modelphayrector<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_divine_intervention", "modelphayrector"), "main");
	public final ModelPart bone2;
	public final ModelPart leg;
	public final ModelPart leg3;
	public final ModelPart leg4;
	public final ModelPart leg2;
	public final ModelPart bone;
	public final ModelPart tail;
	public final ModelPart head;
	public final ModelPart antenna;
	public final ModelPart antenna2;

	public Modelphayrector(ModelPart root) {
		this.bone2 = root.getChild("bone2");
		this.leg = this.bone2.getChild("leg");
		this.leg3 = this.bone2.getChild("leg3");
		this.leg4 = this.bone2.getChild("leg4");
		this.leg2 = this.bone2.getChild("leg2");
		this.bone = this.bone2.getChild("bone");
		this.tail = this.bone.getChild("tail");
		this.head = this.bone.getChild("head");
		this.antenna = this.head.getChild("antenna");
		this.antenna2 = this.head.getChild("antenna2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bone2 = partdefinition.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition leg = bone2.addOrReplaceChild("leg", CubeListBuilder.create().texOffs(24, 19).addBox(0.0F, -3.0F, 0.0F, 12.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -8.0F, -5.0F, 0.0F, 0.3491F, 0.0F));
		PartDefinition leg3 = bone2.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(16, 42).addBox(-12.0F, -3.0F, 0.0F, 12.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -8.0F, -5.0F, 0.0F, -0.3491F, 0.0F));
		PartDefinition leg4 = bone2.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(16, 42).addBox(-12.0F, -3.0F, 0.0F, 12.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -8.0F, -2.0F, 0.0F, 0.5236F, 0.0F));
		PartDefinition leg2 = bone2.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(24, 19).addBox(0.0F, -3.0F, 0.0F, 12.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -8.0F, -2.0F, 0.0F, -0.5236F, 0.0F));
		PartDefinition bone = bone2.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, -7.0F, -4.0F));
		PartDefinition cube_r1 = bone.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(24, 0).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 18).addBox(-3.0F, -3.0F, 0.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, -2.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition tail = bone.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 8.0F));
		PartDefinition cube_r3 = tail.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(36, 30).addBox(0.0F, -5.6121F, 0.0037F, 0.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -5.0F, 8.0F, 1.0036F, 0.0F, 0.0F));
		PartDefinition cube_r4 = tail.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 36).addBox(-1.0F, -1.6121F, 0.0037F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -1.0F, 4.0F, 0.829F, 0.0F, 0.0F));
		PartDefinition cube_r5 = tail.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(24, 10).addBox(-1.5F, -1.7287F, -5.094F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.7925F, 0.0F, -3.1416F));
		PartDefinition head = bone.addOrReplaceChild("head", CubeListBuilder.create().texOffs(20, 30).addBox(-2.0F, -9.0F, -9.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 7.0F, 4.0F));
		PartDefinition antenna = head.addOrReplaceChild("antenna", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -5.0F, -12.0F, 0.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.0F, -8.0F, -9.0F, -0.1187F, 0.1539F, -0.3478F));
		PartDefinition antenna2 = head.addOrReplaceChild("antenna2", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(0.0F, -5.0F, -12.0F, 0.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(2.0F, -8.0F, -9.0F, -0.1187F, -0.1539F, 0.3478F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
