package com.izofar.bygonenether.client.renderer.state;

import net.minecraft.client.renderer.entity.state.PiglinRenderState;
import net.minecraft.world.InteractionHand;

public class PiglinHunterRenderState extends PiglinRenderState {
    public boolean isUsingShield;
    public InteractionHand shieldHand = InteractionHand.OFF_HAND;
}
