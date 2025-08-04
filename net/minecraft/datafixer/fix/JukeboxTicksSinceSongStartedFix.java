/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class JukeboxTicksSinceSongStartedFix extends ChoiceFix {
/*    */   public JukeboxTicksSinceSongStartedFix(Schema outputSchema) {
/* 11 */     super(outputSchema, false, "JukeboxTicksSinceSongStartedFix", TypeReferences.BLOCK_ENTITY, "minecraft:jukebox");
/*    */   }
/*    */   
/*    */   public Dynamic<?> fixTicksSinceSongStarted(Dynamic<?> dynamic) {
/* 15 */     long l = dynamic.get("TickCount").asLong(0L) - dynamic.get("RecordStartTick").asLong(0L);
/* 16 */     Dynamic<?> dynamic2 = dynamic.remove("IsPlaying").remove("TickCount").remove("RecordStartTick");
/* 17 */     return (l > 0L) ? dynamic2.set("ticks_since_song_started", dynamic.createLong(l)) : dynamic2;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 22 */     return inputTyped.update(DSL.remainderFinder(), this::fixTicksSinceSongStarted);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\JukeboxTicksSinceSongStartedFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */