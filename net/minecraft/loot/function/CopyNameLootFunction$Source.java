/*    */ package net.minecraft.loot.function;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.context.ContextParameter;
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
/*    */ public enum Source
/*    */   implements StringIdentifiable
/*    */ {
/*    */   THIS("this", LootContextParameters.THIS_ENTITY),
/*    */   ATTACKING_ENTITY("attacking_entity", LootContextParameters.ATTACKING_ENTITY),
/*    */   LAST_DAMAGE_PLAYER("last_damage_player", LootContextParameters.LAST_DAMAGE_PLAYER),
/*    */   BLOCK_ENTITY("block_entity", LootContextParameters.BLOCK_ENTITY);
/*    */   public static final Codec<Source> CODEC;
/*    */   private final String name;
/*    */   final ContextParameter<?> parameter;
/*    */   
/*    */   Source(String name, ContextParameter<?> parameter) {
/* 64 */     this.name = name;
/* 65 */     this.parameter = parameter;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 70 */     return this.name;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<Source>)StringIdentifiable.createCodec(Source::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\CopyNameLootFunction$Source.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */