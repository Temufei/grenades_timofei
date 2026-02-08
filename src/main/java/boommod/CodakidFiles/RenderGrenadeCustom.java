package boommod.CodakidFiles;

import boommod._07_BuildAndBoom.EntityGrenade;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

public class RenderGrenadeCustom extends ThrownItemRenderer<EntityGrenade> {

    public RenderGrenadeCustom(EntityRendererProvider.Context manager){
        super(manager);
    }

}
