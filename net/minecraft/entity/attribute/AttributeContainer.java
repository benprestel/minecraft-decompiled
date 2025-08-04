/*     */ package net.minecraft.entity.attribute;
/*     */ 
/*     */ import com.google.common.collect.Multimap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class AttributeContainer {
/*     */   private final Map<RegistryEntry<EntityAttribute>, EntityAttributeInstance> custom;
/*     */   private final Set<EntityAttributeInstance> tracked;
/*     */   private final Set<EntityAttributeInstance> pendingUpdate;
/*     */   private final DefaultAttributeContainer defaultAttributes;
/*     */   
/*     */   public AttributeContainer(DefaultAttributeContainer defaultAttributes) {
/*  23 */     this.custom = (Map<RegistryEntry<EntityAttribute>, EntityAttributeInstance>)new Object2ObjectOpenHashMap(); this.tracked = (Set<EntityAttributeInstance>)new ObjectOpenHashSet(); this.pendingUpdate = (Set<EntityAttributeInstance>)new ObjectOpenHashSet(); this.defaultAttributes = defaultAttributes;
/*     */   }
/*     */   
/*     */   private void updateTrackedStatus(EntityAttributeInstance instance) {
/*  27 */     this.pendingUpdate.add(instance);
/*  28 */     if (((EntityAttribute)instance.getAttribute().value()).isTracked()) {
/*  29 */       this.tracked.add(instance);
/*     */     }
/*     */   }
/*     */   
/*     */   public Set<EntityAttributeInstance> getTracked() {
/*  34 */     return this.tracked;
/*     */   }
/*     */   
/*     */   public Set<EntityAttributeInstance> getPendingUpdate() {
/*  38 */     return this.pendingUpdate;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection<EntityAttributeInstance> getAttributesToSend() {
/*  45 */     return (Collection<EntityAttributeInstance>)this.custom.values().stream().filter(attribute -> ((EntityAttribute)attribute.getAttribute().value()).isTracked()).collect(Collectors.toList());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityAttributeInstance getCustomInstance(RegistryEntry<EntityAttribute> attribute) {
/*  52 */     return this.custom.computeIfAbsent(attribute, attribute -> this.defaultAttributes.createOverride(this::updateTrackedStatus, attribute));
/*     */   }
/*     */   
/*     */   public boolean hasAttribute(RegistryEntry<EntityAttribute> attribute) {
/*  56 */     return (this.custom.get(attribute) != null || this.defaultAttributes.has(attribute));
/*     */   }
/*     */   
/*     */   public boolean hasModifierForAttribute(RegistryEntry<EntityAttribute> attribute, Identifier id) {
/*  60 */     EntityAttributeInstance entityAttributeInstance = this.custom.get(attribute);
/*  61 */     return (entityAttributeInstance != null) ? ((entityAttributeInstance.getModifier(id) != null)) : this.defaultAttributes.hasModifier(attribute, id);
/*     */   }
/*     */   
/*     */   public double getValue(RegistryEntry<EntityAttribute> attribute) {
/*  65 */     EntityAttributeInstance entityAttributeInstance = this.custom.get(attribute);
/*  66 */     return (entityAttributeInstance != null) ? entityAttributeInstance.getValue() : this.defaultAttributes.getValue(attribute);
/*     */   }
/*     */   
/*     */   public double getBaseValue(RegistryEntry<EntityAttribute> attribute) {
/*  70 */     EntityAttributeInstance entityAttributeInstance = this.custom.get(attribute);
/*  71 */     return (entityAttributeInstance != null) ? entityAttributeInstance.getBaseValue() : this.defaultAttributes.getBaseValue(attribute);
/*     */   }
/*     */   
/*     */   public double getModifierValue(RegistryEntry<EntityAttribute> attribute, Identifier id) {
/*  75 */     EntityAttributeInstance entityAttributeInstance = this.custom.get(attribute);
/*  76 */     return (entityAttributeInstance != null) ? entityAttributeInstance.getModifier(id).value() : this.defaultAttributes.getModifierValue(attribute, id);
/*     */   }
/*     */   
/*     */   public void addTemporaryModifiers(Multimap<RegistryEntry<EntityAttribute>, EntityAttributeModifier> modifiersMap) {
/*  80 */     modifiersMap.forEach((attribute, modifier) -> {
/*     */           EntityAttributeInstance entityAttributeInstance = getCustomInstance(attribute);
/*     */           if (entityAttributeInstance != null) {
/*     */             entityAttributeInstance.removeModifier(modifier.id());
/*     */             entityAttributeInstance.addTemporaryModifier(modifier);
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*     */   public void removeModifiers(Multimap<RegistryEntry<EntityAttribute>, EntityAttributeModifier> modifiersMap) {
/*  90 */     modifiersMap.asMap().forEach((attribute, modifiers) -> {
/*     */           EntityAttributeInstance entityAttributeInstance = this.custom.get(attribute);
/*     */           if (entityAttributeInstance != null) {
/*     */             modifiers.forEach(());
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public void setFrom(AttributeContainer other) {
/*  99 */     other.custom.values().forEach(attributeInstance -> {
/*     */           EntityAttributeInstance entityAttributeInstance = getCustomInstance(attributeInstance.getAttribute());
/*     */           if (entityAttributeInstance != null) {
/*     */             entityAttributeInstance.setFrom(attributeInstance);
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public void setBaseFrom(AttributeContainer other) {
/* 108 */     other.custom.values().forEach(attributeInstance -> {
/*     */           EntityAttributeInstance entityAttributeInstance = getCustomInstance(attributeInstance.getAttribute());
/*     */           if (entityAttributeInstance != null) {
/*     */             entityAttributeInstance.setBaseValue(attributeInstance.getBaseValue());
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public void addPersistentModifiersFrom(AttributeContainer other) {
/* 117 */     other.custom.values().forEach(attributeInstance -> {
/*     */           EntityAttributeInstance entityAttributeInstance = getCustomInstance(attributeInstance.getAttribute());
/*     */           if (entityAttributeInstance != null) {
/*     */             entityAttributeInstance.addPersistentModifiers(attributeInstance.getPersistentModifiers());
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public boolean resetToBaseValue(RegistryEntry<EntityAttribute> attribute) {
/* 126 */     if (!this.defaultAttributes.has(attribute)) {
/* 127 */       return false;
/*     */     }
/* 129 */     EntityAttributeInstance entityAttributeInstance = this.custom.get(attribute);
/* 130 */     if (entityAttributeInstance != null) {
/* 131 */       entityAttributeInstance.setBaseValue(this.defaultAttributes.getBaseValue(attribute));
/*     */     }
/*     */     
/* 134 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<EntityAttributeInstance.Packed> pack() {
/* 139 */     List<EntityAttributeInstance.Packed> list = new ArrayList<>(this.custom.values().size());
/*     */     
/* 141 */     for (EntityAttributeInstance entityAttributeInstance : this.custom.values()) {
/* 142 */       list.add(entityAttributeInstance.pack());
/*     */     }
/*     */     
/* 145 */     return list;
/*     */   }
/*     */   
/*     */   public void unpack(List<EntityAttributeInstance.Packed> packedList) {
/* 149 */     for (EntityAttributeInstance.Packed packed : packedList) {
/* 150 */       EntityAttributeInstance entityAttributeInstance = getCustomInstance(packed.attribute());
/* 151 */       if (entityAttributeInstance != null)
/* 152 */         entityAttributeInstance.unpack(packed); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\attribute\AttributeContainer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */