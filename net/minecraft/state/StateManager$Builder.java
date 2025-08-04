/*     */ package net.minecraft.state;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import java.util.Collection;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.state.property.Property;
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
/*     */ public class Builder<O, S extends State<O, S>>
/*     */ {
/*     */   private final O owner;
/*     */   private final Map<String, Property<?>> namedProperties;
/*     */   
/*     */   public Builder(O owner) {
/* 121 */     this.namedProperties = Maps.newHashMap(); this.owner = owner;
/*     */   }
/*     */   
/*     */   public Builder<O, S> add(Property<?>... properties) {
/* 125 */     for (Property<?> property : properties) {
/* 126 */       validate(property);
/* 127 */       this.namedProperties.put(property.getName(), property);
/*     */     } 
/*     */     
/* 130 */     return this;
/*     */   }
/*     */   
/*     */   private <T extends Comparable<T>> void validate(Property<T> property) {
/* 134 */     String string = property.getName();
/* 135 */     if (!StateManager.VALID_NAME_PATTERN.matcher(string).matches()) {
/* 136 */       throw new IllegalArgumentException(String.valueOf(this.owner) + " has invalidly named property: " + String.valueOf(this.owner));
/*     */     }
/* 138 */     Collection<T> collection = property.getValues();
/* 139 */     if (collection.size() <= 1) {
/* 140 */       throw new IllegalArgumentException(String.valueOf(this.owner) + " attempted use property " + String.valueOf(this.owner) + " with <= 1 possible values");
/*     */     }
/* 142 */     for (Comparable comparable : collection) {
/* 143 */       String string2 = property.name(comparable);
/* 144 */       if (!StateManager.VALID_NAME_PATTERN.matcher(string2).matches()) {
/* 145 */         throw new IllegalArgumentException(String.valueOf(this.owner) + " has property: " + String.valueOf(this.owner) + " with invalidly named value: " + string);
/*     */       }
/*     */     } 
/*     */     
/* 149 */     if (this.namedProperties.containsKey(string)) {
/* 150 */       throw new IllegalArgumentException(String.valueOf(this.owner) + " has duplicate property: " + String.valueOf(this.owner));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public StateManager<O, S> build(Function<O, S> defaultStateGetter, StateManager.Factory<O, S> factory) {
/* 157 */     return new StateManager<>(defaultStateGetter, this.owner, factory, this.namedProperties);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\state\StateManager$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */