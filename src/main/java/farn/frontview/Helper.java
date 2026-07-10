package farn.frontview;

import net.minecraft.client.Minecraft;
import net.minecraft.src.*;
import org.lwjgl.opengl.GL11;

import java.lang.reflect.Field;

public class Helper {
    public static boolean frontView = false;
    private static Minecraft mc;

    public static void onThirdPersonKey() {
        if (getMC().gameSettings.thirdPersonView) {
            if (Helper.frontView) {
                frontView = false;
                getMC().gameSettings.thirdPersonView = false;
            } else {
                frontView = true;
            }
        } else {
            frontView = false;
            getMC().gameSettings.thirdPersonView = true;
        }
    }

    public static float getYaw(float ogYaw) {
        if (Helper.isFrontViewEnabled()) {
            return ogYaw + 180F;
        }

        return ogYaw;
    }

    public static float oppositeOf(float fl) {
        return -fl;
    }

    public static void flip180() {
        if (Helper.isFrontViewEnabled()) {
            GL11.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
        }
    }

    public static MovingObjectPosition  weirdYUpsideDownRayCastFix(World world, Vec3D start, Vec3D end)
    {
        return world.rayTraceBlocks(start, Helper.isFrontViewEnabled() ? Helper.flipYAroundArbitraryY(end, Helper.getMC().renderViewEntity.posY) : end);
    }

    public static Vec3D flipYAroundArbitraryY(Vec3D vec, double arbitraryY)
    {
        double reflectedY = arbitraryY + (arbitraryY - vec.yCoord);
        return Vec3D.createVector(vec.xCoord, reflectedY, vec.zCoord);
    }

    public static boolean isFrontViewEnabled() {
        return getMC().gameSettings.thirdPersonView && Helper.frontView;
    }

    public static Minecraft getMC() {
        if(mc == null) {
            try {
                ThreadGroup e = Thread.currentThread().getThreadGroup();
                int count = e.activeCount();
                Thread[] threads = new Thread[count];
                e.enumerate(threads);

                for(int i = 0; i < threads.length; ++i) {
                    if(threads[i].getName().equals("Minecraft main thread")) {
                        mc = (Minecraft) getField(Thread.class, threads[i], "target");
                        break;
                    }
                }
            } catch (SecurityException securityException4) {
                throw new RuntimeException(securityException4);
            }
        }

        return mc;
    }

    private static Object getField(Class<?> instanceclass, Object instance, String field) {
        try {
            Field e = instanceclass.getDeclaredField(field);
            e.setAccessible(true);
            return e.get(instance);
        } catch (Exception illegalAccessException4) {
            return null;
        }
    }

}
