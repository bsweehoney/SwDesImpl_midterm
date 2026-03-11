package nl.tudelft.jpacman.level;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import nl.tudelft.jpacman.PacmanConfigurationException;
import nl.tudelft.jpacman.board.Board;
import nl.tudelft.jpacman.board.BoardFactory;
import nl.tudelft.jpacman.board.Square;
import nl.tudelft.jpacman.npc.Ghost;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/**
 * Creates new {@link Level}s from text representations.
 *
 * @author Jeroen Roosen
 */
public class MapParser {

    private final LevelFactory levelCreator;
    private final BoardFactory boardCreator;

    /**
     * Creates a new map parser.
     * @param context The context containing required factories.
     */
    public MapParser(ParserContext context) {
        this.levelCreator = context.getLevelFactory();
        this.boardCreator = context.getBoardFactory();
    }

    /**
     * Parses the text representation of the board into an actual level.
     * @param map The text representation of the board.
     * @return The level as represented by this text.
     */
    public Level parseMap(char[][] map) {
        int width = map.length;
        int height = map[0].length;
        Square[][] grid = new Square[width][height];
        List<Ghost> ghosts = new ArrayList<>();
        List<Square> startPositions = new ArrayList<>();

        MapInventory inventory = new MapInventory(grid, ghosts, startPositions);
        makeGrid(map, inventory);

        Board board = boardCreator.createBoard(grid);
        return levelCreator.createLevel(board, ghosts, startPositions);
    }

    private void makeGrid(char[][] map, MapInventory inventory) {
        for (int x = 0; x < inventory.getGrid().length; x++) {
            for (int y = 0; y < inventory.getGrid()[0].length; y++) {
                addSquare(inventory, x, y, map[x][y]);
            }
        }
    }

    /**
     * Adds a square to the grid.
     * @param inventory The map data.
     * @param x The x coordinate.
     * @param y The y coordinate.
     * @param c The character.
     */
    protected void addSquare(MapInventory inventory, int x, int y, char c) {
        Square[][] grid = inventory.getGrid();
        switch (c) {
            case ' ':
                grid[x][y] = boardCreator.createGround();
                break;
            case '#':
                grid[x][y] = boardCreator.createWall();
                break;
            case '.':
                grid[x][y] = boardCreator.createGround();
                levelCreator.createPellet().occupy(grid[x][y]);
                break;
            case 'G':
                grid[x][y] = makeGhostSquare(inventory.getGhosts(), levelCreator.createGhost());
                break;
            case 'P':
                grid[x][y] = boardCreator.createGround();
                inventory.getStartPositions().add(grid[x][y]);
                break;
            default:
                throw new PacmanConfigurationException("Invalid char at " + x + "," + y + ": " + c);
        }
    }

    /**
     * Creates a square with a ghost on it.
     * * @param ghosts The list of ghosts to add to.
     * @param ghost The ghost to place.
     * @return The square with the ghost.
     */
    protected Square makeGhostSquare(List<Ghost> ghosts, Ghost ghost) {
        Square ghostSquare = boardCreator.createGround();
        ghosts.add(ghost);
        ghost.occupy(ghostSquare);
        return ghostSquare;
    }

    /**
     * Parses text to map.
     * @param text The text.
     * @return The level.
     */
    public Level parseMap(List<String> text) {
        checkMapFormat(text);
        int height = text.size();
        int width = text.get(0).length();
        char[][] map = new char[width][height];
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                map[x][y] = text.get(y).charAt(x);
            }
        }
        return parseMap(map);
    }

    private void checkMapFormat(List<String> text) {
        if (text == null || text.isEmpty() || text.get(0).isEmpty()) {
            throw new PacmanConfigurationException("Invalid map text.");
        }
        int width = text.get(0).length();
        for (String line : text) {
            if (line.length() != width) {
                throw new PacmanConfigurationException("Unequal line widths.");
            }
        }
    }

    /**
     * Parses stream.
     * @param source The stream.
     * @return The level.
     * @throws IOException If error occurs.
     */
    public Level parseMap(InputStream source) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(source, "UTF-8"))) {
            List<String> lines = new ArrayList<>();
            while (reader.ready()) {
                lines.add(reader.readLine());
            }
            return parseMap(lines);
        }
    }

    /**
     * Parses resource.
     * @param mapName The name.
     * @return The level.
     * @throws IOException If error occurs.
     */
    @SuppressFBWarnings(value = "OBL_UNSATISFIED_OBLIGATION")
    public Level parseMap(String mapName) throws IOException {
        try (InputStream boardStream = MapParser.class.getResourceAsStream(mapName)) {
            if (boardStream == null) {
                throw new PacmanConfigurationException("No resource: " + mapName);
            }
            return parseMap(boardStream);
        }
    }

    /**
     * @return the BoardCreator.
     */
    protected BoardFactory getBoardCreator() {
        return boardCreator;
    }
}
