package aubymori.elybyskins.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Session;
import net.minecraft.client.entity.mob.player.ClientPlayerEntity;
import net.minecraft.text.StringUtils;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin extends EntityMixin {
	@Inject(
		method = "<init>(Lnet/minecraft/client/Minecraft;Lnet/minecraft/world/World;Lnet/minecraft/client/Session;I)V",
		at = @At("RETURN")
	)
	private void ebs$afterConstruct(Minecraft minecraft, World world, Session session, int dimension, CallbackInfo ci)  {
		if (session != null && session.username != null && session.username.length() > 0)  {
			this.skin = "http://skinsystem.ely.by/skins/?version=2&minecraft_version=1.5.2&name=" + StringUtils.stripFormatting(session.username);
		}
	}
}
