/*     */ package net.minecraft.state.property;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class EnumProperty<T extends Enum<T> & StringIdentifiable>
/*     */   extends Property<T>
/*     */ {
/*     */   private final List<T> values;
/*     */   private final Map<String, T> byName;
/*     */   private final int[] enumOrdinalToPropertyOrdinal;
/*     */   
/*     */   private EnumProperty(String name, Class<T> type, List<T> values) {
/*  37 */     super(name, type);
/*  38 */     if (values.isEmpty()) {
/*  39 */       throw new IllegalArgumentException("Trying to make empty EnumProperty '" + name + "'");
/*     */     }
/*  41 */     this.values = List.copyOf(values);
/*  42 */     Enum[] arrayOfEnum = (Enum[])type.getEnumConstants();
/*  43 */     this.enumOrdinalToPropertyOrdinal = new int[arrayOfEnum.length];
/*     */     
/*  45 */     for (Enum enum_ : arrayOfEnum) {
/*  46 */       this.enumOrdinalToPropertyOrdinal[enum_.ordinal()] = values.indexOf(enum_);
/*     */     }
/*     */     
/*  49 */     ImmutableMap.Builder<String, T> builder = ImmutableMap.builder();
/*     */     
/*  51 */     for (Enum enum_ : values) {
/*  52 */       String string = ((StringIdentifiable)enum_).asString();
/*  53 */       builder.put(string, enum_);
/*     */     } 
/*     */     
/*  56 */     this.byName = (Map<String, T>)builder.buildOrThrow();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<T> getValues() {
/*  62 */     return this.values;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<T> parse(String name) {
/*  67 */     return Optional.ofNullable(this.byName.get(name));
/*     */   }
/*     */   
/*     */   public String name(T enum_) {
/*  71 */     return ((StringIdentifiable)enum_).asString();
/*     */   }
/*     */   
/*     */   public int ordinal(T enum_) {
/*  75 */     return this.enumOrdinalToPropertyOrdinal[enum_.ordinal()];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  80 */     if (this == object) {
/*  81 */       return true;
/*     */     }
/*  83 */     if (object instanceof EnumProperty) { EnumProperty<?> enumProperty = (EnumProperty)object; if (super.equals(object)) return this.values.equals(enumProperty.values);  }  return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int computeHashCode() {
/*  89 */     i = super.computeHashCode();
/*  90 */     return 31 * i + this.values.hashCode();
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
/*     */ 
/*     */   
/*     */   public static <T extends Enum<T> & StringIdentifiable> EnumProperty<T> of(String name, Class<T> type) {
/* 105 */     return of(name, type, enum_ -> true);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends Enum<T> & StringIdentifiable> EnumProperty<T> of(String name, Class<T> type, Predicate<T> filter) {
/* 124 */     return of(name, type, (List<T>)Arrays.<T>stream(type.getEnumConstants()).filter(filter).collect(Collectors.toList()));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @SafeVarargs
/*     */   public static <T extends Enum<T> & StringIdentifiable> EnumProperty<T> of(String name, Class<T> type, T... values) {
/* 143 */     return of(name, type, List.of(values));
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends Enum<T> & StringIdentifiable> EnumProperty<T> of(String name, Class<T> type, List<T> values) {
/* 160 */     return new EnumProperty<>(name, type, values);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\state\property\EnumProperty.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */