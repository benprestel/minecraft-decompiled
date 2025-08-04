/*    */ package net.minecraft.loot.context;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import java.util.Map;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ import net.minecraft.util.context.ContextParameterMap;
/*    */ import net.minecraft.util.context.ContextType;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ public class Builder
/*    */ {
/*    */   private final ServerWorld world;
/*    */   private final ContextParameterMap.Builder parameters;
/*    */   private final Map<Identifier, LootWorldContext.DynamicDrop> dynamicDrops;
/*    */   private float luck;
/*    */   
/*    */   public Builder(ServerWorld world) {
/* 53 */     this.parameters = new ContextParameterMap.Builder(); this.dynamicDrops = Maps.newHashMap(); this.world = world;
/*    */   }
/*    */   
/*    */   public ServerWorld getWorld() {
/* 57 */     return this.world;
/*    */   }
/*    */   
/*    */   public <T> Builder add(ContextParameter<T> parameter, T value) {
/* 61 */     this.parameters.add(parameter, value);
/* 62 */     return this;
/*    */   }
/*    */   
/*    */   public <T> Builder addOptional(ContextParameter<T> parameter, @Nullable T value) {
/* 66 */     this.parameters.addNullable(parameter, value);
/* 67 */     return this;
/*    */   }
/*    */   
/*    */   public <T> T get(ContextParameter<T> parameter) {
/* 71 */     return (T)this.parameters.getOrThrow(parameter);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public <T> T getOptional(ContextParameter<T> parameter) {
/* 76 */     return (T)this.parameters.getNullable(parameter);
/*    */   }
/*    */   
/*    */   public Builder addDynamicDrop(Identifier id, LootWorldContext.DynamicDrop dynamicDrop) {
/* 80 */     LootWorldContext.DynamicDrop dynamicDrop2 = this.dynamicDrops.put(id, dynamicDrop);
/* 81 */     if (dynamicDrop2 != null) {
/* 82 */       throw new IllegalStateException("Duplicated dynamic drop '" + String.valueOf(this.dynamicDrops) + "'");
/*    */     }
/* 84 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Builder luck(float luck) {
/* 89 */     this.luck = luck;
/* 90 */     return this;
/*    */   }
/*    */   
/*    */   public LootWorldContext build(ContextType contextType) {
/* 94 */     ContextParameterMap contextParameterMap = this.parameters.build(contextType);
/* 95 */     return new LootWorldContext(this.world, contextParameterMap, this.dynamicDrops, this.luck);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\context\LootWorldContext$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */