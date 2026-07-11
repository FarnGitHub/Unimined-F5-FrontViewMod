package farn.frontview.transform;

import farn.frontview.Helper;
import net.lenni0451.classtransform.annotations.CInline;
import net.lenni0451.classtransform.annotations.CTarget;
import net.lenni0451.classtransform.annotations.CTransformer;
import net.lenni0451.classtransform.annotations.injection.CRedirect;
import net.minecraft.client.Minecraft;
import net.minecraft.src.GameSettings;

@CTransformer(Minecraft.class)
public class TransformMinecraft {

    @CInline
    @CRedirect(
            method = "runTick",
            target = @CTarget(value="PUTFIELD", target = "Lnet/minecraft/src/GameSettings;thirdPersonView:Z")
    )
    private void frontview_checkThirdPersonChange(GameSettings gameSettings, boolean value) {
        Helper.onThirdPersonKey();
    }
}
