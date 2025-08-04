/*    */ package net.minecraft.entity.attribute;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class DefaultAttributeContainer {
/*    */   private final Map<RegistryEntry<EntityAttribute>, EntityAttributeInstance> instances;
/*    */   
/*    */   DefaultAttributeContainer(Map<RegistryEntry<EntityAttribute>, EntityAttributeInstance> instances) {
/* 14 */     this.instances = instances;
/*    */   }
/*    */   
/*    */   private EntityAttributeInstance require(RegistryEntry<EntityAttribute> attribute) {
/* 18 */     EntityAttributeInstance entityAttributeInstance = this.instances.get(attribute);
/* 19 */     if (entityAttributeInstance == null) {
/* 20 */       throw new IllegalArgumentException("Can't find attribute " + attribute.getIdAsString());
/*    */     }
/* 22 */     return entityAttributeInstance;
/*    */   }
/*    */ 
/*    */   
/*    */   public double getValue(RegistryEntry<EntityAttribute> attribute) {
/* 27 */     return require(attribute).getValue();
/*    */   }
/*    */   
/*    */   public double getBaseValue(RegistryEntry<EntityAttribute> attribute) {
/* 31 */     return require(attribute).getBaseValue();
/*    */   }
/*    */   
/*    */   public double getModifierValue(RegistryEntry<EntityAttribute> attribute, Identifier id) {
/* 35 */     EntityAttributeModifier entityAttributeModifier = require(attribute).getModifier(id);
/* 36 */     if (entityAttributeModifier == null) {
/* 37 */       throw new IllegalArgumentException("Can't find modifier " + String.valueOf(id) + " on attribute " + attribute.getIdAsString());
/*    */     }
/* 39 */     return entityAttributeModifier.value();
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public EntityAttributeInstance createOverride(Consumer<EntityAttributeInstance> updateCallback, RegistryEntry<EntityAttribute> attribute) {
/* 45 */     EntityAttributeInstance entityAttributeInstance = this.instances.get(attribute);
/* 46 */     if (entityAttributeInstance == null) {
/* 47 */       return null;
/*    */     }
/* 49 */     EntityAttributeInstance entityAttributeInstance2 = new EntityAttributeInstance(attribute, updateCallback);
/* 50 */     entityAttributeInstance2.setFrom(entityAttributeInstance);
/* 51 */     return entityAttributeInstance2;
/*    */   }
/*    */ 
/*    */   
/*    */   public static Builder builder() {
/* 56 */     return new Builder();
/*    */   }
/*    */   
/*    */   public boolean has(RegistryEntry<EntityAttribute> attribute) {
/* 60 */     return this.instances.containsKey(attribute);
/*    */   }
/*    */   
/*    */   public boolean hasModifier(RegistryEntry<EntityAttribute> attribute, Identifier id) {
/* 64 */     EntityAttributeInstance entityAttributeInstance = this.instances.get(attribute);
/* 65 */     return (entityAttributeInstance != null && entityAttributeInstance.getModifier(id) != null);
/*    */   }
/*    */   
/*    */   public static class Builder {
/*    */     private final ImmutableMap.Builder<RegistryEntry<EntityAttribute>, EntityAttributeInstance> instances = ImmutableMap.builder();
/*    */     private boolean unmodifiable;
/*    */     
/*    */     private EntityAttributeInstance checkedAdd(RegistryEntry<EntityAttribute> attribute) {
/* 73 */       EntityAttributeInstance entityAttributeInstance = new EntityAttributeInstance(attribute, attributex -> {
/*    */             if (this.unmodifiable) {
/*    */               throw new UnsupportedOperationException("Tried to change value for default attribute instance: " + registryEntry.getIdAsString());
/*    */             }
/*    */           });
/* 78 */       this.instances.put(attribute, entityAttributeInstance);
/* 79 */       return entityAttributeInstance;
/*    */     }
/*    */     
/*    */     public Builder add(RegistryEntry<EntityAttribute> attribute) {
/* 83 */       checkedAdd(attribute);
/* 84 */       return this;
/*    */     }
/*    */     
/*    */     public Builder add(RegistryEntry<EntityAttribute> attribute, double baseValue) {
/* 88 */       EntityAttributeInstance entityAttributeInstance = checkedAdd(attribute);
/* 89 */       entityAttributeInstance.setBaseValue(baseValue);
/* 90 */       return this;
/*    */     }
/*    */     
/*    */     public DefaultAttributeContainer build() {
/* 94 */       this.unmodifiable = true;
/* 95 */       return new DefaultAttributeContainer((Map<RegistryEntry<EntityAttribute>, EntityAttributeInstance>)this.instances.buildKeepingLast());
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\attribute\DefaultAttributeContainer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */