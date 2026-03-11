package nl.tudelft.jpacman.npc.ghost;

import nl.tudelft.jpacman.board.BoardFactory;
import nl.tudelft.jpacman.board.Square;
import nl.tudelft.jpacman.level.LevelFactory;
import nl.tudelft.jpacman.level.MapParser;
import nl.tudelft.jpacman.level.ParserContext; // NEW IMPORT
import nl.tudelft.jpacman.level.MapInventory; // NEW IMPORT
import nl.tudelft.jpacman.npc.Ghost;

import java.util.List;

public final class GhostMapParser extends MapParser {
    private final GhostFactory ghostFactory;

    public GhostMapParser(LevelFactory levelFactory, BoardFactory boardFactory,
                          GhostFactory ghostFactory) {
        // FIX: Wrap the factories into the new ParserContext object
        super(new ParserContext(levelFactory, boardFactory, ghostFactory));
        this.ghostFactory = ghostFactory;
    }

    @Override
    protected void addSquare(MapInventory inventory, int x, int y, char c) {
        switch (c) {
            case 'C':
                inventory.getGrid()[x][y] = makeGhostSquare(inventory.getGhosts(), ghostFactory.createClyde());
                break;
            default:
                super.addSquare(inventory, x, y, c);
        }
    }
}