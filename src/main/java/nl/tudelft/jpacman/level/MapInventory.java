package nl.tudelft.jpacman.level;

import java.util.List;
import nl.tudelft.jpacman.board.Square;
import nl.tudelft.jpacman.npc.Ghost;

/**
 * A Parameter Object to hold map data during parsing.
 */
public class MapInventory {

    private final Square[][] grid;
    private final List<Ghost> ghosts;
    private final List<Square> startPositions;

    /**
     * Creates a new inventory.
     * @param grid The square grid.
     * @param ghosts The list of ghosts.
     * @param startPositions The player start positions.
     */
    public MapInventory(Square[][] grid, List<Ghost> ghosts, List<Square> startPositions) {
        this.grid = grid;
        this.ghosts = ghosts;
        this.startPositions = startPositions;
    }

    /** @return The grid. */
    public Square[][] getGrid() {
        return grid;
    }

    /** @return The ghosts. */
    public List<Ghost> getGhosts() {
        return ghosts;
    }

    /** @return The start positions. */
    public List<Square> getStartPositions() {
        return startPositions;
    }
}