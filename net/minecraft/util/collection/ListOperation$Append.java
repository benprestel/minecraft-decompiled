/*    */ package net.minecraft.util.collection;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import java.util.stream.Stream;
/*    */ import org.slf4j.Logger;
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
/*    */ public class Append
/*    */   implements ListOperation
/*    */ {
/* 45 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final Append INSTANCE = new Append(); public static final MapCodec<Append> CODEC = MapCodec.unit(() -> INSTANCE);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ListOperation.Mode getMode() {
/* 52 */     return ListOperation.Mode.APPEND;
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> List<T> apply(List<T> current, List<T> values, int maxSize) {
/* 57 */     if (current.size() + values.size() > maxSize) {
/* 58 */       LOGGER.error("Contents overflow in section append");
/* 59 */       return current;
/*    */     } 
/* 61 */     return Stream.<T>concat(current.stream(), values.stream()).toList();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\ListOperation$Append.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */