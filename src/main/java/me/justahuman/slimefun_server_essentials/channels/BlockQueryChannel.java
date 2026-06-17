package me.justahuman.slimefun_server_essentials.channels;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import me.justahuman.slimefun_server_essentials.SlimefunServerEssentials;
import me.mrCookieSlime.Slimefun.api.BlockStorage;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

public class BlockQueryChannel extends AbstractChannel {
    public static final String RESPONSE_CHANNEL = "slimefun_server_essentials:block_query_response";

    public BlockQueryChannel() {
        super();
        final SlimefunServerEssentials plugin = SlimefunServerEssentials.getInstance();
        plugin.getServer().getMessenger().registerOutgoingPluginChannel(plugin, RESPONSE_CHANNEL);
    }

    @Override
    public String getChannel() {
        return "slimefun_server_essentials:block_query";
    }

    @Override
    @ParametersAreNonnullByDefault
    public void onMessageReceived(@Nonnull Player player, @Nonnull byte[] message) {
        final ByteArrayDataInput input = ByteStreams.newDataInput(message);
        final String worldKey = input.readUTF();
        final int x = input.readInt();
        final int y = input.readInt();
        final int z = input.readInt();

        World world = null;
        for (World candidate : Bukkit.getWorlds()) {
            if (candidate.getKey().toString().equals(worldKey)) {
                world = candidate;
                break;
            }
        }

        final String id = world != null ? BlockStorage.checkID(new Location(world, x, y, z)) : null;

        final ByteArrayDataOutput output = ByteStreams.newDataOutput();
        output.writeUTF(worldKey);
        output.writeInt(x);
        output.writeInt(y);
        output.writeInt(z);
        output.writeBoolean(id != null);
        if (id != null) {
            output.writeUTF(id);
        }

        player.sendPluginMessage(SlimefunServerEssentials.getInstance(), RESPONSE_CHANNEL, output.toByteArray());
    }
}
