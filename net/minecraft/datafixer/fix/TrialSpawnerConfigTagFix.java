/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class TrialSpawnerConfigTagFix extends ChoiceWriteReadFix {
/*    */   public TrialSpawnerConfigTagFix(Schema outputSchema) {
/* 13 */     super(outputSchema, true, "Trial Spawner config tag fixer", TypeReferences.BLOCK_ENTITY, "minecraft:trial_spawner");
/*    */   }
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> fix(Dynamic<T> data) {
/* 18 */     List<String> list = List.of("spawn_range", "total_mobs", "simultaneous_mobs", "total_mobs_added_per_player", "simultaneous_mobs_added_per_player", "ticks_between_spawn", "spawn_potentials", "loot_tables_to_eject", "items_to_drop_when_ominous");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 28 */     Map<Dynamic<T>, Dynamic<T>> map = new HashMap<>(list.size());
/*    */     
/* 30 */     for (String string : list) {
/* 31 */       Optional<Dynamic<T>> optional = data.get(string).get().result();
/* 32 */       if (optional.isPresent()) {
/* 33 */         map.put(data.createString(string), optional.get());
/* 34 */         data = data.remove(string);
/*    */       } 
/*    */     } 
/*    */     
/* 38 */     return map.isEmpty() ? data : data.set("normal_config", data.createMap(map));
/*    */   }
/*    */ 
/*    */   
/*    */   protected <T> Dynamic<T> transform(Dynamic<T> data) {
/* 43 */     return fix(data);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\TrialSpawnerConfigTagFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */