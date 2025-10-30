package com.calculator.ui;

import com.calculator.constants.DesignSystem;
import com.calculator.model.Calculator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Calculator UI Panel
 * Displays calculator interface with arithmetic and trigonometric operations
 */
public class CalculatorPanel extends JPanel {
    private Calculator calculator;
    private JTextField displayField;
    private JLabel expressionLabel;
    private String currentExpression = "";

    public CalculatorPanel() {
        calculator = new Calculator();
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10)); // 10px gap to match AskAIPanel
        setBackground(DesignSystem.Colors.BACKGROUND);
        setBorder(new EmptyBorder(DesignSystem.Spacing.PADDING,
                                  DesignSystem.Spacing.PADDING,
                                  DesignSystem.Spacing.PADDING,
                                  DesignSystem.Spacing.PADDING));

        // Create display area
        add(createDisplayArea(), BorderLayout.NORTH);

        // Create button panel
        add(createButtonPanel(), BorderLayout.CENTER);
    }

    private JPanel createDisplayArea() {
        JPanel displayPanel = new JPanel();
        displayPanel.setLayout(new BorderLayout());
        displayPanel.setBackground(DesignSystem.Colors.DISPLAY_BACKGROUND);
        displayPanel.setBorder(new EmptyBorder(DesignSystem.Spacing.PADDING,
                                               DesignSystem.Spacing.PADDING,
                                               DesignSystem.Spacing.PADDING,
                                               DesignSystem.Spacing.PADDING));
        displayPanel.setPreferredSize(new Dimension(
            DesignSystem.Dimensions.CALCULATOR_WIDTH - 2 * DesignSystem.Spacing.PADDING,
            120
        ));

        // Expression label (shows calculation history)
        expressionLabel = new JLabel(" ");
        expressionLabel.setFont(DesignSystem.Typography.getExpressionFont());
        expressionLabel.setForeground(Color.GRAY);
        expressionLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        // Display field (shows current number)
        displayField = new JTextField("0");
        displayField.setFont(DesignSystem.Typography.getDisplayFont());
        displayField.setForeground(DesignSystem.Colors.TEXT);
        displayField.setBackground(DesignSystem.Colors.DISPLAY_BACKGROUND);
        displayField.setBorder(null);
        displayField.setEditable(false);
        displayField.setHorizontalAlignment(SwingConstants.RIGHT);

        displayPanel.add(expressionLabel, BorderLayout.NORTH);
        displayPanel.add(displayField, BorderLayout.CENTER);

        return displayPanel;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridBagLayout());
        buttonPanel.setBackground(DesignSystem.Colors.BACKGROUND);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(DesignSystem.Spacing.BUTTON_GAP / 2,
                               DesignSystem.Spacing.BUTTON_GAP / 2,
                               DesignSystem.Spacing.BUTTON_GAP / 2,
                               DesignSystem.Spacing.BUTTON_GAP / 2);
        gbc.fill = GridBagConstraints.BOTH;

        // Row 0: C, sin, cos, tan, /
        addButton(buttonPanel, "C", 0, 0, 1, 1, gbc, true);
        addButton(buttonPanel, "sin", 1, 0, 1, 1, gbc, false);
        addButton(buttonPanel, "cos", 2, 0, 1, 1, gbc, false);
        addButton(buttonPanel, "tan", 3, 0, 1, 1, gbc, false);
        addButton(buttonPanel, "/", 4, 0, 1, 1, gbc, true);

        // Row 1: 7, 8, 9, ×
        addButton(buttonPanel, "7", 0, 1, 1, 1, gbc, false);
        addButton(buttonPanel, "8", 1, 1, 1, 1, gbc, false);
        addButton(buttonPanel, "9", 2, 1, 1, 1, gbc, false);
        addButton(buttonPanel, "×", 3, 1, 1, 1, gbc, true);

        // Row 2: 4, 5, 6, -
        addButton(buttonPanel, "4", 0, 2, 1, 1, gbc, false);
        addButton(buttonPanel, "5", 1, 2, 1, 1, gbc, false);
        addButton(buttonPanel, "6", 2, 2, 1, 1, gbc, false);
        addButton(buttonPanel, "-", 3, 2, 1, 1, gbc, true);

        // Row 3: 1, 2, 3, +
        addButton(buttonPanel, "1", 0, 3, 1, 1, gbc, false);
        addButton(buttonPanel, "2", 1, 3, 1, 1, gbc, false);
        addButton(buttonPanel, "3", 2, 3, 1, 1, gbc, false);
        addButton(buttonPanel, "+", 3, 3, 1, 1, gbc, true);

        // Row 4-5: ., 0, ←, = (spans 2 rows)
        addButton(buttonPanel, ".", 0, 4, 1, 1, gbc, false);
        addButton(buttonPanel, "0", 1, 4, 1, 1, gbc, false);
        addButton(buttonPanel, "←", 2, 4, 1, 1, gbc, false);
        addButton(buttonPanel, "=", 3, 4, 1, 2, gbc, true);

        return buttonPanel;
    }

    private void addButton(JPanel panel, String text, int gridx, int gridy,
                          int gridwidth, int gridheight, GridBagConstraints gbc,
                          boolean isOperator) {
        RoundedButton button = new RoundedButton(text, DesignSystem.BorderRadius.BUTTON);
        button.setFont(DesignSystem.Typography.getButtonFont());
        button.setFocusPainted(false);
        button.setBorderPainted(false);

        if (isOperator || text.equals("=")) {
            button.setBackground(DesignSystem.Colors.PRIMARY);
            button.setForeground(DesignSystem.Colors.TEXT_ON_PRIMARY);
        } else {
            button.setBackground(DesignSystem.Colors.SECONDARY);
            button.setForeground(DesignSystem.Colors.TEXT);
        }

        // Set preferred size
        int width = DesignSystem.Dimensions.BUTTON_WIDTH;
        int height = (gridheight == 2) ? DesignSystem.Dimensions.EQUALS_BUTTON_HEIGHT :
                                         DesignSystem.Dimensions.BUTTON_HEIGHT;
        button.setPreferredSize(new Dimension(width, height));

        // Add action listener
        button.addActionListener(new ButtonClickListener(text));

        gbc.gridx = gridx;
        gbc.gridy = gridy;
        gbc.gridwidth = gridwidth;
        gbc.gridheight = gridheight;
        panel.add(button, gbc);
    }

    private class ButtonClickListener implements ActionListener {
        private String buttonText;

        public ButtonClickListener(String text) {
            this.buttonText = text;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            handleButtonClick(buttonText);
        }
    }

    private void handleButtonClick(String button) {
        try {
            switch (button) {
                case "C":
                    calculator.reset();
                    displayField.setText("0");
                    expressionLabel.setText(" ");
                    currentExpression = "";
                    break;

                case "←":
                    String current = displayField.getText();
                    if (current.length() > 1) {
                        displayField.setText(current.substring(0, current.length() - 1));
                    } else {
                        displayField.setText("0");
                    }
                    break;

                case "+":
                case "-":
                case "×":
                case "/":
                    calculator.setValue(displayField.getText());
                    calculator.setOperation(button);
                    currentExpression = displayField.getText() + " " + button;
                    expressionLabel.setText(currentExpression);
                    break;

                case "=":
                    calculator.setValue(displayField.getText());
                    double result = calculator.calculate();
                    displayField.setText(formatResult(result));
                    expressionLabel.setText(currentExpression + " " + displayField.getText() + " =");
                    currentExpression = "";
                    break;

                case "sin":
                    calculator.setValue(displayField.getText());
                    double sinResult = calculator.sine();
                    displayField.setText(formatResult(sinResult));
                    expressionLabel.setText("sin(" + displayField.getText() + ")");
                    break;

                case "cos":
                    calculator.setValue(displayField.getText());
                    double cosResult = calculator.cosine();
                    displayField.setText(formatResult(cosResult));
                    expressionLabel.setText("cos(" + displayField.getText() + ")");
                    break;

                case "tan":
                    calculator.setValue(displayField.getText());
                    double tanResult = calculator.tangent();
                    displayField.setText(formatResult(tanResult));
                    expressionLabel.setText("tan(" + displayField.getText() + ")");
                    break;

                case ".":
                    if (calculator.shouldResetDisplay()) {
                        displayField.setText("0.");
                        calculator.setShouldResetDisplay(false);
                    } else if (!displayField.getText().contains(".")) {
                        displayField.setText(displayField.getText() + ".");
                    }
                    break;

                default: // Number buttons
                    if (calculator.shouldResetDisplay() || displayField.getText().equals("0")) {
                        displayField.setText(button);
                        calculator.setShouldResetDisplay(false);
                    } else {
                        displayField.setText(displayField.getText() + button);
                    }
                    break;
            }
        } catch (ArithmeticException ex) {
            displayField.setText("Error");
            expressionLabel.setText(ex.getMessage());
        }
    }

    private String formatResult(double result) {
        // If result is an integer, display without decimal point
        if (result == (long) result) {
            return String.format("%d", (long) result);
        } else {
            return String.format("%.8f", result).replaceAll("0*$", "").replaceAll("\\.$", "");
        }
    }

    /**
     * Custom JButton with rounded corners
     */
    private class RoundedButton extends JButton {
        private int cornerRadius;

        public RoundedButton(String text, int radius) {
            super(text);
            this.cornerRadius = radius;
            setContentAreaFilled(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (getModel().isPressed()) {
                g2.setColor(getBackground().darker());
            } else if (getModel().isRollover()) {
                g2.setColor(getBackground().brighter());
            } else {
                g2.setColor(getBackground());
            }

            g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
            g2.dispose();

            super.paintComponent(g);
        }
    }
}
