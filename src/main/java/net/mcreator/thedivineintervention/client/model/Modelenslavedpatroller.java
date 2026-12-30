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
public class Modelenslavedpatroller<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_divine_intervention", "modelenslavedpatroller"), "main");
	public final ModelPart HELOMONBOXHELPMEAAAAAAAAAAAAAAAA;
	public final ModelPart body8;
	public final ModelPart body5;
	public final ModelPart body4;
	public final ModelPart Body3;
	public final ModelPart body2;
	public final ModelPart Body1;
	public final ModelPart body7;
	public final ModelPart body6;
	public final ModelPart ae;
	public final ModelPart AAAAAAAAAAAAAAAAA;
	public final ModelPart arm1;
	public final ModelPart arm2;
	public final ModelPart Chain2;
	public final ModelPart arm3;
	public final ModelPart spike3;
	public final ModelPart arm4;
	public final ModelPart arm5;
	public final ModelPart arm6;
	public final ModelPart spike;
	public final ModelPart Chain;
	public final ModelPart spike1;
	public final ModelPart spike2;
	public final ModelPart neck2;
	public final ModelPart neck1;
	public final ModelPart HEADMOVEMENTHELLYEAH;
	public final ModelPart head3;
	public final ModelPart head2;
	public final ModelPart Head1;
	public final ModelPart jaw1;
	public final ModelPart leg1;
	public final ModelPart leg2;
	public final ModelPart leg3;
	public final ModelPart finger;
	public final ModelPart finger2;
	public final ModelPart finger3;
	public final ModelPart leg4;
	public final ModelPart leg5;
	public final ModelPart leg6;
	public final ModelPart finger4;
	public final ModelPart finger5;
	public final ModelPart finger6;

	public Modelenslavedpatroller(ModelPart root) {
		this.HELOMONBOXHELPMEAAAAAAAAAAAAAAAA = root.getChild("HELOMONBOXHELPMEAAAAAAAAAAAAAAAA");
		this.body8 = this.HELOMONBOXHELPMEAAAAAAAAAAAAAAAA.getChild("body8");
		this.body5 = this.body8.getChild("body5");
		this.body4 = this.body5.getChild("body4");
		this.Body3 = this.body4.getChild("Body3");
		this.body2 = this.Body3.getChild("body2");
		this.Body1 = this.body2.getChild("Body1");
		this.body7 = this.Body1.getChild("body7");
		this.body6 = this.body7.getChild("body6");
		this.ae = this.body6.getChild("ae");
		this.AAAAAAAAAAAAAAAAA = this.ae.getChild("AAAAAAAAAAAAAAAAA");
		this.arm1 = this.AAAAAAAAAAAAAAAAA.getChild("arm1");
		this.arm2 = this.arm1.getChild("arm2");
		this.Chain2 = this.arm2.getChild("Chain2");
		this.arm3 = this.arm2.getChild("arm3");
		this.spike3 = this.arm3.getChild("spike3");
		this.arm4 = this.body6.getChild("arm4");
		this.arm5 = this.arm4.getChild("arm5");
		this.arm6 = this.arm5.getChild("arm6");
		this.spike = this.arm6.getChild("spike");
		this.Chain = this.arm5.getChild("Chain");
		this.spike1 = this.body6.getChild("spike1");
		this.spike2 = this.body6.getChild("spike2");
		this.neck2 = this.body6.getChild("neck2");
		this.neck1 = this.neck2.getChild("neck1");
		this.HEADMOVEMENTHELLYEAH = this.neck1.getChild("HEADMOVEMENTHELLYEAH");
		this.head3 = this.HEADMOVEMENTHELLYEAH.getChild("head3");
		this.head2 = this.head3.getChild("head2");
		this.Head1 = this.head2.getChild("Head1");
		this.jaw1 = this.Head1.getChild("jaw1");
		this.leg1 = this.body5.getChild("leg1");
		this.leg2 = this.leg1.getChild("leg2");
		this.leg3 = this.leg2.getChild("leg3");
		this.finger = this.leg3.getChild("finger");
		this.finger2 = this.leg3.getChild("finger2");
		this.finger3 = this.leg3.getChild("finger3");
		this.leg4 = this.body5.getChild("leg4");
		this.leg5 = this.leg4.getChild("leg5");
		this.leg6 = this.leg5.getChild("leg6");
		this.finger4 = this.leg6.getChild("finger4");
		this.finger5 = this.leg6.getChild("finger5");
		this.finger6 = this.leg6.getChild("finger6");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition HELOMONBOXHELPMEAAAAAAAAAAAAAAAA = partdefinition.addOrReplaceChild("HELOMONBOXHELPMEAAAAAAAAAAAAAAAA", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, 1.0F));
		PartDefinition body8 = HELOMONBOXHELPMEAAAAAAAAAAAAAAAA.addOrReplaceChild("body8", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition body5 = body8.addOrReplaceChild("body5", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition body4 = body5.addOrReplaceChild("body4", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition Body3 = body4.addOrReplaceChild("Body3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition body2 = Body3.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition Body1 = body2.addOrReplaceChild("Body1", CubeListBuilder.create().texOffs(40, 39).addBox(-5.0F, -8.0F, -3.0F, 10.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition body7 = Body1.addOrReplaceChild("body7", CubeListBuilder.create(), PartPose.offset(0.0F, -8.0F, 0.0F));
		PartDefinition body6 = body7.addOrReplaceChild("body6", CubeListBuilder.create().texOffs(0, 22).addBox(-6.0F, -14.0F, -5.0F, 12.0F, 14.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition ae = body6.addOrReplaceChild("ae", CubeListBuilder.create(), PartPose.offset(6.0F, -11.0F, 0.0F));
		PartDefinition AAAAAAAAAAAAAAAAA = ae.addOrReplaceChild("AAAAAAAAAAAAAAAAA", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition arm1 = AAAAAAAAAAAAAAAAA.addOrReplaceChild("arm1", CubeListBuilder.create().texOffs(30, 53).addBox(-1.0F, -1.0F, -1.0F, 17.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition arm2 = arm1.addOrReplaceChild("arm2",
				CubeListBuilder.create().texOffs(0, 44).addBox(0.0F, -1.5F, -1.5F, 17.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(76, 33).addBox(-1.0F, 0.0F, 1.0F, 4.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(16.0F, 0.0F, 0.0F));
		PartDefinition Chain2 = arm2.addOrReplaceChild("Chain2", CubeListBuilder.create().texOffs(100, 109).addBox(-1.0F, -2.0F, -2.0F, 0.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(14.0F, 3.0F, 0.0F));
		PartDefinition arm3 = arm2.addOrReplaceChild("arm3", CubeListBuilder.create().texOffs(0, 63).addBox(0.0F, -2.0F, -2.0F, 11.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(17.0F, 0.0F, 0.0F));
		PartDefinition spike3 = arm3.addOrReplaceChild("spike3", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, 0.0F, -2.0F, 10.0F, 0.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offset(9.0F, 0.0F, 1.0F));
		PartDefinition arm4 = body6.addOrReplaceChild("arm4", CubeListBuilder.create().texOffs(30, 53).mirror().addBox(-16.0F, -1.0F, -1.0F, 17.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-6.0F, -11.0F, 0.0F));
		PartDefinition arm5 = arm4.addOrReplaceChild("arm5", CubeListBuilder.create().texOffs(0, 44).mirror().addBox(-17.0F, -1.5F, -1.5F, 17.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(76, 33).mirror()
				.addBox(-3.0F, 0.0F, 1.0F, 4.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-16.0F, 0.0F, 0.0F));
		PartDefinition arm6 = arm5.addOrReplaceChild("arm6", CubeListBuilder.create().texOffs(0, 63).mirror().addBox(-11.0F, -2.0F, -2.0F, 11.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-17.0F, 0.0F, 0.0F));
		PartDefinition spike = arm6.addOrReplaceChild("spike", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-5.0F, 0.0F, -2.0F, 10.0F, 0.0F, 22.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-9.0F, 0.0F, 1.0F));
		PartDefinition Chain = arm5.addOrReplaceChild("Chain", CubeListBuilder.create().texOffs(100, 109).addBox(-1.0F, -2.0F, -2.0F, 0.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-12.0F, 3.0F, 0.0F));
		PartDefinition spike1 = body6.addOrReplaceChild("spike1", CubeListBuilder.create().texOffs(60, 57).addBox(0.0F, -3.0F, 0.0F, 0.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, -11.0F, 3.0F));
		PartDefinition spike2 = body6.addOrReplaceChild("spike2", CubeListBuilder.create().texOffs(60, 57).addBox(0.0F, -3.0F, 0.0F, 0.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, -11.0F, 3.0F));
		PartDefinition neck2 = body6.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offset(0.0F, -14.0F, -0.5F));
		PartDefinition neck1 = neck2.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(56, 74).addBox(-2.5F, -5.0F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition HEADMOVEMENTHELLYEAH = neck1.addOrReplaceChild("HEADMOVEMENTHELLYEAH", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, 0.0F));
		PartDefinition head3 = HEADMOVEMENTHELLYEAH.addOrReplaceChild("head3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition head2 = head3.addOrReplaceChild("head2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition Head1 = head2.addOrReplaceChild("Head1",
				CubeListBuilder.create().texOffs(40, 22).addBox(-4.5F, -8.0F, -5.5F, 9.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 71).addBox(0.0F, -16.0F, -5.5F, 0.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(72, 39)
						.addBox(0.0F, -14.5F, -13.5F, 0.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 50).addBox(-3.5F, -7.5F, -13.5F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(30, 57)
						.addBox(-3.5F, -2.5F, -13.5F, 7.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition jaw1 = Head1.addOrReplaceChild("jaw1",
				CubeListBuilder.create().texOffs(64, 0).addBox(-3.0F, -2.5F, -8.0F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(64, 10).addBox(-3.0F, -0.5F, -8.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -0.5F, -5.5F));
		PartDefinition leg1 = body5.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(18, 71).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 0.0F, 0.0F));
		PartDefinition leg2 = leg1.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(76, 19).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 10.0F, 0.0F));
		PartDefinition leg3 = leg2.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(30, 67).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 10.0F, 0.0F));
		PartDefinition finger = leg3.addOrReplaceChild("finger", CubeListBuilder.create().texOffs(30, 78).addBox(-0.5F, 0.0F, -5.0F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 1.0F, -5.0F));
		PartDefinition finger2 = leg3.addOrReplaceChild("finger2", CubeListBuilder.create().texOffs(30, 78).addBox(-0.5F, 0.0F, -5.0F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, 1.0F, -5.0F));
		PartDefinition finger3 = leg3.addOrReplaceChild("finger3", CubeListBuilder.create().texOffs(30, 78).addBox(-1.5F, 0.0F, -5.0F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 1.0F, -5.0F));
		PartDefinition leg4 = body5.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(18, 71).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 0.0F, 0.0F));
		PartDefinition leg5 = leg4.addOrReplaceChild("leg5", CubeListBuilder.create().texOffs(76, 19).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 10.0F, 0.0F));
		PartDefinition leg6 = leg5.addOrReplaceChild("leg6", CubeListBuilder.create().texOffs(30, 67).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 10.0F, 0.0F));
		PartDefinition finger4 = leg6.addOrReplaceChild("finger4", CubeListBuilder.create().texOffs(30, 78).addBox(-0.5F, 0.0F, -5.0F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 1.0F, -5.0F));
		PartDefinition finger5 = leg6.addOrReplaceChild("finger5", CubeListBuilder.create().texOffs(30, 78).addBox(-0.5F, 0.0F, -5.0F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, 1.0F, -5.0F));
		PartDefinition finger6 = leg6.addOrReplaceChild("finger6", CubeListBuilder.create().texOffs(30, 78).addBox(-1.5F, 0.0F, -5.0F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 1.0F, -5.0F));
		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		HELOMONBOXHELPMEAAAAAAAAAAAAAAAA.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
