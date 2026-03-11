package nl.tudelft.jpacman.ui;

import java.awt.BorderLayout;
import java.awt.Container;
import java.util.Map;

import javax.swing.JFrame;
import javax.swing.JPanel;

import nl.tudelft.jpacman.game.Game;
import nl.tudelft.jpacman.ui.ScorePanel.ScoreFormatter;

/**
 * Responsible for assembling and wiring all UI panels into a JFrame.
 * Extracted from PacManUI to separate layout assembly from frame
 * lifecycle management (Single Responsibility Principle).
 */
public class UIAssembler {

    private final ScorePanel scorePanel;
    private final BoardPanel boardPanel;

    /**
     * Assembles all UI panels and wires them into the given frame.
     *
     * @param game            The game to display.
     * @param buttons         Caption-to-action map for buttons.
     * @param keyMappings     KeyCode-to-action map for keyboard input.
     * @param scoreFormatter  Formatter for the score display, may be null.
     * @param frame           The JFrame to assemble into.
     */
    public UIAssembler(Game game, Map<String, Action> buttons,
                       Map<Integer, Action> keyMappings,
                       ScoreFormatter scoreFormatter, JFrame frame) {
        frame.addKeyListener(new PacKeyListener(keyMappings));

        JPanel buttonPanel = new ButtonPanel(buttons, frame);

        scorePanel = new ScorePanel(game.getPlayers());
        if (scoreFormatter != null) {
            scorePanel.setScoreFormatter(scoreFormatter);
        }
        boardPanel = new BoardPanel(game);

        Container contentPanel = frame.getContentPane();
        contentPanel.setLayout(new BorderLayout());
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);
        contentPanel.add(scorePanel, BorderLayout.NORTH);
        contentPanel.add(boardPanel, BorderLayout.CENTER);
    }

    /**
     * @return The assembled score panel.
     */
    public ScorePanel getScorePanel() {
        return scorePanel;
    }

    /**
     * @return The assembled board panel.
     */
    public BoardPanel getBoardPanel() {
        return boardPanel;
    }
}