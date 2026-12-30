package com.boundless.client.anims;

import com.boundless.client.util.RenderUtils;
import com.zigythebird.playeranimcore.bones.PlayerAnimBone;
import com.zigythebird.playeranimcore.loading.UniversalAnimLoader;
import mod.azure.azurelib.common.model.AzBone;
import mod.azure.azurelib.common.render.AzLayerRenderer;
import mod.azure.azurelib.common.render.AzRendererPipelineContext;
import mod.azure.azurelib.common.render.entity.AzEntityModelRenderer;
import mod.azure.azurelib.common.render.entity.AzEntityRendererPipeline;
import net.minecraft.entity.Entity;

import java.util.UUID;

public class BoundlessEntityModelRenderer<T extends Entity & IBoundlessAnimatable> extends AzEntityModelRenderer<T> {
    public BoundlessEntityModelRenderer(AzEntityRendererPipeline<T> entityRendererPipeline, AzLayerRenderer<UUID, T> layerRenderer) {
        super(entityRendererPipeline, layerRenderer);
    }

    @Override
    public void render(AzRendererPipelineContext<UUID, T> context, boolean isReRender) {
        if (!isReRender || context.applyAnimationOnReRender()) {
            var renderer = entityRendererPipeline.getRenderer();
            if (renderer.shouldAnimateThisFrame()) {
                BoundlessAnimManager manager = context.animatable().getBoundlessAnimManager();
                manager.handleAnimations(context.partialTick(), false);
                for (AzBone bone : context.bakedModel().getTopLevelBones())
                    animateBone(manager, bone);
            }
        }
        super.render(context, isReRender);
    }

    public void animateBone(BoundlessAnimManager manager, AzBone bone) {
        // TODO Make it so that the animation loader doesn't convert anim names to snake case
        // Then get rid of the getCorrectPlayerBoneName method call
        PlayerAnimBone palBone = manager.get3DTransform(new PlayerAnimBone(UniversalAnimLoader.getCorrectPlayerBoneName(bone.getName())));
        RenderUtils.copyPlayerBoneOntoAzBone(bone, palBone);
        for (AzBone child : bone.getChildBones())
            animateBone(manager, child);
    }
}
