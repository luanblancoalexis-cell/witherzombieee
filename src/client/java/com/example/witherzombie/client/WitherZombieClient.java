package com.example.witherzombie.client;

import com.example.witherzombie.WitherZombieMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class WitherZombieClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(WitherZombieMod.WITHER_ZOMBIE, WitherZombieRenderer::new);
    }
}
