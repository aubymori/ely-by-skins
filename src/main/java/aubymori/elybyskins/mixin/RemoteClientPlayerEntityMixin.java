package aubymori.elybyskins.mixin;

import net.minecraft.client.entity.mob.player.RemoteClientPlayerEntity;
import net.minecraft.text.StringUtils;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RemoteClientPlayerEntity.class)
public class RemoteClientPlayerEntityMixin extends PlayerEntityMixin {
	@Inject(
		method = "Lnet/minecraft/client/entity/mob/player/RemoteClientPlayerEntity;<init>(Lnet/minecraft/world/World;Ljava/lang/String;)V",
		at = @At("RETURN")
	)
	private void ebs$afterConstruct(World world, String name, CallbackInfo ci) {
		if (name != null && name.length() > 0) {
			this.skin = "http://skinsystem.ely.by/skins/?version=2&minecraft_version=1.5.2&name=" + StringUtils.stripFormatting(name);
		}
	}

	@Inject(
		method = "Lnet/minecraft/client/entity/mob/player/RemoteClientPlayerEntity;prepareCape()V",
		at = @At("RETURN")
	)
	private void ebs$onPrepareCape(CallbackInfo ci) {
		this.cape = "http://skinsystem.ely.by/cloaks/?version=2&minecraft_version=1.5.2&name=" + StringUtils.stripFormatting(this.name) + "\r\n"; // ????
	}
}
