/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class PrimedTntBlockStateFix extends ChoiceWriteReadFix {
/*    */   public PrimedTntBlockStateFix(Schema outputSchema) {
/* 11 */     super(outputSchema, true, "PrimedTnt BlockState fixer", TypeReferences.ENTITY, "minecraft:tnt");
/*    */   }
/*    */   
/*    */   private static <T> Dynamic<T> fixFuse(Dynamic<T> data) {
/* 15 */     Optional<Dynamic<T>> optional = data.get("Fuse").get().result();
/* 16 */     return optional.isPresent() ? data.set("fuse", optional.get()) : data;
/*    */   }
/*    */   
/*    */   private static <T> Dynamic<T> fixBlockState(Dynamic<T> data) {
/* 20 */     return data.set("block_state", data.createMap(Map.of(data.createString("Name"), data.createString("minecraft:tnt"))));
/*    */   }
/*    */ 
/*    */   
/*    */   protected <T> Dynamic<T> transform(Dynamic<T> data) {
/* 25 */     return fixFuse(fixBlockState(data));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\PrimedTntBlockStateFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */