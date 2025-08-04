/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ 
/*    */ public interface NumberRangeArgumentType<T extends NumberRange<?>> extends ArgumentType<T> {
/*    */   static IntRangeArgumentType intRange() {
/* 14 */     return new IntRangeArgumentType();
/*    */   }
/*    */ 
/*    */   
/*    */   public static class FloatRangeArgumentType
/*    */     implements NumberRangeArgumentType<NumberRange.DoubleRange>
/*    */   {
/*    */     private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "0..5.2", "0", "-5.4", "-100.76..", "..100" });
/*    */ 
/*    */     
/*    */     public static NumberRange.DoubleRange getRangeArgument(CommandContext<ServerCommandSource> context, String name) {
/* 25 */       return (NumberRange.DoubleRange)context.getArgument(name, NumberRange.DoubleRange.class);
/*    */     }
/*    */     
/*    */     public NumberRange.DoubleRange parse(StringReader stringReader) throws CommandSyntaxException {
/* 29 */       return NumberRange.DoubleRange.parse(stringReader);
/*    */     }
/*    */ 
/*    */     
/*    */     public Collection<String> getExamples() {
/* 34 */       return EXAMPLES;
/*    */     }
/*    */   }
/*    */   
/*    */   public static class IntRangeArgumentType implements NumberRangeArgumentType<NumberRange.IntRange> {
/*    */     private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "0..5", "0", "-5", "-100..", "..100" });
/*    */     
/*    */     public static NumberRange.IntRange getRangeArgument(CommandContext<ServerCommandSource> context, String name) {
/* 42 */       return (NumberRange.IntRange)context.getArgument(name, NumberRange.IntRange.class);
/*    */     }
/*    */     
/*    */     public NumberRange.IntRange parse(StringReader stringReader) throws CommandSyntaxException {
/* 46 */       return NumberRange.IntRange.parse(stringReader);
/*    */     }
/*    */ 
/*    */     
/*    */     public Collection<String> getExamples() {
/* 51 */       return EXAMPLES; } } static FloatRangeArgumentType floatRange() { return new FloatRangeArgumentType(); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\NumberRangeArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */