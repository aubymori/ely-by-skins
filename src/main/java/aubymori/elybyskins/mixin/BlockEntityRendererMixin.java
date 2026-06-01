package aubymori.elybyskins.mixin;

import net.minecraft.client.render.block.entity.BlockEntityRenderDispatcher;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(BlockEntityRenderer.class)
public abstract class BlockEntityRendererMixin {
	@Shadow protected abstract void bindHttpTexture(String url, String backup);

	@Shadow protected BlockEntityRenderDispatcher dispatcher;
}
