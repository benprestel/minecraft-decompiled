/*    */ package net.minecraft.advancement.criterion;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Collection;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.ItemEntity;
/*    */ import net.minecraft.entity.projectile.FishingBobberEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicate;
/*    */ import net.minecraft.predicate.entity.LootContextPredicateValidator;
/*    */ import net.minecraft.predicate.item.ItemPredicate;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class FishingRodHookedCriterion extends AbstractCriterion<FishingRodHookedCriterion.Conditions> {
/*    */   public Codec<Conditions> getConditionsCodec() {
/* 23 */     return Conditions.CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public void trigger(ServerPlayerEntity player, ItemStack rod, FishingBobberEntity bobber, Collection<ItemStack> fishingLoots) {
/* 28 */     LootContext lootContext = EntityPredicate.createAdvancementEntityLootContext(player, (bobber.getHookedEntity() != null) ? bobber.getHookedEntity() : (Entity)bobber);
/*    */     
/* 30 */     trigger(player, conditions -> conditions.matches(itemStack, lootContext, collection));
/*    */   }
/*    */   
/*    */   public static final class Conditions extends Record implements AbstractCriterion.Conditions { private final Optional<LootContextPredicate> player;
/*    */     private final Optional<ItemPredicate> rod;
/*    */     
/*    */     static {
/* 37 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("player").forGetter(Conditions::player), (App)ItemPredicate.CODEC.optionalFieldOf("rod").forGetter(Conditions::rod), (App)EntityPredicate.LOOT_CONTEXT_PREDICATE_CODEC.optionalFieldOf("entity").forGetter(Conditions::entity), (App)ItemPredicate.CODEC.optionalFieldOf("item").forGetter(Conditions::item)).apply((Applicative)instance, Conditions::new));
/*    */     }
/*    */ 
/*    */     
/*    */     private final Optional<LootContextPredicate> entity;
/*    */     
/*    */     private final Optional<ItemPredicate> item;
/*    */     
/*    */     public static final Codec<Conditions> CODEC;
/*    */ 
/*    */     
/*    */     public static AdvancementCriterion<Conditions> create(Optional<ItemPredicate> rod, Optional<EntityPredicate> hookedEntity, Optional<ItemPredicate> caughtItem) {
/* 49 */       return Criteria.FISHING_ROD_HOOKED.create(new Conditions(Optional.empty(), rod, EntityPredicate.contextPredicateFromEntityPredicate(hookedEntity), caughtItem));
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean matches(ItemStack rodStack, LootContext hookedEntity, Collection<ItemStack> fishingLoots) {
/* 54 */       if (this.rod.isPresent() && !((ItemPredicate)this.rod.get()).test(rodStack))
/* 55 */         return false; 
/* 56 */       if (this.entity.isPresent() && !((LootContextPredicate)this.entity.get()).test(hookedEntity)) {
/* 57 */         return false;
/*    */       }
/* 59 */       if (this.item.isPresent()) {
/* 60 */         boolean bl = false;
/* 61 */         Entity entity = (Entity)hookedEntity.get(LootContextParameters.THIS_ENTITY);
/* 62 */         if (entity instanceof ItemEntity) { ItemEntity itemEntity = (ItemEntity)entity; if (((ItemPredicate)this.item.get()).test(itemEntity.getStack())) {
/* 63 */             bl = true;
/*    */           } }
/*    */         
/* 66 */         for (ItemStack itemStack : fishingLoots) {
/* 67 */           if (((ItemPredicate)this.item.get()).test(itemStack)) {
/* 68 */             bl = true;
/*    */             
/*    */             break;
/*    */           } 
/*    */         } 
/* 73 */         if (!bl) {
/* 74 */           return false;
/*    */         }
/*    */       } 
/*    */       
/* 78 */       return true;
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public void validate(LootContextPredicateValidator validator) {
/* 84 */       super.validate(validator);
/* 85 */       validator.validateEntityPredicate(this.entity, "entity");
/*    */     }
/*    */     
/*    */     public Conditions(Optional<LootContextPredicate> playerPredicate, Optional<ItemPredicate> rod, Optional<LootContextPredicate> hookedEntity, Optional<ItemPredicate> caughtItem) {
/*    */       this.player = playerPredicate;
/*    */       this.rod = rod;
/*    */       this.entity = hookedEntity;
/*    */       this.item = caughtItem;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/criterion/FishingRodHookedCriterion$Conditions;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/FishingRodHookedCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/criterion/FishingRodHookedCriterion$Conditions;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/advancement/criterion/FishingRodHookedCriterion$Conditions;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/criterion/FishingRodHookedCriterion$Conditions;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/advancement/criterion/FishingRodHookedCriterion$Conditions;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> player() {
/*    */       return this.player;
/*    */     }
/*    */     
/*    */     public Optional<ItemPredicate> rod() {
/*    */       return this.rod;
/*    */     }
/*    */     
/*    */     public Optional<LootContextPredicate> entity() {
/*    */       return this.entity;
/*    */     }
/*    */     
/*    */     public Optional<ItemPredicate> item() {
/*    */       return this.item;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\criterion\FishingRodHookedCriterion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */