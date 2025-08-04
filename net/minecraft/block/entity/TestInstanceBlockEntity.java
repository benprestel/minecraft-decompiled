/*     */ package net.minecraft.block.entity;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function6;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Path;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.data.DataWriter;
/*     */ import net.minecraft.data.dev.NbtProvider;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.structure.StructurePlacementData;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.test.GameTestState;
/*     */ import net.minecraft.test.RuntimeTestInstances;
/*     */ import net.minecraft.test.TestAttemptConfig;
/*     */ import net.minecraft.test.TestInstance;
/*     */ import net.minecraft.test.TestInstanceUtil;
/*     */ import net.minecraft.test.TestManager;
/*     */ import net.minecraft.test.TestRunContext;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ColorHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class TestInstanceBlockEntity extends BlockEntity implements BeamEmitter, StructureBoxRendering {
/*     */   private static final Text INVALID_TEST_TEXT = (Text)Text.translatable("test_instance_block.invalid_test");
/*     */   private static final List<BeamEmitter.BeamSegment> CLEARED_BEAM_SEGMENTS = List.of();
/*     */   private static final List<BeamEmitter.BeamSegment> RUNNING_BEAM_SEGMENTS = List.of(new BeamEmitter.BeamSegment(ColorHelper.getArgb(128, 128, 128)));
/*     */   private static final List<BeamEmitter.BeamSegment> SUCCESS_BEAM_SEGMENTS = List.of(new BeamEmitter.BeamSegment(ColorHelper.getArgb(0, 255, 0)));
/*     */   private static final List<BeamEmitter.BeamSegment> REQUIRED_FAIL_BEAM_SEGMENTS = List.of(new BeamEmitter.BeamSegment(ColorHelper.getArgb(255, 0, 0)));
/*     */   private static final List<BeamEmitter.BeamSegment> OPTIONAL_FAIL_BEAM_SEGMENTS = List.of(new BeamEmitter.BeamSegment(ColorHelper.getArgb(255, 128, 0)));
/*     */   private static final Vec3i STRUCTURE_OFFSET = new Vec3i(0, 1, 1);
/*     */   private Data data;
/*     */   
/*     */   public TestInstanceBlockEntity(BlockPos pos, BlockState state) {
/*  68 */     super(BlockEntityType.TEST_INSTANCE_BLOCK, pos, state); this.data = new Data(Optional.empty(), Vec3i.ZERO, BlockRotation.NONE, false, Status.CLEARED, Optional.empty());
/*     */   }
/*     */   
/*     */   public void setData(Data data) {
/*  72 */     this.data = data;
/*  73 */     markDirty();
/*     */   }
/*     */   
/*     */   public static Optional<Vec3i> getStructureSize(ServerWorld world, RegistryKey<TestInstance> testInstance) {
/*  77 */     return getStructureTemplate(world, testInstance).map(StructureTemplate::getSize);
/*     */   }
/*     */   
/*     */   public BlockBox getBlockBox() {
/*  81 */     BlockPos blockPos = getStructurePos();
/*  82 */     BlockPos blockPos2 = blockPos.add(getTransformedSize()).add(-1, -1, -1);
/*  83 */     return BlockBox.create((Vec3i)blockPos, (Vec3i)blockPos2);
/*     */   }
/*     */   
/*     */   public Box getBox() {
/*  87 */     return Box.from(getBlockBox());
/*     */   }
/*     */   
/*     */   private static Optional<StructureTemplate> getStructureTemplate(ServerWorld world, RegistryKey<TestInstance> testInstance) {
/*  91 */     return world.getRegistryManager().getOptionalEntry(testInstance)
/*     */       
/*  93 */       .map(entry -> ((TestInstance)entry.value()).getStructure())
/*  94 */       .flatMap(structureId -> serverWorld.getStructureTemplateManager().getTemplate(structureId));
/*     */   }
/*     */   
/*     */   public Optional<RegistryKey<TestInstance>> getTestKey() {
/*  98 */     return this.data.test();
/*     */   }
/*     */   
/*     */   public Text getTestName() {
/* 102 */     return getTestKey().<Text>map(key -> Text.literal(key.getValue().toString())).orElse(INVALID_TEST_TEXT);
/*     */   }
/*     */   
/*     */   private Optional<RegistryEntry.Reference<TestInstance>> getTestEntry() {
/* 106 */     Objects.requireNonNull(this.world.getRegistryManager()); return getTestKey().flatMap(this.world.getRegistryManager()::getOptionalEntry);
/*     */   }
/*     */   
/*     */   public boolean shouldIgnoreEntities() {
/* 110 */     return this.data.ignoreEntities();
/*     */   }
/*     */   
/*     */   public Vec3i getSize() {
/* 114 */     return this.data.size();
/*     */   }
/*     */   
/*     */   public BlockRotation getRotation() {
/* 118 */     return ((BlockRotation)getTestEntry().map(RegistryEntry::value).map(TestInstance::getRotation).orElse(BlockRotation.NONE)).rotate(this.data.rotation());
/*     */   }
/*     */   
/*     */   public Optional<Text> getErrorMessage() {
/* 122 */     return this.data.errorMessage();
/*     */   }
/*     */   
/*     */   public void setErrorMessage(Text errorMessage) {
/* 126 */     setData(this.data.withErrorMessage(errorMessage));
/*     */   }
/*     */   
/*     */   public void setFinished() {
/* 130 */     setData(this.data.withStatus(Status.FINISHED));
/* 131 */     clearBarriers();
/*     */   }
/*     */   
/*     */   public void setRunning() {
/* 135 */     setData(this.data.withStatus(Status.RUNNING));
/*     */   }
/*     */ 
/*     */   
/*     */   public void markDirty() {
/* 140 */     super.markDirty();
/* 141 */     if (this.world instanceof ServerWorld) {
/* 142 */       this.world.updateListeners(getPos(), Blocks.AIR.getDefaultState(), getCachedState(), 3);
/*     */     }
/*     */   }
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 147 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 152 */     return createComponentlessNbt(registries);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 157 */     view.read("data", Data.CODEC).ifPresent(this::setData);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 162 */     view.put("data", Data.CODEC, this.data);
/*     */   }
/*     */ 
/*     */   
/*     */   public StructureBoxRendering.RenderMode getRenderMode() {
/* 167 */     return StructureBoxRendering.RenderMode.BOX;
/*     */   }
/*     */   
/*     */   public BlockPos getStructurePos() {
/* 171 */     return getStructurePos(getPos());
/*     */   }
/*     */   
/*     */   public static BlockPos getStructurePos(BlockPos pos) {
/* 175 */     return pos.add(STRUCTURE_OFFSET);
/*     */   }
/*     */ 
/*     */   
/*     */   public StructureBoxRendering.StructureBox getStructureBox() {
/* 180 */     return new StructureBoxRendering.StructureBox(new BlockPos(STRUCTURE_OFFSET), getTransformedSize());
/*     */   }
/*     */ 
/*     */   
/*     */   public List<BeamEmitter.BeamSegment> getBeamSegments() {
/* 185 */     switch (this.data.status().ordinal()) { default: throw new MatchException(null, null);case 0: case 1: case 2: break; }  return 
/*     */ 
/*     */       
/* 188 */       getErrorMessage().isEmpty() ? 
/* 189 */       SUCCESS_BEAM_SEGMENTS : (
/* 190 */       ((Boolean)getTestEntry().map(RegistryEntry::value).map(TestInstance::isRequired).orElse(Boolean.valueOf(true))).booleanValue() ? REQUIRED_FAIL_BEAM_SEGMENTS : OPTIONAL_FAIL_BEAM_SEGMENTS);
/*     */   }
/*     */ 
/*     */   
/*     */   private Vec3i getTransformedSize() {
/* 195 */     Vec3i vec3i = getSize();
/* 196 */     BlockRotation blockRotation = getRotation();
/* 197 */     boolean bl = (blockRotation == BlockRotation.CLOCKWISE_90 || blockRotation == BlockRotation.COUNTERCLOCKWISE_90);
/* 198 */     int i = bl ? vec3i.getZ() : vec3i.getX();
/* 199 */     int j = bl ? vec3i.getX() : vec3i.getZ();
/* 200 */     return new Vec3i(i, vec3i.getY(), j);
/*     */   }
/*     */   
/*     */   public void reset(Consumer<Text> messageConsumer) {
/* 204 */     clearBarriers();
/* 205 */     boolean bl = placeStructure();
/* 206 */     if (bl) {
/* 207 */       messageConsumer.accept(Text.translatable("test_instance_block.reset_success", new Object[] { getTestName() }).formatted(Formatting.GREEN));
/*     */     }
/*     */     
/* 210 */     setData(this.data.withStatus(Status.CLEARED));
/*     */   }
/*     */   public Optional<Identifier> saveStructure(Consumer<Text> messageConsumer) {
/*     */     Optional<Identifier> optional2;
/* 214 */     Optional<RegistryEntry.Reference<TestInstance>> optional = getTestEntry();
/*     */     
/* 216 */     if (optional.isPresent()) {
/* 217 */       optional2 = Optional.of(((TestInstance)((RegistryEntry.Reference)optional.get()).value()).getStructure());
/*     */     } else {
/* 219 */       optional2 = getTestKey().map(RegistryKey::getValue);
/*     */     } 
/*     */     
/* 222 */     if (optional2.isEmpty()) {
/* 223 */       BlockPos blockPos = getPos();
/* 224 */       messageConsumer.accept(Text.translatable("test_instance_block.error.unable_to_save", new Object[] { Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()) }).formatted(Formatting.RED));
/*     */ 
/*     */       
/* 227 */       return optional2;
/*     */     } 
/* 229 */     World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*     */       
/* 231 */       StructureBlockBlockEntity.saveStructure(serverWorld, optional2.get(), getStructurePos(), getSize(), shouldIgnoreEntities(), "", true, List.of(Blocks.AIR)); }
/*     */ 
/*     */ 
/*     */     
/* 235 */     return optional2;
/*     */   }
/*     */   
/*     */   public boolean export(Consumer<Text> messageConsumer) {
/*     */     ServerWorld serverWorld;
/* 240 */     Optional<Identifier> optional = saveStructure(messageConsumer);
/* 241 */     if (!optional.isEmpty()) { World world = this.world; if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return false; }  } else { return false; }  return exportData(serverWorld, optional.get(), messageConsumer);
/*     */   }
/*     */   
/*     */   public static boolean exportData(ServerWorld world, Identifier structureId, Consumer<Text> messageConsumer) {
/* 245 */     Path path = TestInstanceUtil.testStructuresDirectoryName;
/* 246 */     Path path2 = world.getStructureTemplateManager().getTemplatePath(structureId, ".nbt");
/* 247 */     Path path3 = NbtProvider.convertNbtToSnbt(DataWriter.UNCACHED, path2, structureId.getPath(), path.resolve(structureId.getNamespace()).resolve("structure"));
/* 248 */     if (path3 == null) {
/* 249 */       messageConsumer.accept(Text.literal("Failed to export " + String.valueOf(path2)).formatted(Formatting.RED));
/* 250 */       return true;
/*     */     } 
/*     */     try {
/* 253 */       PathUtil.createDirectories(path3.getParent());
/* 254 */     } catch (IOException iOException) {
/* 255 */       messageConsumer.accept(Text.literal("Could not create folder " + String.valueOf(path3.getParent())).formatted(Formatting.RED));
/* 256 */       return true;
/*     */     } 
/*     */     
/* 259 */     messageConsumer.accept(Text.literal("Exported " + String.valueOf(structureId) + " to " + String.valueOf(path3.toAbsolutePath())));
/* 260 */     return false;
/*     */   }
/*     */   
/*     */   public void start(Consumer<Text> messageConsumer) {
/*     */     ServerWorld serverWorld;
/* 265 */     World world = this.world; if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/* 266 */      Optional<RegistryEntry.Reference<TestInstance>> optional = getTestEntry();
/* 267 */     BlockPos blockPos = getPos();
/* 268 */     if (optional.isEmpty()) {
/* 269 */       messageConsumer.accept(Text.translatable("test_instance_block.error.no_test", new Object[] { Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()) }).formatted(Formatting.RED)); return;
/* 270 */     }  if (!placeStructure()) {
/* 271 */       messageConsumer.accept(Text.translatable("test_instance_block.error.no_test_structure", new Object[] { Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()) }).formatted(Formatting.RED));
/*     */       
/*     */       return;
/*     */     } 
/* 275 */     TestRunContext.clearDebugMarkers(serverWorld);
/* 276 */     TestManager.INSTANCE.clear();
/* 277 */     RuntimeTestInstances.clear();
/* 278 */     messageConsumer.accept(Text.translatable("test_instance_block.starting", new Object[] { ((RegistryEntry.Reference)optional.get()).getIdAsString() }));
/*     */     
/* 280 */     GameTestState gameTestState = new GameTestState(optional.get(), this.data.rotation(), serverWorld, TestAttemptConfig.once());
/*     */     
/* 282 */     gameTestState.setTestBlockPos(blockPos);
/* 283 */     TestRunContext testRunContext = TestRunContext.Builder.ofStates(List.of(gameTestState), serverWorld).build();
/* 284 */     TestCommand.start(serverWorld.getServer().getCommandSource(), testRunContext);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean placeStructure() {
/* 290 */     World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 291 */       Optional<StructureTemplate> optional = this.data.test().flatMap(template -> getStructureTemplate(serverWorld, template));
/* 292 */       if (optional.isPresent()) {
/* 293 */         placeStructure(serverWorld, optional.get());
/* 294 */         return true;
/*     */       }  }
/*     */ 
/*     */     
/* 298 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private void placeStructure(ServerWorld world, StructureTemplate template) {
/* 303 */     StructurePlacementData structurePlacementData = (new StructurePlacementData()).setRotation(getRotation()).setIgnoreEntities(this.data.ignoreEntities()).setUpdateNeighbors(true);
/*     */ 
/*     */     
/* 306 */     BlockPos blockPos = getStartPos();
/* 307 */     setChunksForced();
/* 308 */     discardEntities();
/* 309 */     template.place((ServerWorldAccess)world, blockPos, blockPos, structurePlacementData, world.getRandom(), 818);
/*     */   }
/*     */   
/*     */   private void discardEntities() {
/* 313 */     this.world.getOtherEntities(null, getBox()).stream().filter(entity -> !(entity instanceof net.minecraft.entity.player.PlayerEntity)).forEach(Entity::discard);
/*     */   }
/*     */   
/*     */   private void setChunksForced() {
/* 317 */     World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 318 */       getBlockBox().streamChunkPos().forEach(pos -> serverWorld.setChunkForced(pos.x, pos.z, true)); }
/*     */   
/*     */   }
/*     */   
/*     */   public BlockPos getStartPos() {
/* 323 */     Vec3i vec3i = getSize();
/* 324 */     BlockRotation blockRotation = getRotation();
/* 325 */     BlockPos blockPos = getStructurePos();
/*     */     
/* 327 */     switch (null.field_56011[blockRotation.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: break; }  return 
/*     */ 
/*     */ 
/*     */       
/* 331 */       blockPos.add(0, 0, vec3i.getX() - 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void placeBarriers() {
/* 336 */     forEachPos(pos -> {
/*     */           if (!this.world.getBlockState(pos).isOf(Blocks.TEST_INSTANCE_BLOCK)) {
/*     */             this.world.setBlockState(pos, Blocks.BARRIER.getDefaultState());
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public void clearBarriers() {
/* 344 */     forEachPos(pos -> {
/*     */           if (this.world.getBlockState(pos).isOf(Blocks.BARRIER)) {
/*     */             this.world.setBlockState(pos, Blocks.AIR.getDefaultState());
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public void forEachPos(Consumer<BlockPos> posConsumer) {
/* 352 */     Box box = getBox();
/* 353 */     boolean bl = !((Boolean)getTestEntry().<Boolean>map(entry -> Boolean.valueOf(((TestInstance)entry.value()).requiresSkyAccess())).orElse(Boolean.valueOf(false))).booleanValue();
/* 354 */     BlockPos blockPos = BlockPos.ofFloored(box.minX, box.minY, box.minZ).add(-1, -1, -1);
/* 355 */     BlockPos blockPos2 = BlockPos.ofFloored(box.maxX, box.maxY, box.maxZ);
/* 356 */     BlockPos.stream(blockPos, blockPos2).forEach(pos -> {
/*     */ 
/*     */           
/* 359 */           boolean bl2 = (pos.getX() == blockPos.getX() || pos.getX() == blockPos2.getX() || pos.getZ() == blockPos.getZ() || pos.getZ() == blockPos2.getZ() || pos.getY() == blockPos.getY());
/*     */           boolean bl3 = (pos.getY() == blockPos2.getY());
/*     */           if (bl2 || (bl3 && bl)) {
/*     */             consumer.accept(pos);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public static final class Data
/*     */     extends Record
/*     */   {
/*     */     private final Optional<RegistryKey<TestInstance>> test;
/*     */     
/*     */     private final Vec3i size;
/*     */     
/*     */     private final BlockRotation rotation;
/*     */     
/*     */     private final boolean ignoreEntities;
/*     */     private final TestInstanceBlockEntity.Status status;
/*     */     private final Optional<Text> errorMessage;
/*     */     public static final Codec<Data> CODEC;
/* 381 */     public static final PacketCodec<RegistryByteBuf, Data> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.optional(RegistryKey.createPacketCodec(RegistryKeys.TEST_INSTANCE)), Data::test, Vec3i.PACKET_CODEC, Data::size, BlockRotation.PACKET_CODEC, Data::rotation, PacketCodecs.BOOLEAN, Data::ignoreEntities, TestInstanceBlockEntity.Status.PACKET_CODEC, Data::status, PacketCodecs.optional(TextCodecs.REGISTRY_PACKET_CODEC), Data::errorMessage, Data::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryKey.createCodec(RegistryKeys.TEST_INSTANCE).optionalFieldOf("test").forGetter(Data::test), (App)Vec3i.CODEC.fieldOf("size").forGetter(Data::size), (App)BlockRotation.CODEC.fieldOf("rotation").forGetter(Data::rotation), (App)Codec.BOOL.fieldOf("ignore_entities").forGetter(Data::ignoreEntities), (App)TestInstanceBlockEntity.Status.CODEC.fieldOf("status").forGetter(Data::status), (App)TextCodecs.CODEC.optionalFieldOf("error_message").forGetter(Data::errorMessage)).apply((Applicative)instance, Data::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Data withSize(Vec3i size) {
/* 408 */       return new Data(this.test, size, this.rotation, this.ignoreEntities, this.status, this.errorMessage);
/*     */     }
/*     */     public Data(Optional<RegistryKey<TestInstance>> optional, Vec3i vec3i, BlockRotation blockRotation, boolean bl, TestInstanceBlockEntity.Status status, Optional<Text> optional2) { this.test = optional; this.size = vec3i; this.rotation = blockRotation; this.ignoreEntities = bl; this.status = status;
/*     */       this.errorMessage = optional2; }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/block/entity/TestInstanceBlockEntity$Data;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/entity/TestInstanceBlockEntity$Data; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/entity/TestInstanceBlockEntity$Data;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 412 */       //   0	7	0	this	Lnet/minecraft/block/entity/TestInstanceBlockEntity$Data; } public Data withStatus(TestInstanceBlockEntity.Status status) { return new Data(this.test, this.size, this.rotation, this.ignoreEntities, status, Optional.empty()); } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/block/entity/TestInstanceBlockEntity$Data;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/block/entity/TestInstanceBlockEntity$Data;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public Optional<RegistryKey<TestInstance>> test() {
/*     */       return this.test;
/*     */     } public Data withErrorMessage(Text errorMessage) {
/* 417 */       return new Data(this.test, this.size, this.rotation, this.ignoreEntities, TestInstanceBlockEntity.Status.FINISHED, Optional.of(errorMessage));
/*     */     } public Vec3i size() {
/*     */       return this.size;
/*     */     } public BlockRotation rotation() {
/*     */       return this.rotation;
/*     */     } public boolean ignoreEntities() {
/*     */       return this.ignoreEntities;
/*     */     } public TestInstanceBlockEntity.Status status() {
/*     */       return this.status;
/*     */     } public Optional<Text> errorMessage() {
/*     */       return this.errorMessage;
/* 428 */     } } public enum Status implements StringIdentifiable { CLEARED("cleared", 0), RUNNING("running", 1), FINISHED("finished", 2); private static final IntFunction<Status> INDEX_MAPPER; public static final Codec<Status> CODEC = (Codec<Status>)StringIdentifiable.createCodec(Status::values); public static final PacketCodec<ByteBuf, Status> PACKET_CODEC; private final String id;
/*     */     private final int index;
/*     */     
/*     */     static {
/* 432 */       PACKET_CODEC = PacketCodecs.indexed(Status::fromIndex, status -> status.index);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     Status(String id, int index) {
/* 438 */       this.id = id;
/* 439 */       this.index = index;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 444 */       return this.id;
/*     */     }
/*     */     
/*     */     public static Status fromIndex(int index) {
/* 448 */       return INDEX_MAPPER.apply(index);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\TestInstanceBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */