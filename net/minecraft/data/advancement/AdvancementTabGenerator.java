/*    */ package net.minecraft.data.advancement;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.advancement.Advancement;
/*    */ import net.minecraft.advancement.AdvancementEntry;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface AdvancementTabGenerator
/*    */ {
/*    */   void accept(RegistryWrapper.WrapperLookup paramWrapperLookup, Consumer<AdvancementEntry> paramConsumer);
/*    */   
/*    */   static AdvancementEntry reference(String id) {
/* 19 */     return Advancement.Builder.create().build(Identifier.of(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\advancement\AdvancementTabGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */