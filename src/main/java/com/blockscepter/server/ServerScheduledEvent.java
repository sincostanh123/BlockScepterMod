package com.blockscepter.server;

import com.blockscepter.BlockScepter;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;

import java.util.ArrayList;
import java.util.List;

public class ServerScheduledEvent {

    private static final List<ScheduledEvent> SCHEDULED_EVENTS = new ArrayList<>();

    public static void register(int planDuration, String name, ServerWorld world, Action action){
        SCHEDULED_EVENTS.add(new ScheduledEvent(planDuration,name,world,action));
        BlockScepter.LOGGER.info("scheduled event registered: {}",name);
    }

    public static void removeEventOfName(String name){
        for(ScheduledEvent planEvent : SCHEDULED_EVENTS){
            if(planEvent.name.equals(name)) planEvent.finished = true;
        }
        for(int i=0;i< SCHEDULED_EVENTS.size();){
            if(SCHEDULED_EVENTS.get(i).finished){
                SCHEDULED_EVENTS.remove(i);
            }else{
                i++;
            }
        }
        BlockScepter.LOGGER.info("scheduled event removed: {}", name);
    }

    public static void tick(MinecraftServer server){
        for(ScheduledEvent scheduledEvent : SCHEDULED_EVENTS){
            if(scheduledEvent.world.getTime()-scheduledEvent.startWorldTime == scheduledEvent.planDuration){
                scheduledEvent.execute();
                scheduledEvent.finished=true;
                BlockScepter.LOGGER.info("scheduled event finished: {}", scheduledEvent.name);
            }
        }
        for(int i=0;i< SCHEDULED_EVENTS.size();){
            if(SCHEDULED_EVENTS.get(i).finished){
                SCHEDULED_EVENTS.remove(i);
            }else{
                i++;
            }
        }
    }

    public static class ScheduledEvent {
        public String name;
        public final long startWorldTime;
        public final int planDuration;
        public Action action;
        public boolean finished = false;
        public ServerWorld world;

        public ScheduledEvent(int planDuration, String name, ServerWorld world, Action action){
            this.planDuration = planDuration;
            this.action = action;
            this.name = name;
            this.startWorldTime = world.getTime();
            this.world = world;
        }

        public void execute(){
            action.execute(world);
        }
    }
    @FunctionalInterface
    public interface Action{
        void execute(ServerWorld world);
    }
}
