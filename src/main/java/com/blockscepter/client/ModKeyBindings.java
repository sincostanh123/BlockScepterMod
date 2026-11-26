package com.blockscepter.client;

import com.blockscepter.BlockScepter;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ModKeyBindings {
    public static KeyBinding TRANSFORM_KEYBINDING;
    public static KeyBinding SCEPTER_SUB_FUNC_KEYBINDING;

    public static void register(){
        TRANSFORM_KEYBINDING =  KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.blockscepter.transform_key",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_C,
                "category.blockscepter.keys"
        ));
        SCEPTER_SUB_FUNC_KEYBINDING = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.blockscepter.scepter_sub_function_key",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_GRAVE_ACCENT,
                "category.blockscepter.keys"
        ));

        BlockScepter.LOGGER.info("Mod KeyBindings Registered.");
    }


}
