package dev.hariporter.titlefix.mixin;

import net.minecraft.client.gui.Gui;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
abstract class HudSessionResetMixin {
 @Shadow private Component overlayMessageString;
 @Shadow private int overlayMessageTime;
 @Shadow private boolean animateOverlayMessageColor;
 @Shadow public abstract void clear();
 @Shadow public abstract void resetTitleTimes();

 @Inject(method="onDisconnected()V",at=@At("TAIL"),require=1,allow=1)
 private void titleFix$releaseOldWorldText(CallbackInfo ci){
  clear();
  resetTitleTimes();
  overlayMessageString=null;
  overlayMessageTime=0;
  animateOverlayMessageColor=false;
 }
}
