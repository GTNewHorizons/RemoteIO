package remoteio.common.core.handler;

import java.util.Map;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraftforge.event.entity.player.PlayerOpenContainerEvent;

import com.google.common.collect.Maps;

import cpw.mods.fml.common.eventhandler.Event;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent.PlayerLoggedOutEvent;
import remoteio.common.network.ServerProxyPlayer;

/**
 * @author dmillerw
 */
public class ContainerHandler {

    public static final ContainerHandler INSTANCE = new ContainerHandler();

    /** The player that opened a window through a remote block, who counts as standing next to it */
    public Map<String, ServerProxyPlayer> remotePlayers = Maps.newHashMap();

    @SubscribeEvent
    public void onContainerOpen(PlayerOpenContainerEvent event) {
        EntityPlayer player = event.entityPlayer;
        String name = player.getCommandSenderName();
        ServerProxyPlayer remotePlayer = remotePlayers.get(name);
        if (remotePlayer == null) {
            return;
        }

        Container container = player.openContainer;
        if (container == player.inventoryContainer || container != remotePlayer.openContainer) {
            // The window was closed or another one is open
            remotePlayers.remove(name);
        } else if (player.worldObj != remotePlayer.worldObj || !remotePlayer.isTargetThere()) {
            event.setResult(Event.Result.DENY);
        } else if (container.canInteractWith(remotePlayer)) {
            event.setResult(Event.Result.ALLOW);
        }
    }

    @SubscribeEvent
    public void onLogout(PlayerLoggedOutEvent event) {
        remotePlayers.remove(event.player.getCommandSenderName());
    }
}
