package farn.frontview.transform;

import farn.frontview.EntityRendererImpl;
import farn.frontview.FrontViewHelper;
import net.lenni0451.classtransform.InjectionCallback;
import net.lenni0451.classtransform.annotations.CShadow;
import net.lenni0451.classtransform.annotations.CTarget;
import net.lenni0451.classtransform.annotations.CTransformer;
import net.lenni0451.classtransform.annotations.injection.CInject;
import net.lenni0451.classtransform.annotations.injection.COverride;
import net.minecraft.client.Minecraft;
import net.minecraft.src.*;
import org.lwjgl.opengl.GL11;

@CTransformer(EntityRenderer.class)
public class TransformEntityRenderer {

    @CShadow
    private float field_22228_r;
    @CShadow
    private float field_22227_s;
    @CShadow
    private float field_22226_t;
    @CShadow
    private float field_22225_u;
    @CShadow
    private float field_22224_v;
    @CShadow
    private float field_22223_w;
    @CShadow
    private float field_22220_z;
    @CShadow
    private float field_22230_A;

    @CShadow
    private boolean cloudFog;

    @CShadow
    private Minecraft mc;

    @COverride
    private void orientCamera(float f1) {
        EntityRendererImpl.impl.mc = this.mc;
        EntityRendererImpl.impl.field_22228_r = this.field_22228_r;
        EntityRendererImpl.impl.field_22227_s = this.field_22227_s;
        EntityRendererImpl.impl.field_22226_t = this.field_22226_t;
        EntityRendererImpl.impl.field_22220_z = this.field_22220_z;
        EntityRendererImpl.impl.field_22223_w = this.field_22220_z;
        EntityRendererImpl.impl.field_22230_A = this.field_22230_A;
        EntityRendererImpl.impl.field_22225_u = this.field_22225_u;
        EntityRendererImpl.impl.field_22224_v = this.field_22224_v;
        EntityRendererImpl.impl.cloudFog = this.cloudFog;
        EntityRendererImpl.impl.run(f1);
    }

    @CInject(method="<init>", target = @CTarget(value="INVOKE", target = "Lnet/minecraft/src/EntityRenderer;itemRenderer:Lnet/minecraft/src/ItemRenderer;"))
    public void initFrontView(Minecraft mc, InjectionCallback callback) {
        FrontViewHelper.init();
    }
}
