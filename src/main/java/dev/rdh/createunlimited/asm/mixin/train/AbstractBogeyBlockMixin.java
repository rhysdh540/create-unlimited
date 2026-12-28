package dev.rdh.createunlimited.asm.mixin.train;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import com.simibubi.create.content.trains.bogey.AbstractBogeyBlock;

import dev.rdh.createunlimited.config.CUConfig;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.core.Direction;

import java.util.EnumSet;

@SuppressWarnings("unused")
@Mixin(value = AbstractBogeyBlock.class, remap = false)
public abstract class AbstractBogeyBlockMixin {
	@ModifyReturnValue(method = "getStickySurfaces", at = @At("RETURN"))
	private EnumSet<Direction> toggleBogeyAutoGlue(EnumSet<Direction> original) {
		if (CUConfig.getOrTrue(CUConfig.instance.bogeyAutoGlue))
			return original;

		EnumSet<Direction> copy = original.clone();
		copy.removeIf(d -> d.getAxis().isHorizontal());
		return copy;
	}
}