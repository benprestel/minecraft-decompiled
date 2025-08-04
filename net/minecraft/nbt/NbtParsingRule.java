/*    */ package net.minecraft.nbt;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import net.minecraft.util.packrat.ParsingRule;
/*    */ import net.minecraft.util.packrat.ParsingState;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class NbtParsingRule<T> implements ParsingRule<StringReader, Dynamic<?>> {
/*    */   private final StringNbtReader<T> nbtReader;
/*    */   
/*    */   public NbtParsingRule(DynamicOps<T> ops) {
/* 14 */     this.nbtReader = StringNbtReader.fromOps(ops);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Dynamic<T> parse(ParsingState<StringReader> parsingState) {
/* 19 */     ((StringReader)parsingState.getReader()).skipWhitespace();
/* 20 */     int i = parsingState.getCursor();
/*    */     
/*    */     try {
/* 23 */       return new Dynamic(this.nbtReader.getOps(), this.nbtReader.readAsArgument((StringReader)parsingState.getReader()));
/* 24 */     } catch (Exception exception) {
/* 25 */       parsingState.getErrors().add(i, exception);
/* 26 */       return null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtParsingRule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */