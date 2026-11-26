package com.blockscepter.entity.type;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class DarkLightningEntity extends Entity {
    private Vec3d startPos;
    private Vec3d endPos;

    public static final String START_POS_NBT_KEY = "start_pos";
    public static final String END_POS_NBT_KEY = "end_pos";

    public DarkLightningEntity(EntityType<?> type, World world) {
        super(type, world);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {}

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        NbtList nbtList1 = nbt.getList(START_POS_NBT_KEY, NbtElement.DOUBLE_TYPE);
        this.startPos = new Vec3d(nbtList1.getDouble(0),nbtList1.getDouble(1),nbtList1.getDouble(2));
        NbtList nbtList2 = nbt.getList(END_POS_NBT_KEY, NbtElement.DOUBLE_TYPE);
        this.endPos = new Vec3d(nbtList2.getDouble(0),nbtList2.getDouble(1),nbtList2.getDouble(2));
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        NbtList nbtList1 = toNbtList(this.startPos.x,this.startPos.y,this.startPos.z);
        nbt.put(START_POS_NBT_KEY,nbtList1);
        NbtList nbtList2 = toNbtList(this.endPos.x,this.endPos.y,this.endPos.z);
        nbt.put(START_POS_NBT_KEY,nbtList2);
    }


}
