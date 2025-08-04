/*    */ package net.minecraft.item;
/*    */ 
/*    */ import java.util.Collection;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.DebugStickStateComponent;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class DebugStickItem extends Item {
/*    */   public DebugStickItem(Item.Settings settings) {
/* 24 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canMine(ItemStack stack, BlockState state, World world, BlockPos pos, LivingEntity user) {
/* 29 */     if (!world.isClient && user instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)user;
/* 30 */       use(playerEntity, state, (WorldAccess)world, pos, false, stack); }
/*    */ 
/*    */     
/* 33 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 38 */     PlayerEntity playerEntity = context.getPlayer();
/* 39 */     World world = context.getWorld();
/* 40 */     if (!world.isClient && playerEntity != null) {
/* 41 */       BlockPos blockPos = context.getBlockPos();
/* 42 */       if (!use(playerEntity, world.getBlockState(blockPos), (WorldAccess)world, blockPos, true, context.getStack())) {
/* 43 */         return (ActionResult)ActionResult.FAIL;
/*    */       }
/*    */     } 
/*    */     
/* 47 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */   
/*    */   private boolean use(PlayerEntity player, BlockState state, WorldAccess world, BlockPos pos, boolean update, ItemStack stack) {
/* 51 */     if (!player.isCreativeLevelTwoOp()) {
/* 52 */       return false;
/*    */     }
/* 54 */     RegistryEntry<Block> registryEntry = state.getRegistryEntry();
/* 55 */     StateManager<Block, BlockState> stateManager = ((Block)registryEntry.value()).getStateManager();
/* 56 */     Collection<Property<?>> collection = stateManager.getProperties();
/* 57 */     if (collection.isEmpty()) {
/* 58 */       sendMessage(player, (Text)Text.translatable(this.translationKey + ".empty", new Object[] { registryEntry.getIdAsString() }));
/* 59 */       return false;
/*    */     } 
/* 61 */     DebugStickStateComponent debugStickStateComponent = (DebugStickStateComponent)stack.get(DataComponentTypes.DEBUG_STICK_STATE);
/* 62 */     if (debugStickStateComponent == null) {
/* 63 */       return false;
/*    */     }
/* 65 */     Property<?> property = (Property)debugStickStateComponent.properties().get(registryEntry);
/* 66 */     if (update) {
/* 67 */       if (property == null) {
/* 68 */         property = collection.iterator().next();
/*    */       }
/*    */       
/* 71 */       BlockState blockState = cycle(state, property, player.shouldCancelInteraction());
/* 72 */       world.setBlockState(pos, blockState, 18);
/* 73 */       sendMessage(player, (Text)Text.translatable(this.translationKey + ".update", new Object[] { property.getName(), getValueString(blockState, property) }));
/*    */     } else {
/* 75 */       property = cycle((Iterable)collection, property, player.shouldCancelInteraction());
/* 76 */       stack.set(DataComponentTypes.DEBUG_STICK_STATE, debugStickStateComponent.with(registryEntry, property));
/* 77 */       sendMessage(player, (Text)Text.translatable(this.translationKey + ".select", new Object[] { property.getName(), getValueString(state, property) }));
/*    */     } 
/*    */     
/* 80 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static <T extends Comparable<T>> BlockState cycle(BlockState state, Property<T> property, boolean inverse) {
/* 87 */     return (BlockState)state.with(property, cycle(property.getValues(), state.get(property), inverse));
/*    */   }
/*    */   
/*    */   private static <T> T cycle(Iterable<T> elements, @Nullable T current, boolean inverse) {
/* 91 */     return inverse ? (T)Util.previous(elements, current) : (T)Util.next(elements, current);
/*    */   }
/*    */   
/*    */   private static void sendMessage(PlayerEntity player, Text message) {
/* 95 */     ((ServerPlayerEntity)player).sendMessageToClient(message, true);
/*    */   }
/*    */   
/*    */   private static <T extends Comparable<T>> String getValueString(BlockState state, Property<T> property) {
/* 99 */     return property.name(state.get(property));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\DebugStickItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */