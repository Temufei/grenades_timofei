package boommod;

import boommod.CodakidFiles.BoomHelper;
import boommod._07_BuildAndBoom.EntityGrenade;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;


public class CustomGrenade extends Item {
    public CustomGrenade() {
        super(new Item.Properties().tab(CreativeModeTab.TAB_COMBAT)); // adds the item to the creative mode tab in minecraft

    }

    @Override
        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand); // search the item in the normal hand
            EntityGrenade grenade = new EntityGrenade(BoomHelper.ENTITY_GRENADE, level);
            grenade.setPos(player.getX(), player.getY() + player.getEyeHeight(), player.getZ());
            grenade.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
            level.addFreshEntity(grenade);
            player.getItemInHand(hand).shrink(1);

            return InteractionResultHolder.success(stack);
    }
}