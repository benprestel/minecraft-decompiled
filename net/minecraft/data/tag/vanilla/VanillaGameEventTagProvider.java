/*    */ package net.minecraft.data.tag.vanilla;
/*    */ 
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import java.util.List;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.tag.SimpleTagProvider;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.GameEventTags;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ import net.minecraft.world.event.Vibrations;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class VanillaGameEventTagProvider
/*    */   extends SimpleTagProvider<GameEvent>
/*    */ {
/*    */   @VisibleForTesting
/*    */   static final List<RegistryKey<GameEvent>> BASIC_GAME_EVENTS = List.of((RegistryKey<GameEvent>[])new RegistryKey[] { 
/*    */         GameEvent.BLOCK_ATTACH.registryKey(), GameEvent.BLOCK_CHANGE.registryKey(), GameEvent.BLOCK_CLOSE.registryKey(), GameEvent.BLOCK_DESTROY.registryKey(), GameEvent.BLOCK_DETACH.registryKey(), GameEvent.BLOCK_OPEN.registryKey(), GameEvent.BLOCK_PLACE.registryKey(), GameEvent.BLOCK_ACTIVATE.registryKey(), GameEvent.BLOCK_DEACTIVATE.registryKey(), GameEvent.CONTAINER_CLOSE.registryKey(), 
/*    */         GameEvent.CONTAINER_OPEN.registryKey(), GameEvent.DRINK.registryKey(), GameEvent.EAT.registryKey(), GameEvent.ELYTRA_GLIDE.registryKey(), GameEvent.ENTITY_DAMAGE.registryKey(), GameEvent.ENTITY_DIE.registryKey(), GameEvent.ENTITY_DISMOUNT.registryKey(), GameEvent.ENTITY_INTERACT.registryKey(), GameEvent.ENTITY_MOUNT.registryKey(), GameEvent.ENTITY_PLACE.registryKey(), 
/*    */         GameEvent.ENTITY_ACTION.registryKey(), GameEvent.EQUIP.registryKey(), GameEvent.EXPLODE.registryKey(), GameEvent.FLUID_PICKUP.registryKey(), GameEvent.FLUID_PLACE.registryKey(), GameEvent.HIT_GROUND.registryKey(), GameEvent.INSTRUMENT_PLAY.registryKey(), GameEvent.ITEM_INTERACT_FINISH.registryKey(), GameEvent.LIGHTNING_STRIKE.registryKey(), GameEvent.NOTE_BLOCK_PLAY.registryKey(), 
/*    */         GameEvent.PRIME_FUSE.registryKey(), GameEvent.PROJECTILE_LAND.registryKey(), GameEvent.PROJECTILE_SHOOT.registryKey(), GameEvent.SHEAR.registryKey(), GameEvent.SPLASH.registryKey(), GameEvent.STEP.registryKey(), GameEvent.SWIM.registryKey(), GameEvent.TELEPORT.registryKey(), GameEvent.UNEQUIP.registryKey() });
/*    */   
/*    */   public VanillaGameEventTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 60 */     super(output, RegistryKeys.GAME_EVENT, registriesFuture);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/* 65 */     builder(GameEventTags.VIBRATIONS).add(BASIC_GAME_EVENTS).add(Vibrations.RESONATIONS).add(GameEvent.FLAP.registryKey());
/* 66 */     builder(GameEventTags.SHRIEKER_CAN_LISTEN).add(GameEvent.SCULK_SENSOR_TENDRILS_CLICKING.registryKey());
/* 67 */     builder(GameEventTags.WARDEN_CAN_LISTEN).add(BASIC_GAME_EVENTS).add(Vibrations.RESONATIONS).add(GameEvent.SHRIEK.registryKey()).addTag(GameEventTags.SHRIEKER_CAN_LISTEN);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 73 */     builder(GameEventTags.IGNORE_VIBRATIONS_SNEAKING).add((Object[])new RegistryKey[] { GameEvent.HIT_GROUND
/* 74 */           .registryKey(), GameEvent.PROJECTILE_SHOOT
/* 75 */           .registryKey(), GameEvent.STEP
/* 76 */           .registryKey(), GameEvent.SWIM
/* 77 */           .registryKey(), GameEvent.ITEM_INTERACT_START
/* 78 */           .registryKey(), GameEvent.ITEM_INTERACT_FINISH
/* 79 */           .registryKey() });
/*    */     
/* 81 */     builder(GameEventTags.ALLAY_CAN_LISTEN).add(GameEvent.NOTE_BLOCK_PLAY.registryKey());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaGameEventTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */