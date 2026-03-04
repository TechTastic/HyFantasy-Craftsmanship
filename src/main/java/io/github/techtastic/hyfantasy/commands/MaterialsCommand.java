package io.github.techtastic.hyfantasy.commands;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractAsyncCommand;
import io.github.techtastic.hyfantasy.asset.type.material.CustomMaterial;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import java.util.concurrent.CompletableFuture;

public class MaterialsCommand extends AbstractCommand {

    public MaterialsCommand() {
        super("materials", "Base Command for Craftsmanship Materials");
        this.addSubCommand(new ListCommand());
    }

    @NonNullDecl
    @Override
    protected CompletableFuture<Void> execute(@NonNullDecl CommandContext commandContext) {
        return CompletableFuture.completedFuture(null);
    }

    static class ListCommand extends AbstractAsyncCommand {
        public ListCommand() {
            super("list", "List out all registered Materials");
        }

        @NonNullDecl
        @Override
        protected CompletableFuture<Void> executeAsync(@NonNullDecl CommandContext commandContext) {
            return CompletableFuture.runAsync(() -> {
                Message output = Message.empty();
                for (String key : CustomMaterial.getAssetMap().getAssetMap().keySet()) {
                    output = Message.join(output, Message.raw(key));
                }
                commandContext.sendMessage(output);
            });
        }
    }
}
