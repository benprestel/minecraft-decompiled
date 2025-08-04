/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class RemoveGolemGossipFix extends ChoiceFix {
/*    */   public RemoveGolemGossipFix(Schema schema, boolean bl) {
/* 11 */     super(schema, bl, "Remove Golem Gossip Fix", TypeReferences.ENTITY, "minecraft:villager");
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 16 */     return inputTyped.update(DSL.remainderFinder(), RemoveGolemGossipFix::updateGossipsList);
/*    */   }
/*    */   
/*    */   private static Dynamic<?> updateGossipsList(Dynamic<?> villagerData) {
/* 20 */     return villagerData.update("Gossips", gossipsDynamic -> dynamic.createList(gossipsDynamic.asStream().filter(())));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RemoveGolemGossipFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */