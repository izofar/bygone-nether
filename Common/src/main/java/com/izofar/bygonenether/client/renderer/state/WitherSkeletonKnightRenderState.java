package com.izofar.bygonenether.client.renderer.state;

import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.world.InteractionHand;

public class WitherSkeletonKnightRenderState extends SkeletonRenderState {
    public boolean isDisarmored;
    public boolean isUsingShield;
    public InteractionHand shieldHand = InteractionHand.OFF_HAND;
}
