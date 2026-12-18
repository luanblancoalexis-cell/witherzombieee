package com.example.witherzombie;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

/**
 * Wither Zombie: hereda TODO del Zombie vanilla (IA, brazos levantados, romper puertas,
 * refuerzos, recoger objetos, sonidos...) y solo cambia dos cosas:
 *  - no se quema con el sol
 *  - al golpear aplica el efecto Wither
 */
public class WitherZombie extends Zombie {

    public WitherZombie(EntityType<? extends WitherZombie> type, Level level) {
        super(type, level);
    }

    /** false = no se quema bajo el sol (igual que el Husk). */
    @Override
    protected boolean isSunSensitive() {
        return false;
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity living) {
            // Wither durante 10 segundos (200 ticks), como el Wither Skeleton
            living.addEffect(new MobEffectInstance(MobEffects.WITHER, 200), this);
        }
        return hit;
    }
}
