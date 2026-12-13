package com.daqem.arc.command.argument;

import com.daqem.arc.api.action.IAction;
import com.daqem.arc.data.ActionHolderManager;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.concurrent.CompletableFuture;

public class ActionArgument implements SerializableArgument.ContextFree<IAction> {

    public static final ActionArgument INSTANCE = new ActionArgument();
    public static final SerializableArgument.Type<ActionArgument> TYPE = SerializableArgument.singletonType(INSTANCE);

    private final ActionHolderManager actionHolderManager;

    private ActionArgument() {
        this.actionHolderManager = ActionHolderManager.getInstance();
    }

    public static ArgumentType<IAction> action() {
        return INSTANCE.toBrigadier();
    }

    @Override
    public SerializableArgument.Type<ActionArgument> type() {
        return TYPE;
    }

    @Override
    public IAction parse(StringReader reader) throws CommandSyntaxException {
        return actionHolderManager.getAction(Identifier.read(reader)).orElseThrow(() -> {
            reader.setCursor(reader.getRemainingLength());
            return new CommandSyntaxException(null, Component.literal("Unknown action location: " + reader.getString()), reader.getString(), reader.getCursor());
        });
    }

    @Override
    public CompletableFuture<Suggestions> listSuggestions(CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) {
        return SuggestionContext.suggest(actionHolderManager.getActionLocationStrings(), builder);
    }

    public static IAction getAction(CommandContext<?> context, String name) {
        return context.getArgument(name, IAction.class);
    }
}
