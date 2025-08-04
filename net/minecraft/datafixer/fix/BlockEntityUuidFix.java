/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class BlockEntityUuidFix extends AbstractUuidFix {
/*    */   public BlockEntityUuidFix(Schema outputSchema) {
/* 10 */     super(outputSchema, TypeReferences.BLOCK_ENTITY);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 15 */     return fixTypeEverywhereTyped("BlockEntityUUIDFix", getInputSchema().getType(this.typeReference), typed -> {
/*    */           typed = updateTyped(typed, "minecraft:conduit", this::updateConduit);
/*    */           return updateTyped(typed, "minecraft:skull", this::updateSkull);
/*    */         });
/*    */   }
/*    */   
/*    */   private Dynamic<?> updateSkull(Dynamic<?> skullDynamic) {
/* 22 */     return skullDynamic.get("Owner").get().map(ownerDynamic -> (Dynamic)updateStringUuid(ownerDynamic, "Id", "Id").orElse(ownerDynamic))
/*    */ 
/*    */       
/* 25 */       .map(ownerDynamic -> dynamic.remove("Owner").set("SkullOwner", ownerDynamic))
/* 26 */       .result().orElse(skullDynamic);
/*    */   }
/*    */ 
/*    */   
/*    */   private Dynamic<?> updateConduit(Dynamic<?> conduitDynamic) {
/* 31 */     return updateCompoundUuid(conduitDynamic, "target_uuid", "Target").orElse(conduitDynamic);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlockEntityUuidFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */