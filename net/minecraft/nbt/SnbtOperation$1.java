/*    */ package net.minecraft.nbt;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.packrat.ParsingState;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ class null
/*    */   implements SnbtOperation.Operator
/*    */ {
/*    */   public <T> T apply(DynamicOps<T> ops, List<T> args, ParsingState<StringReader> state) {
/* 34 */     Boolean boolean_ = asBoolean(ops, (T)args.getFirst());
/* 35 */     if (boolean_ == null) {
/* 36 */       state.getErrors().add(state.getCursor(), SnbtOperation.EXPECTED_NUMBER_OR_BOOLEAN_EXCEPTION);
/* 37 */       return null;
/*    */     } 
/* 39 */     return (T)ops.createBoolean(boolean_.booleanValue());
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   private static <T> Boolean asBoolean(DynamicOps<T> ops, T value) {
/* 45 */     Optional<Boolean> optional = ops.getBooleanValue(value).result();
/* 46 */     if (optional.isPresent()) {
/* 47 */       return optional.get();
/*    */     }
/* 49 */     Optional<Number> optional2 = ops.getNumberValue(value).result();
/* 50 */     return optional2.isPresent() ? Boolean.valueOf((((Number)optional2.get()).doubleValue() != 0.0D)) : null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\SnbtOperation$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */