/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.BitSet;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.datafixer.FixUtil;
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
/*     */ class Mapping
/*     */ {
/*     */   private static void skull(Map<String, Dynamic<?>> map, int id, String entity, String type) {
/* 590 */     map.put("" + id + "north", FixUtil.createBlockState("minecraft:" + entity + "_wall_" + type, Map.of("facing", "north")));
/* 591 */     map.put("" + id + "east", FixUtil.createBlockState("minecraft:" + entity + "_wall_" + type, Map.of("facing", "east")));
/* 592 */     map.put("" + id + "south", FixUtil.createBlockState("minecraft:" + entity + "_wall_" + type, Map.of("facing", "south")));
/* 593 */     map.put("" + id + "west", FixUtil.createBlockState("minecraft:" + entity + "_wall_" + type, Map.of("facing", "west")));
/*     */     
/* 595 */     for (int i = 0; i < 16; i++) {
/* 596 */       map.put("" + id + id, FixUtil.createBlockState("minecraft:" + entity + "_" + type, Map.of("rotation", String.valueOf(i))));
/*     */     }
/*     */   }
/*     */   
/*     */   private static void door(Map<String, Dynamic<?>> map, String id) {
/* 601 */     String string = "minecraft:" + id;
/* 602 */     map.put("minecraft:" + id + "eastlowerleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "left", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 606 */     map.put("minecraft:" + id + "eastlowerleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "left", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 610 */     map.put("minecraft:" + id + "eastlowerlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "left", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 614 */     map.put("minecraft:" + id + "eastlowerlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "left", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 618 */     map.put("minecraft:" + id + "eastlowerrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "right", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 622 */     map.put("minecraft:" + id + "eastlowerrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "right", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 626 */     map.put("minecraft:" + id + "eastlowerrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "right", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 630 */     map.put("minecraft:" + id + "eastlowerrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "lower", "hinge", "right", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 634 */     map.put("minecraft:" + id + "eastupperleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "left", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 638 */     map.put("minecraft:" + id + "eastupperleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "left", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 642 */     map.put("minecraft:" + id + "eastupperlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "left", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 646 */     map.put("minecraft:" + id + "eastupperlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "left", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 650 */     map.put("minecraft:" + id + "eastupperrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "right", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 654 */     map.put("minecraft:" + id + "eastupperrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "right", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 658 */     map.put("minecraft:" + id + "eastupperrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "right", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 662 */     map.put("minecraft:" + id + "eastupperrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "east", "half", "upper", "hinge", "right", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 666 */     map.put("minecraft:" + id + "northlowerleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "left", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 670 */     map.put("minecraft:" + id + "northlowerleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "left", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 674 */     map.put("minecraft:" + id + "northlowerlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "left", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 678 */     map.put("minecraft:" + id + "northlowerlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "left", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 682 */     map.put("minecraft:" + id + "northlowerrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "right", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 686 */     map.put("minecraft:" + id + "northlowerrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "right", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 690 */     map.put("minecraft:" + id + "northlowerrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "right", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 694 */     map.put("minecraft:" + id + "northlowerrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "lower", "hinge", "right", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 698 */     map.put("minecraft:" + id + "northupperleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "left", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 702 */     map.put("minecraft:" + id + "northupperleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "left", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 706 */     map.put("minecraft:" + id + "northupperlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "left", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 710 */     map.put("minecraft:" + id + "northupperlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "left", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 714 */     map.put("minecraft:" + id + "northupperrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "right", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 718 */     map.put("minecraft:" + id + "northupperrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "right", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 722 */     map.put("minecraft:" + id + "northupperrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "right", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 726 */     map.put("minecraft:" + id + "northupperrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "north", "half", "upper", "hinge", "right", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 730 */     map.put("minecraft:" + id + "southlowerleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "left", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 734 */     map.put("minecraft:" + id + "southlowerleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "left", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 738 */     map.put("minecraft:" + id + "southlowerlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "left", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 742 */     map.put("minecraft:" + id + "southlowerlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "left", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 746 */     map.put("minecraft:" + id + "southlowerrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "right", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 750 */     map.put("minecraft:" + id + "southlowerrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "right", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 754 */     map.put("minecraft:" + id + "southlowerrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "right", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 758 */     map.put("minecraft:" + id + "southlowerrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "lower", "hinge", "right", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 762 */     map.put("minecraft:" + id + "southupperleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "left", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 766 */     map.put("minecraft:" + id + "southupperleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "left", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 770 */     map.put("minecraft:" + id + "southupperlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "left", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 774 */     map.put("minecraft:" + id + "southupperlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "left", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 778 */     map.put("minecraft:" + id + "southupperrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "right", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 782 */     map.put("minecraft:" + id + "southupperrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "right", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 786 */     map.put("minecraft:" + id + "southupperrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "right", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 790 */     map.put("minecraft:" + id + "southupperrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "south", "half", "upper", "hinge", "right", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 794 */     map.put("minecraft:" + id + "westlowerleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "left", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 798 */     map.put("minecraft:" + id + "westlowerleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "left", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 802 */     map.put("minecraft:" + id + "westlowerlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "left", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 806 */     map.put("minecraft:" + id + "westlowerlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "left", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 810 */     map.put("minecraft:" + id + "westlowerrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "right", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 814 */     map.put("minecraft:" + id + "westlowerrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "right", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 818 */     map.put("minecraft:" + id + "westlowerrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "right", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 822 */     map.put("minecraft:" + id + "westlowerrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "lower", "hinge", "right", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 826 */     map.put("minecraft:" + id + "westupperleftfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "left", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 830 */     map.put("minecraft:" + id + "westupperleftfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "left", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 834 */     map.put("minecraft:" + id + "westupperlefttruefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "left", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 838 */     map.put("minecraft:" + id + "westupperlefttruetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "left", "open", "true", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 842 */     map.put("minecraft:" + id + "westupperrightfalsefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "right", "open", "false", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 846 */     map.put("minecraft:" + id + "westupperrightfalsetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "right", "open", "false", "powered", "true")));
/*     */ 
/*     */ 
/*     */     
/* 850 */     map.put("minecraft:" + id + "westupperrighttruefalse", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "right", "open", "true", "powered", "false")));
/*     */ 
/*     */ 
/*     */     
/* 854 */     map.put("minecraft:" + id + "westupperrighttruetrue", FixUtil.createBlockState(string, Map.of("facing", "west", "half", "upper", "hinge", "right", "open", "true", "powered", "true")));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void bed(Map<String, Dynamic<?>> map, int id, String color) {
/* 861 */     map.put("southfalsefoot" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "south", "occupied", "false", "part", "foot")));
/* 862 */     map.put("westfalsefoot" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "west", "occupied", "false", "part", "foot")));
/* 863 */     map.put("northfalsefoot" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "north", "occupied", "false", "part", "foot")));
/* 864 */     map.put("eastfalsefoot" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "east", "occupied", "false", "part", "foot")));
/* 865 */     map.put("southfalsehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "south", "occupied", "false", "part", "head")));
/* 866 */     map.put("westfalsehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "west", "occupied", "false", "part", "head")));
/* 867 */     map.put("northfalsehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "north", "occupied", "false", "part", "head")));
/* 868 */     map.put("eastfalsehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "east", "occupied", "false", "part", "head")));
/* 869 */     map.put("southtruehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "south", "occupied", "true", "part", "head")));
/* 870 */     map.put("westtruehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "west", "occupied", "true", "part", "head")));
/* 871 */     map.put("northtruehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "north", "occupied", "true", "part", "head")));
/* 872 */     map.put("easttruehead" + id, FixUtil.createBlockState("minecraft:" + color + "_bed", Map.of("facing", "east", "occupied", "true", "part", "head")));
/*     */   }
/*     */   
/*     */   private static void banner(Map<String, Dynamic<?>> map, int id, String color) {
/* 876 */     for (int i = 0; i < 16; i++) {
/* 877 */       map.put("" + i + "_" + i, FixUtil.createBlockState("minecraft:" + color + "_banner", Map.of("rotation", String.valueOf(i))));
/*     */     }
/*     */     
/* 880 */     map.put("north_" + id, FixUtil.createBlockState("minecraft:" + color + "_wall_banner", Map.of("facing", "north")));
/* 881 */     map.put("south_" + id, FixUtil.createBlockState("minecraft:" + color + "_wall_banner", Map.of("facing", "south")));
/* 882 */     map.put("west_" + id, FixUtil.createBlockState("minecraft:" + color + "_wall_banner", Map.of("facing", "west")));
/* 883 */     map.put("east_" + id, FixUtil.createBlockState("minecraft:" + color + "_wall_banner", Map.of("facing", "east")));
/*     */   }
/*     */ 
/*     */   
/* 887 */   static final BitSet field_52401 = new BitSet(256); static final BitSet field_52402 = new BitSet(256); static final Dynamic<?> PUMPKIN_STATE = FixUtil.createBlockState("minecraft:pumpkin"); static final Dynamic<?> SNOWY_PODZOL_STATE = FixUtil.createBlockState("minecraft:podzol", Map.of("snowy", "true")); static final Dynamic<?> SNOWY_GRASS_BLOCK_STATE = FixUtil.createBlockState("minecraft:grass_block", Map.of("snowy", "true")); static final Dynamic<?> SNOWY_MYCELIUM_STATE = FixUtil.createBlockState("minecraft:mycelium", Map.of("snowy", "true")); static final Dynamic<?> UPPER_HALF_SUNFLOWER_STATE = FixUtil.createBlockState("minecraft:sunflower", Map.of("half", "upper")); static final Dynamic<?> UPPER_HALF_LILAC_STATE = FixUtil.createBlockState("minecraft:lilac", Map.of("half", "upper")); static final Dynamic<?> UPPER_HALF_TALL_GRASS_STATE = FixUtil.createBlockState("minecraft:tall_grass", Map.of("half", "upper")); static final Dynamic<?> UPPER_HALF_LARGE_FERN_STATE = FixUtil.createBlockState("minecraft:large_fern", Map.of("half", "upper")); static final Dynamic<?> UPPER_HALF_ROSE_BUSH_STATE = FixUtil.createBlockState("minecraft:rose_bush", Map.of("half", "upper")); static final Dynamic<?> UPPER_HALF_PEONY_STATE = FixUtil.createBlockState("minecraft:peony", Map.of("half", "upper")); static final Map<String, Dynamic<?>> PLANT_TO_FLOWER_POT_STATES; static final Map<String, Dynamic<?>> SKULL_IDS_TO_STATES; static final Map<String, Dynamic<?>> DOOR_IDS_TO_STATES; static final Map<String, Dynamic<?>> NOTE_BLOCK_IDS_TO_STATES; private static final Int2ObjectMap<String> COLORS_BY_IDS; static final Map<String, Dynamic<?>> BED_IDS_TO_STATES; static final Map<String, Dynamic<?>> BANNER_IDS_TO_STATES; static { PLANT_TO_FLOWER_POT_STATES = (Map<String, Dynamic<?>>)DataFixUtils.make(Maps.newHashMap(), map -> { map.put("minecraft:air0", FixUtil.createBlockState("minecraft:flower_pot")); map.put("minecraft:red_flower0", FixUtil.createBlockState("minecraft:potted_poppy")); map.put("minecraft:red_flower1", FixUtil.createBlockState("minecraft:potted_blue_orchid")); map.put("minecraft:red_flower2", FixUtil.createBlockState("minecraft:potted_allium")); map.put("minecraft:red_flower3", FixUtil.createBlockState("minecraft:potted_azure_bluet")); map.put("minecraft:red_flower4", FixUtil.createBlockState("minecraft:potted_red_tulip")); map.put("minecraft:red_flower5", FixUtil.createBlockState("minecraft:potted_orange_tulip")); map.put("minecraft:red_flower6", FixUtil.createBlockState("minecraft:potted_white_tulip")); map.put("minecraft:red_flower7", FixUtil.createBlockState("minecraft:potted_pink_tulip")); map.put("minecraft:red_flower8", FixUtil.createBlockState("minecraft:potted_oxeye_daisy")); map.put("minecraft:yellow_flower0", FixUtil.createBlockState("minecraft:potted_dandelion")); map.put("minecraft:sapling0", FixUtil.createBlockState("minecraft:potted_oak_sapling")); map.put("minecraft:sapling1", FixUtil.createBlockState("minecraft:potted_spruce_sapling")); map.put("minecraft:sapling2", FixUtil.createBlockState("minecraft:potted_birch_sapling")); map.put("minecraft:sapling3", FixUtil.createBlockState("minecraft:potted_jungle_sapling")); map.put("minecraft:sapling4", FixUtil.createBlockState("minecraft:potted_acacia_sapling")); map.put("minecraft:sapling5", FixUtil.createBlockState("minecraft:potted_dark_oak_sapling")); map.put("minecraft:red_mushroom0", FixUtil.createBlockState("minecraft:potted_red_mushroom")); map.put("minecraft:brown_mushroom0", FixUtil.createBlockState("minecraft:potted_brown_mushroom")); map.put("minecraft:deadbush0", FixUtil.createBlockState("minecraft:potted_dead_bush")); map.put("minecraft:tallgrass2", FixUtil.createBlockState("minecraft:potted_fern")); map.put("minecraft:cactus0", FixUtil.createBlockState("minecraft:potted_cactus")); }); SKULL_IDS_TO_STATES = (Map<String, Dynamic<?>>)DataFixUtils.make(Maps.newHashMap(), map -> { skull(map, 0, "skeleton", "skull"); skull(map, 1, "wither_skeleton", "skull"); skull(map, 2, "zombie", "head"); skull(map, 3, "player", "head"); skull(map, 4, "creeper", "head"); skull(map, 5, "dragon", "head"); }); DOOR_IDS_TO_STATES = (Map<String, Dynamic<?>>)DataFixUtils.make(Maps.newHashMap(), map -> { door(map, "oak_door"); door(map, "iron_door"); door(map, "spruce_door"); door(map, "birch_door"); door(map, "jungle_door"); door(map, "acacia_door"); door(map, "dark_oak_door"); }); NOTE_BLOCK_IDS_TO_STATES = (Map<String, Dynamic<?>>)DataFixUtils.make(Maps.newHashMap(), map -> { for (int i = 0; i < 26; i++) { map.put("true" + i, FixUtil.createBlockState("minecraft:note_block", Map.of("powered", "true", "note", String.valueOf(i)))); map.put("false" + i, FixUtil.createBlockState("minecraft:note_block", Map.of("powered", "false", "note", String.valueOf(i)))); }  }); COLORS_BY_IDS = (Int2ObjectMap<String>)DataFixUtils.make(new Int2ObjectOpenHashMap(), map -> { map.put(0, "white"); map.put(1, "orange"); map.put(2, "magenta"); map.put(3, "light_blue"); map.put(4, "yellow"); map.put(5, "lime"); map.put(6, "pink"); map.put(7, "gray"); map.put(8, "light_gray"); map.put(9, "cyan"); map.put(10, "purple"); map.put(11, "blue"); map.put(12, "brown"); map.put(13, "green"); map.put(14, "red"); map.put(15, "black"); }); BED_IDS_TO_STATES = (Map<String, Dynamic<?>>)DataFixUtils.make(Maps.newHashMap(), map -> { ObjectIterator<Int2ObjectMap.Entry<String>> objectIterator = COLORS_BY_IDS.int2ObjectEntrySet().iterator(); while (objectIterator.hasNext()) { Int2ObjectMap.Entry<String> entry = objectIterator.next(); if (!Objects.equals(entry.getValue(), "red")) bed(map, entry.getIntKey(), (String)entry.getValue());  }  }); BANNER_IDS_TO_STATES = (Map<String, Dynamic<?>>)DataFixUtils.make(Maps.newHashMap(), map -> { ObjectIterator<Int2ObjectMap.Entry<String>> objectIterator = COLORS_BY_IDS.int2ObjectEntrySet().iterator(); while (objectIterator.hasNext()) { Int2ObjectMap.Entry<String> entry = objectIterator.next(); if (!Objects.equals(entry.getValue(), "white")) banner(map, 15 - entry.getIntKey(), (String)entry.getValue());  }  }); field_52402.set(2);
/* 888 */     field_52402.set(3);
/* 889 */     field_52402.set(110);
/* 890 */     field_52402.set(140);
/* 891 */     field_52402.set(144);
/* 892 */     field_52402.set(25);
/* 893 */     field_52402.set(86);
/* 894 */     field_52402.set(26);
/* 895 */     field_52402.set(176);
/* 896 */     field_52402.set(177);
/* 897 */     field_52402.set(175);
/* 898 */     field_52402.set(64);
/* 899 */     field_52402.set(71);
/* 900 */     field_52402.set(193);
/* 901 */     field_52402.set(194);
/* 902 */     field_52402.set(195);
/* 903 */     field_52402.set(196);
/* 904 */     field_52402.set(197);
/* 905 */     field_52401.set(54);
/* 906 */     field_52401.set(146);
/* 907 */     field_52401.set(25);
/* 908 */     field_52401.set(26);
/* 909 */     field_52401.set(51);
/* 910 */     field_52401.set(53);
/* 911 */     field_52401.set(67);
/* 912 */     field_52401.set(108);
/* 913 */     field_52401.set(109);
/* 914 */     field_52401.set(114);
/* 915 */     field_52401.set(128);
/* 916 */     field_52401.set(134);
/* 917 */     field_52401.set(135);
/* 918 */     field_52401.set(136);
/* 919 */     field_52401.set(156);
/* 920 */     field_52401.set(163);
/* 921 */     field_52401.set(164);
/* 922 */     field_52401.set(180);
/* 923 */     field_52401.set(203);
/* 924 */     field_52401.set(55);
/* 925 */     field_52401.set(85);
/* 926 */     field_52401.set(113);
/* 927 */     field_52401.set(188);
/* 928 */     field_52401.set(189);
/* 929 */     field_52401.set(190);
/* 930 */     field_52401.set(191);
/* 931 */     field_52401.set(192);
/* 932 */     field_52401.set(93);
/* 933 */     field_52401.set(94);
/* 934 */     field_52401.set(101);
/* 935 */     field_52401.set(102);
/* 936 */     field_52401.set(160);
/* 937 */     field_52401.set(106);
/* 938 */     field_52401.set(107);
/* 939 */     field_52401.set(183);
/* 940 */     field_52401.set(184);
/* 941 */     field_52401.set(185);
/* 942 */     field_52401.set(186);
/* 943 */     field_52401.set(187);
/* 944 */     field_52401.set(132);
/* 945 */     field_52401.set(139);
/* 946 */     field_52401.set(199); }
/* 947 */    static final Dynamic<?> AIR_STATE = FixUtil.createBlockState("minecraft:air");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChunkPalettedStorageFix$Mapping.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */