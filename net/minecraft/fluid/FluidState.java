/*     */ package net.minecraft.fluid;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.State;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class FluidState extends State<Fluid, FluidState> {
/*     */   public static final Codec<FluidState> CODEC = createCodec(Registries.FLUID.getCodec(), Fluid::getDefaultState).stable();
/*     */   public static final int field_31727 = 9;
/*     */   public static final int field_31728 = 8;
/*     */   
/*     */   public FluidState(Fluid fluid, Reference2ObjectArrayMap<Property<?>, Comparable<?>> propertyMap, MapCodec<FluidState> codec) {
/*  34 */     super(fluid, propertyMap, codec);
/*     */   }
/*     */   
/*     */   public Fluid getFluid() {
/*  38 */     return (Fluid)this.owner;
/*     */   }
/*     */   
/*     */   public boolean isStill() {
/*  42 */     return getFluid().isStill(this);
/*     */   }
/*     */   
/*     */   public boolean isEqualAndStill(Fluid fluid) {
/*  46 */     return (this.owner == fluid && ((Fluid)this.owner).isStill(this));
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/*  50 */     return getFluid().isEmpty();
/*     */   }
/*     */   
/*     */   public float getHeight(BlockView world, BlockPos pos) {
/*  54 */     return getFluid().getHeight(this, world, pos);
/*     */   }
/*     */   
/*     */   public float getHeight() {
/*  58 */     return getFluid().getHeight(this);
/*     */   }
/*     */   
/*     */   public int getLevel() {
/*  62 */     return getFluid().getLevel(this);
/*     */   }
/*     */   
/*     */   public boolean canFlowTo(BlockView world, BlockPos pos) {
/*  66 */     for (int i = -1; i <= 1; i++) {
/*  67 */       for (int j = -1; j <= 1; j++) {
/*  68 */         BlockPos blockPos = pos.add(i, 0, j);
/*  69 */         FluidState fluidState = world.getFluidState(blockPos);
/*  70 */         if (!fluidState.getFluid().matchesType(getFluid()) && !world.getBlockState(blockPos).isOpaqueFullCube()) {
/*  71 */           return true;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  76 */     return false;
/*     */   }
/*     */   
/*     */   public void onScheduledTick(ServerWorld world, BlockPos pos, BlockState state) {
/*  80 */     getFluid().onScheduledTick(world, pos, state, this);
/*     */   }
/*     */   
/*     */   public void randomDisplayTick(World world, BlockPos pos, Random random) {
/*  84 */     getFluid().randomDisplayTick(world, pos, this, random);
/*     */   }
/*     */   
/*     */   public boolean hasRandomTicks() {
/*  88 */     return getFluid().hasRandomTicks();
/*     */   }
/*     */   
/*     */   public void onRandomTick(ServerWorld world, BlockPos pos, Random random) {
/*  92 */     getFluid().onRandomTick(world, pos, this, random);
/*     */   }
/*     */   
/*     */   public Vec3d getVelocity(BlockView world, BlockPos pos) {
/*  96 */     return getFluid().getVelocity(world, pos, this);
/*     */   }
/*     */   
/*     */   public BlockState getBlockState() {
/* 100 */     return getFluid().toBlockState(this);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ParticleEffect getParticle() {
/* 105 */     return getFluid().getParticle();
/*     */   }
/*     */   
/*     */   public boolean isIn(TagKey<Fluid> tag) {
/* 109 */     return getFluid().getRegistryEntry().isIn(tag);
/*     */   }
/*     */   
/*     */   public boolean isIn(RegistryEntryList<Fluid> fluids) {
/* 113 */     return fluids.contains((RegistryEntry)getFluid().getRegistryEntry());
/*     */   }
/*     */   
/*     */   public boolean isOf(Fluid fluid) {
/* 117 */     return (getFluid() == fluid);
/*     */   }
/*     */   
/*     */   public float getBlastResistance() {
/* 121 */     return getFluid().getBlastResistance();
/*     */   }
/*     */   
/*     */   public boolean canBeReplacedWith(BlockView world, BlockPos pos, Fluid fluid, Direction direction) {
/* 125 */     return getFluid().canBeReplacedWith(this, world, pos, fluid, direction);
/*     */   }
/*     */   
/*     */   public VoxelShape getShape(BlockView world, BlockPos pos) {
/* 129 */     return getFluid().getShape(this, world, pos);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Box getCollisionBox(BlockView world, BlockPos pos) {
/* 134 */     return getFluid().getCollisionBox(this, world, pos);
/*     */   }
/*     */   
/*     */   public RegistryEntry<Fluid> getRegistryEntry() {
/* 138 */     return (RegistryEntry<Fluid>)((Fluid)this.owner).getRegistryEntry();
/*     */   }
/*     */   
/*     */   public Stream<TagKey<Fluid>> streamTags() {
/* 142 */     return ((Fluid)this.owner).getRegistryEntry().streamTags();
/*     */   }
/*     */   
/*     */   public void onEntityCollision(World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 146 */     getFluid().onEntityCollision(world, pos, entity, handler);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\fluid\FluidState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */