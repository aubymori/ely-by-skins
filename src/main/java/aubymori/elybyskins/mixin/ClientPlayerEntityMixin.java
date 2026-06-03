package aubymori.elybyskins.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.entity.living.player.ClientPlayerEntity;
import net.minecraft.text.StringUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {
	@ModifyReturnValue(
		method = "getSkinTextureUrl",
		at = @At("RETURN")
	)
	private static String ebs$getSkinTextureUrl(String original, String playerName)  {
		return String.format("http://skinsystem.ely.by/skins/%s?version=2&minecraft_version=1.6.4", StringUtils.stripFormatting(playerName));
	}

	@ModifyReturnValue(
		method = "getCapeTextureUrl",
		at = @At("RETURN")
	)
	private static String ebs$getCapeTextureUrl(String original, String playerName)  {
		return String.format("http://skinsystem.ely.by/cloaks/%s?version=2&minecraft_version=1.6.4", StringUtils.stripFormatting(playerName));
	}
}
