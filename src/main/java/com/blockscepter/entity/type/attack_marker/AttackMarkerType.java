package com.blockscepter.entity.type.attack_marker;

import com.blockscepter.Util;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class AttackMarkerType {
    public final Identifier id;
    public BlockState blockState;
    public PassAction passAction;
    public CrashAction crashAction;
    public CrashDetector crashDetector;
    public AttackMarkerType(Identifier id, BlockState blockState, CrashDetector crashDetector, PassAction passAction, CrashAction crashAction){
        this.id = id;
        this.blockState = blockState;
        this.crashAction = crashAction;
        this.passAction = passAction;
        this.crashDetector = crashDetector;
    }
    public AttackMarkerType(Identifier id, CrashDetector crashDetector, PassAction passAction, CrashAction crashAction){
        this(id,Blocks.AIR.getDefaultState(),crashDetector,passAction,crashAction);
    }
    public AttackMarkerType(BlockState blockState, CrashDetector crashDetector, PassAction passAction, CrashAction crashAction){
        this(Util.idOf("custom"),blockState,crashDetector,passAction,crashAction);
    }
    public AttackMarkerType(CrashDetector crashDetector, PassAction passAction, CrashAction crashAction){
        this(Util.idOf("custom"),crashDetector,passAction,crashAction);
    }

    public AttackMarkerType setCrashDetector(CrashDetector crashDetector){
        this.crashDetector = crashDetector;
        return this;
    }
    public AttackMarkerType setPassAction(PassAction passAction){
        this.passAction = passAction;
        return this;
    }
    public AttackMarkerType setCrashAction(CrashAction crashAction){
        this.crashAction = crashAction;
        return this;
    }


    public static AttackMarkerType blockAttacker(
            Block block, float damage, RegistryKey<DamageType> damageType, boolean hasTrace, boolean isRemain, PassAction besideDamage, CrashAction besideRemove
    ){
        BlockState setBlock = (hasTrace ? block.getDefaultState() : Blocks.AIR.getDefaultState());
        return new AttackMarkerType(
                Util.idOf("block_attacker."+block.getTranslationKey()),
                block.getDefaultState(),
                CrashDetector.crashOnBlockHarderThan(block),
                (user1, attackMarker1, world1) -> {
                    for(Entity entity : Util.getNearEntitiesInCube(attackMarker1,1)){
                        if(entity.getUuid().equals(attackMarker1.getUserID()))continue;
                        entity.damage(world1.getDamageSources().create(damageType,user1), damage);
                    }
                    BlockPos lastBlockPos =
                            Util.blockPosFromVec(attackMarker1.getPos().add(attackMarker1.getRotationVector().multiply(-1)));

                    world1.setBlockState(attackMarker1.getBlockPos(),setBlock);
                    world1.setBlockState(lastBlockPos,setBlock);
                    besideDamage.run(user1,attackMarker1,world1);
                },
                (user1, attackMarker1, world1) -> {
                    besideRemove.run(user1,attackMarker1,world1);
                    if(isRemain) world1.setBlockState(attackMarker1.getBlockPos(),block.getDefaultState());
                    attackMarker1.discard();
                }
        );
    }
    public static AttackMarkerType blockAttacker(
            Block block, float damage, boolean hasTrace, boolean isRemain, PassAction besideDamage, CrashAction besideRemove
    ){
        return blockAttacker(block,damage,DamageTypes.GENERIC,hasTrace,isRemain,besideDamage,besideRemove);
    }
}
