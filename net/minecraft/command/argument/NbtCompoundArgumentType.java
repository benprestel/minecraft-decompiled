/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.StringNbtReader;
/*    */ 
/*    */ 
/*    */ public class NbtCompoundArgumentType
/*    */   implements ArgumentType<NbtCompound>
/*    */ {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "{}", "{foo=bar}" });
/*    */   
/*    */   public static NbtCompoundArgumentType nbtCompound() {
/* 19 */     return new NbtCompoundArgumentType();
/*    */   }
/*    */   
/*    */   public static <S> NbtCompound getNbtCompound(CommandContext<S> context, String name) {
/* 23 */     return (NbtCompound)context.getArgument(name, NbtCompound.class);
/*    */   }
/*    */   
/*    */   public NbtCompound parse(StringReader stringReader) throws CommandSyntaxException {
/* 27 */     return StringNbtReader.readCompoundAsArgument(stringReader);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 32 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\NbtCompoundArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */