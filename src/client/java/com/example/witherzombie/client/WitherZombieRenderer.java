package com.example.witherzombie.client;

import com.example.witherzombie.WitherZombieMod;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Zombie;

/** Reutiliza el renderer del zombie (mismo modelo, mismos brazos levantados, misma armadura). Solo cambia la textura. */
public class WitherZombieRenderer extends ZombieRenderer {
    private static final ResourceLocation TEXTURE =
            WitherZombieMod.id("textures/entity/wither_zombie.png");

    public WitherZombieRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(Zombie zombie) {
        return TEXTURE;
    }
}
