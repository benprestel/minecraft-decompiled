/*     */ package net.minecraft.entity.attribute;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class EntityAttributeInstance
/*     */ {
/*     */   private final RegistryEntry<EntityAttribute> type;
/*     */   private final Map<EntityAttributeModifier.Operation, Map<Identifier, EntityAttributeModifier>> operationToModifiers;
/*     */   private final Map<Identifier, EntityAttributeModifier> idToModifiers;
/*     */   private final Map<Identifier, EntityAttributeModifier> persistentModifiers;
/*     */   private double baseValue;
/*     */   private boolean dirty;
/*     */   private double value;
/*     */   private final Consumer<EntityAttributeInstance> updateCallback;
/*     */   
/*     */   public EntityAttributeInstance(RegistryEntry<EntityAttribute> type, Consumer<EntityAttributeInstance> updateCallback) {
/*  36 */     this.operationToModifiers = Maps.newEnumMap(EntityAttributeModifier.Operation.class); this.idToModifiers = (Map<Identifier, EntityAttributeModifier>)new Object2ObjectArrayMap(); this.persistentModifiers = (Map<Identifier, EntityAttributeModifier>)new Object2ObjectArrayMap(); this.dirty = true; this.type = type;
/*  37 */     this.updateCallback = updateCallback;
/*  38 */     this.baseValue = ((EntityAttribute)type.value()).getDefaultValue();
/*     */   }
/*     */   
/*     */   public RegistryEntry<EntityAttribute> getAttribute() {
/*  42 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getBaseValue() {
/*  50 */     return this.baseValue;
/*     */   }
/*     */   
/*     */   public void setBaseValue(double baseValue) {
/*  54 */     if (baseValue == this.baseValue)
/*  55 */       return;  this.baseValue = baseValue;
/*  56 */     onUpdate();
/*     */   }
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   Map<Identifier, EntityAttributeModifier> getModifiers(EntityAttributeModifier.Operation operation) {
/*  62 */     return this.operationToModifiers.computeIfAbsent(operation, operationx -> new Object2ObjectOpenHashMap());
/*     */   }
/*     */   
/*     */   public Set<EntityAttributeModifier> getModifiers() {
/*  66 */     return (Set<EntityAttributeModifier>)ImmutableSet.copyOf(this.idToModifiers.values());
/*     */   }
/*     */   
/*     */   public Set<EntityAttributeModifier> getPersistentModifiers() {
/*  70 */     return (Set<EntityAttributeModifier>)ImmutableSet.copyOf(this.persistentModifiers.values());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public EntityAttributeModifier getModifier(Identifier id) {
/*  75 */     return this.idToModifiers.get(id);
/*     */   }
/*     */   
/*     */   public boolean hasModifier(Identifier id) {
/*  79 */     return (this.idToModifiers.get(id) != null);
/*     */   }
/*     */   
/*     */   private void addModifier(EntityAttributeModifier modifier) {
/*  83 */     EntityAttributeModifier entityAttributeModifier = this.idToModifiers.putIfAbsent(modifier.id(), modifier);
/*  84 */     if (entityAttributeModifier != null) {
/*  85 */       throw new IllegalArgumentException("Modifier is already applied on this attribute!");
/*     */     }
/*  87 */     getModifiers(modifier.operation()).put(modifier.id(), modifier);
/*  88 */     onUpdate();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateModifier(EntityAttributeModifier modifier) {
/*  93 */     EntityAttributeModifier entityAttributeModifier = this.idToModifiers.put(modifier.id(), modifier);
/*  94 */     if (modifier == entityAttributeModifier)
/*  95 */       return;  getModifiers(modifier.operation()).put(modifier.id(), modifier);
/*  96 */     onUpdate();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addTemporaryModifier(EntityAttributeModifier modifier) {
/* 105 */     addModifier(modifier);
/*     */   }
/*     */   
/*     */   public void overwritePersistentModifier(EntityAttributeModifier modifier) {
/* 109 */     removeModifier(modifier.id());
/* 110 */     addModifier(modifier);
/* 111 */     this.persistentModifiers.put(modifier.id(), modifier);
/*     */   }
/*     */   
/*     */   public void addPersistentModifier(EntityAttributeModifier modifier) {
/* 115 */     addModifier(modifier);
/* 116 */     this.persistentModifiers.put(modifier.id(), modifier);
/*     */   }
/*     */   
/*     */   public void addPersistentModifiers(Collection<EntityAttributeModifier> modifiers) {
/* 120 */     for (EntityAttributeModifier entityAttributeModifier : modifiers) {
/* 121 */       addPersistentModifier(entityAttributeModifier);
/*     */     }
/*     */   }
/*     */   
/*     */   protected void onUpdate() {
/* 126 */     this.dirty = true;
/* 127 */     this.updateCallback.accept(this);
/*     */   }
/*     */   
/*     */   public void removeModifier(EntityAttributeModifier modifier) {
/* 131 */     removeModifier(modifier.id());
/*     */   }
/*     */   
/*     */   public boolean removeModifier(Identifier id) {
/* 135 */     EntityAttributeModifier entityAttributeModifier = this.idToModifiers.remove(id);
/* 136 */     if (entityAttributeModifier == null) {
/* 137 */       return false;
/*     */     }
/* 139 */     getModifiers(entityAttributeModifier.operation()).remove(id);
/* 140 */     this.persistentModifiers.remove(id);
/* 141 */     onUpdate();
/* 142 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearModifiers() {
/* 147 */     for (EntityAttributeModifier entityAttributeModifier : getModifiers()) {
/* 148 */       removeModifier(entityAttributeModifier);
/*     */     }
/*     */   }
/*     */   
/*     */   public double getValue() {
/* 153 */     if (this.dirty) {
/* 154 */       this.value = computeValue();
/* 155 */       this.dirty = false;
/*     */     } 
/*     */     
/* 158 */     return this.value;
/*     */   }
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
/*     */   private double computeValue() {
/* 171 */     double d = getBaseValue();
/*     */     
/* 173 */     for (EntityAttributeModifier entityAttributeModifier : getModifiersByOperation(EntityAttributeModifier.Operation.ADD_VALUE)) {
/* 174 */       d += entityAttributeModifier.value();
/*     */     }
/*     */     
/* 177 */     double e = d;
/*     */     
/* 179 */     for (EntityAttributeModifier entityAttributeModifier2 : getModifiersByOperation(EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE)) {
/* 180 */       e += d * entityAttributeModifier2.value();
/*     */     }
/*     */     
/* 183 */     for (EntityAttributeModifier entityAttributeModifier2 : getModifiersByOperation(EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)) {
/* 184 */       e *= 1.0D + entityAttributeModifier2.value();
/*     */     }
/*     */     
/* 187 */     return ((EntityAttribute)this.type.value()).clamp(e);
/*     */   }
/*     */   
/*     */   private Collection<EntityAttributeModifier> getModifiersByOperation(EntityAttributeModifier.Operation operation) {
/* 191 */     return ((Map)this.operationToModifiers.getOrDefault(operation, Map.of())).values();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFrom(EntityAttributeInstance other) {
/* 200 */     this.baseValue = other.baseValue;
/* 201 */     this.idToModifiers.clear();
/* 202 */     this.idToModifiers.putAll(other.idToModifiers);
/* 203 */     this.persistentModifiers.clear();
/* 204 */     this.persistentModifiers.putAll(other.persistentModifiers);
/* 205 */     this.operationToModifiers.clear();
/* 206 */     other.operationToModifiers.forEach((operation, modifiers) -> getModifiers(operation).putAll(modifiers));
/* 207 */     onUpdate();
/*     */   }
/*     */   
/*     */   public Packed pack() {
/* 211 */     return new Packed(this.type, this.baseValue, List.copyOf(this.persistentModifiers.values()));
/*     */   }
/*     */   
/*     */   public void unpack(Packed packed) {
/* 215 */     this.baseValue = packed.baseValue;
/*     */     
/* 217 */     for (EntityAttributeModifier entityAttributeModifier : packed.modifiers) {
/* 218 */       this.idToModifiers.put(entityAttributeModifier.id(), entityAttributeModifier);
/* 219 */       getModifiers(entityAttributeModifier.operation()).put(entityAttributeModifier.id(), entityAttributeModifier);
/* 220 */       this.persistentModifiers.put(entityAttributeModifier.id(), entityAttributeModifier);
/*     */     } 
/*     */     
/* 223 */     onUpdate();
/*     */   }
/*     */   public static final class Packed extends Record {
/*     */     private final RegistryEntry<EntityAttribute> attribute; final double baseValue;
/*     */     
/* 228 */     static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Registries.ATTRIBUTE.getEntryCodec().fieldOf("id").forGetter(Packed::attribute), (App)Codec.DOUBLE.fieldOf("base").orElse(Double.valueOf(0.0D)).forGetter(Packed::baseValue), (App)EntityAttributeModifier.CODEC.listOf().optionalFieldOf("modifiers", List.of()).forGetter(Packed::modifiers)).apply((Applicative)instance, Packed::new)); }
/*     */     final List<EntityAttributeModifier> modifiers;
/*     */     public static final Codec<Packed> CODEC;
/*     */     public Packed(RegistryEntry<EntityAttribute> registryEntry, double d, List<EntityAttributeModifier> list) { this.attribute = registryEntry; this.baseValue = d;
/*     */       this.modifiers = list; }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/attribute/EntityAttributeInstance$Packed;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/attribute/EntityAttributeInstance$Packed; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/attribute/EntityAttributeInstance$Packed;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/attribute/EntityAttributeInstance$Packed; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/attribute/EntityAttributeInstance$Packed;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/attribute/EntityAttributeInstance$Packed;
/* 233 */       //   0	8	1	object	Ljava/lang/Object; } public static final Codec<List<Packed>> LIST_CODEC = CODEC.listOf();
/*     */     
/*     */     public RegistryEntry<EntityAttribute> attribute() {
/*     */       return this.attribute;
/*     */     }
/*     */     
/*     */     public double baseValue() {
/*     */       return this.baseValue;
/*     */     }
/*     */     
/*     */     public List<EntityAttributeModifier> modifiers() {
/*     */       return this.modifiers;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\attribute\EntityAttributeInstance.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */