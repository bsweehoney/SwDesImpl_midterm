package nl.tudelft.jpacman.level;

import java.util.Map;

import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.sprite.AnimatedSprite;
import nl.tudelft.jpacman.sprite.PacManSprites;
import nl.tudelft.jpacman.sprite.Sprite;

/**
 * Factory that creates Players.
 *
 * @author Jeroen Roosen 
 */
public class PlayerFactory {

    /**
     * The sprite store containing the Pac-Man sprites.
     */
    private final PacManSprites sprites;

    /**
     * Creates a new player factory.
     *
     * @param spriteStore
     *            The sprite store containing the Pac-Man sprites.
     */
    public PlayerFactory(PacManSprites spriteStore) {
        this.sprites = spriteStore;
    }

    /**
     * Creates a new player with the classic Pac-Man sprites.
     *
     * @return A new player.
     */
    //LawOfDemeter Violation refactored
    public Player createPacMan() {
        final Map<Direction, Sprite> pacmanSprites = sprites.getPacmanSprites();
        final AnimatedSprite deathAnimation = sprites.getPacManDeathAnimation();
        return new Player(pacmanSprites, deathAnimation);
    }

    /**
     * The sprites created by the factory.
     *
     * @return The sprites for the player created.
     */
    protected PacManSprites getSprites() {
        return sprites;
    }
}
