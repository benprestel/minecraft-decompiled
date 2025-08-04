/*    */ package net.minecraft.loot.provider.nbt;
/*    */ 
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.predicate.NbtPredicate;
/*    */ import net.minecraft.util.context.ContextParameter;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements ContextLootNbtProvider.Target
/*    */ {
/*    */   null(LootContext.EntityTarget entityTarget) {}
/*    */   
/*    */   @Nullable
/*    */   public NbtElement getNbt(LootContext context) {
/* 55 */     Entity entity = (Entity)context.get(this.field_27917.getParameter());
/* 56 */     return (entity != null) ? (NbtElement)NbtPredicate.entityToNbt(entity) : null;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 61 */     return this.field_27917.name();
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getRequiredParameters() {
/* 66 */     return Set.of(this.field_27917.getParameter());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\nbt\ContextLootNbtProvider$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */