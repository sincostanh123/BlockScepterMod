package com.blockscepter.mixin;


import com.blockscepter.BlockScepter;
import com.blockscepter.Util;
import com.blockscepter.api.TntPowerHolder;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.FireworkRocketItem;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.explosion.ExplosionBehavior;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(TntEntity.class)
public class TntPowerFix implements TntPowerHolder {

    @Shadow
    private boolean teleported;
    @Final
    @Shadow
    private static final ExplosionBehavior TELEPORTED_EXPLOSION_BEHAVIOR =new ExplosionBehavior() {
        @Override
        public boolean canDestroyBlock(Explosion explosion, BlockView world, BlockPos pos, BlockState state, float power) {
            return state.isOf(Blocks.NETHER_PORTAL) ? false : super.canDestroyBlock(explosion, world, pos, state, power);
        }

        @Override
        public Optional<Float> getBlastResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState) {
            return blockState.isOf(Blocks.NETHER_PORTAL) ? Optional.empty() : super.getBlastResistance(explosion, world, pos, blockState, fluidState);
        }
    };;


    @Unique
    protected int power = 4;
    @Override
    public int getPower() {
        return power;
    }
    @Override
    public void setPower(int power) {
        this.power = power;
    }

    @Inject(method="explode", at=@At("HEAD"), cancellable = true)
    public void explode(CallbackInfo ci) {
        TntEntity tntEntity = (TntEntity) (Object) this;
        tntEntity.getWorld().createExplosion(
                        tntEntity,
                        Explosion.createDamageSource(tntEntity.getWorld(), tntEntity),
                        this.teleported ? TELEPORTED_EXPLOSION_BEHAVIOR : null,
                        tntEntity.getX(),
                        tntEntity.getBodyY(0.0625),
                        tntEntity.getZ(),
                        this.getPower(),
                        false,
                        World.ExplosionSourceType.TNT
                );
        ci.cancel();
    }
    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    public void writeCustomDataToNbtMixin(NbtCompound nbt, CallbackInfo ci) {
        nbt.putInt("power", this.power);
    }
    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    public void readCustomDataFromNbtMixin(NbtCompound nbt, CallbackInfo ci) {
        this.power = nbt.getInt("power");
    }
}
