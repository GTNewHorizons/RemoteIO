package remoteio.common.network;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.WorldServer;

/**
 * @author dmillerw
 */
public class ServerProxyPlayer extends EntityPlayerMP {

    private int targetX;
    private int targetY;
    private int targetZ;
    private TileEntity targetTile;

    public ServerProxyPlayer(EntityPlayerMP parentPlayer) {
        super(
                parentPlayer.mcServer,
                (WorldServer) parentPlayer.worldObj,
                parentPlayer.getGameProfile(),
                parentPlayer.theItemInWorldManager);
    }

    /** Stands this player next to the block whose window it opened */
    public void setTarget(int x, int y, int z) {
        targetX = x;
        targetY = y;
        targetZ = z;
        targetTile = worldObj.getTileEntity(x, y, z);
        setPosition(x + 0.5, y + 0.5, z + 0.5);
    }

    /** False once the tile was unloaded, broken or replaced, the window would be working on an old copy of it */
    public boolean isTargetThere() {
        return targetTile == null || worldObj.blockExists(targetX, targetY, targetZ)
                && worldObj.getTileEntity(targetX, targetY, targetZ) == targetTile;
    }

    // The client doesn't know this player, so it can't be the one in a bed or on a seat

    @Override
    public EnumStatus sleepInBedAt(int x, int y, int z) {
        return EnumStatus.TOO_FAR_AWAY;
    }

    @Override
    public void mountEntity(Entity entity) {}

    @Override
    public float getDistanceToEntity(Entity p_70032_1_) {
        return 6;
    }

    @Override
    public double getDistanceSq(double p_70092_1_, double p_70092_3_, double p_70092_5_) {
        return 6;
    }

    @Override
    public double getDistance(double p_70011_1_, double p_70011_3_, double p_70011_5_) {
        return 6;
    }

    @Override
    public double getDistanceSqToEntity(Entity p_70068_1_) {
        return 6;
    }
}
