/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum Source
/*     */   implements StringIdentifiable
/*     */ {
/*     */   BLOCK_ENTITY("block_entity");
/*     */   public static final Codec<Source> CODEC;
/*     */   private final String id;
/*     */   
/*     */   Source(String id) {
/* 120 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ComponentMap getComponents(LootContext context) {
/* 127 */     switch (ordinal()) { default: throw new MatchException(null, null);case 0: break; }  BlockEntity blockEntity = (BlockEntity)context.get(LootContextParameters.BLOCK_ENTITY); return (blockEntity != null) ? blockEntity.createComponentMap() : ComponentMap.EMPTY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<ContextParameter<?>> getRequiredParameters() {
/* 136 */     switch (ordinal()) { default: throw new MatchException(null, null);case 0: break; }  return Set.of(LootContextParameters.BLOCK_ENTITY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String asString() {
/* 144 */     return this.id;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = StringIdentifiable.createBasicCodec(Source::values);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\CopyComponentsLootFunction$Source.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */