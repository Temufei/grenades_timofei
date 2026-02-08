package boommod.CodakidFiles;

import boommod._07_BuildAndBoom.EntityBuildGrenade;
import boommod._07_BuildAndBoom.EntityClusterGrenade;
import boommod._07_BuildAndBoom.EntityClusterGrenadeFragment;
import boommod._07_BuildAndBoom.EntityGrenade;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class BoomHelper {

    public static final EntityType<EntityGrenade> ENTITY_GRENADE = EntityType.Builder.of(EntityGrenade::new, MobCategory.MISC).sized(0.25F, 0.25F).build("my_grenade");
    public static final EntityType<EntityClusterGrenade> ENTITY_CLUSTER_GRENADE = EntityType.Builder.of(EntityClusterGrenade::new, MobCategory.MISC).sized(0.25F, 0.25F).build("my_cluster_grenade");
    public static final EntityType<EntityClusterGrenadeFragment> ENTITY_CLUSTER_GRENADE_FRAGMENT = EntityType.Builder.of(EntityClusterGrenadeFragment::new, MobCategory.MISC).sized(0.25F, 0.25F).build("my_cluster_grenade");
    public static final EntityType<EntityBuildGrenade> ENTITY_BUILD_GRENADE = EntityType.Builder.of(EntityBuildGrenade::new, MobCategory.MISC).sized(0.25F, 0.25F).build("my_build_grenade");


}
