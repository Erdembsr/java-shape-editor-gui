package shapeeditor;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * A small Swing application: draw a square, change its size, fill and color,
 * and watch the log area.
 */
public class ShapeEditor {

    private JFrame frame;
    private JTextField textField;
    private JTextArea textArea;
    private JComboBox<String> colorBox;
    private SquarePanel squarePanel;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                new ShapeEditor().frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public ShapeEditor() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame("Shape Editor");
        frame.setBounds(100, 100, 506, 327);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        // labels
        addLabel("DATA INPUT", 10, 38, 96);
        addLabel("GRAPHICAL PANEL", 119, 38, 116);
        addLabel("LOG OUTPUTS", 309, 38, 116);
        addLabel("COLORS", 10, 92, 96);

        // input field
        textField = new JTextField();
        textField.setBounds(10, 62, 96, 20);
        frame.getContentPane().add(textField);

        // color choices
        colorBox = new JComboBox<>(new DefaultComboBoxModel<>(
                new String[] {"RED", "GREEN", "BLUE", "BLACK", "ORANGE", "MAGENTA"}));
        colorBox.setSelectedItem("BLUE");
        colorBox.setBounds(10, 119, 96, 22);
        frame.getContentPane().add(colorBox);

        // drawing panel
        squarePanel = new SquarePanel();
        squarePanel.setBounds(113, 60, 154, 171);
        squarePanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        frame.getContentPane().add(squarePanel);

        // log area
        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(309, 59, 170, 171);
        frame.getContentPane().add(scrollPane);

        frame.setJMenuBar(createMenuBar());
    }

    private void addLabel(String text, int x, int y, int width) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Tahoma", Font.BOLD, 12));
        label.setBounds(x, y, width, 13);
        frame.getContentPane().add(label);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // Functions
        JMenu functionsMenu = new JMenu("Functions");
        JMenuItem clearLog = new JMenuItem("Clear Log");
        clearLog.addActionListener(e -> textArea.setText(""));
        functionsMenu.add(clearLog);

        JMenu drawingMenu = new JMenu("Drawing");
        JMenuItem toggleFill = new JMenuItem("Toggle Fill");
        toggleFill.addActionListener(e -> {
            squarePanel.setFill(!squarePanel.getFill());
            textArea.append("Fill status: " + squarePanel.getFill() + "\n");
        });
        JMenuItem inputWidth = new JMenuItem("Input Width");
        inputWidth.addActionListener(e -> {
            Integer size = readSize("width");
            if (size != null) {
                squarePanel.setWidth(size);
                textArea.append("Width set to " + size + "\n");
            }
        });
        JMenuItem inputHeight = new JMenuItem("Input Height");
        inputHeight.addActionListener(e -> {
            Integer size = readSize("height");
            if (size != null) {
                squarePanel.setHeight(size);
                textArea.append("Height set to " + size + "\n");
            }
        });
        drawingMenu.add(toggleFill);
        drawingMenu.add(inputWidth);
        drawingMenu.add(inputHeight);
        functionsMenu.add(drawingMenu);

        // Change Color
        JMenu colorMenu = new JMenu("Change Color");
        JMenuItem fromComboBox = new JMenuItem("Use color from list");
        fromComboBox.addActionListener(e -> {
            Color color = InputUtil.parseColor((String) colorBox.getSelectedItem(), textArea);
            if (color != null) {
                squarePanel.setColor(color);
                textArea.append("Selected color: " + colorBox.getSelectedItem() + "\n");
            }
        });
        JMenuItem inputColor = new JMenuItem("Input Color");
        inputColor.addActionListener(e -> {
            Color color = InputUtil.parseColor(textField.getText(), textArea);
            if (color != null) {
                squarePanel.setColor(color);
                textArea.append("Color set to " + textField.getText().trim() + "\n");
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Enter a color name (e.g. RED) or a hex code (e.g. #FF8800).");
            }
        });
        colorMenu.add(fromComboBox);
        colorMenu.add(inputColor);

        // Help
        JMenu helpMenu = new JMenu("Help");
        JMenuItem about = new JMenuItem("About");
        about.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Shape Editor v1.0"));
        helpMenu.add(about);

        menuBar.add(functionsMenu);
        menuBar.add(colorMenu);
        menuBar.add(helpMenu);
        return menuBar;
    }

    /**
     * Reads a size (1..100) from the input field.
     *
     * @return the size, or null if the input is invalid
     */
    private Integer readSize(String name) {
        String text = textField.getText().trim();

        if (!InputUtil.isInteger(text, textArea)) {
            JOptionPane.showMessageDialog(frame, "Please enter a whole number.");
            return null;
        }

        int value = Integer.parseInt(text);
        if (value <= 0 || value > 100) {
            textArea.append("Invalid range 0<" + name + "<=100: " + value + "\n");
            JOptionPane.showMessageDialog(frame, "The " + name + " must be between 1 and 100.");
            textField.setText("");
            return null;
        }
        return value;
    }
}
