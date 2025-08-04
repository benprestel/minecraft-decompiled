/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class HeightmapRenamingFix extends DataFix {
/*    */   public HeightmapRenamingFix(Schema schema, boolean bl) {
/* 15 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 20 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/* 21 */     OpticFinder<?> opticFinder = type.findField("Level");
/*    */ 
/*    */ 
/*    */     
/* 25 */     return fixTypeEverywhereTyped("HeightmapRenamingFix", type, chunkTyped -> chunkTyped.updateTyped(opticFinder, ()));
/*    */   }
/*    */ 
/*    */   
/*    */   private Dynamic<?> renameHeightmapTags(Dynamic<?> levelDynamic) {
/* 30 */     Optional<? extends Dynamic<?>> optional = levelDynamic.get("Heightmaps").result();
/* 31 */     if (optional.isEmpty()) {
/* 32 */       return levelDynamic;
/*    */     }
/* 34 */     Dynamic<?> dynamic = optional.get();
/* 35 */     Optional<? extends Dynamic<?>> optional2 = dynamic.get("LIQUID").result();
/* 36 */     if (optional2.isPresent()) {
/* 37 */       dynamic = dynamic.remove("LIQUID");
/* 38 */       dynamic = dynamic.set("WORLD_SURFACE_WG", optional2.get());
/*    */     } 
/*    */     
/* 41 */     Optional<? extends Dynamic<?>> optional3 = dynamic.get("SOLID").result();
/* 42 */     if (optional3.isPresent()) {
/* 43 */       dynamic = dynamic.remove("SOLID");
/* 44 */       dynamic = dynamic.set("OCEAN_FLOOR_WG", optional3.get());
/* 45 */       dynamic = dynamic.set("OCEAN_FLOOR", optional3.get());
/*    */     } 
/*    */     
/* 48 */     Optional<? extends Dynamic<?>> optional4 = dynamic.get("LIGHT").result();
/* 49 */     if (optional4.isPresent()) {
/* 50 */       dynamic = dynamic.remove("LIGHT");
/* 51 */       dynamic = dynamic.set("LIGHT_BLOCKING", optional4.get());
/*    */     } 
/*    */     
/* 54 */     Optional<? extends Dynamic<?>> optional5 = dynamic.get("RAIN").result();
/* 55 */     if (optional5.isPresent()) {
/* 56 */       dynamic = dynamic.remove("RAIN");
/* 57 */       dynamic = dynamic.set("MOTION_BLOCKING", optional5.get());
/* 58 */       dynamic = dynamic.set("MOTION_BLOCKING_NO_LEAVES", optional5.get());
/*    */     } 
/*    */     
/* 61 */     return levelDynamic.set("Heightmaps", dynamic);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\HeightmapRenamingFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */