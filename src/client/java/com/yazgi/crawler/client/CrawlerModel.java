package com.yazgi.crawler.client;
// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class CrawlerModel extends EntityModel<CrawlerRenderState> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("crawler-mob", "crawler"), "main");
    private final ModelPart body;
    private final ModelPart torso;
    private final ModelPart head;
    private final ModelPart left_arm;
    private final ModelPart left_forearm;
    private final ModelPart right_arm;
    private final ModelPart right_forearm;
    private final ModelPart ring2;
    private final ModelPart tail;
    private final ModelPart leg2_left;
    private final ModelPart leg2_right;
    private final ModelPart leg1_left;
    private final ModelPart leg1_right;
    private final KeyframeAnimation walkAnimation;
    private final KeyframeAnimation idleAnimation;
    private final KeyframeAnimation standAnimation;
    private final KeyframeAnimation attackAnimation;
    private final KeyframeAnimation collapseAnimation;


    public CrawlerModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.torso = this.body.getChild("torso");
        this.head = this.torso.getChild("head");
        this.left_arm = this.torso.getChild("left_arm");
        this.left_forearm = this.left_arm.getChild("left_forearm");
        this.right_arm = this.torso.getChild("right_arm");
        this.right_forearm = this.right_arm.getChild("right_forearm");
        this.ring2 = this.body.getChild("ring2");
        this.tail = this.ring2.getChild("tail");
        this.leg2_left = this.ring2.getChild("leg2_left");
        this.leg2_right = this.ring2.getChild("leg2_right");
        this.leg1_left = this.body.getChild("leg1_left");
        this.leg1_right = this.body.getChild("leg1_right");
        this.walkAnimation = CrawlerAnimation.walk.bake(root);
        this.idleAnimation = CrawlerAnimation.idle.bake(root);
        this.standAnimation = CrawlerAnimation.stand.bake(root);
        this.attackAnimation = CrawlerAnimation.attack.bake(root);
        this.collapseAnimation = CrawlerAnimation.collapse.bake(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -8.0F, -4.0F, 10.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 14).addBox(-4.0F, -3.0F, -7.0F, 8.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, -4.0F));

        PartDefinition head = torso.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 26).addBox(-3.0F, -3.0F, -6.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, -7.0F));

        PartDefinition left_arm = torso.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(36, 0).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -2.0F, -5.0F, -1.0472F, 0.0F, 0.0F));

        PartDefinition left_forearm = left_arm.addOrReplaceChild("left_forearm", CubeListBuilder.create().texOffs(36, 7).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(30, 20).addBox(1.0F, 4.0F, -3.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(30, 23).addBox(-2.0F, 4.0F, -3.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 1.0472F, 0.0F, 0.0F));

        PartDefinition right_arm = torso.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(24, 36).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -2.0F, -5.0F, -1.0472F, 0.0F, 0.0F));

        PartDefinition right_forearm = right_arm.addOrReplaceChild("right_forearm", CubeListBuilder.create().texOffs(32, 36).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(36, 20).addBox(1.0F, 4.0F, -3.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(36, 23).addBox(-2.0F, 4.0F, -3.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 1.0472F, 0.0F, 0.0F));

        PartDefinition ring2 = body.addOrReplaceChild("ring2", CubeListBuilder.create().texOffs(24, 26).addBox(-4.0F, -2.0F, 0.0F, 8.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, 4.0F));

        PartDefinition tail = ring2.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(30, 14).addBox(-3.0F, -1.0F, 0.0F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, 5.0F));

        PartDefinition leg2_left = ring2.addOrReplaceChild("leg2_left", CubeListBuilder.create().texOffs(8, 38).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 3.0F, 2.0F));

        PartDefinition leg2_right = ring2.addOrReplaceChild("leg2_right", CubeListBuilder.create().texOffs(12, 38).addBox(0.0F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 3.0F, 2.0F));

        PartDefinition leg1_left = body.addOrReplaceChild("leg1_left", CubeListBuilder.create().texOffs(0, 38).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -2.0F, 0.0F));

        PartDefinition leg1_right = body.addOrReplaceChild("leg1_right", CubeListBuilder.create().texOffs(4, 38).addBox(0.0F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -2.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(CrawlerRenderState state) {
        super.setupAnim(state);
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
        this.walkAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 3.0F, 10.0F);
        if (state.walkAnimationSpeed < 0.02F && !state.isStanding) {
            this.idleAnimation.apply((long) (state.ageInTicks * 50), 1.0F);
        }
        this.standAnimation.apply(state.standAnimationState, state.ageInTicks);
        this.attackAnimation.apply(state.attackAnimationState, state.ageInTicks);
        this.collapseAnimation.apply(state.collapseAnimationState, state.ageInTicks);
    }
}

