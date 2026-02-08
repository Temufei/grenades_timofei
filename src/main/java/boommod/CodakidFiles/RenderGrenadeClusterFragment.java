package boommod.CodakidFiles;

import com.mojang.blaze3d.vertex.PoseStack;
import boommod._07_BuildAndBoom.EntityClusterGrenadeFragment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import org.jetbrains.annotations.NotNull;

public class RenderGrenadeClusterFragment extends ThrownItemRenderer<EntityClusterGrenadeFragment> {

    public RenderGrenadeClusterFragment(EntityRendererProvider.Context manager){
        super(manager);
    }

    @Override
    public void render(@NotNull EntityClusterGrenadeFragment p_116085_, float p_116086_, float p_116087_, @NotNull PoseStack p_116088_, @NotNull MultiBufferSource p_116089_, int p_116090_) {
        super.render(p_116085_, p_116086_, p_116087_, p_116088_, p_116089_, p_116090_);
    }

}
