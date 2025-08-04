/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.Streams;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class HorseArmorFix extends ChoiceWriteReadFix {
/*    */   private final String oldNbtKey;
/*    */   private final boolean removeOldArmor;
/*    */   
/*    */   public HorseArmorFix(Schema outputSchema, String entityId, String oldNbtKey, boolean removeOldArmor) {
/* 14 */     super(outputSchema, true, "Horse armor fix for " + entityId, TypeReferences.ENTITY, entityId);
/* 15 */     this.oldNbtKey = oldNbtKey;
/* 16 */     this.removeOldArmor = removeOldArmor;
/*    */   }
/*    */ 
/*    */   
/*    */   protected <T> Dynamic<T> transform(Dynamic<T> data) {
/* 21 */     Optional<? extends Dynamic<?>> optional = data.get(this.oldNbtKey).result();
/* 22 */     if (optional.isPresent()) {
/* 23 */       Dynamic<?> dynamic = optional.get();
/* 24 */       dynamic2 = data.remove(this.oldNbtKey);
/* 25 */       if (this.removeOldArmor) {
/* 26 */         dynamic2 = dynamic2.update("ArmorItems", armorItemsDynamic -> armorItemsDynamic.createList(Streams.mapWithIndex(armorItemsDynamic.asStream(), ())));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 32 */         dynamic2 = dynamic2.update("ArmorDropChances", armorDropChancesDynamic -> armorDropChancesDynamic.createList(Streams.mapWithIndex(armorDropChancesDynamic.asStream(), ())));
/*    */       } 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 42 */       dynamic2 = dynamic2.set("body_armor_item", dynamic);
/* 43 */       return dynamic2.set("body_armor_drop_chance", data.createFloat(2.0F));
/*    */     } 
/* 45 */     return data;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\HorseArmorFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */