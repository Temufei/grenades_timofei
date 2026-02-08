package boommod._07_BuildAndBoom;

import boommod.BoomMod;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;

public class EntityBuildGrenade extends ThrowableItemProjectile {

    public EntityBuildGrenade(EntityType<? extends ThrowableItemProjectile> entityType, Level level) {
        super(entityType, level);
    }

    BlockState block = Blocks.TNT.defaultBlockState();

    @Override
    protected void onHit(@NotNull HitResult result){

    }

    // this helps set entity's texture
    @Override
    protected @NotNull Item getDefaultItem() {
        
        return null;
    }
}
