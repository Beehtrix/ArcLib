package com.daqem.arc.neoforge;

import com.daqem.arc.Arc;
import com.daqem.arc.command.argument.ActionArgument;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(Arc.MOD_ID)
@EventBusSubscriber(modid = Arc.MOD_ID)
public class ArcNeoForge {

    public ArcNeoForge(IEventBus modEventBus) {
        Arc.init();
        registerCommandArgumentTypes(modEventBus);
    }

    private void registerCommandArgumentTypes(IEventBus modEventBus) {
        DeferredRegister<SerializableArgument.Type<?>> argTypeRegistry = DeferredRegister.create(Registries.COMMAND_ARGUMENT_TYPE, Arc.MOD_ID);
        argTypeRegistry.register("action", () -> ActionArgument.TYPE);
        argTypeRegistry.register(modEventBus);
    }
}
