/*    */ package net.minecraft.predicate.entity;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public class EntitySubPredicateTypes {
/*    */   public static final MapCodec<LightningBoltPredicate> LIGHTNING = register("lightning", LightningBoltPredicate.CODEC);
/*    */   public static final MapCodec<FishingHookPredicate> FISHING_HOOK = register("fishing_hook", FishingHookPredicate.CODEC);
/*    */   public static final MapCodec<PlayerPredicate> PLAYER = register("player", PlayerPredicate.CODEC);
/*    */   public static final MapCodec<SlimePredicate> SLIME = register("slime", SlimePredicate.CODEC);
/*    */   public static final MapCodec<RaiderPredicate> RAIDER = register("raider", RaiderPredicate.CODEC);
/*    */   public static final MapCodec<SheepPredicate> SHEEP = register("sheep", SheepPredicate.CODEC);
/*    */   
/*    */   private static <T extends EntitySubPredicate> MapCodec<T> register(String id, MapCodec<T> codec) {
/* 16 */     return (MapCodec<T>)Registry.register(Registries.ENTITY_SUB_PREDICATE_TYPE, id, codec);
/*    */   }
/*    */   
/*    */   public static MapCodec<? extends EntitySubPredicate> getDefault(Registry<MapCodec<? extends EntitySubPredicate>> registry) {
/* 20 */     return (MapCodec)LIGHTNING;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntitySubPredicateTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */