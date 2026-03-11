package main.java.nl.tudelft.jpacman.level;

import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.npc.NPC;
import nl.tudelft.jpacman.npc.Ghost;

import java.util.Map;
import java.util.concurrent.*;

public class NpcMovementService {

    private final Level level;
    private final Map<Ghost, ScheduledExecutorService> npcs;

    public NpcMovementService(Level level,
                              Map<Ghost, ScheduledExecutorService> npcs) {
        this.level = level;
        this.npcs = npcs;
    }

    public void startNPCs() {
        for (Ghost npc : npcs.keySet()) {
            ScheduledExecutorService service =
                Executors.newSingleThreadScheduledExecutor();

            service.schedule(new NpcMoveTask(service, npc),
                npc.getInterval() / 2,
                TimeUnit.MILLISECONDS);

            npcs.put(npc, service);
        }
    }

    public void stopNPCs() {
        for (ScheduledExecutorService service : npcs.values()) {
            if (service != null) {
                service.shutdownNow();
            }
        }
    }

    public void moveNpc(NPC npc) {
        Direction nextMove = npc.nextMove();
        level.move(npc, nextMove);
    }

    private class NpcMoveTask implements Runnable {

        private final ScheduledExecutorService service;
        private final Ghost npc;

        public NpcMoveTask(ScheduledExecutorService service, Ghost npc) {
            this.service = service;
            this.npc = npc;
        }

        @Override
        public void run() {
            moveNpc(npc);
            long interval = npc.getInterval();
            service.schedule(this, interval, TimeUnit.MILLISECONDS);
        }
    }
}
