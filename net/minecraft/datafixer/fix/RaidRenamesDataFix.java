/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.FixUtil;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class RaidRenamesDataFix extends DataFix {
/*    */   public RaidRenamesDataFix(Schema outputSchema) {
/* 13 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 18 */     return fixTypeEverywhereTyped("RaidRenamesDataFix", getInputSchema().getType(TypeReferences.SAVED_DATA_RAIDS), typed -> typed.update(DSL.remainderFinder(), ()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Dynamic<?> fixRaidsData(Dynamic<?> dynamic) {
/* 26 */     return dynamic.renameAndFixField("Raids", "raids", raidsDynamic -> raidsDynamic.createList(raidsDynamic.asStream().map(RaidRenamesDataFix::fixRaid)))
/* 27 */       .renameField("Tick", "tick")
/* 28 */       .renameField("NextAvailableID", "next_id");
/*    */   }
/*    */   
/*    */   private static Dynamic<?> fixRaid(Dynamic<?> dynamic) {
/* 32 */     return FixUtil.consolidateBlockPos(dynamic, "CX", "CY", "CZ", "center")
/* 33 */       .renameField("Id", "id")
/* 34 */       .renameField("Started", "started")
/* 35 */       .renameField("Active", "active")
/* 36 */       .renameField("TicksActive", "ticks_active")
/* 37 */       .renameField("BadOmenLevel", "raid_omen_level")
/* 38 */       .renameField("GroupsSpawned", "groups_spawned")
/* 39 */       .renameField("PreRaidTicks", "cooldown_ticks")
/* 40 */       .renameField("PostRaidTicks", "post_raid_ticks")
/* 41 */       .renameField("TotalHealth", "total_health")
/* 42 */       .renameField("NumGroups", "group_count")
/* 43 */       .renameField("Status", "status")
/* 44 */       .renameField("HeroesOfTheVillage", "heroes_of_the_village");
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RaidRenamesDataFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */