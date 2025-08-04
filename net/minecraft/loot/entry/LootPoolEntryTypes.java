/*    */ package net.minecraft.loot.entry;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class LootPoolEntryTypes {
/*    */   public static final Codec<LootPoolEntry> CODEC = Registries.LOOT_POOL_ENTRY_TYPE.getCodec().dispatch(LootPoolEntry::getType, LootPoolEntryType::codec);
/*    */   public static final LootPoolEntryType EMPTY = register("empty", (MapCodec)EmptyEntry.CODEC);
/*    */   public static final LootPoolEntryType ITEM = register("item", (MapCodec)ItemEntry.CODEC);
/*    */   public static final LootPoolEntryType LOOT_TABLE = register("loot_table", (MapCodec)LootTableEntry.CODEC);
/*    */   public static final LootPoolEntryType DYNAMIC = register("dynamic", (MapCodec)DynamicEntry.CODEC);
/*    */   public static final LootPoolEntryType TAG = register("tag", (MapCodec)TagEntry.CODEC);
/*    */   public static final LootPoolEntryType ALTERNATIVES = register("alternatives", (MapCodec)AlternativeEntry.CODEC);
/*    */   public static final LootPoolEntryType SEQUENCE = register("sequence", (MapCodec)SequenceEntry.CODEC);
/*    */   public static final LootPoolEntryType GROUP = register("group", (MapCodec)GroupEntry.CODEC);
/*    */   
/*    */   private static LootPoolEntryType register(String id, MapCodec<? extends LootPoolEntry> codec) {
/* 21 */     return (LootPoolEntryType)Registry.register(Registries.LOOT_POOL_ENTRY_TYPE, Identifier.ofVanilla(id), new LootPoolEntryType(codec));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\LootPoolEntryTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */