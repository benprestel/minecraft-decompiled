/*    */ package net.minecraft.network.listener;
/*    */ 
/*    */ import net.minecraft.network.NetworkPhase;
/*    */ import net.minecraft.network.packet.c2s.play.AcknowledgeChunksC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.AcknowledgeReconfigurationC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.AdvancementTabC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.BoatPaddleStateC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.BookUpdateC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.BundleItemSelectedC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.ButtonClickC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.ChangeGameModeC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.ChatCommandSignedC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.CraftRequestC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.CreativeInventoryActionC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.DebugSampleSubscriptionC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.JigsawGeneratingC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.MessageAcknowledgmentC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.PickItemFromBlockC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.PickItemFromEntityC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.PlayerLoadedC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.PlayerSessionC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.QueryBlockNbtC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.QueryEntityNbtC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.RecipeBookDataC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.RecipeCategoryOptionsC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.RenameItemC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.RequestCommandCompletionsC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.SelectMerchantTradeC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.SetTestBlockC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.SlotChangedStateC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.SpectatorTeleportC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.TestInstanceBlockActionC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.UpdateBeaconC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.UpdateCommandBlockC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.UpdateCommandBlockMinecartC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.UpdateDifficultyC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.UpdateDifficultyLockC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.UpdateJigsawC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.UpdatePlayerAbilitiesC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.UpdateSignC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.UpdateStructureBlockC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface ServerPlayPacketListener
/*    */   extends ServerCommonPacketListener, ServerQueryPingPacketListener
/*    */ {
/*    */   default NetworkPhase getPhase() {
/* 66 */     return NetworkPhase.PLAY;
/*    */   }
/*    */   
/*    */   void onHandSwing(HandSwingC2SPacket paramHandSwingC2SPacket);
/*    */   
/*    */   void onChatMessage(ChatMessageC2SPacket paramChatMessageC2SPacket);
/*    */   
/*    */   void onCommandExecution(CommandExecutionC2SPacket paramCommandExecutionC2SPacket);
/*    */   
/*    */   void onChatCommandSigned(ChatCommandSignedC2SPacket paramChatCommandSignedC2SPacket);
/*    */   
/*    */   void onMessageAcknowledgment(MessageAcknowledgmentC2SPacket paramMessageAcknowledgmentC2SPacket);
/*    */   
/*    */   void onClientStatus(ClientStatusC2SPacket paramClientStatusC2SPacket);
/*    */   
/*    */   void onButtonClick(ButtonClickC2SPacket paramButtonClickC2SPacket);
/*    */   
/*    */   void onClickSlot(ClickSlotC2SPacket paramClickSlotC2SPacket);
/*    */   
/*    */   void onCraftRequest(CraftRequestC2SPacket paramCraftRequestC2SPacket);
/*    */   
/*    */   void onCloseHandledScreen(CloseHandledScreenC2SPacket paramCloseHandledScreenC2SPacket);
/*    */   
/*    */   void onPlayerInteractEntity(PlayerInteractEntityC2SPacket paramPlayerInteractEntityC2SPacket);
/*    */   
/*    */   void onPlayerMove(PlayerMoveC2SPacket paramPlayerMoveC2SPacket);
/*    */   
/*    */   void onUpdatePlayerAbilities(UpdatePlayerAbilitiesC2SPacket paramUpdatePlayerAbilitiesC2SPacket);
/*    */   
/*    */   void onPlayerAction(PlayerActionC2SPacket paramPlayerActionC2SPacket);
/*    */   
/*    */   void onClientCommand(ClientCommandC2SPacket paramClientCommandC2SPacket);
/*    */   
/*    */   void onPlayerInput(PlayerInputC2SPacket paramPlayerInputC2SPacket);
/*    */   
/*    */   void onUpdateSelectedSlot(UpdateSelectedSlotC2SPacket paramUpdateSelectedSlotC2SPacket);
/*    */   
/*    */   void onCreativeInventoryAction(CreativeInventoryActionC2SPacket paramCreativeInventoryActionC2SPacket);
/*    */   
/*    */   void onUpdateSign(UpdateSignC2SPacket paramUpdateSignC2SPacket);
/*    */   
/*    */   void onPlayerInteractBlock(PlayerInteractBlockC2SPacket paramPlayerInteractBlockC2SPacket);
/*    */   
/*    */   void onPlayerInteractItem(PlayerInteractItemC2SPacket paramPlayerInteractItemC2SPacket);
/*    */   
/*    */   void onSpectatorTeleport(SpectatorTeleportC2SPacket paramSpectatorTeleportC2SPacket);
/*    */   
/*    */   void onBoatPaddleState(BoatPaddleStateC2SPacket paramBoatPaddleStateC2SPacket);
/*    */   
/*    */   void onVehicleMove(VehicleMoveC2SPacket paramVehicleMoveC2SPacket);
/*    */   
/*    */   void onTeleportConfirm(TeleportConfirmC2SPacket paramTeleportConfirmC2SPacket);
/*    */   
/*    */   void onPlayerLoaded(PlayerLoadedC2SPacket paramPlayerLoadedC2SPacket);
/*    */   
/*    */   void onRecipeBookData(RecipeBookDataC2SPacket paramRecipeBookDataC2SPacket);
/*    */   
/*    */   void onBundleItemSelected(BundleItemSelectedC2SPacket paramBundleItemSelectedC2SPacket);
/*    */   
/*    */   void onRecipeCategoryOptions(RecipeCategoryOptionsC2SPacket paramRecipeCategoryOptionsC2SPacket);
/*    */   
/*    */   void onAdvancementTab(AdvancementTabC2SPacket paramAdvancementTabC2SPacket);
/*    */   
/*    */   void onRequestCommandCompletions(RequestCommandCompletionsC2SPacket paramRequestCommandCompletionsC2SPacket);
/*    */   
/*    */   void onUpdateCommandBlock(UpdateCommandBlockC2SPacket paramUpdateCommandBlockC2SPacket);
/*    */   
/*    */   void onUpdateCommandBlockMinecart(UpdateCommandBlockMinecartC2SPacket paramUpdateCommandBlockMinecartC2SPacket);
/*    */   
/*    */   void onPickItemFromBlock(PickItemFromBlockC2SPacket paramPickItemFromBlockC2SPacket);
/*    */   
/*    */   void onPickItemFromEntity(PickItemFromEntityC2SPacket paramPickItemFromEntityC2SPacket);
/*    */   
/*    */   void onRenameItem(RenameItemC2SPacket paramRenameItemC2SPacket);
/*    */   
/*    */   void onUpdateBeacon(UpdateBeaconC2SPacket paramUpdateBeaconC2SPacket);
/*    */   
/*    */   void onUpdateStructureBlock(UpdateStructureBlockC2SPacket paramUpdateStructureBlockC2SPacket);
/*    */   
/*    */   void onSetTestBlock(SetTestBlockC2SPacket paramSetTestBlockC2SPacket);
/*    */   
/*    */   void onTestInstanceBlockAction(TestInstanceBlockActionC2SPacket paramTestInstanceBlockActionC2SPacket);
/*    */   
/*    */   void onSelectMerchantTrade(SelectMerchantTradeC2SPacket paramSelectMerchantTradeC2SPacket);
/*    */   
/*    */   void onBookUpdate(BookUpdateC2SPacket paramBookUpdateC2SPacket);
/*    */   
/*    */   void onQueryEntityNbt(QueryEntityNbtC2SPacket paramQueryEntityNbtC2SPacket);
/*    */   
/*    */   void onSlotChangedState(SlotChangedStateC2SPacket paramSlotChangedStateC2SPacket);
/*    */   
/*    */   void onQueryBlockNbt(QueryBlockNbtC2SPacket paramQueryBlockNbtC2SPacket);
/*    */   
/*    */   void onUpdateJigsaw(UpdateJigsawC2SPacket paramUpdateJigsawC2SPacket);
/*    */   
/*    */   void onJigsawGenerating(JigsawGeneratingC2SPacket paramJigsawGeneratingC2SPacket);
/*    */   
/*    */   void onUpdateDifficulty(UpdateDifficultyC2SPacket paramUpdateDifficultyC2SPacket);
/*    */   
/*    */   void onChangeGameMode(ChangeGameModeC2SPacket paramChangeGameModeC2SPacket);
/*    */   
/*    */   void onUpdateDifficultyLock(UpdateDifficultyLockC2SPacket paramUpdateDifficultyLockC2SPacket);
/*    */   
/*    */   void onPlayerSession(PlayerSessionC2SPacket paramPlayerSessionC2SPacket);
/*    */   
/*    */   void onAcknowledgeReconfiguration(AcknowledgeReconfigurationC2SPacket paramAcknowledgeReconfigurationC2SPacket);
/*    */   
/*    */   void onAcknowledgeChunks(AcknowledgeChunksC2SPacket paramAcknowledgeChunksC2SPacket);
/*    */   
/*    */   void onDebugSampleSubscription(DebugSampleSubscriptionC2SPacket paramDebugSampleSubscriptionC2SPacket);
/*    */   
/*    */   void onClientTickEnd(ClientTickEndC2SPacket paramClientTickEndC2SPacket);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\listener\ServerPlayPacketListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */