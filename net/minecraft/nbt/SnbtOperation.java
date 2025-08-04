/*    */ package net.minecraft.nbt;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.UUID;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.IntStream;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Uuids;
/*    */ import net.minecraft.util.packrat.CursorExceptionType;
/*    */ import net.minecraft.util.packrat.ParsingState;
/*    */ import net.minecraft.util.packrat.Suggestable;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class SnbtOperation
/*    */ {
/*    */   static final CursorExceptionType<CommandSyntaxException> EXPECTED_STRING_UUID_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.expected_string_uuid")));
/*    */   static final CursorExceptionType<CommandSyntaxException> EXPECTED_NUMBER_OR_BOOLEAN_EXCEPTION = CursorExceptionType.create(new SimpleCommandExceptionType((Message)Text.translatable("snbt.parser.expected_number_or_boolean")));
/*    */   public static final String TRUE = "true";
/*    */   public static final String FALSE = "false";
/*    */   
/*    */   public static final Map<Type, Operator> OPERATIONS = Map.of(new Type("bool", 1), new Operator()
/*    */       {
/*    */         public <T> T apply(DynamicOps<T> ops, List<T> args, ParsingState<StringReader> state) {
/* 34 */           Boolean boolean_ = asBoolean(ops, (T)args.getFirst());
/* 35 */           if (boolean_ == null) {
/* 36 */             state.getErrors().add(state.getCursor(), SnbtOperation.EXPECTED_NUMBER_OR_BOOLEAN_EXCEPTION);
/* 37 */             return null;
/*    */           } 
/* 39 */           return (T)ops.createBoolean(boolean_.booleanValue());
/*    */         }
/*    */ 
/*    */         
/*    */         @Nullable
/*    */         private static <T> Boolean asBoolean(DynamicOps<T> ops, T value) {
/* 45 */           Optional<Boolean> optional = ops.getBooleanValue(value).result();
/* 46 */           if (optional.isPresent()) {
/* 47 */             return optional.get();
/*    */           }
/* 49 */           Optional<Number> optional2 = ops.getNumberValue(value).result();
/* 50 */           return optional2.isPresent() ? Boolean.valueOf((((Number)optional2.get()).doubleValue() != 0.0D)) : null;
/*    */         }
/*    */       }new Type("uuid", 1), new Operator()
/*    */       {
/*    */         public <T> T apply(DynamicOps<T> ops, List<T> args, ParsingState<StringReader> state) {
/*    */           UUID uUID;
/* 56 */           Optional<String> optional = ops.getStringValue(args.getFirst()).result();
/* 57 */           if (optional.isEmpty()) {
/* 58 */             state.getErrors().add(state.getCursor(), SnbtOperation.EXPECTED_STRING_UUID_EXCEPTION);
/* 59 */             return null;
/*    */           } 
/*    */           
/*    */           try {
/* 63 */             uUID = UUID.fromString(optional.get());
/* 64 */           } catch (IllegalArgumentException illegalArgumentException) {
/* 65 */             state.getErrors().add(state.getCursor(), SnbtOperation.EXPECTED_STRING_UUID_EXCEPTION);
/* 66 */             return null;
/*    */           } 
/*    */           
/* 69 */           return (T)ops.createIntList(IntStream.of(Uuids.toIntArray(uUID)));
/*    */         }
/*    */       });
/*    */ 
/*    */   
/*    */   public static final Suggestable<StringReader> SUGGESTIONS = new Suggestable<StringReader>()
/*    */     {
/*    */       private final Set<String> values = (Set<String>)Stream.concat(Stream.of((Object[])new String[] { "false", "true" }, ), SnbtOperation.OPERATIONS.keySet().stream().map(SnbtOperation.Type::id)).collect(Collectors.toSet());
/*    */ 
/*    */ 
/*    */       
/*    */       public Stream<String> possibleValues(ParsingState<StringReader> parsingState) {
/* 81 */         return this.values.stream();
/*    */       }
/*    */     };
/*    */ 
/*    */   
/*    */   public static final class Type
/*    */     extends Record
/*    */   {
/*    */     private final String id;
/*    */     
/*    */     public String toString() {
/* 92 */       return this.id + "/" + this.id;
/*    */     }
/*    */     
/*    */     private final int argCount;
/*    */     
/*    */     public Type(String string, int i) {
/*    */       this.id = string;
/*    */       this.argCount = i;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/SnbtOperation$Type;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/nbt/SnbtOperation$Type;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/SnbtOperation$Type;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/nbt/SnbtOperation$Type;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public String id() {
/*    */       return this.id;
/*    */     }
/*    */     
/*    */     public int argCount() {
/*    */       return this.argCount;
/*    */     }
/*    */   }
/*    */   
/*    */   public static interface Operator {
/*    */     @Nullable
/*    */     <T> T apply(DynamicOps<T> param1DynamicOps, List<T> param1List, ParsingState<StringReader> param1ParsingState);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\SnbtOperation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */