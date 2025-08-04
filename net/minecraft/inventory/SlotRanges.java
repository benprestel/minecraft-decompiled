/*    */ package net.minecraft.inventory;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*    */ import it.unimi.dsi.fastutil.ints.IntList;
/*    */ import it.unimi.dsi.fastutil.ints.IntLists;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.Util;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ public class SlotRanges
/*    */ {
/*    */   private static final List<SlotRange> SLOT_RANGES;
/* 47 */   public static final Codec<SlotRange> CODEC = StringIdentifiable.createBasicCodec(() -> (SlotRange[])SLOT_RANGES.<SlotRange>toArray(new SlotRange[0])); private static final Function<String, SlotRange> FROM_NAME; static { SLOT_RANGES = (List<SlotRange>)Util.make(new ArrayList(), list -> { createAndAdd(list, "contents", 0); createAndAdd(list, "container.", 0, 54); createAndAdd(list, "hotbar.", 0, 9); createAndAdd(list, "inventory.", 9, 27); createAndAdd(list, "enderchest.", 200, 27); createAndAdd(list, "villager.", 300, 8); createAndAdd(list, "horse.", 500, 15); int i = EquipmentSlot.MAINHAND.getOffsetEntitySlotId(98); int j = EquipmentSlot.OFFHAND.getOffsetEntitySlotId(98); createAndAdd(list, "weapon", i); createAndAdd(list, "weapon.mainhand", i); createAndAdd(list, "weapon.offhand", j); createAndAdd(list, "weapon.*", new int[] { i, j }); i = EquipmentSlot.HEAD.getOffsetEntitySlotId(100); j = EquipmentSlot.CHEST.getOffsetEntitySlotId(100); int k = EquipmentSlot.LEGS.getOffsetEntitySlotId(100); int l = EquipmentSlot.FEET.getOffsetEntitySlotId(100); int m = EquipmentSlot.BODY.getOffsetEntitySlotId(105); createAndAdd(list, "armor.head", i); createAndAdd(list, "armor.chest", j); createAndAdd(list, "armor.legs", k); createAndAdd(list, "armor.feet", l); createAndAdd(list, "armor.body", m); createAndAdd(list, "armor.*", new int[] { i, j, k, l, m }); createAndAdd(list, "saddle", EquipmentSlot.SADDLE.getOffsetEntitySlotId(106)); createAndAdd(list, "horse.chest", 499); createAndAdd(list, "player.cursor", 499); createAndAdd(list, "player.crafting.", 500, 4);
/* 48 */         }); } static { FROM_NAME = StringIdentifiable.createMapper((StringIdentifiable[])SLOT_RANGES.<SlotRange>toArray(new SlotRange[0]), name -> name); }
/*    */   
/*    */   private static SlotRange create(String name, int slotId) {
/* 51 */     return SlotRange.create(name, IntLists.singleton(slotId));
/*    */   }
/*    */   
/*    */   private static SlotRange create(String name, IntList slotIds) {
/* 55 */     return SlotRange.create(name, IntLists.unmodifiable(slotIds));
/*    */   }
/*    */   
/*    */   private static SlotRange create(String name, int... slotIds) {
/* 59 */     return SlotRange.create(name, IntList.of(slotIds));
/*    */   }
/*    */   
/*    */   private static void createAndAdd(List<SlotRange> list, String name, int slotId) {
/* 63 */     list.add(create(name, slotId));
/*    */   }
/*    */   
/*    */   private static void createAndAdd(List<SlotRange> list, String baseName, int firstSlotId, int slotCount) {
/* 67 */     IntArrayList intArrayList = new IntArrayList(slotCount);
/*    */     
/* 69 */     for (int i = 0; i < slotCount; i++) {
/* 70 */       int j = firstSlotId + i;
/* 71 */       list.add(create(baseName + baseName, j));
/* 72 */       intArrayList.add(j);
/*    */     } 
/*    */     
/* 75 */     list.add(create(baseName + "*", (IntList)intArrayList));
/*    */   }
/*    */   
/*    */   private static void createAndAdd(List<SlotRange> list, String name, int... slots) {
/* 79 */     list.add(create(name, slots));
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public static SlotRange fromName(String name) {
/* 84 */     return FROM_NAME.apply(name);
/*    */   }
/*    */   
/*    */   public static Stream<String> streamNames() {
/* 88 */     return SLOT_RANGES.stream().map(StringIdentifiable::asString);
/*    */   }
/*    */   
/*    */   public static Stream<String> streamSingleSlotNames() {
/* 92 */     return SLOT_RANGES.stream().filter(slotRange -> (slotRange.getSlotCount() == 1)).map(StringIdentifiable::asString);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\SlotRanges.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */