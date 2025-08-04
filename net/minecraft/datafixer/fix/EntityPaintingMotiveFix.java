/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.HashMap;
/*    */ import java.util.Locale;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ 
/*    */ public class EntityPaintingMotiveFix
/*    */   extends ChoiceFix
/*    */ {
/*    */   private static final Map<String, String> RENAMED_MOTIVES;
/*    */   
/*    */   public EntityPaintingMotiveFix(Schema schema, boolean bl) {
/* 23 */     super(schema, bl, "EntityPaintingMotiveFix", TypeReferences.ENTITY, "minecraft:painting");
/*    */   }
/*    */   
/*    */   public Dynamic<?> renameMotive(Dynamic<?> painting) {
/* 27 */     Optional<String> optional = painting.get("Motive").asString().result();
/* 28 */     if (optional.isPresent()) {
/* 29 */       String string = ((String)optional.get()).toLowerCase(Locale.ROOT);
/* 30 */       return painting.set("Motive", painting.createString(IdentifierNormalizingSchema.normalize(RENAMED_MOTIVES.getOrDefault(string, string))));
/*    */     } 
/* 32 */     return painting;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 38 */     return inputTyped.update(DSL.remainderFinder(), this::renameMotive);
/*    */   }
/*    */   
/*    */   static {
/*    */     RENAMED_MOTIVES = (Map<String, String>)DataFixUtils.make(Maps.newHashMap(), map -> {
/*    */           map.put("donkeykong", "donkey_kong");
/*    */           map.put("burningskull", "burning_skull");
/*    */           map.put("skullandroses", "skull_and_roses");
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityPaintingMotiveFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */