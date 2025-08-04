package net.minecraft.server.network;

import net.minecraft.entity.Entity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;

@FunctionalInterface
interface Interaction {
  ActionResult run(ServerPlayerEntity paramServerPlayerEntity, Entity paramEntity, Hand paramHand);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerPlayNetworkHandler$Interaction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */