package farn.frontview.transform;

import farn.frontview.Helper;
import net.lenni0451.classtransform.InjectionCallback;
import net.lenni0451.classtransform.annotations.CInline;
import net.lenni0451.classtransform.annotations.CTarget;
import net.lenni0451.classtransform.annotations.CTransformer;
import net.lenni0451.classtransform.annotations.injection.CInject;
import net.lenni0451.classtransform.annotations.injection.CRedirect;
import net.minecraft.src.*;

@CTransformer(EntityRenderer.class)
public class TransformEntityRenderer {

    @CInline
    @CRedirect(method = "orientCamera", target = @CTarget(value = "GETFIELD", target = "Lnet/minecraft/src/EntityLiving;rotationYaw:F", ordinal = 1))
    public float rayCastValueFix(EntityLiving living) {
        return Helper.getYaw(living.rotationYaw);
    }

    @CInline
    @CInject(method = "orientCamera", target = @CTarget(value = "GETFIELD", target = "Lnet/minecraft/src/EntityLiving;rotationYaw:F", ordinal = 1))
    public void glRotateCameraFix(float tickDelta, InjectionCallback ci) {
        Helper.flip180();
    }

    @CInline
    @CRedirect(method = "orientCamera", target = @CTarget(value = "INVOKE", target = "Lnet/minecraft/src/World;rayTraceBlocks(Lnet/minecraft/src/Vec3D;Lnet/minecraft/src/Vec3D;)Lnet/minecraft/src/MovingObjectPosition;"))
    private MovingObjectPosition  frontview_weirdYUpsideDownRayCastFix(World world, Vec3D start, Vec3D end)
    {
        return Helper.weirdYUpsideDownRayCastFix(world, start, end);
    }


}
