/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.ints.IntSet;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.util.math.WordPackedArray;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class LeavesLogFixer
/*     */   extends LeavesFix.ListFixer
/*     */ {
/*     */   private static final String PERSISTENT = "persistent";
/*     */   private static final String DECAYABLE = "decayable";
/*     */   private static final String DISTANCE = "distance";
/*     */   @Nullable
/*     */   private IntSet leafIndices;
/*     */   @Nullable
/*     */   private IntSet logIndices;
/*     */   @Nullable
/*     */   private Int2IntMap leafStates;
/*     */   
/*     */   public LeavesLogFixer(Typed<?> typed, Schema schema) {
/* 242 */     super(typed, schema);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean computeIsFixed() {
/* 247 */     this.leafIndices = (IntSet)new IntOpenHashSet();
/* 248 */     this.logIndices = (IntSet)new IntOpenHashSet();
/* 249 */     this.leafStates = (Int2IntMap)new Int2IntOpenHashMap();
/*     */     
/* 251 */     for (int i = 0; i < this.properties.size(); i++) {
/* 252 */       Dynamic<?> dynamic = this.properties.get(i);
/* 253 */       String string = dynamic.get("Name").asString("");
/* 254 */       if (LeavesFix.LEAVES_MAP.containsKey(string)) {
/* 255 */         boolean bl = Objects.equals(dynamic.get("Properties").get("decayable").asString(""), "false");
/* 256 */         this.leafIndices.add(i);
/* 257 */         this.leafStates.put(computeFlags(string, bl, 7), i);
/* 258 */         this.properties.set(i, createLeafProperties(dynamic, string, bl, 7));
/*     */       } 
/*     */       
/* 261 */       if (LeavesFix.LOGS_MAP.contains(string)) {
/* 262 */         this.logIndices.add(i);
/*     */       }
/*     */     } 
/*     */     
/* 266 */     return (this.leafIndices.isEmpty() && this.logIndices.isEmpty());
/*     */   }
/*     */   
/*     */   private Dynamic<?> createLeafProperties(Dynamic<?> tag, String name, boolean persistent, int distance) {
/* 270 */     Dynamic<?> dynamic = tag.emptyMap();
/* 271 */     dynamic = dynamic.set("persistent", dynamic.createString(persistent ? "true" : "false"));
/* 272 */     dynamic = dynamic.set("distance", dynamic.createString(Integer.toString(distance)));
/* 273 */     dynamic2 = tag.emptyMap();
/* 274 */     dynamic2 = dynamic2.set("Properties", dynamic);
/* 275 */     return dynamic2.set("Name", dynamic2.createString(name));
/*     */   }
/*     */   
/*     */   public boolean isLog(int index) {
/* 279 */     return this.logIndices.contains(index);
/*     */   }
/*     */   
/*     */   public boolean isLeaf(int index) {
/* 283 */     return this.leafIndices.contains(index);
/*     */   }
/*     */   
/*     */   int getDistanceToLog(int index) {
/* 287 */     return isLog(index) ? 0 : Integer.parseInt(((Dynamic)this.properties.get(index)).get("Properties").get("distance").asString(""));
/*     */   }
/*     */   
/*     */   void computeLeafStates(int packedLocalPos, int propertyIndex, int distance) {
/* 291 */     Dynamic<?> dynamic = this.properties.get(propertyIndex);
/* 292 */     String string = dynamic.get("Name").asString("");
/* 293 */     boolean bl = Objects.equals(dynamic.get("Properties").get("persistent").asString(""), "true");
/* 294 */     int i = computeFlags(string, bl, distance);
/* 295 */     if (!this.leafStates.containsKey(i)) {
/* 296 */       int k = this.properties.size();
/* 297 */       this.leafIndices.add(k);
/* 298 */       this.leafStates.put(i, k);
/* 299 */       this.properties.add(createLeafProperties(dynamic, string, bl, distance));
/*     */     } 
/*     */     
/* 302 */     int j = this.leafStates.get(i);
/* 303 */     if (1 << this.blockStateMap.getUnitSize() <= j) {
/* 304 */       WordPackedArray wordPackedArray = new WordPackedArray(this.blockStateMap.getUnitSize() + 1, 4096);
/*     */       
/* 306 */       for (int k = 0; k < 4096; k++) {
/* 307 */         wordPackedArray.set(k, this.blockStateMap.get(k));
/*     */       }
/*     */       
/* 310 */       this.blockStateMap = wordPackedArray;
/*     */     } 
/*     */     
/* 313 */     this.blockStateMap.set(packedLocalPos, j);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\LeavesFix$LeavesLogFixer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */