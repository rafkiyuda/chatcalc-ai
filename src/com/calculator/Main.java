package com.calculator;

import com.calculator.constants.DesignSystem;
import com.calculator.ui.CalculatorPanel;
import com.calculator.ui.AskAIPanel;

import javax.swing.*;
import java.awt.*;

/**
 * Main application class for Calculator with AI
 * Entry point for the application
 */
public class Main {

    public static void main(String[] args) {
        // Set look and feel to system default for better appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Create and show GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                createAndShowGUI();
            }
        });
    }

    private static void createAndShowGUI() {
        // Create main frame
        JFrame frame = new JFrame("Calculator with AI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        // Make tabs more prominent with custom styling
        UIManager.put("TabbedPane.selected", DesignSystem.Colors.PRIMARY);
        UIManager.put("TabbedPane.background", DesignSystem.Colors.SECONDARY);
        UIManager.put("TabbedPane.foreground", DesignSystem.Colors.TEXT);
        UIManager.put("TabbedPane.focus", DesignSystem.Colors.PRIMARY);
        UIManager.put("TabbedPane.contentBorderInsets", new Insets(2, 2, 2, 2));
        UIManager.put("TabbedPane.tabInsets", new Insets(10, 20, 10, 20));

        // Create tabbed pane with customized appearance
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font(DesignSystem.Typography.FONT_FAMILY, Font.BOLD, 16));
        tabbedPane.setBackground(DesignSystem.Colors.SECONDARY);
        tabbedPane.setForeground(DesignSystem.Colors.TEXT);

        // Create and add Calculator panel
        CalculatorPanel calculatorPanel = new CalculatorPanel();
        tabbedPane.addTab("Calculator", calculatorPanel);

        // Create and add Ask AI panel
        AskAIPanel askAIPanel = new AskAIPanel();
        tabbedPane.addTab("Ask with AI", askAIPanel);

        // Add tabbed pane to frame
        frame.add(tabbedPane);

        // Set frame size and location
        // Calculator needs: padding(16*2) + display(120) + 5 rows of buttons(72*5) + gaps(12*4) + spacing
        int calculatorHeight = (DesignSystem.Spacing.PADDING * 2) +
//                              DesignSystem.Dimensions.DISPLAY_MIN_HEIGHT +
                              (DesignSystem.Dimensions.BUTTON_HEIGHT * 5) +
                              (DesignSystem.Spacing.BUTTON_GAP * 5) +
                              60; // Extra space for tab header and window decorations

        frame.setSize(DesignSystem.Dimensions.CALCULATOR_WIDTH + 20,
                     calculatorHeight);
        frame.setLocationRelativeTo(null); // Center on screen

        // Make frame visible
        frame.setVisible(true);
    }
}
