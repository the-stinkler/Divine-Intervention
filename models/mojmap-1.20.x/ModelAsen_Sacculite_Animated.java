// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelAsen_Sacculite_Animated<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "asen_sacculite_animated"), "main");
	private final ModelPart bone48;
	private final ModelPart bone47;
	private final ModelPart bone46;
	private final ModelPart bone45;
	private final ModelPart bone44;
	private final ModelPart bone;
	private final ModelPart head3;
	private final ModelPart head2;
	private final ModelPart bone29;
	private final ModelPart bone13;
	private final ModelPart bone14;
	private final ModelPart bone15;
	private final ModelPart bone16;
	private final ModelPart bone25;
	private final ModelPart bone26;
	private final ModelPart bone27;
	private final ModelPart bone28;
	private final ModelPart bone17;
	private final ModelPart bone18;
	private final ModelPart bone19;
	private final ModelPart bone20;
	private final ModelPart bone21;
	private final ModelPart bone22;
	private final ModelPart bone23;
	private final ModelPart bone24;
	private final ModelPart bone41;
	private final ModelPart bone43;
	private final ModelPart bone42;
	private final ModelPart bone3;
	private final ModelPart bone40;
	private final ModelPart bone39;
	private final ModelPart bone2;
	private final ModelPart leg6;
	private final ModelPart bone10;
	private final ModelPart bone11;
	private final ModelPart bone12;
	private final ModelPart bone49;
	private final ModelPart leg5;
	private final ModelPart bone4;
	private final ModelPart bone5;
	private final ModelPart bone6;
	private final ModelPart bone50;
	private final ModelPart leg;
	private final ModelPart bone7;
	private final ModelPart bone8;
	private final ModelPart bone9;
	private final ModelPart bone51;
	private final ModelPart leg4;
	private final ModelPart bone33;
	private final ModelPart bone34;
	private final ModelPart bone35;
	private final ModelPart bone52;
	private final ModelPart leg3;
	private final ModelPart bone36;
	private final ModelPart bone37;
	private final ModelPart bone38;
	private final ModelPart bone53;
	private final ModelPart leg2;
	private final ModelPart bone30;
	private final ModelPart bone31;
	private final ModelPart bone32;

	public ModelAsen_Sacculite_Animated(ModelPart root) {
		this.bone48 = root.getChild("bone48");
		this.bone47 = this.bone48.getChild("bone47");
		this.bone46 = this.bone47.getChild("bone46");
		this.bone45 = this.bone46.getChild("bone45");
		this.bone44 = this.bone45.getChild("bone44");
		this.bone = this.bone44.getChild("bone");
		this.head3 = this.bone.getChild("head3");
		this.head2 = this.head3.getChild("head2");
		this.bone29 = this.head2.getChild("bone29");
		this.bone13 = this.bone29.getChild("bone13");
		this.bone14 = this.bone13.getChild("bone14");
		this.bone15 = this.bone14.getChild("bone15");
		this.bone16 = this.bone15.getChild("bone16");
		this.bone25 = this.bone29.getChild("bone25");
		this.bone26 = this.bone25.getChild("bone26");
		this.bone27 = this.bone26.getChild("bone27");
		this.bone28 = this.bone27.getChild("bone28");
		this.bone17 = this.bone29.getChild("bone17");
		this.bone18 = this.bone17.getChild("bone18");
		this.bone19 = this.bone18.getChild("bone19");
		this.bone20 = this.bone19.getChild("bone20");
		this.bone21 = this.bone29.getChild("bone21");
		this.bone22 = this.bone21.getChild("bone22");
		this.bone23 = this.bone22.getChild("bone23");
		this.bone24 = this.bone23.getChild("bone24");
		this.bone41 = this.bone29.getChild("bone41");
		this.bone43 = this.bone.getChild("bone43");
		this.bone42 = this.bone.getChild("bone42");
		this.bone3 = this.bone.getChild("bone3");
		this.bone40 = this.bone3.getChild("bone40");
		this.bone39 = this.bone3.getChild("bone39");
		this.bone2 = this.bone47.getChild("bone2");
		this.leg6 = this.bone2.getChild("leg6");
		this.bone10 = this.leg6.getChild("bone10");
		this.bone11 = this.bone10.getChild("bone11");
		this.bone12 = this.bone11.getChild("bone12");
		this.bone49 = this.bone47.getChild("bone49");
		this.leg5 = this.bone49.getChild("leg5");
		this.bone4 = this.leg5.getChild("bone4");
		this.bone5 = this.bone4.getChild("bone5");
		this.bone6 = this.bone5.getChild("bone6");
		this.bone50 = this.bone47.getChild("bone50");
		this.leg = this.bone50.getChild("leg");
		this.bone7 = this.leg.getChild("bone7");
		this.bone8 = this.bone7.getChild("bone8");
		this.bone9 = this.bone8.getChild("bone9");
		this.bone51 = this.bone47.getChild("bone51");
		this.leg4 = this.bone51.getChild("leg4");
		this.bone33 = this.leg4.getChild("bone33");
		this.bone34 = this.bone33.getChild("bone34");
		this.bone35 = this.bone34.getChild("bone35");
		this.bone52 = this.bone47.getChild("bone52");
		this.leg3 = this.bone52.getChild("leg3");
		this.bone36 = this.leg3.getChild("bone36");
		this.bone37 = this.bone36.getChild("bone37");
		this.bone38 = this.bone37.getChild("bone38");
		this.bone53 = this.bone47.getChild("bone53");
		this.leg2 = this.bone53.getChild("leg2");
		this.bone30 = this.leg2.getChild("bone30");
		this.bone31 = this.bone30.getChild("bone31");
		this.bone32 = this.bone31.getChild("bone32");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone48 = partdefinition.addOrReplaceChild("bone48", CubeListBuilder.create(),
				PartPose.offset(0.0F, 15.0F, 1.75F));

		PartDefinition bone47 = bone48.addOrReplaceChild("bone47", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone46 = bone47.addOrReplaceChild("bone46", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone45 = bone46.addOrReplaceChild("bone45", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone44 = bone45.addOrReplaceChild("bone44", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone = bone44.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F,
				-3.9567F, -5.0133F, 7.0F, 7.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition head3 = bone.addOrReplaceChild("head3", CubeListBuilder.create(),
				PartPose.offset(0.0F, -1.4847F, -4.8064F));

		PartDefinition head2 = head3.addOrReplaceChild("head2", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone29 = head2.addOrReplaceChild("bone29",
				CubeListBuilder.create().texOffs(36, 37)
						.addBox(-4.0F, -4.4662F, -7.9654F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(34, 0)
						.addBox(-4.0F, -4.4662F, -5.9654F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone13 = bone29.addOrReplaceChild("bone13", CubeListBuilder.create().texOffs(52, 49)
				.addBox(-1.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(4.0749F, -2.3483F, -2.4123F));

		PartDefinition bone14 = bone13.addOrReplaceChild("bone14", CubeListBuilder.create().texOffs(56, 19)
				.addBox(-0.25F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(4.0118F, -0.0741F, -0.1172F));

		PartDefinition bone15 = bone14.addOrReplaceChild("bone15", CubeListBuilder.create().texOffs(56, 15)
				.addBox(-0.5F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(4.6771F, -0.044F, -0.2326F));

		PartDefinition bone16 = bone15.addOrReplaceChild("bone16", CubeListBuilder.create().texOffs(36, 31)
				.addBox(-2.5F, 0.0F, -2.5F, 8.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(4.2194F, -0.0352F, -0.442F));

		PartDefinition bone25 = bone29.addOrReplaceChild("bone25", CubeListBuilder.create().texOffs(54, 51)
				.addBox(-5.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-3.0749F, -2.3483F, -2.4123F));

		PartDefinition bone26 = bone25.addOrReplaceChild("bone26", CubeListBuilder.create().texOffs(56, 21)
				.addBox(-4.75F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-5.0118F, -0.0741F, -0.1172F));

		PartDefinition bone27 = bone26.addOrReplaceChild("bone27", CubeListBuilder.create().texOffs(56, 17)
				.addBox(-4.5F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-4.6771F, -0.044F, -0.2326F));

		PartDefinition bone28 = bone27.addOrReplaceChild("bone28", CubeListBuilder.create().texOffs(20, 31)
				.addBox(-5.5F, 0.0F, -2.5F, 8.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-4.2194F, -0.0352F, -0.442F));

		PartDefinition bone17 = bone29.addOrReplaceChild("bone17", CubeListBuilder.create().texOffs(54, 53).addBox(0.0F,
				-0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(3.0749F, -0.5417F, -2.965F));

		PartDefinition bone18 = bone17.addOrReplaceChild("bone18", CubeListBuilder.create().texOffs(56, 23)
				.addBox(-0.25F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(5.0118F, 0.0741F, -0.1172F));

		PartDefinition bone19 = bone18.addOrReplaceChild("bone19", CubeListBuilder.create().texOffs(56, 39)
				.addBox(-0.5F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(4.6771F, 0.044F, -0.2326F));

		PartDefinition bone20 = bone19.addOrReplaceChild("bone20", CubeListBuilder.create().texOffs(36, 31)
				.addBox(-2.5F, 0.0F, -2.5F, 8.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(4.2194F, 0.0352F, -0.442F));

		PartDefinition bone21 = bone29.addOrReplaceChild("bone21", CubeListBuilder.create().texOffs(54, 55)
				.addBox(-5.0F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-3.0749F, -0.5417F, -2.965F));

		PartDefinition bone22 = bone21.addOrReplaceChild("bone22", CubeListBuilder.create().texOffs(56, 37)
				.addBox(-4.75F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-5.0118F, 0.0741F, -0.1172F));

		PartDefinition bone23 = bone22.addOrReplaceChild("bone23", CubeListBuilder.create().texOffs(56, 41)
				.addBox(-4.5F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-4.6771F, 0.044F, -0.2326F));

		PartDefinition bone24 = bone23.addOrReplaceChild("bone24", CubeListBuilder.create().texOffs(20, 31)
				.addBox(-5.5F, 0.0F, -2.5F, 8.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-4.2194F, 0.0352F, -0.442F));

		PartDefinition bone41 = bone29.addOrReplaceChild("bone41", CubeListBuilder.create(),
				PartPose.offset(-1.0F, 1.434F, -5.3523F));

		PartDefinition cube_r1 = bone41
				.addOrReplaceChild("cube_r1",
						CubeListBuilder.create().texOffs(13, 47).addBox(-0.5F, -3.4915F, -0.8156F, 3.0F, 3.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.0436F, 0.0F, 0.0F));

		PartDefinition bone43 = bone.addOrReplaceChild("bone43", CubeListBuilder.create().texOffs(0, 30).addBox(-1.0F,
				-0.1714F, -1.0F, 5.0F, 0.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -3.8286F, -3.1418F));

		PartDefinition bone42 = bone.addOrReplaceChild("bone42", CubeListBuilder.create().texOffs(0, 17).addBox(-4.0F,
				-0.1714F, -1.0F, 5.0F, 0.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -3.8286F, -3.1418F));

		PartDefinition bone3 = bone.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(36, 15).addBox(-2.0F,
				-2.3416F, -2.1266F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 1.036F, 4.8126F));

		PartDefinition bone40 = bone3.addOrReplaceChild("bone40",
				CubeListBuilder.create().texOffs(0, 47)
						.addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(6, 53)
						.addBox(-1.0F, -1.0F, 3.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-0.5756F, -0.1894F, 4.3496F));

		PartDefinition bone39 = bone3.addOrReplaceChild("bone39", CubeListBuilder.create().texOffs(0, 47).mirror()
				.addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(6, 53)
				.mirror().addBox(-3.0F, -1.0F, 3.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offset(0.5756F, -0.1894F, 4.3496F));

		PartDefinition bone2 = bone47.addOrReplaceChild("bone2", CubeListBuilder.create(),
				PartPose.offset(2.75F, 3.0336F, -0.4763F));

		PartDefinition leg6 = bone2.addOrReplaceChild("leg6", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone10 = leg6.addOrReplaceChild("bone10", CubeListBuilder.create().texOffs(20, 43)
				.addBox(-0.1175F, -0.5173F, -0.4882F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone11 = bone10.addOrReplaceChild("bone11",
				CubeListBuilder.create().texOffs(30, 47)
						.addBox(0.0F, -2.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 5)
						.addBox(1.0F, -2.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(8.75F, 0.0F, 0.0F));

		PartDefinition bone12 = bone11.addOrReplaceChild("bone12", CubeListBuilder.create().texOffs(14, 57).addBox(
				-1.0F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 6.0F, 0.0F));

		PartDefinition bone49 = bone47.addOrReplaceChild("bone49", CubeListBuilder.create(),
				PartPose.offset(2.75F, 3.25F, 0.5F));

		PartDefinition leg5 = bone49.addOrReplaceChild("leg5", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone4 = leg5.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(20, 43).addBox(-0.1175F,
				-0.5173F, -0.4882F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone5 = bone4.addOrReplaceChild("bone5",
				CubeListBuilder.create().texOffs(30, 47)
						.addBox(0.0F, -2.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 5)
						.addBox(1.0F, -2.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(8.75F, 0.0F, 0.0F));

		PartDefinition bone6 = bone5.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(14, 57).addBox(-1.0F,
				0.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 6.0F, 0.0F));

		PartDefinition bone50 = bone47.addOrReplaceChild("bone50", CubeListBuilder.create(),
				PartPose.offset(2.75F, 3.4664F, 1.4763F));

		PartDefinition leg = bone50.addOrReplaceChild("leg", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone7 = leg.addOrReplaceChild("bone7", CubeListBuilder.create().texOffs(20, 43).addBox(-0.1175F,
				-0.5173F, -0.4881F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone8 = bone7.addOrReplaceChild("bone8",
				CubeListBuilder.create().texOffs(30, 47)
						.addBox(0.0F, -2.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 5)
						.addBox(1.0F, -2.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(8.75F, 0.0F, 0.0F));

		PartDefinition bone9 = bone8.addOrReplaceChild("bone9", CubeListBuilder.create().texOffs(14, 57).addBox(-1.0F,
				0.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 6.0F, 0.0F));

		PartDefinition bone51 = bone47.addOrReplaceChild("bone51", CubeListBuilder.create(),
				PartPose.offset(-2.75F, 3.25F, 0.5F));

		PartDefinition leg4 = bone51.addOrReplaceChild("leg4", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone33 = leg4.addOrReplaceChild("bone33", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r2 = bone33.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(20, 43).addBox(-4.5F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.3825F, -0.0173F, 0.0118F, 0.0F, 3.1416F, 0.0F));

		PartDefinition bone34 = bone33.addOrReplaceChild("bone34", CubeListBuilder.create().texOffs(30, 47).addBox(
				-1.0F, -2.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.75F, 0.0F, 0.0F));

		PartDefinition cube_r3 = bone34.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(0, 5).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 5.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.5F, -0.5F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition bone35 = bone34.addOrReplaceChild("bone35", CubeListBuilder.create(),
				PartPose.offset(-1.0F, 6.0F, 0.0F));

		PartDefinition cube_r4 = bone35
				.addOrReplaceChild("cube_r4",
						CubeListBuilder.create().texOffs(14, 57).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 4.0F, 1.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.5F, 2.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition bone52 = bone47.addOrReplaceChild("bone52", CubeListBuilder.create(),
				PartPose.offset(-2.75F, 3.0336F, -0.4763F));

		PartDefinition leg3 = bone52.addOrReplaceChild("leg3", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone36 = leg3.addOrReplaceChild("bone36", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r5 = bone36.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(20, 43).addBox(-4.5F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.3825F, -0.0173F, 0.0118F, 0.0F, 3.1416F, 0.0F));

		PartDefinition bone37 = bone36.addOrReplaceChild("bone37", CubeListBuilder.create().texOffs(30, 47).addBox(
				-1.0F, -2.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.75F, 0.0F, 0.0F));

		PartDefinition cube_r6 = bone37.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(0, 5).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 5.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.5F, -0.5F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition bone38 = bone37.addOrReplaceChild("bone38", CubeListBuilder.create(),
				PartPose.offset(-1.0F, 6.0F, 0.0F));

		PartDefinition cube_r7 = bone38
				.addOrReplaceChild("cube_r7",
						CubeListBuilder.create().texOffs(14, 57).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 4.0F, 1.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.5F, 2.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition bone53 = bone47.addOrReplaceChild("bone53", CubeListBuilder.create(),
				PartPose.offset(-2.75F, 3.4664F, 1.4763F));

		PartDefinition leg2 = bone53.addOrReplaceChild("leg2", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone30 = leg2.addOrReplaceChild("bone30", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r8 = bone30.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(20, 43).addBox(-4.5F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.3825F, -0.0173F, 0.0119F, 0.0F, 3.1416F, 0.0F));

		PartDefinition bone31 = bone30.addOrReplaceChild("bone31", CubeListBuilder.create().texOffs(30, 47).addBox(
				-1.0F, -2.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.75F, 0.0F, 0.0F));

		PartDefinition cube_r9 = bone31.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(0, 5).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 5.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.5F, -0.5F, 0.0F, 3.1416F, 0.0F, 3.1416F));

		PartDefinition bone32 = bone31.addOrReplaceChild("bone32", CubeListBuilder.create(),
				PartPose.offset(-1.0F, 6.0F, 0.0F));

		PartDefinition cube_r10 = bone32
				.addOrReplaceChild("cube_r10",
						CubeListBuilder.create().texOffs(14, 57).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 4.0F, 1.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.5F, 2.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		bone48.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}