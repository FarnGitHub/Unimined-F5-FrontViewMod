package farn.frontview.transform;

import farn.frontview.Helper;
import net.lenni0451.classtransform.InjectionCallback;
import net.lenni0451.classtransform.annotations.CInline;
import net.lenni0451.classtransform.annotations.CShadow;
import net.lenni0451.classtransform.annotations.CTarget;
import net.lenni0451.classtransform.annotations.CTransformer;
import net.lenni0451.classtransform.annotations.injection.CInject;
import net.minecraft.src.RenderManager;

@CTransformer(RenderManager.class)
public class TransformRenderManager {
    @CShadow
    public float playerViewY;
    @CShadow
    public float playerViewX;

    @CInline
    @CInject(method = "cacheActiveRenderInfo", target = @CTarget("TAILS"))
    private void frontview_adjustAngles(InjectionCallback ci) {
        if (Helper.getMC().gameSettings != null && Helper.isFrontViewEnabled()) {
            this.playerViewY = Helper.getYaw(this.playerViewY);
            this.playerViewX = Helper.oppositeOf(this.playerViewX);
        }
    }

}
