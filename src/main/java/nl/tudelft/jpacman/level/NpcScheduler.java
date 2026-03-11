package nl.tudelft.jpacman.level;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import nl.tudelft.jpacman.npc.Ghost;

/**
 * Responsible for scheduling and stopping NPC movement tasks.
 * Extracted from Level to separate thread-lifecycle management
 * from game logic (Single Responsibility Principle).
 */
public class NpcScheduler {

    private final Map<Ghost, ScheduledExecutorService> schedules;

    /**
     * Creates a new NpcScheduler for the given ghosts.
     *
     * @param ghosts The ghosts to be scheduled.
     */
    public NpcScheduler(Iterable<Ghost> ghosts) {
        this.schedules = new HashMap<>();
        for (Ghost ghost : ghosts) {
            schedules.put(ghost, null);
        }
    }

    /**
     * Starts scheduling NPC movement tasks.
     *
     * @param level The level on which NPCs will move.
     */
    public void start(Level level) {
        for (final Ghost npc : schedules.keySet()) {
            ScheduledExecutorService service =
                Executors.newSingleThreadScheduledExecutor();
            service.schedule(
                new NpcMoveTask(service, npc, level),
                npc.getInterval() / 2,
                TimeUnit.MILLISECONDS
            );
            schedules.put(npc, service);
        }
    }

    /**
     * Stops all NPC movement scheduling immediately.
     */
    public void stop() {
        for (Entry<Ghost, ScheduledExecutorService> entry : schedules.entrySet()) {
            ScheduledExecutorService schedule = entry.getValue();
            assert schedule != null;
            schedule.shutdownNow();
        }
    }

    /**
     * A task that moves an NPC and reschedules itself after it finishes.
     */
    private static final class NpcMoveTask implements Runnable {

        private final ScheduledExecutorService service;
        private final Ghost npc;
        private final Level level;

        NpcMoveTask(ScheduledExecutorService service, Ghost npc, Level level) {
            this.service = service;
            this.npc = npc;
            this.level = level;
        }

        @Override
        public void run() {
            nl.tudelft.jpacman.board.Direction nextMove = npc.nextMove();
            if (nextMove != null) {
                level.move(npc, nextMove);
            }
            service.schedule(this, npc.getInterval(), TimeUnit.MILLISECONDS);
        }
    }
}