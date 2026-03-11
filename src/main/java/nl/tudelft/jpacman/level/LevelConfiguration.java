package nl.tudelft.jpacman.level;

import java.util.List;
import nl.tudelft.jpacman.board.Board;
import nl.tudelft.jpacman.board.Square;
import nl.tudelft.jpacman.npc.Ghost;

/**
 * Encapsulates the configuration data required to construct a Level.
 * Groups board, ghost list, start positions, and collision map into
 * a single parameter object, reducing constructor coupling.
 */
public class LevelConfiguration {

    private final Board board;
    private final List<Ghost> ghosts;
    private final List<Square> startPositions;
    private final CollisionMap collisionMap;

    /**
     * Creates a new level configuration.
     *
     * @param board            The board for the level.
     * @param ghosts           The ghosts on the board.
     * @param startPositions   The squares on which players start.
     * @param collisionMap     The collision map for this level.
     */
    public LevelConfiguration(Board board, List<Ghost> ghosts,
                            List<Square> startPositions,
                            CollisionMap collisionMap) {
        assert board != null;
        assert ghosts != null;
        assert startPositions != null;
        this.board = board;
        this.ghosts = ghosts;
        this.startPositions = startPositions;
        this.collisionMap = collisionMap;
    }

    /** @return the board. */
    public Board getBoard() {
        return board;
    }

    /** @return the list of ghosts. */
    public List<Ghost> getGhosts() {
        return ghosts;
    }

    /** @return the list of start positions. */
    public List<Square> getStartPositions() {
        return startPositions;
    }

    /** @return the collision map. */
    public CollisionMap getCollisionMap() {
        return collisionMap;
    }
}