package boommod._07_BuildAndBoom;

import boommod.BoomMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;

public class EntityGrenade extends ThrowableItemProjectile {

    public EntityGrenade(EntityType<? extends ThrowableItemProjectile> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void onHit(@NotNull HitResult result){
    level.explode(null, result.getLocation().x, result.getLocation().y, result.getLocation().z,
            5f, Explosion.BlockInteraction.BREAK);
        this.kill();
 
    }

    @Override
    protected @NotNull Item getDefaultItem() {
        
        return BoomMod.myGrenade;
    }
}
