/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.nbt.NbtOps;
/*    */ import net.minecraft.nbt.SnbtParsing;
/*    */ import net.minecraft.util.packrat.Parser;
/*    */ 
/*    */ public class NbtElementArgumentType extends ParserBackedArgumentType<NbtElement> {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "0", "0b", "0l", "0.0", "\"foo\"", "{foo=bar}", "[0]" });
/*    */   
/*    */   private NbtElementArgumentType() {
/* 16 */     super(PARSER);
/*    */   }
/*    */   private static final Parser<NbtElement> PARSER = (Parser<NbtElement>)SnbtParsing.createParser((DynamicOps)NbtOps.INSTANCE);
/*    */   public static NbtElementArgumentType nbtElement() {
/* 20 */     return new NbtElementArgumentType();
/*    */   }
/*    */   
/*    */   public static <S> NbtElement getNbtElement(CommandContext<S> context, String name) {
/* 24 */     return (NbtElement)context.getArgument(name, NbtElement.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 29 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\NbtElementArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */