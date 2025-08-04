/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.OptionalDynamic;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StructureFeatureChildrenPoolElementFix
/*     */   extends DataFix
/*     */ {
/*     */   private static final Pattern ARRAY_INDEX_PATTERN = Pattern.compile("\\[(\\d+)\\]");
/*     */   private static final Set<String> TARGET_CHILDREN_IDS = Sets.newHashSet((Object[])new String[] { "minecraft:jigsaw", "minecraft:nvi", "minecraft:pcp", "minecraft:bastionremnant", "minecraft:runtime" });
/*     */   private static final Set<String> TARGET_FEATURES = Sets.newHashSet((Object[])new String[] { "minecraft:tree", "minecraft:flower", "minecraft:block_pile", "minecraft:random_patch" });
/*     */   
/*     */   public StructureFeatureChildrenPoolElementFix(Schema outputSchema) {
/*  37 */     super(outputSchema, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public TypeRewriteRule makeRule() {
/*  42 */     return writeFixAndRead("SavedDataFeaturePoolElementFix", getInputSchema().getType(TypeReferences.STRUCTURE_FEATURE), getOutputSchema().getType(TypeReferences.STRUCTURE_FEATURE), StructureFeatureChildrenPoolElementFix::updateStructureFeature);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> Dynamic<T> updateStructureFeature(Dynamic<T> structureFeature) {
/*  51 */     return structureFeature.update("Children", StructureFeatureChildrenPoolElementFix::updateChildren);
/*     */   }
/*     */   
/*     */   private static <T> Dynamic<T> updateChildren(Dynamic<T> children) {
/*  55 */     Objects.requireNonNull(children); return children.asStreamOpt().map(StructureFeatureChildrenPoolElementFix::mapChildren).map(children::createList).result().orElse(children);
/*     */   }
/*     */   
/*     */   private static Stream<? extends Dynamic<?>> mapChildren(Stream<? extends Dynamic<?>> children) {
/*  59 */     return children.map(child -> {
/*     */           String string = child.get("id").asString("");
/*     */           if (!TARGET_CHILDREN_IDS.contains(string)) {
/*     */             return child;
/*     */           }
/*     */           OptionalDynamic<?> optionalDynamic = child.get("pool_element");
/*     */           return !optionalDynamic.get("element_type").asString("").equals("minecraft:feature_pool_element") ? child : child.update("pool_element", ());
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> OptionalDynamic<T> findValueAt(Dynamic<T> root, String... pathParts) {
/*  75 */     if (pathParts.length == 0) {
/*  76 */       throw new IllegalArgumentException("Missing path");
/*     */     }
/*  78 */     OptionalDynamic<T> optionalDynamic = root.get(pathParts[0]);
/*     */     
/*  80 */     for (int i = 1; i < pathParts.length; i++) {
/*  81 */       String string = pathParts[i];
/*  82 */       Matcher matcher = ARRAY_INDEX_PATTERN.matcher(string);
/*  83 */       if (matcher.matches()) {
/*  84 */         int j = Integer.parseInt(matcher.group(1));
/*  85 */         List<? extends Dynamic<T>> list = optionalDynamic.asList(Function.identity());
/*  86 */         if (j >= 0 && j < list.size()) {
/*  87 */           optionalDynamic = new OptionalDynamic(root.getOps(), DataResult.success(list.get(j)));
/*     */         } else {
/*  89 */           optionalDynamic = new OptionalDynamic(root.getOps(), DataResult.error(() -> "Missing id:" + i));
/*     */         } 
/*     */       } else {
/*  92 */         optionalDynamic = optionalDynamic.get(string);
/*     */       } 
/*     */     } 
/*     */     
/*  96 */     return optionalDynamic;
/*     */   }
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   protected static Dynamic<?> updatePoolElementFeature(Dynamic<?> feature) {
/* 102 */     Optional<String> optional = updateFeature(
/* 103 */         findValueAt((Dynamic)feature, new String[] { "type" }).asString(""), 
/* 104 */         findValueAt((Dynamic)feature, new String[] { "name" }).asString(""), 
/* 105 */         findValueAt((Dynamic)feature, new String[] { "config", "state_provider", "type" }).asString(""), 
/* 106 */         findValueAt((Dynamic)feature, new String[] { "config", "state_provider", "state", "Name" }).asString(""), 
/* 107 */         findValueAt((Dynamic)feature, new String[] { "config", "state_provider", "entries", "[0]", "data", "Name" }).asString(""), 
/* 108 */         findValueAt((Dynamic)feature, new String[] { "config", "foliage_placer", "type" }).asString(""), 
/* 109 */         findValueAt((Dynamic)feature, new String[] { "config", "leaves_provider", "state", "Name" }).asString(""));
/*     */     
/* 111 */     return optional.isPresent() ? feature.createString(optional.get()) : feature;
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
/*     */   private static Optional<String> updateFeature(String type, String name, String stateProviderType, String stateProviderStateName, String stateProviderFirstEntryName, String foliagePlacerType, String leavesProviderStateName) {
/*     */     String string;
/* 124 */     if (!type.isEmpty()) {
/* 125 */       string = type;
/*     */     }
/* 127 */     else if (!name.isEmpty()) {
/*     */ 
/*     */ 
/*     */       
/* 131 */       if ("minecraft:normal_tree".equals(name)) {
/* 132 */         string = "minecraft:tree";
/*     */       } else {
/* 134 */         string = name;
/*     */       } 
/*     */     } else {
/*     */       return Optional.empty();
/* 138 */     }  if (TARGET_FEATURES.contains(string)) {
/* 139 */       if ("minecraft:random_patch".equals(string))
/* 140 */       { if ("minecraft:simple_state_provider".equals(stateProviderType)) {
/* 141 */           if ("minecraft:sweet_berry_bush".equals(stateProviderStateName)) {
/* 142 */             return Optional.of("minecraft:patch_berry_bush");
/*     */           }
/*     */           
/* 145 */           if ("minecraft:cactus".equals(stateProviderStateName)) {
/* 146 */             return Optional.of("minecraft:patch_cactus");
/*     */           }
/* 148 */         } else if ("minecraft:weighted_state_provider".equals(stateProviderType) && (
/* 149 */           "minecraft:grass".equals(stateProviderFirstEntryName) || "minecraft:fern".equals(stateProviderFirstEntryName))) {
/* 150 */           return Optional.of("minecraft:patch_taiga_grass");
/*     */         }  }
/* 152 */       else if ("minecraft:block_pile".equals(string))
/* 153 */       { if ("minecraft:simple_state_provider".equals(stateProviderType) || "minecraft:rotated_block_provider".equals(stateProviderType))
/*     */         
/*     */         { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 164 */           if ("minecraft:hay_block".equals(stateProviderStateName)) {
/* 165 */             return Optional.of("minecraft:pile_hay");
/*     */           }
/*     */           
/* 168 */           if ("minecraft:melon".equals(stateProviderStateName)) {
/* 169 */             return Optional.of("minecraft:pile_melon");
/*     */           }
/*     */           
/* 172 */           if ("minecraft:snow".equals(stateProviderStateName))
/* 173 */             return Optional.of("minecraft:pile_snow");  } else if ("minecraft:weighted_state_provider".equals(stateProviderType)) { if ("minecraft:packed_ice".equals(stateProviderFirstEntryName) || "minecraft:blue_ice".equals(stateProviderFirstEntryName))
/*     */             return Optional.of("minecraft:pile_ice");  if ("minecraft:jack_o_lantern".equals(stateProviderFirstEntryName) || "minecraft:pumpkin".equals(stateProviderFirstEntryName))
/*     */             return Optional.of("minecraft:pile_pumpkin");  }
/*     */          }
/* 177 */       else { if ("minecraft:flower".equals(string)) {
/* 178 */           return Optional.of("minecraft:flower_plain");
/*     */         }
/*     */         
/* 181 */         if ("minecraft:tree".equals(string)) {
/* 182 */           if ("minecraft:acacia_foliage_placer".equals(foliagePlacerType)) {
/* 183 */             return Optional.of("minecraft:acacia");
/*     */           }
/*     */           
/* 186 */           if ("minecraft:blob_foliage_placer".equals(foliagePlacerType) && "minecraft:oak_leaves".equals(leavesProviderStateName)) {
/* 187 */             return Optional.of("minecraft:oak");
/*     */           }
/*     */           
/* 190 */           if ("minecraft:pine_foliage_placer".equals(foliagePlacerType)) {
/* 191 */             return Optional.of("minecraft:pine");
/*     */           }
/*     */           
/* 194 */           if ("minecraft:spruce_foliage_placer".equals(foliagePlacerType)) {
/* 195 */             return Optional.of("minecraft:spruce");
/*     */           }
/*     */         }  }
/*     */     
/*     */     }
/*     */     
/* 201 */     return Optional.empty();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\StructureFeatureChildrenPoolElementFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */