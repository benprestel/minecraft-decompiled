/*    */ package net.minecraft.entity.attribute;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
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
/*    */   private final ImmutableMap.Builder<RegistryEntry<EntityAttribute>, EntityAttributeInstance> instances = ImmutableMap.builder();
/*    */   private boolean unmodifiable;
/*    */   
/*    */   private EntityAttributeInstance checkedAdd(RegistryEntry<EntityAttribute> attribute) {
/* 73 */     EntityAttributeInstance entityAttributeInstance = new EntityAttributeInstance(attribute, attributex -> {
/*    */           if (this.unmodifiable) {
/*    */             throw new UnsupportedOperationException("Tried to change value for default attribute instance: " + registryEntry.getIdAsString());
/*    */           }
/*    */         });
/* 78 */     this.instances.put(attribute, entityAttributeInstance);
/* 79 */     return entityAttributeInstance;
/*    */   }
/*    */   
/*    */   public Builder add(RegistryEntry<EntityAttribute> attribute) {
/* 83 */     checkedAdd(attribute);
/* 84 */     return this;
/*    */   }
/*    */   
/*    */   public Builder add(RegistryEntry<EntityAttribute> attribute, double baseValue) {
/* 88 */     EntityAttributeInstance entityAttributeInstance = checkedAdd(attribute);
/* 89 */     entityAttributeInstance.setBaseValue(baseValue);
/* 90 */     return this;
/*    */   }
/*    */   
/*    */   public DefaultAttributeContainer build() {
/* 94 */     this.unmodifiable = true;
/* 95 */     return new DefaultAttributeContainer((Map<RegistryEntry<EntityAttribute>, EntityAttributeInstance>)this.instances.buildKeepingLast());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\attribute\DefaultAttributeContainer$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */