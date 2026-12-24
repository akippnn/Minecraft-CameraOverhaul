// Copyright 2020-2026 Mirsario & Contributors.
// Released under the GNU General Public License 3.0.
// See LICENSE.md for details.

package mirsario.cameraoverhaul.mixins;

import mirsario.cameraoverhaul.*;
import mirsario.cameraoverhaul.configuration.*;
import net.minecraft.client.player.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.*;
import net.minecraft.world.item.component.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

/// Adds screenshakes to hand swings.
@Mixin(LivingEntity.class)
@SuppressWarnings("UnusedMixin")
public abstract class LocalPlayerMixin {
	@Unique private static long shakeHandle;

	// LocalPlayer no longer overrides swing, so the hook sits on the common method. It only reacts once a swing has really started, and only for the player on this client.
	@Inject(method = "swing(Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/component/SwingAnimation;Z)Z", at = @At("RETURN"))
	private void swing(InteractionHand interactionHand, SwingAnimation animation, boolean broadcast, CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValueZ() || !((Object)this instanceof LocalPlayer player) || !player.isLocalPlayer()) return;

		shakeHandle = ScreenShakes.recreate(shakeHandle);
		var shake = ScreenShakes.get(shakeHandle);
		shake.trauma = (float)Configuration.get().general.handSwingTrauma;
		shake.frequency = 0.5f;
		shake.lengthInSeconds = 0.5f;

		CameraOverhaul.camera.notifyOfPlayerAction();
	}
}
