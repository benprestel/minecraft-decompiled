/*     */ package net.minecraft.network.listener;
/*     */ 
/*     */ import net.minecraft.network.NetworkPhase;
/*     */ import net.minecraft.network.packet.s2c.play.AdvancementUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEventS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.BossBarS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ChatSuggestionsS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ChunkBiomeDataS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ChunkLoadDistanceS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ChunkRenderDistanceCenterS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ChunkSentS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ClearTitleS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.CommandTreeS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.CooldownUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.CraftFailedResponseS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.DamageTiltS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.DebugSampleS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.DifficultyS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EndCombatS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EnterCombatS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EnterReconfigurationS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntitiesDestroyS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityAttachS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityAttributesS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityEquipmentUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityPositionS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityPositionSyncS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySetHeadYawS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityStatusEffectS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ExperienceBarUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ItemPickupAnimationS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.LookAtS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.MapUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.MoveMinecartAlongTrackS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.NbtQueryResponseS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.OpenHorseScreenS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.OpenWrittenBookS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ParticleS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerAbilitiesS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerActionResponseS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerListHeaderS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerRotationS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerSpawnPositionS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ProfilelessChatMessageS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ProjectilePowerS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.RecipeBookAddS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.RecipeBookRemoveS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.RecipeBookSettingsS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.RemoveEntityStatusEffectS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.RemoveMessageS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ScoreboardDisplayS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ScoreboardObjectiveUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ScoreboardScoreResetS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ScoreboardScoreUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ScreenHandlerPropertyUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SelectAdvancementTabS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ServerMetadataS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SetCameraEntityS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SetCursorItemS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SetPlayerInventoryS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SetTradeOffersS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SignEditorOpenS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SimulationDistanceS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.StartChunkSendS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.StatisticsS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.StopSoundS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SubtitleS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SynchronizeRecipesS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.TeamS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.TestInstanceBlockStatusS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.TickStepS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.TitleFadeS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.TitleS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.UpdateTickRateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.VehicleMoveS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WaypointS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderCenterChangedS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderInitializeS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderInterpolateSizeS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderSizeChangedS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderWarningBlocksChangedS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderWarningTimeChangedS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldEventS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface ClientPlayPacketListener
/*     */   extends ClientCommonPacketListener, ClientPingResultPacketListener
/*     */ {
/*     */   default NetworkPhase getPhase() {
/* 128 */     return NetworkPhase.PLAY;
/*     */   }
/*     */   
/*     */   void onEntitySpawn(EntitySpawnS2CPacket paramEntitySpawnS2CPacket);
/*     */   
/*     */   void onScoreboardObjectiveUpdate(ScoreboardObjectiveUpdateS2CPacket paramScoreboardObjectiveUpdateS2CPacket);
/*     */   
/*     */   void onEntityAnimation(EntityAnimationS2CPacket paramEntityAnimationS2CPacket);
/*     */   
/*     */   void onDamageTilt(DamageTiltS2CPacket paramDamageTiltS2CPacket);
/*     */   
/*     */   void onStatistics(StatisticsS2CPacket paramStatisticsS2CPacket);
/*     */   
/*     */   void onRecipeBookAdd(RecipeBookAddS2CPacket paramRecipeBookAddS2CPacket);
/*     */   
/*     */   void onRecipeBookRemove(RecipeBookRemoveS2CPacket paramRecipeBookRemoveS2CPacket);
/*     */   
/*     */   void onRecipeBookSettings(RecipeBookSettingsS2CPacket paramRecipeBookSettingsS2CPacket);
/*     */   
/*     */   void onBlockBreakingProgress(BlockBreakingProgressS2CPacket paramBlockBreakingProgressS2CPacket);
/*     */   
/*     */   void onSignEditorOpen(SignEditorOpenS2CPacket paramSignEditorOpenS2CPacket);
/*     */   
/*     */   void onBlockEntityUpdate(BlockEntityUpdateS2CPacket paramBlockEntityUpdateS2CPacket);
/*     */   
/*     */   void onBlockEvent(BlockEventS2CPacket paramBlockEventS2CPacket);
/*     */   
/*     */   void onBlockUpdate(BlockUpdateS2CPacket paramBlockUpdateS2CPacket);
/*     */   
/*     */   void onGameMessage(GameMessageS2CPacket paramGameMessageS2CPacket);
/*     */   
/*     */   void onChatMessage(ChatMessageS2CPacket paramChatMessageS2CPacket);
/*     */   
/*     */   void onProfilelessChatMessage(ProfilelessChatMessageS2CPacket paramProfilelessChatMessageS2CPacket);
/*     */   
/*     */   void onRemoveMessage(RemoveMessageS2CPacket paramRemoveMessageS2CPacket);
/*     */   
/*     */   void onChunkDeltaUpdate(ChunkDeltaUpdateS2CPacket paramChunkDeltaUpdateS2CPacket);
/*     */   
/*     */   void onMapUpdate(MapUpdateS2CPacket paramMapUpdateS2CPacket);
/*     */   
/*     */   void onCloseScreen(CloseScreenS2CPacket paramCloseScreenS2CPacket);
/*     */   
/*     */   void onInventory(InventoryS2CPacket paramInventoryS2CPacket);
/*     */   
/*     */   void onOpenHorseScreen(OpenHorseScreenS2CPacket paramOpenHorseScreenS2CPacket);
/*     */   
/*     */   void onScreenHandlerPropertyUpdate(ScreenHandlerPropertyUpdateS2CPacket paramScreenHandlerPropertyUpdateS2CPacket);
/*     */   
/*     */   void onScreenHandlerSlotUpdate(ScreenHandlerSlotUpdateS2CPacket paramScreenHandlerSlotUpdateS2CPacket);
/*     */   
/*     */   void onEntityStatus(EntityStatusS2CPacket paramEntityStatusS2CPacket);
/*     */   
/*     */   void onEntityAttach(EntityAttachS2CPacket paramEntityAttachS2CPacket);
/*     */   
/*     */   void onEntityPassengersSet(EntityPassengersSetS2CPacket paramEntityPassengersSetS2CPacket);
/*     */   
/*     */   void onExplosion(ExplosionS2CPacket paramExplosionS2CPacket);
/*     */   
/*     */   void onGameStateChange(GameStateChangeS2CPacket paramGameStateChangeS2CPacket);
/*     */   
/*     */   void onChunkData(ChunkDataS2CPacket paramChunkDataS2CPacket);
/*     */   
/*     */   void onChunkBiomeData(ChunkBiomeDataS2CPacket paramChunkBiomeDataS2CPacket);
/*     */   
/*     */   void onUnloadChunk(UnloadChunkS2CPacket paramUnloadChunkS2CPacket);
/*     */   
/*     */   void onWorldEvent(WorldEventS2CPacket paramWorldEventS2CPacket);
/*     */   
/*     */   void onGameJoin(GameJoinS2CPacket paramGameJoinS2CPacket);
/*     */   
/*     */   void onEntity(EntityS2CPacket paramEntityS2CPacket);
/*     */   
/*     */   void onMoveMinecartAlongTrack(MoveMinecartAlongTrackS2CPacket paramMoveMinecartAlongTrackS2CPacket);
/*     */   
/*     */   void onPlayerPositionLook(PlayerPositionLookS2CPacket paramPlayerPositionLookS2CPacket);
/*     */   
/*     */   void onPlayerRotation(PlayerRotationS2CPacket paramPlayerRotationS2CPacket);
/*     */   
/*     */   void onParticle(ParticleS2CPacket paramParticleS2CPacket);
/*     */   
/*     */   void onPlayerAbilities(PlayerAbilitiesS2CPacket paramPlayerAbilitiesS2CPacket);
/*     */   
/*     */   void onPlayerRemove(PlayerRemoveS2CPacket paramPlayerRemoveS2CPacket);
/*     */   
/*     */   void onPlayerList(PlayerListS2CPacket paramPlayerListS2CPacket);
/*     */   
/*     */   void onEntitiesDestroy(EntitiesDestroyS2CPacket paramEntitiesDestroyS2CPacket);
/*     */   
/*     */   void onRemoveEntityStatusEffect(RemoveEntityStatusEffectS2CPacket paramRemoveEntityStatusEffectS2CPacket);
/*     */   
/*     */   void onPlayerRespawn(PlayerRespawnS2CPacket paramPlayerRespawnS2CPacket);
/*     */   
/*     */   void onEntitySetHeadYaw(EntitySetHeadYawS2CPacket paramEntitySetHeadYawS2CPacket);
/*     */   
/*     */   void onUpdateSelectedSlot(UpdateSelectedSlotS2CPacket paramUpdateSelectedSlotS2CPacket);
/*     */   
/*     */   void onScoreboardDisplay(ScoreboardDisplayS2CPacket paramScoreboardDisplayS2CPacket);
/*     */   
/*     */   void onEntityTrackerUpdate(EntityTrackerUpdateS2CPacket paramEntityTrackerUpdateS2CPacket);
/*     */   
/*     */   void onEntityVelocityUpdate(EntityVelocityUpdateS2CPacket paramEntityVelocityUpdateS2CPacket);
/*     */   
/*     */   void onEntityEquipmentUpdate(EntityEquipmentUpdateS2CPacket paramEntityEquipmentUpdateS2CPacket);
/*     */   
/*     */   void onExperienceBarUpdate(ExperienceBarUpdateS2CPacket paramExperienceBarUpdateS2CPacket);
/*     */   
/*     */   void onHealthUpdate(HealthUpdateS2CPacket paramHealthUpdateS2CPacket);
/*     */   
/*     */   void onTeam(TeamS2CPacket paramTeamS2CPacket);
/*     */   
/*     */   void onScoreboardScoreUpdate(ScoreboardScoreUpdateS2CPacket paramScoreboardScoreUpdateS2CPacket);
/*     */   
/*     */   void onScoreboardScoreReset(ScoreboardScoreResetS2CPacket paramScoreboardScoreResetS2CPacket);
/*     */   
/*     */   void onPlayerSpawnPosition(PlayerSpawnPositionS2CPacket paramPlayerSpawnPositionS2CPacket);
/*     */   
/*     */   void onWorldTimeUpdate(WorldTimeUpdateS2CPacket paramWorldTimeUpdateS2CPacket);
/*     */   
/*     */   void onPlaySound(PlaySoundS2CPacket paramPlaySoundS2CPacket);
/*     */   
/*     */   void onPlaySoundFromEntity(PlaySoundFromEntityS2CPacket paramPlaySoundFromEntityS2CPacket);
/*     */   
/*     */   void onItemPickupAnimation(ItemPickupAnimationS2CPacket paramItemPickupAnimationS2CPacket);
/*     */   
/*     */   void onEntityPositionSync(EntityPositionSyncS2CPacket paramEntityPositionSyncS2CPacket);
/*     */   
/*     */   void onEntityPosition(EntityPositionS2CPacket paramEntityPositionS2CPacket);
/*     */   
/*     */   void onUpdateTickRate(UpdateTickRateS2CPacket paramUpdateTickRateS2CPacket);
/*     */   
/*     */   void onTickStep(TickStepS2CPacket paramTickStepS2CPacket);
/*     */   
/*     */   void onEntityAttributes(EntityAttributesS2CPacket paramEntityAttributesS2CPacket);
/*     */   
/*     */   void onEntityStatusEffect(EntityStatusEffectS2CPacket paramEntityStatusEffectS2CPacket);
/*     */   
/*     */   void onEndCombat(EndCombatS2CPacket paramEndCombatS2CPacket);
/*     */   
/*     */   void onEnterCombat(EnterCombatS2CPacket paramEnterCombatS2CPacket);
/*     */   
/*     */   void onDeathMessage(DeathMessageS2CPacket paramDeathMessageS2CPacket);
/*     */   
/*     */   void onDifficulty(DifficultyS2CPacket paramDifficultyS2CPacket);
/*     */   
/*     */   void onSetCameraEntity(SetCameraEntityS2CPacket paramSetCameraEntityS2CPacket);
/*     */   
/*     */   void onWorldBorderInitialize(WorldBorderInitializeS2CPacket paramWorldBorderInitializeS2CPacket);
/*     */   
/*     */   void onWorldBorderInterpolateSize(WorldBorderInterpolateSizeS2CPacket paramWorldBorderInterpolateSizeS2CPacket);
/*     */   
/*     */   void onWorldBorderSizeChanged(WorldBorderSizeChangedS2CPacket paramWorldBorderSizeChangedS2CPacket);
/*     */   
/*     */   void onWorldBorderWarningTimeChanged(WorldBorderWarningTimeChangedS2CPacket paramWorldBorderWarningTimeChangedS2CPacket);
/*     */   
/*     */   void onWorldBorderWarningBlocksChanged(WorldBorderWarningBlocksChangedS2CPacket paramWorldBorderWarningBlocksChangedS2CPacket);
/*     */   
/*     */   void onWorldBorderCenterChanged(WorldBorderCenterChangedS2CPacket paramWorldBorderCenterChangedS2CPacket);
/*     */   
/*     */   void onPlayerListHeader(PlayerListHeaderS2CPacket paramPlayerListHeaderS2CPacket);
/*     */   
/*     */   void onBossBar(BossBarS2CPacket paramBossBarS2CPacket);
/*     */   
/*     */   void onCooldownUpdate(CooldownUpdateS2CPacket paramCooldownUpdateS2CPacket);
/*     */   
/*     */   void onVehicleMove(VehicleMoveS2CPacket paramVehicleMoveS2CPacket);
/*     */   
/*     */   void onAdvancements(AdvancementUpdateS2CPacket paramAdvancementUpdateS2CPacket);
/*     */   
/*     */   void onSelectAdvancementTab(SelectAdvancementTabS2CPacket paramSelectAdvancementTabS2CPacket);
/*     */   
/*     */   void onCraftFailedResponse(CraftFailedResponseS2CPacket paramCraftFailedResponseS2CPacket);
/*     */   
/*     */   void onCommandTree(CommandTreeS2CPacket paramCommandTreeS2CPacket);
/*     */   
/*     */   void onStopSound(StopSoundS2CPacket paramStopSoundS2CPacket);
/*     */   
/*     */   void onCommandSuggestions(CommandSuggestionsS2CPacket paramCommandSuggestionsS2CPacket);
/*     */   
/*     */   void onSynchronizeRecipes(SynchronizeRecipesS2CPacket paramSynchronizeRecipesS2CPacket);
/*     */   
/*     */   void onLookAt(LookAtS2CPacket paramLookAtS2CPacket);
/*     */   
/*     */   void onNbtQueryResponse(NbtQueryResponseS2CPacket paramNbtQueryResponseS2CPacket);
/*     */   
/*     */   void onLightUpdate(LightUpdateS2CPacket paramLightUpdateS2CPacket);
/*     */   
/*     */   void onOpenWrittenBook(OpenWrittenBookS2CPacket paramOpenWrittenBookS2CPacket);
/*     */   
/*     */   void onOpenScreen(OpenScreenS2CPacket paramOpenScreenS2CPacket);
/*     */   
/*     */   void onSetTradeOffers(SetTradeOffersS2CPacket paramSetTradeOffersS2CPacket);
/*     */   
/*     */   void onChunkLoadDistance(ChunkLoadDistanceS2CPacket paramChunkLoadDistanceS2CPacket);
/*     */   
/*     */   void onSimulationDistance(SimulationDistanceS2CPacket paramSimulationDistanceS2CPacket);
/*     */   
/*     */   void onChunkRenderDistanceCenter(ChunkRenderDistanceCenterS2CPacket paramChunkRenderDistanceCenterS2CPacket);
/*     */   
/*     */   void onPlayerActionResponse(PlayerActionResponseS2CPacket paramPlayerActionResponseS2CPacket);
/*     */   
/*     */   void onOverlayMessage(OverlayMessageS2CPacket paramOverlayMessageS2CPacket);
/*     */   
/*     */   void onSubtitle(SubtitleS2CPacket paramSubtitleS2CPacket);
/*     */   
/*     */   void onTitle(TitleS2CPacket paramTitleS2CPacket);
/*     */   
/*     */   void onTitleFade(TitleFadeS2CPacket paramTitleFadeS2CPacket);
/*     */   
/*     */   void onTitleClear(ClearTitleS2CPacket paramClearTitleS2CPacket);
/*     */   
/*     */   void onServerMetadata(ServerMetadataS2CPacket paramServerMetadataS2CPacket);
/*     */   
/*     */   void onChatSuggestions(ChatSuggestionsS2CPacket paramChatSuggestionsS2CPacket);
/*     */   
/*     */   void onBundle(BundleS2CPacket paramBundleS2CPacket);
/*     */   
/*     */   void onEntityDamage(EntityDamageS2CPacket paramEntityDamageS2CPacket);
/*     */   
/*     */   void onEnterReconfiguration(EnterReconfigurationS2CPacket paramEnterReconfigurationS2CPacket);
/*     */   
/*     */   void onStartChunkSend(StartChunkSendS2CPacket paramStartChunkSendS2CPacket);
/*     */   
/*     */   void onChunkSent(ChunkSentS2CPacket paramChunkSentS2CPacket);
/*     */   
/*     */   void onDebugSample(DebugSampleS2CPacket paramDebugSampleS2CPacket);
/*     */   
/*     */   void onProjectilePower(ProjectilePowerS2CPacket paramProjectilePowerS2CPacket);
/*     */   
/*     */   void onSetCursorItem(SetCursorItemS2CPacket paramSetCursorItemS2CPacket);
/*     */   
/*     */   void onSetPlayerInventory(SetPlayerInventoryS2CPacket paramSetPlayerInventoryS2CPacket);
/*     */   
/*     */   void onTestInstanceBlockStatus(TestInstanceBlockStatusS2CPacket paramTestInstanceBlockStatusS2CPacket);
/*     */   
/*     */   void onWaypoint(WaypointS2CPacket paramWaypointS2CPacket);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\listener\ClientPlayPacketListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */