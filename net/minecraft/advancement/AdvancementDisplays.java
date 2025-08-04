/*    */ package net.minecraft.advancement;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.Stack;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Predicate;
/*    */ 
/*    */ public class AdvancementDisplays {
/*    */   private static final int DISPLAY_DEPTH = 2;
/*    */   
/*    */   private static Status getStatus(Advancement advancement, boolean force) {
/* 12 */     Optional<AdvancementDisplay> optional = advancement.display();
/* 13 */     if (optional.isEmpty())
/* 14 */       return Status.HIDE; 
/* 15 */     if (force) {
/* 16 */       return Status.SHOW;
/*    */     }
/* 18 */     return ((AdvancementDisplay)optional.get()).isHidden() ? Status.HIDE : Status.NO_CHANGE;
/*    */   }
/*    */ 
/*    */   
/*    */   private static boolean shouldDisplay(Stack<Status> statuses) {
/* 23 */     for (int i = 0; i <= 2; i++) {
/* 24 */       Status status = (Status)statuses.peek(i);
/* 25 */       if (status == Status.SHOW) {
/* 26 */         return true;
/*    */       }
/*    */       
/* 29 */       if (status == Status.HIDE) {
/* 30 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 34 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static boolean shouldDisplay(PlacedAdvancement advancement, Stack<Status> statuses, Predicate<PlacedAdvancement> donePredicate, ResultConsumer consumer) {
/* 43 */     boolean bl = donePredicate.test(advancement);
/* 44 */     Status status = getStatus(advancement.getAdvancement(), bl);
/* 45 */     boolean bl2 = bl;
/* 46 */     statuses.push(status);
/*    */     
/* 48 */     for (PlacedAdvancement placedAdvancement : advancement.getChildren()) {
/* 49 */       bl2 |= shouldDisplay(placedAdvancement, statuses, donePredicate, consumer);
/*    */     }
/*    */     
/* 52 */     boolean bl3 = (bl2 || shouldDisplay(statuses));
/* 53 */     statuses.pop();
/* 54 */     consumer.accept(advancement, bl3);
/* 55 */     return bl2;
/*    */   }
/*    */   
/*    */   public static void calculateDisplay(PlacedAdvancement advancement, Predicate<PlacedAdvancement> donePredicate, ResultConsumer consumer) {
/* 59 */     PlacedAdvancement placedAdvancement = advancement.getRoot();
/* 60 */     ObjectArrayList objectArrayList = new ObjectArrayList();
/*    */     
/* 62 */     for (int i = 0; i <= 2; i++) {
/* 63 */       objectArrayList.push(Status.NO_CHANGE);
/*    */     }
/*    */     
/* 66 */     shouldDisplay(placedAdvancement, (Stack<Status>)objectArrayList, donePredicate, consumer);
/*    */   }
/*    */   
/*    */   private enum Status {
/*    */     SHOW, HIDE, NO_CHANGE;
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface ResultConsumer {
/*    */     void accept(PlacedAdvancement param1PlacedAdvancement, boolean param1Boolean);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\AdvancementDisplays.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */