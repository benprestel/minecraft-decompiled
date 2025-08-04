/*     */ package net.minecraft.loot.context;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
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
/*     */ public enum EntityTarget
/*     */   implements StringIdentifiable
/*     */ {
/*     */   THIS("this", LootContextParameters.THIS_ENTITY),
/*     */   ATTACKER("attacker", LootContextParameters.ATTACKING_ENTITY),
/*     */   DIRECT_ATTACKER("direct_attacker", LootContextParameters.DIRECT_ATTACKING_ENTITY),
/*     */   ATTACKING_PLAYER("attacking_player", (ContextParameter)LootContextParameters.LAST_DAMAGE_PLAYER);
/*     */   public static final StringIdentifiable.EnumCodec<EntityTarget> CODEC;
/*     */   private final String type;
/*     */   private final ContextParameter<? extends Entity> parameter;
/*     */   
/*     */   EntityTarget(String type, ContextParameter<? extends Entity> parameter) {
/* 136 */     this.type = type;
/* 137 */     this.parameter = parameter;
/*     */   }
/*     */   
/*     */   public ContextParameter<? extends Entity> getParameter() {
/* 141 */     return this.parameter;
/*     */   }
/*     */   
/*     */   public static EntityTarget fromString(String type) {
/* 145 */     EntityTarget entityTarget = (EntityTarget)CODEC.byId(type);
/* 146 */     if (entityTarget != null) {
/* 147 */       return entityTarget;
/*     */     }
/* 149 */     throw new IllegalArgumentException("Invalid entity target " + type);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String asString() {
/* 155 */     return this.type;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = StringIdentifiable.createCodec(EntityTarget::values);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\context\LootContext$EntityTarget.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */