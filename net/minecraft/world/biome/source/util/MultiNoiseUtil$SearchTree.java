/*     */ package net.minecraft.world.biome.source.util;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.Arrays;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.util.math.MathHelper;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SearchTree<T>
/*     */ {
/*     */   private static final int MAX_NODES_FOR_SIMPLE_TREE = 6;
/*     */   private final TreeNode<T> firstNode;
/*     */   private final ThreadLocal<TreeLeafNode<T>> previousResultNode;
/*     */   
/*     */   private SearchTree(TreeNode<T> firstNode) {
/* 385 */     this.previousResultNode = new ThreadLocal<>(); this.firstNode = firstNode;
/*     */   }
/*     */   
/*     */   public static <T> SearchTree<T> create(List<Pair<MultiNoiseUtil.NoiseHypercube, T>> entries) {
/* 389 */     if (entries.isEmpty()) {
/* 390 */       throw new IllegalArgumentException("Need at least one value to build the search tree.");
/*     */     }
/* 392 */     int i = ((MultiNoiseUtil.NoiseHypercube)((Pair)entries.get(0)).getFirst()).getParameters().size();
/* 393 */     if (i != 7) {
/* 394 */       throw new IllegalStateException("Expecting parameter space to be 7, got " + i);
/*     */     }
/*     */     
/* 397 */     List<TreeLeafNode<T>> list = (List<TreeLeafNode<T>>)entries.stream().map(entry -> new TreeLeafNode((MultiNoiseUtil.NoiseHypercube)entry.getFirst(), entry.getSecond())).collect(Collectors.toCollection(java.util.ArrayList::new));
/*     */     
/* 399 */     return new SearchTree<>(createNode(i, (List)list));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> TreeNode<T> createNode(int parameterNumber, List<? extends TreeNode<T>> subTree) {
/* 405 */     if (subTree.isEmpty())
/* 406 */       throw new IllegalStateException("Need at least one child to build a node"); 
/* 407 */     if (subTree.size() == 1)
/* 408 */       return subTree.get(0); 
/* 409 */     if (subTree.size() <= 6) {
/* 410 */       subTree.sort(Comparator.comparingLong(node -> {
/*     */               long l = 0L;
/*     */               
/*     */               for (int j = 0; j < i; j++) {
/*     */                 MultiNoiseUtil.ParameterRange parameterRange = node.parameters[j];
/*     */                 
/*     */                 l += Math.abs((parameterRange.min() + parameterRange.max()) / 2L);
/*     */               } 
/*     */               return l;
/*     */             }));
/* 420 */       return new TreeBranchNode<>(subTree);
/*     */     } 
/* 422 */     long l = Long.MAX_VALUE;
/* 423 */     int i = -1;
/* 424 */     List<TreeBranchNode<T>> list = null;
/*     */     
/* 426 */     for (int j = 0; j < parameterNumber; j++) {
/* 427 */       sortTree(subTree, parameterNumber, j, false);
/* 428 */       List<TreeBranchNode<T>> list2 = getBatchedTree(subTree);
/* 429 */       long m = 0L;
/*     */       
/* 431 */       for (TreeBranchNode<T> treeBranchNode : list2) {
/* 432 */         m += getRangeLengthSum(treeBranchNode.parameters);
/*     */       }
/*     */       
/* 435 */       if (l > m) {
/* 436 */         l = m;
/* 437 */         i = j;
/* 438 */         list = list2;
/*     */       } 
/*     */     } 
/*     */     
/* 442 */     sortTree((List)list, parameterNumber, i, true);
/*     */ 
/*     */     
/* 445 */     return new TreeBranchNode<>((List<? extends TreeNode<T>>)list.stream().map(node -> createNode(i, Arrays.asList((TreeNode<?>[])node.subTree))).collect(Collectors.toList()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> void sortTree(List<? extends TreeNode<T>> subTree, int parameterNumber, int currentParameter, boolean abs) {
/* 452 */     Comparator<TreeNode<T>> comparator = createNodeComparator(currentParameter, abs);
/*     */     
/* 454 */     for (int i = 1; i < parameterNumber; i++) {
/* 455 */       comparator = comparator.thenComparing((Comparator)createNodeComparator((currentParameter + i) % parameterNumber, abs));
/*     */     }
/*     */     
/* 458 */     subTree.sort(comparator);
/*     */   }
/*     */   
/*     */   private static <T> Comparator<TreeNode<T>> createNodeComparator(int currentParameter, boolean abs) {
/* 462 */     return Comparator.comparingLong(treeNode -> {
/*     */           MultiNoiseUtil.ParameterRange parameterRange = treeNode.parameters[i];
/*     */           long l = (parameterRange.min() + parameterRange.max()) / 2L;
/*     */           return bl ? Math.abs(l) : l;
/*     */         });
/*     */   }
/*     */   
/*     */   private static <T> List<TreeBranchNode<T>> getBatchedTree(List<? extends TreeNode<T>> nodes) {
/* 470 */     List<TreeBranchNode<T>> list = Lists.newArrayList();
/* 471 */     List<TreeNode<T>> list2 = Lists.newArrayList();
/* 472 */     int i = (int)Math.pow(6.0D, Math.floor(Math.log(nodes.size() - 0.01D) / Math.log(6.0D)));
/*     */     
/* 474 */     for (TreeNode<T> treeNode : nodes) {
/* 475 */       list2.add(treeNode);
/* 476 */       if (list2.size() >= i) {
/* 477 */         list.add(new TreeBranchNode<>(list2));
/* 478 */         list2 = Lists.newArrayList();
/*     */       } 
/*     */     } 
/*     */     
/* 482 */     if (!list2.isEmpty()) {
/* 483 */       list.add(new TreeBranchNode<>(list2));
/*     */     }
/*     */     
/* 486 */     return list;
/*     */   }
/*     */   
/*     */   private static long getRangeLengthSum(MultiNoiseUtil.ParameterRange[] parameters) {
/* 490 */     long l = 0L;
/*     */     
/* 492 */     for (MultiNoiseUtil.ParameterRange parameterRange : parameters) {
/* 493 */       l += Math.abs(parameterRange.max() - parameterRange.min());
/*     */     }
/*     */     
/* 496 */     return l;
/*     */   }
/*     */   
/*     */   static <T> List<MultiNoiseUtil.ParameterRange> getEnclosingParameters(List<? extends TreeNode<T>> subTree) {
/* 500 */     if (subTree.isEmpty()) {
/* 501 */       throw new IllegalArgumentException("SubTree needs at least one child");
/*     */     }
/* 503 */     int i = 7;
/* 504 */     List<MultiNoiseUtil.ParameterRange> list = Lists.newArrayList();
/*     */     
/* 506 */     for (int j = 0; j < 7; j++) {
/* 507 */       list.add((MultiNoiseUtil.ParameterRange)null);
/*     */     }
/*     */     
/* 510 */     for (TreeNode<T> treeNode : subTree) {
/* 511 */       for (int k = 0; k < 7; k++) {
/* 512 */         list.set(k, treeNode.parameters[k].combine(list.get(k)));
/*     */       }
/*     */     } 
/*     */     
/* 516 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public T get(MultiNoiseUtil.NoiseValuePoint point, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) {
/* 521 */     long[] ls = point.getNoiseValueList();
/* 522 */     TreeLeafNode<T> treeLeafNode = this.firstNode.getResultingNode(ls, this.previousResultNode.get(), distanceFunction);
/*     */     
/* 524 */     this.previousResultNode.set(treeLeafNode);
/* 525 */     return treeLeafNode.value;
/*     */   }
/*     */   
/*     */   private static final class TreeBranchNode<T> extends TreeNode<T> {
/*     */     final MultiNoiseUtil.SearchTree.TreeNode<T>[] subTree;
/*     */     
/*     */     protected TreeBranchNode(List<? extends MultiNoiseUtil.SearchTree.TreeNode<T>> list) {
/* 532 */       this(MultiNoiseUtil.SearchTree.getEnclosingParameters(list), list);
/*     */     }
/*     */     
/*     */     protected TreeBranchNode(List<MultiNoiseUtil.ParameterRange> parameters, List<? extends MultiNoiseUtil.SearchTree.TreeNode<T>> subTree) {
/* 536 */       super(parameters);
/* 537 */       this.subTree = subTree.<MultiNoiseUtil.SearchTree.TreeNode<T>>toArray((MultiNoiseUtil.SearchTree.TreeNode<T>[])new MultiNoiseUtil.SearchTree.TreeNode[0]);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected MultiNoiseUtil.SearchTree.TreeLeafNode<T> getResultingNode(long[] otherParameters, @Nullable MultiNoiseUtil.SearchTree.TreeLeafNode<T> alternative, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) {
/* 544 */       long l = (alternative == null) ? Long.MAX_VALUE : distanceFunction.getDistance(alternative, otherParameters);
/* 545 */       MultiNoiseUtil.SearchTree.TreeLeafNode<T> treeLeafNode = alternative;
/*     */       
/* 547 */       for (MultiNoiseUtil.SearchTree.TreeNode<T> treeNode : this.subTree) {
/* 548 */         long m = distanceFunction.getDistance(treeNode, otherParameters);
/* 549 */         if (l > m) {
/* 550 */           MultiNoiseUtil.SearchTree.TreeLeafNode<T> treeLeafNode2 = treeNode.getResultingNode(otherParameters, treeLeafNode, distanceFunction);
/* 551 */           long n = (treeNode == treeLeafNode2) ? m : distanceFunction.getDistance(treeLeafNode2, otherParameters);
/* 552 */           if (l > n) {
/* 553 */             l = n;
/* 554 */             treeLeafNode = treeLeafNode2;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 559 */       return treeLeafNode;
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class TreeLeafNode<T> extends TreeNode<T> {
/*     */     final T value;
/*     */     
/*     */     TreeLeafNode(MultiNoiseUtil.NoiseHypercube parameters, T value) {
/* 567 */       super(parameters.getParameters());
/* 568 */       this.value = value;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected TreeLeafNode<T> getResultingNode(long[] otherParameters, @Nullable TreeLeafNode<T> alternative, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) {
/* 575 */       return this;
/*     */     }
/*     */   }
/*     */   
/*     */   static abstract class TreeNode<T> {
/*     */     protected final MultiNoiseUtil.ParameterRange[] parameters;
/*     */     
/*     */     protected TreeNode(List<MultiNoiseUtil.ParameterRange> parameters) {
/* 583 */       this.parameters = parameters.<MultiNoiseUtil.ParameterRange>toArray(new MultiNoiseUtil.ParameterRange[0]);
/*     */     }
/*     */ 
/*     */     
/*     */     protected abstract MultiNoiseUtil.SearchTree.TreeLeafNode<T> getResultingNode(long[] param2ArrayOflong, @Nullable MultiNoiseUtil.SearchTree.TreeLeafNode<T> param2TreeLeafNode, MultiNoiseUtil.NodeDistanceFunction<T> param2NodeDistanceFunction);
/*     */ 
/*     */     
/*     */     protected long getSquaredDistance(long[] otherParameters) {
/* 591 */       long l = 0L;
/*     */       
/* 593 */       for (int i = 0; i < 7; i++) {
/* 594 */         l += MathHelper.square(this.parameters[i].getDistance(otherParameters[i]));
/*     */       }
/*     */       
/* 597 */       return l;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 601 */       return Arrays.toString((Object[])this.parameters);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\sourc\\util\MultiNoiseUtil$SearchTree.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */