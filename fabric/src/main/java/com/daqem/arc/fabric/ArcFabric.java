package com.daqem.arc.fabric;

import com.daqem.arc.Arc;
import com.daqem.arc.command.argument.ActionArgument;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class ArcFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        Arc.init();
        registerCommandArgumentTypes();
    }

    private void registerCommandArgumentTypes() {
        Registry.register(BuiltInRegistries.COMMAND_ARGUMENT_TYPE, Arc.API.getId("action"), ActionArgument.TYPE);
    }
}
