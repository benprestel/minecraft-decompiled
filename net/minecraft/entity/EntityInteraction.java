/*    */ package net.minecraft.entity;
/*    */ 
/*    */ public interface EntityInteraction {
/*    */   public static final EntityInteraction ZOMBIE_VILLAGER_CURED = create("zombie_villager_cured");
/*    */   public static final EntityInteraction GOLEM_KILLED = create("golem_killed");
/*    */   public static final EntityInteraction VILLAGER_HURT = create("villager_hurt");
/*    */   public static final EntityInteraction VILLAGER_KILLED = create("villager_killed");
/*    */   public static final EntityInteraction TRADE = create("trade");
/*    */   
/*    */   static EntityInteraction create(String key) {
/* 11 */     return new EntityInteraction(key) {
/*    */         public String toString() {
/* 13 */           return this.field_17066;
/*    */         }
/*    */       };
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EntityInteraction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */