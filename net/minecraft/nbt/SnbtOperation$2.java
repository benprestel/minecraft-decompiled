/*    */ package net.minecraft.nbt;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.UUID;
/*    */ import java.util.stream.IntStream;
/*    */ import net.minecraft.util.Uuids;
/*    */ import net.minecraft.util.packrat.ParsingState;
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
/*    */     UUID uUID;
/* 56 */     Optional<String> optional = ops.getStringValue(args.getFirst()).result();
/* 57 */     if (optional.isEmpty()) {
/* 58 */       state.getErrors().add(state.getCursor(), SnbtOperation.EXPECTED_STRING_UUID_EXCEPTION);
/* 59 */       return null;
/*    */     } 
/*    */     
/*    */     try {
/* 63 */       uUID = UUID.fromString(optional.get());
/* 64 */     } catch (IllegalArgumentException illegalArgumentException) {
/* 65 */       state.getErrors().add(state.getCursor(), SnbtOperation.EXPECTED_STRING_UUID_EXCEPTION);
/* 66 */       return null;
/*    */     } 
/*    */     
/* 69 */     return (T)ops.createIntList(IntStream.of(Uuids.toIntArray(uUID)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\SnbtOperation$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */