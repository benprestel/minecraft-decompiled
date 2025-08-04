/*     */ package net.minecraft.state.property;
/*     */ 
/*     */ import com.google.common.base.MoreObjects;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.state.State;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Property<T extends Comparable<T>>
/*     */ {
/*     */   private final Class<T> type;
/*     */   private final String name;
/*     */   @Nullable
/*     */   private Integer hashCodeCache;
/*     */   private final Codec<T> codec;
/*     */   private final Codec<Value<T>> valueCodec;
/*     */   
/*     */   protected Property(String name, Class<T> type) {
/*  37 */     this.codec = Codec.STRING.comapFlatMap(value -> (DataResult)parse(value).<DataResult>map(DataResult::success).orElseGet(()), this::name); this.valueCodec = this.codec.xmap(this::createValue, Value::value); this.type = type;
/*  38 */     this.name = name;
/*     */   }
/*     */   
/*     */   public Value<T> createValue(T value) {
/*  42 */     return new Value<>(this, value);
/*     */   }
/*     */   
/*     */   public Value<T> createValue(State<?, ?> state) {
/*  46 */     return new Value<>(this, (T)state.get(this));
/*     */   }
/*     */   
/*     */   public Stream<Value<T>> stream() {
/*  50 */     return getValues().stream().map(this::createValue);
/*     */   }
/*     */   
/*     */   public Codec<T> getCodec() {
/*  54 */     return this.codec;
/*     */   }
/*     */   
/*     */   public Codec<Value<T>> getValueCodec() {
/*  58 */     return this.valueCodec;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/*  65 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Class<T> getType() {
/*  72 */     return this.type;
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
/*     */   public String toString() {
/*  90 */     return MoreObjects.toStringHelper(this).add("name", this.name).add("clazz", this.type).add("values", getValues()).toString();
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/*  94 */     if (this == o) {
/*  95 */       return true;
/*     */     }
/*  97 */     if (o instanceof Property) { Property<?> property = (Property)o; return (this.type.equals(property.type) && this.name.equals(property.name)); }  return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int hashCode() {
/* 102 */     if (this.hashCodeCache == null) {
/* 103 */       this.hashCodeCache = Integer.valueOf(computeHashCode());
/*     */     }
/*     */     
/* 106 */     return this.hashCodeCache.intValue();
/*     */   }
/*     */   
/*     */   public int computeHashCode() {
/* 110 */     return 31 * this.type.hashCode() + this.name.hashCode();
/*     */   } public abstract List<T> getValues();
/*     */   public abstract String name(T paramT);
/*     */   public <U, S extends State<?, S>> DataResult<S> parse(DynamicOps<U> ops, S state, U input) {
/* 114 */     DataResult<T> dataResult = this.codec.parse(ops, input);
/* 115 */     return dataResult.map(property -> (State)state.with(this, property)).setPartial(state);
/*     */   }
/*     */   public abstract Optional<T> parse(String paramString);
/*     */   public abstract int ordinal(T paramT);
/*     */   public static final class Value<T extends Comparable<T>> extends Record { public Value(Property<T> property, T value) {
/* 120 */       if (!property.getValues().contains(value)) {
/* 121 */         throw new IllegalArgumentException("Value " + String.valueOf(value) + " does not belong to property " + String.valueOf(property));
/*     */       }
/* 123 */       this.property = property; this.value = value;
/*     */     }
/*     */     private final Property<T> property;
/*     */     private final T value;
/*     */     
/*     */     public String toString() {
/* 129 */       return this.property.getName() + "=" + this.property.getName();
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/state/property/Property$Value;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/state/property/Property$Value;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/state/property/Property$Value<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object o) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/state/property/Property$Value;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/state/property/Property$Value;
/*     */       //   0	8	1	o	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/state/property/Property$Value<TT;>;
/*     */     }
/*     */     
/*     */     public Property<T> property() {
/*     */       return this.property;
/*     */     }
/*     */     
/*     */     public T value() {
/*     */       return this.value;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\state\property\Property.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */