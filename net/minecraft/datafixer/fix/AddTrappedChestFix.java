/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.OpticFinder;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.datafixers.types.templates.List;
/*     */ import com.mojang.datafixers.types.templates.TaggedChoice;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.ints.IntSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class AddTrappedChestFix
/*     */   extends DataFix {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   
/*     */   public AddTrappedChestFix(Schema schema, boolean bl) {
/*  29 */     super(schema, bl);
/*     */   }
/*     */   private static final int field_29910 = 4096; private static final short field_29911 = 12;
/*     */   
/*     */   public TypeRewriteRule makeRule() {
/*  34 */     Type<?> type = getOutputSchema().getType(TypeReferences.CHUNK);
/*  35 */     Type<?> type2 = type.findFieldType("Level");
/*  36 */     Type<?> type3 = type2.findFieldType("TileEntities"); if (!(type3 instanceof List.ListType))
/*  37 */       throw new IllegalStateException("Tile entity type is not a list type."); 
/*     */     List.ListType<?> listType = (List.ListType)type3;
/*  39 */     OpticFinder<? extends List<?>> opticFinder = DSL.fieldFinder("TileEntities", (Type)listType);
/*  40 */     Type<?> type4 = getInputSchema().getType(TypeReferences.CHUNK);
/*  41 */     OpticFinder<?> opticFinder2 = type4.findField("Level");
/*  42 */     OpticFinder<?> opticFinder3 = opticFinder2.type().findField("Sections");
/*  43 */     Type<?> type5 = opticFinder3.type();
/*  44 */     if (!(type5 instanceof List.ListType)) {
/*  45 */       throw new IllegalStateException("Expecting sections to be a list.");
/*     */     }
/*  47 */     Type<?> type6 = ((List.ListType)type5).getElement();
/*  48 */     OpticFinder<?> opticFinder4 = DSL.typeFinder(type6);
/*  49 */     return TypeRewriteRule.seq((new ChoiceTypesFix(
/*  50 */           getOutputSchema(), "AddTrappedChestFix", TypeReferences.BLOCK_ENTITY)).makeRule(), 
/*  51 */         fixTypeEverywhereTyped("Trapped Chest fix", type4, typed -> typed.updateTyped(opticFinder, ())));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class ListFixer
/*     */     extends LeavesFix.ListFixer
/*     */   {
/*     */     @Nullable
/*     */     private IntSet targets;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ListFixer(Typed<?> typed, Schema schema) {
/* 100 */       super(typed, schema);
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean computeIsFixed() {
/* 105 */       this.targets = (IntSet)new IntOpenHashSet();
/*     */       
/* 107 */       for (int i = 0; i < this.properties.size(); i++) {
/* 108 */         Dynamic<?> dynamic = this.properties.get(i);
/* 109 */         String string = dynamic.get("Name").asString("");
/* 110 */         if (Objects.equals(string, "minecraft:trapped_chest")) {
/* 111 */           this.targets.add(i);
/*     */         }
/*     */       } 
/*     */       
/* 115 */       return this.targets.isEmpty();
/*     */     }
/*     */     
/*     */     public boolean isTarget(int index) {
/* 119 */       return this.targets.contains(index);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\AddTrappedChestFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */