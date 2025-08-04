/*     */ package net.minecraft.command;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonNull;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.google.gson.JsonPrimitive;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.util.JsonHelper;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class FloatRangeArgument extends Record {
/*     */   @Nullable
/*     */   private final Float min;
/*     */   @Nullable
/*     */   private final Float max;
/*     */   
/*     */   public static FloatRangeArgument exactly(float value) {
/*  21 */     return new FloatRangeArgument(Float.valueOf(value), Float.valueOf(value));
/*     */   }
/*     */   public static final FloatRangeArgument ANY = new FloatRangeArgument(null, null); public static final SimpleCommandExceptionType ONLY_INTS_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.range.ints"));
/*     */   public static FloatRangeArgument between(float min, float max) {
/*  25 */     return new FloatRangeArgument(Float.valueOf(min), Float.valueOf(max));
/*     */   }
/*     */   
/*     */   public static FloatRangeArgument atLeast(float value) {
/*  29 */     return new FloatRangeArgument(Float.valueOf(value), null);
/*     */   }
/*     */   
/*     */   public static FloatRangeArgument atMost(float value) {
/*  33 */     return new FloatRangeArgument(null, Float.valueOf(value));
/*     */   }
/*     */   
/*     */   public boolean isInRange(float value) {
/*  37 */     if (this.min != null && this.max != null && this.min.floatValue() > this.max.floatValue() && this.min.floatValue() > value && this.max.floatValue() < value) {
/*  38 */       return false;
/*     */     }
/*  40 */     return (this.min != null && this.min.floatValue() > value) ? false : (!(this.max != null && this.max.floatValue() < value));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInSquaredRange(double value) {
/*  45 */     if (this.min != null && this.max != null && this.min.floatValue() > this.max.floatValue() && (this.min.floatValue() * this.min.floatValue()) > value && (this.max.floatValue() * this.max.floatValue()) < value) {
/*  46 */       return false;
/*     */     }
/*  48 */     return (this.min != null && (this.min.floatValue() * this.min.floatValue()) > value) ? false : (!(this.max != null && (this.max.floatValue() * this.max.floatValue()) < value));
/*     */   }
/*     */ 
/*     */   
/*     */   public JsonElement toJson() {
/*  53 */     if (this == ANY)
/*  54 */       return (JsonElement)JsonNull.INSTANCE; 
/*  55 */     if (this.min != null && this.max != null && this.min.equals(this.max)) {
/*  56 */       return (JsonElement)new JsonPrimitive(this.min);
/*     */     }
/*  58 */     JsonObject jsonObject = new JsonObject();
/*  59 */     if (this.min != null) {
/*  60 */       jsonObject.addProperty("min", this.min);
/*     */     }
/*     */     
/*  63 */     if (this.max != null) {
/*  64 */       jsonObject.addProperty("max", this.min);
/*     */     }
/*     */     
/*  67 */     return (JsonElement)jsonObject;
/*     */   }
/*     */ 
/*     */   
/*     */   public static FloatRangeArgument fromJson(@Nullable JsonElement json) {
/*  72 */     if (json == null || json.isJsonNull())
/*  73 */       return ANY; 
/*  74 */     if (JsonHelper.isNumber(json)) {
/*  75 */       float f = JsonHelper.asFloat(json, "value");
/*  76 */       return new FloatRangeArgument(Float.valueOf(f), Float.valueOf(f));
/*     */     } 
/*  78 */     JsonObject jsonObject = JsonHelper.asObject(json, "value");
/*  79 */     Float float_ = jsonObject.has("min") ? Float.valueOf(JsonHelper.getFloat(jsonObject, "min")) : null;
/*  80 */     Float float2 = jsonObject.has("max") ? Float.valueOf(JsonHelper.getFloat(jsonObject, "max")) : null;
/*  81 */     return new FloatRangeArgument(float_, float2);
/*     */   }
/*     */ 
/*     */   
/*     */   public static FloatRangeArgument parse(StringReader reader, boolean allowFloats) throws CommandSyntaxException {
/*  86 */     return parse(reader, allowFloats, value -> value);
/*     */   }
/*     */   public static FloatRangeArgument parse(StringReader reader, boolean allowFloats, Function<Float, Float> transform) throws CommandSyntaxException {
/*     */     Float float2;
/*  90 */     if (!reader.canRead()) {
/*  91 */       throw NumberRange.EXCEPTION_EMPTY.createWithContext(reader);
/*     */     }
/*  93 */     int i = reader.getCursor();
/*  94 */     Float float_ = mapFloat(parseFloat(reader, allowFloats), transform);
/*     */     
/*  96 */     if (reader.canRead(2) && reader.peek() == '.' && reader.peek(1) == '.') {
/*  97 */       reader.skip();
/*  98 */       reader.skip();
/*  99 */       float2 = mapFloat(parseFloat(reader, allowFloats), transform);
/* 100 */       if (float_ == null && float2 == null) {
/* 101 */         reader.setCursor(i);
/* 102 */         throw NumberRange.EXCEPTION_EMPTY.createWithContext(reader);
/*     */       } 
/*     */     } else {
/* 105 */       if (!allowFloats && reader.canRead() && reader.peek() == '.') {
/* 106 */         reader.setCursor(i);
/* 107 */         throw ONLY_INTS_EXCEPTION.createWithContext(reader);
/*     */       } 
/*     */       
/* 110 */       float2 = float_;
/*     */     } 
/*     */     
/* 113 */     if (float_ == null && float2 == null) {
/* 114 */       reader.setCursor(i);
/* 115 */       throw NumberRange.EXCEPTION_EMPTY.createWithContext(reader);
/*     */     } 
/* 117 */     return new FloatRangeArgument(float_, float2);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static Float parseFloat(StringReader reader, boolean allowFloats) throws CommandSyntaxException {
/* 124 */     int i = reader.getCursor();
/*     */     
/* 126 */     while (reader.canRead() && peekDigit(reader, allowFloats)) {
/* 127 */       reader.skip();
/*     */     }
/*     */     
/* 130 */     String string = reader.getString().substring(i, reader.getCursor());
/* 131 */     if (string.isEmpty()) {
/* 132 */       return null;
/*     */     }
/*     */     try {
/* 135 */       return Float.valueOf(Float.parseFloat(string));
/* 136 */     } catch (NumberFormatException numberFormatException) {
/* 137 */       if (allowFloats) {
/* 138 */         throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidDouble().createWithContext(reader, string);
/*     */       }
/* 140 */       throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidInt().createWithContext(reader, string);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean peekDigit(StringReader reader, boolean allowFloats) {
/* 147 */     char c = reader.peek();
/* 148 */     if ((c >= '0' && c <= '9') || c == '-')
/*     */     {
/*     */       
/* 151 */       return true; } 
/*     */     return (allowFloats && c == '.') ? ((!reader.canRead(2) || reader.peek(1) != '.')) : false;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Float mapFloat(@Nullable Float value, Function<Float, Float> function) {
/* 157 */     return (value == null) ? null : function.apply(value);
/*     */   }
/*     */   
/*     */   public FloatRangeArgument(@Nullable Float min, @Nullable Float max) {
/*     */     this.min = min;
/*     */     this.max = max;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/command/FloatRangeArgument;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/command/FloatRangeArgument;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/FloatRangeArgument;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/command/FloatRangeArgument;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/command/FloatRangeArgument;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/command/FloatRangeArgument;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Float min() {
/*     */     return this.min;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Float max() {
/*     */     return this.max;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\FloatRangeArgument.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */