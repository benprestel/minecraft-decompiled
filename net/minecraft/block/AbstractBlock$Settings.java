/*      */ package net.minecraft.block;
/*      */ 
/*      */ import com.mojang.serialization.Codec;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.ToIntFunction;
/*      */ import net.minecraft.block.enums.NoteBlockInstrument;
/*      */ import net.minecraft.block.piston.PistonBehavior;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.loot.LootTable;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeyedValue;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.resource.featuretoggle.FeatureFlag;
/*      */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*      */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*      */ import net.minecraft.sound.BlockSoundGroup;
/*      */ import net.minecraft.util.DyeColor;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.world.BlockView;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Settings
/*      */ {
/*      */   Function<BlockState, MapColor> mapColorProvider;
/*      */   boolean collidable;
/*      */   BlockSoundGroup soundGroup;
/*      */   ToIntFunction<BlockState> luminance;
/*      */   float resistance;
/*      */   float hardness;
/*      */   boolean toolRequired;
/*      */   boolean randomTicks;
/* 1707 */   public static final Codec<Settings> CODEC = Codec.unit(() -> create()); float slipperiness; float velocityMultiplier; float jumpVelocityMultiplier; @Nullable
/* 1708 */   private RegistryKey<Block> registryKey; private RegistryKeyedValue<Block, Optional<RegistryKey<LootTable>>> lootTable; private RegistryKeyedValue<Block, String> translationKey; boolean opaque; boolean isAir; private Settings() { this.mapColorProvider = (state -> MapColor.CLEAR); this.collidable = true; this.soundGroup = BlockSoundGroup.STONE;
/*      */ 
/*      */     
/* 1711 */     this.luminance = (state -> 0); this.slipperiness = 0.6F; this.velocityMultiplier = 1.0F; this.jumpVelocityMultiplier = 1.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1722 */     this.lootTable = (registryKey -> Optional.of(RegistryKey.of(RegistryKeys.LOOT_TABLE, registryKey.getValue().withPrefixedPath("blocks/"))));
/*      */     
/* 1724 */     this.translationKey = (registryKey -> Util.createTranslationKey("block", registryKey.getValue())); this.opaque = true; this.pistonBehavior = PistonBehavior.NORMAL; this.blockBreakParticles = true; this.instrument = NoteBlockInstrument.HARP; this.allowsSpawningPredicate = ((state, world, pos, type) -> 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1737 */       (state.isSideSolidFullSquare(world, pos, Direction.UP) && state.getLuminance() < 14));
/*      */ 
/*      */     
/*      */     this.solidBlockPredicate = ((state, world, pos) -> state.isFullCube(world, pos));
/*      */     
/* 1742 */     this.blockVisionPredicate = this.suffocationPredicate = ((state, world, pos) -> (state.blocksMovement() && state.isFullCube(world, pos)));
/*      */     
/* 1744 */     this.postProcessPredicate = ((state, world, pos) -> false);
/* 1745 */     this.emissiveLightingPredicate = ((state, world, pos) -> false); this.requiredFeatures = FeatureFlags.VANILLA_FEATURES; }
/*      */   
/*      */   boolean burnable; @Deprecated
/*      */   boolean liquid; @Deprecated
/*      */   boolean forceNotSolid; boolean forceSolid; PistonBehavior pistonBehavior;
/*      */   boolean blockBreakParticles;
/*      */   NoteBlockInstrument instrument;
/*      */   boolean replaceable;
/*      */   
/*      */   public static Settings create() {
/* 1755 */     return new Settings();
/*      */   } AbstractBlock.TypedContextPredicate<EntityType<?>> allowsSpawningPredicate; AbstractBlock.ContextPredicate solidBlockPredicate; AbstractBlock.ContextPredicate suffocationPredicate; AbstractBlock.ContextPredicate blockVisionPredicate; AbstractBlock.ContextPredicate postProcessPredicate; AbstractBlock.ContextPredicate emissiveLightingPredicate; boolean dynamicBounds; FeatureSet requiredFeatures; @Nullable
/*      */   AbstractBlock.Offsetter offsetter;
/*      */   public static Settings copy(AbstractBlock block) {
/* 1759 */     Settings settings = copyShallow(block);
/* 1760 */     Settings settings2 = block.settings;
/* 1761 */     settings.jumpVelocityMultiplier = settings2.jumpVelocityMultiplier;
/* 1762 */     settings.solidBlockPredicate = settings2.solidBlockPredicate;
/* 1763 */     settings.allowsSpawningPredicate = settings2.allowsSpawningPredicate;
/* 1764 */     settings.postProcessPredicate = settings2.postProcessPredicate;
/* 1765 */     settings.suffocationPredicate = settings2.suffocationPredicate;
/* 1766 */     settings.blockVisionPredicate = settings2.blockVisionPredicate;
/* 1767 */     settings.lootTable = settings2.lootTable;
/* 1768 */     settings.translationKey = settings2.translationKey;
/* 1769 */     return settings;
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public static Settings copyShallow(AbstractBlock block) {
/* 1774 */     Settings settings = new Settings();
/* 1775 */     Settings settings2 = block.settings;
/* 1776 */     settings.hardness = settings2.hardness;
/* 1777 */     settings.resistance = settings2.resistance;
/* 1778 */     settings.collidable = settings2.collidable;
/* 1779 */     settings.randomTicks = settings2.randomTicks;
/* 1780 */     settings.luminance = settings2.luminance;
/* 1781 */     settings.mapColorProvider = settings2.mapColorProvider;
/* 1782 */     settings.soundGroup = settings2.soundGroup;
/* 1783 */     settings.slipperiness = settings2.slipperiness;
/* 1784 */     settings.velocityMultiplier = settings2.velocityMultiplier;
/* 1785 */     settings.dynamicBounds = settings2.dynamicBounds;
/* 1786 */     settings.opaque = settings2.opaque;
/* 1787 */     settings.isAir = settings2.isAir;
/* 1788 */     settings.burnable = settings2.burnable;
/* 1789 */     settings.liquid = settings2.liquid;
/* 1790 */     settings.forceNotSolid = settings2.forceNotSolid;
/* 1791 */     settings.forceSolid = settings2.forceSolid;
/* 1792 */     settings.pistonBehavior = settings2.pistonBehavior;
/* 1793 */     settings.toolRequired = settings2.toolRequired;
/* 1794 */     settings.offsetter = settings2.offsetter;
/* 1795 */     settings.blockBreakParticles = settings2.blockBreakParticles;
/* 1796 */     settings.requiredFeatures = settings2.requiredFeatures;
/* 1797 */     settings.emissiveLightingPredicate = settings2.emissiveLightingPredicate;
/* 1798 */     settings.instrument = settings2.instrument;
/* 1799 */     settings.replaceable = settings2.replaceable;
/* 1800 */     return settings;
/*      */   }
/*      */   
/*      */   public Settings mapColor(DyeColor color) {
/* 1804 */     this.mapColorProvider = (state -> dyeColor.getMapColor());
/* 1805 */     return this;
/*      */   }
/*      */   
/*      */   public Settings mapColor(MapColor color) {
/* 1809 */     this.mapColorProvider = (state -> mapColor);
/* 1810 */     return this;
/*      */   }
/*      */   
/*      */   public Settings mapColor(Function<BlockState, MapColor> mapColorProvider) {
/* 1814 */     this.mapColorProvider = mapColorProvider;
/* 1815 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Settings noCollision() {
/* 1824 */     this.collidable = false;
/* 1825 */     this.opaque = false;
/* 1826 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Settings nonOpaque() {
/* 1833 */     this.opaque = false;
/* 1834 */     return this;
/*      */   }
/*      */   
/*      */   public Settings slipperiness(float slipperiness) {
/* 1838 */     this.slipperiness = slipperiness;
/* 1839 */     return this;
/*      */   }
/*      */   
/*      */   public Settings velocityMultiplier(float velocityMultiplier) {
/* 1843 */     this.velocityMultiplier = velocityMultiplier;
/* 1844 */     return this;
/*      */   }
/*      */   
/*      */   public Settings jumpVelocityMultiplier(float jumpVelocityMultiplier) {
/* 1848 */     this.jumpVelocityMultiplier = jumpVelocityMultiplier;
/* 1849 */     return this;
/*      */   }
/*      */   
/*      */   public Settings sounds(BlockSoundGroup soundGroup) {
/* 1853 */     this.soundGroup = soundGroup;
/* 1854 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Settings luminance(ToIntFunction<BlockState> luminance) {
/* 1863 */     this.luminance = luminance;
/* 1864 */     return this;
/*      */   }
/*      */   
/*      */   public Settings strength(float hardness, float resistance) {
/* 1868 */     return hardness(hardness).resistance(resistance);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Settings breakInstantly() {
/* 1875 */     return strength(0.0F);
/*      */   }
/*      */   
/*      */   public Settings strength(float strength) {
/* 1879 */     strength(strength, strength);
/* 1880 */     return this;
/*      */   }
/*      */   
/*      */   public Settings ticksRandomly() {
/* 1884 */     this.randomTicks = true;
/* 1885 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Settings dynamicBounds() {
/* 1894 */     this.dynamicBounds = true;
/* 1895 */     return this;
/*      */   }
/*      */   
/*      */   public Settings dropsNothing() {
/* 1899 */     this.lootTable = RegistryKeyedValue.fixed(Optional.empty());
/* 1900 */     return this;
/*      */   }
/*      */   
/*      */   public Settings lootTable(Optional<RegistryKey<LootTable>> lootTableKey) {
/* 1904 */     this.lootTable = RegistryKeyedValue.fixed(lootTableKey);
/* 1905 */     return this;
/*      */   }
/*      */   
/*      */   protected Optional<RegistryKey<LootTable>> getLootTableKey() {
/* 1909 */     return (Optional<RegistryKey<LootTable>>)this.lootTable.get(Objects.<RegistryKey>requireNonNull(this.registryKey, "Block id not set"));
/*      */   }
/*      */   
/*      */   public Settings burnable() {
/* 1913 */     this.burnable = true;
/* 1914 */     return this;
/*      */   }
/*      */   
/*      */   public Settings liquid() {
/* 1918 */     this.liquid = true;
/* 1919 */     return this;
/*      */   }
/*      */   
/*      */   public Settings solid() {
/* 1923 */     this.forceSolid = true;
/* 1924 */     return this;
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public Settings notSolid() {
/* 1929 */     this.forceNotSolid = true;
/* 1930 */     return this;
/*      */   }
/*      */   
/*      */   public Settings pistonBehavior(PistonBehavior pistonBehavior) {
/* 1934 */     this.pistonBehavior = pistonBehavior;
/* 1935 */     return this;
/*      */   }
/*      */   
/*      */   public Settings air() {
/* 1939 */     this.isAir = true;
/* 1940 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Settings allowsSpawning(AbstractBlock.TypedContextPredicate<EntityType<?>> predicate) {
/* 1949 */     this.allowsSpawningPredicate = predicate;
/* 1950 */     return this;
/*      */   }
/*      */   
/*      */   public Settings solidBlock(AbstractBlock.ContextPredicate predicate) {
/* 1954 */     this.solidBlockPredicate = predicate;
/* 1955 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Settings suffocates(AbstractBlock.ContextPredicate predicate) {
/* 1962 */     this.suffocationPredicate = predicate;
/* 1963 */     return this;
/*      */   }
/*      */   
/*      */   public Settings blockVision(AbstractBlock.ContextPredicate predicate) {
/* 1967 */     this.blockVisionPredicate = predicate;
/* 1968 */     return this;
/*      */   }
/*      */   
/*      */   public Settings postProcess(AbstractBlock.ContextPredicate predicate) {
/* 1972 */     this.postProcessPredicate = predicate;
/* 1973 */     return this;
/*      */   }
/*      */   
/*      */   public Settings emissiveLighting(AbstractBlock.ContextPredicate predicate) {
/* 1977 */     this.emissiveLightingPredicate = predicate;
/* 1978 */     return this;
/*      */   }
/*      */   
/*      */   public Settings requiresTool() {
/* 1982 */     this.toolRequired = true;
/* 1983 */     return this;
/*      */   }
/*      */   
/*      */   public Settings hardness(float hardness) {
/* 1987 */     this.hardness = hardness;
/* 1988 */     return this;
/*      */   }
/*      */   
/*      */   public Settings resistance(float resistance) {
/* 1992 */     this.resistance = Math.max(0.0F, resistance);
/* 1993 */     return this;
/*      */   }
/*      */   
/*      */   public Settings offset(AbstractBlock.OffsetType offsetType) {
/* 1997 */     switch (offsetType.ordinal()) { default: throw new MatchException(null, null);case 0: case 2: case 1: break; }  this.offsetter = ((state, pos) -> {
/*      */         Block block = state.getBlock();
/*      */ 
/*      */         
/*      */         long l = MathHelper.hashCode(pos.getX(), 0, pos.getZ());
/*      */ 
/*      */         
/*      */         float f = block.getMaxHorizontalModelOffset();
/*      */ 
/*      */         
/*      */         double d = MathHelper.clamp((((float)(l & 0xFL) / 15.0F) - 0.5D) * 0.5D, -f, f);
/*      */ 
/*      */         
/*      */         double e = MathHelper.clamp((((float)(l >> 8L & 0xFL) / 15.0F) - 0.5D) * 0.5D, -f, f);
/*      */ 
/*      */         
/*      */         return new Vec3d(d, 0.0D, e);
/*      */       });
/*      */ 
/*      */     
/* 2017 */     return this;
/*      */   }
/*      */   
/*      */   public Settings noBlockBreakParticles() {
/* 2021 */     this.blockBreakParticles = false;
/* 2022 */     return this;
/*      */   }
/*      */   
/*      */   public Settings requires(FeatureFlag... features) {
/* 2026 */     this.requiredFeatures = FeatureFlags.FEATURE_MANAGER.featureSetOf(features);
/* 2027 */     return this;
/*      */   }
/*      */   
/*      */   public Settings instrument(NoteBlockInstrument instrument) {
/* 2031 */     this.instrument = instrument;
/* 2032 */     return this;
/*      */   }
/*      */   
/*      */   public Settings replaceable() {
/* 2036 */     this.replaceable = true;
/* 2037 */     return this;
/*      */   }
/*      */   
/*      */   public Settings registryKey(RegistryKey<Block> registryKey) {
/* 2041 */     this.registryKey = registryKey;
/* 2042 */     return this;
/*      */   }
/*      */   
/*      */   public Settings overrideTranslationKey(String translationKey) {
/* 2046 */     this.translationKey = RegistryKeyedValue.fixed(translationKey);
/* 2047 */     return this;
/*      */   }
/*      */   
/*      */   protected String getTranslationKey() {
/* 2051 */     return (String)this.translationKey.get(Objects.<RegistryKey>requireNonNull(this.registryKey, "Block id not set"));
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractBlock$Settings.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */