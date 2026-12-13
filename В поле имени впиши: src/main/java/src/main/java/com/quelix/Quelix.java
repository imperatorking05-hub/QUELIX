package com.quelix;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickCallback;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBinding;

public class Quelix implements ModInitializer {
  public static KeyBinding keyBinding;

  @Override
  public void onInitialize() {
    
    keyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
      "key.quelix.open_menu",
      org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT,
      "category.minecraft.movement"
    ));

    ClientTickCallback.EVENT.register(client -> {
      if (keyBinding.isPressed()) {
        // Логика меню
      }
    });
  }
}

      
