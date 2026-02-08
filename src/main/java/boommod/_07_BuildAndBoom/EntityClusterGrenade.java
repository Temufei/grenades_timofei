package boommod._07_BuildAndBoom;

import boommod.CodakidFiles.BoomHelper;
import boommod.BoomMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;

import java.util.Random;

public class EntityClusterGrenade extends ThrowableItemProjectile {

    public EntityClusterGrenade(EntityType<? extends ThrowableItemProjectile> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void onHit(@NotNull HitResult result){

    }

    // this helps set entity's texture, I think.  Just for throwable items
    @Override
    protected @NotNull Item getDefaultItem() {
        
        return null;
    }
}
