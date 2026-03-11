package nl.tudelft.jpacman.level;

import nl.tudelft.jpacman.board.BoardFactory;
import nl.tudelft.jpacman.npc.ghost.GhostFactory;

/**
 * A Parameter Object to store the factories required by the MapParser.
 * Reduces the parameter count in MapParser constructors.
 */
public class ParserContext {

    private final LevelFactory levelFactory;
    private final BoardFactory boardFactory;
    private final GhostFactory ghostFactory;

    /**
     * Creates a new ParserContext.
     *
     * @param lf The level factory.
     * @param bf The board factory.
     * @param gf The ghost factory.
     */
    public ParserContext(LevelFactory lf, BoardFactory bf, GhostFactory gf) {
        this.levelFactory = lf;
        this.boardFactory = bf;
        this.ghostFactory = gf;
    }

    /**
     * @return The level factory.
     */
    public LevelFactory getLevelFactory() {
        return levelFactory;
    }

    /**
     * @return The board factory.
     */
    public BoardFactory getBoardFactory() {
        return boardFactory;
    }

    /**
     * @return The ghost factory.
     */
    public GhostFactory getGhostFactory() {
        return ghostFactory;
    }
}