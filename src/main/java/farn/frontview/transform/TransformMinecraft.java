package farn.frontview.transform;

import farn.frontview.FrontViewHelper;
import net.lenni0451.classtransform.InjectionCallback;
import net.lenni0451.classtransform.annotations.CShadow;
import net.lenni0451.classtransform.annotations.CTarget;
import net.lenni0451.classtransform.annotations.CTransformer;
import net.lenni0451.classtransform.annotations.injection.CInject;
import net.minecraft.client.Minecraft;
import net.minecraft.src.GameSettings;

@CTransformer(Minecraft.class)
public class TransformMinecraft {

    @CShadow
    public GameSettings gameSettings;

    @CInject(
            method = "runTick",
            target = @CTarget(value="FIELD", target = "Lnet/minecraft/src/GameSettings;thirdPersonView:Z", ordinal = 1)
    )
    private void redirectField(InjectionCallback icb) {
        FrontViewHelper.thirdPersonView++;
        if (FrontViewHelper.thirdPersonView > 2)
            FrontViewHelper.thirdPersonView = 0;
        gameSettings.thirdPersonView = FrontViewHelper.thirdPersonView != 0;
    }
}
