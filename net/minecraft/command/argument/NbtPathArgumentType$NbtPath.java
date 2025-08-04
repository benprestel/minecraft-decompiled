/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.nbt.AbstractNbtList;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NbtPath
/*     */ {
/*     */   private final String string;
/*     */   private final Object2IntMap<NbtPathArgumentType.PathNode> nodeEndIndices;
/*     */   private final NbtPathArgumentType.PathNode[] nodes;
/*     */   public static final Codec<NbtPath> CODEC;
/*     */   
/*     */   public static NbtPath parse(String path) throws CommandSyntaxException {
/* 552 */     return (new NbtPathArgumentType()).parse(new StringReader(path));
/*     */   }
/*     */   
/*     */   public NbtPath(String string, NbtPathArgumentType.PathNode[] nodes, Object2IntMap<NbtPathArgumentType.PathNode> nodeEndIndices) {
/* 556 */     this.string = string;
/* 557 */     this.nodes = nodes;
/* 558 */     this.nodeEndIndices = nodeEndIndices;
/*     */   }
/*     */   
/*     */   public List<NbtElement> get(NbtElement element) throws CommandSyntaxException {
/* 562 */     List<NbtElement> list = Collections.singletonList(element);
/*     */     
/* 564 */     for (NbtPathArgumentType.PathNode pathNode : this.nodes) {
/* 565 */       list = pathNode.get(list);
/* 566 */       if (list.isEmpty()) {
/* 567 */         throw createNothingFoundException(pathNode);
/*     */       }
/*     */     } 
/*     */     
/* 571 */     return list;
/*     */   }
/*     */   
/*     */   public int count(NbtElement element) {
/* 575 */     List<NbtElement> list = Collections.singletonList(element);
/*     */     
/* 577 */     for (NbtPathArgumentType.PathNode pathNode : this.nodes) {
/* 578 */       list = pathNode.get(list);
/* 579 */       if (list.isEmpty()) {
/* 580 */         return 0;
/*     */       }
/*     */     } 
/*     */     
/* 584 */     return list.size();
/*     */   }
/*     */   
/*     */   private List<NbtElement> getTerminals(NbtElement start) throws CommandSyntaxException {
/* 588 */     List<NbtElement> list = Collections.singletonList(start);
/*     */     
/* 590 */     for (int i = 0; i < this.nodes.length - 1; i++) {
/* 591 */       NbtPathArgumentType.PathNode pathNode = this.nodes[i];
/* 592 */       int j = i + 1;
/* 593 */       Objects.requireNonNull(this.nodes[j]); list = pathNode.getOrInit(list, this.nodes[j]::init);
/* 594 */       if (list.isEmpty()) {
/* 595 */         throw createNothingFoundException(pathNode);
/*     */       }
/*     */     } 
/*     */     
/* 599 */     return list;
/*     */   }
/*     */   
/*     */   public List<NbtElement> getOrInit(NbtElement element, Supplier<NbtElement> source) throws CommandSyntaxException {
/* 603 */     List<NbtElement> list = getTerminals(element);
/* 604 */     NbtPathArgumentType.PathNode pathNode = this.nodes[this.nodes.length - 1];
/* 605 */     return pathNode.getOrInit(list, source);
/*     */   }
/*     */   
/*     */   private static int forEach(List<NbtElement> elements, Function<NbtElement, Integer> operation) {
/* 609 */     return ((Integer)elements.stream().<Integer>map(operation).reduce(Integer.valueOf(0), (a, b) -> Integer.valueOf(a.intValue() + b.intValue()))).intValue();
/*     */   }
/*     */   
/*     */   public static boolean isTooDeep(NbtElement element, int depth) {
/* 613 */     if (depth >= 512) {
/* 614 */       return true;
/*     */     }
/* 616 */     if (element instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)element;
/* 617 */       for (NbtElement nbtElement : nbtCompound.values()) {
/* 618 */         if (isTooDeep(nbtElement, depth + 1)) {
/* 619 */           return true;
/*     */         }
/*     */       }  }
/* 622 */     else if (element instanceof NbtList) { NbtList nbtList = (NbtList)element;
/* 623 */       for (NbtElement nbtElement : nbtList) {
/* 624 */         if (isTooDeep(nbtElement, depth + 1)) {
/* 625 */           return true;
/*     */         }
/*     */       }  }
/*     */ 
/*     */     
/* 630 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int put(NbtElement element, NbtElement source) throws CommandSyntaxException {
/* 635 */     if (isTooDeep(source, getDepth())) {
/* 636 */       throw NbtPathArgumentType.TOO_DEEP_EXCEPTION.create();
/*     */     }
/* 638 */     NbtElement nbtElement = source.copy();
/* 639 */     List<NbtElement> list = getTerminals(element);
/* 640 */     if (list.isEmpty()) {
/* 641 */       return 0;
/*     */     }
/* 643 */     NbtPathArgumentType.PathNode pathNode = this.nodes[this.nodes.length - 1];
/* 644 */     MutableBoolean mutableBoolean = new MutableBoolean(false);
/* 645 */     return forEach(list, nbt -> Integer.valueOf(pathNode.set(nbt, ())));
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
/*     */   private int getDepth() {
/* 658 */     return this.nodes.length;
/*     */   }
/*     */   
/*     */   public int insert(int index, NbtCompound compound, List<NbtElement> elements) throws CommandSyntaxException {
/* 662 */     List<NbtElement> list = new ArrayList<>(elements.size());
/*     */     
/* 664 */     for (NbtElement nbtElement : elements) {
/* 665 */       NbtElement nbtElement2 = nbtElement.copy();
/* 666 */       list.add(nbtElement2);
/* 667 */       if (isTooDeep(nbtElement2, getDepth())) {
/* 668 */         throw NbtPathArgumentType.TOO_DEEP_EXCEPTION.create();
/*     */       }
/*     */     } 
/*     */     
/* 672 */     Collection<NbtElement> collection = getOrInit((NbtElement)compound, NbtList::new);
/* 673 */     int i = 0;
/* 674 */     boolean bl = false;
/*     */     
/* 676 */     for (NbtElement nbtElement3 : collection) {
/* 677 */       AbstractNbtList abstractNbtList; if (nbtElement3 instanceof AbstractNbtList) { abstractNbtList = (AbstractNbtList)nbtElement3; }
/* 678 */       else { throw NbtPathArgumentType.EXPECTED_LIST_EXCEPTION.create(nbtElement3); }
/*     */ 
/*     */       
/* 681 */       boolean bl2 = false;
/* 682 */       int j = (index < 0) ? (abstractNbtList.size() + index + 1) : index;
/*     */       
/* 684 */       for (NbtElement nbtElement4 : list) {
/*     */         try {
/* 686 */           if (abstractNbtList.addElement(j, bl ? nbtElement4.copy() : nbtElement4)) {
/* 687 */             j++;
/* 688 */             bl2 = true;
/*     */           } 
/* 690 */         } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/* 691 */           throw NbtPathArgumentType.INVALID_INDEX_EXCEPTION.create(Integer.valueOf(j));
/*     */         } 
/*     */       } 
/*     */       
/* 695 */       bl = true;
/* 696 */       i += bl2 ? 1 : 0;
/*     */     } 
/*     */     
/* 699 */     return i;
/*     */   }
/*     */   
/*     */   public int remove(NbtElement element) {
/* 703 */     List<NbtElement> list = Collections.singletonList(element);
/*     */     
/* 705 */     for (int i = 0; i < this.nodes.length - 1; i++) {
/* 706 */       list = this.nodes[i].get(list);
/*     */     }
/*     */     
/* 709 */     NbtPathArgumentType.PathNode pathNode = this.nodes[this.nodes.length - 1];
/* 710 */     Objects.requireNonNull(pathNode); return forEach(list, pathNode::clear);
/*     */   }
/*     */   
/*     */   private CommandSyntaxException createNothingFoundException(NbtPathArgumentType.PathNode node) {
/* 714 */     int i = this.nodeEndIndices.getInt(node);
/* 715 */     return NbtPathArgumentType.NOTHING_FOUND_EXCEPTION.create(this.string.substring(0, i));
/*     */   }
/*     */   
/*     */   public String toString() {
/* 719 */     return this.string;
/*     */   }
/*     */   
/*     */   public String getString() {
/* 723 */     return this.string;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = Codec.STRING.comapFlatMap(path -> {
/*     */           try {
/*     */             NbtPath nbtPath = (new NbtPathArgumentType()).parse(new StringReader(path));
/*     */             return (Function)DataResult.success(nbtPath);
/*     */           } catch (CommandSyntaxException commandSyntaxException) {
/*     */             return (Function)DataResult.error(());
/*     */           } 
/*     */         }NbtPath::getString);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\NbtPathArgumentType$NbtPath.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */