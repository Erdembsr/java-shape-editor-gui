package shapeeditor;

import java.awt.Color;

import javax.swing.JTextArea;

/**
 * Small helpers for validating user input. Results are written to a log area.
 */
public class InputUtil {

    /** Returns true if the text is a whole number, and logs the result. */
    public static boolean isInteger(String input, JTextArea log) {
        try {
            int number = Integer.parseInt(input.trim());
            log.append("Valid integer: " + number + "\n");
            return true;
        } catch (NumberFormatException e) {
            log.append("Invalid integer: " + input + "\n");
            return false;
        }
    }

    /**
     * Converts a color name (RED, GREEN, BLUE, BLACK, ORANGE, MAGENTA) or a hex
     * code such as #FF8800 to a Color.
     *
     * @return the color, or null if the text is not a valid color
     */
    public static Color parseColor(String input, JTextArea log) {
        if (input == null || input.trim().isEmpty()) {
            log.append("Invalid color: (empty)\n");
            return null;
        }

        String text = input.trim();
        switch (text.toUpperCase()) {
        case "RED":
            return Color.RED;
        case "GREEN":
            return Color.GREEN;
        case "BLUE":
            return Color.BLUE;
        case "BLACK":
            return Color.BLACK;
        case "ORANGE":
            return Color.ORANGE;
        case "MAGENTA":
            return Color.MAGENTA;
        default:
            try {
                return Color.decode(text);
            } catch (NumberFormatException e) {
                log.append("Invalid color: " + text + "\n");
                return null;
            }
        }
    }
}
