package com.calculator.ui;

import com.calculator.constants.DesignSystem;
import com.calculator.service.GeminiService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Ask AI Panel
 * Provides interface for asking questions to AI
 */
public class AskAIPanel extends JPanel {
    private JTextField questionField;
    private JTextArea responseArea;
    private JButton askButton;
    private JButton clearHistoryButton;
    private GeminiService geminiService;

    public AskAIPanel() {
        geminiService = new GeminiService();
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBackground(DesignSystem.Colors.BACKGROUND);
        setBorder(new EmptyBorder(DesignSystem.Spacing.PADDING,
                                  DesignSystem.Spacing.PADDING,
                                  DesignSystem.Spacing.PADDING,
                                  DesignSystem.Spacing.PADDING));

        // Create top panel with question input
        JPanel topPanel = createQuestionPanel();
        add(topPanel, BorderLayout.NORTH);

        // Create center panel with response area
        JPanel centerPanel = createResponsePanel();
        add(centerPanel, BorderLayout.CENTER);
    }

    private JPanel createQuestionPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBackground(DesignSystem.Colors.BACKGROUND);

        // Question label
        JLabel questionLabel = new JLabel("Pertanyaan:");
        questionLabel.setFont(new Font(DesignSystem.Typography.FONT_FAMILY, Font.BOLD, 16));
        questionLabel.setForeground(DesignSystem.Colors.TEXT);

        // Question input field
        questionField = new JTextField();
        questionField.setFont(new Font(DesignSystem.Typography.FONT_FAMILY, Font.PLAIN, 16));
        questionField.setPreferredSize(new Dimension(300, 40));
        questionField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        // Ask button with custom rendering
        askButton = new JButton("Tanya AI") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isPressed()) {
                    g2.setColor(DesignSystem.Colors.PRIMARY.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(DesignSystem.Colors.PRIMARY.brighter());
                } else {
                    g2.setColor(DesignSystem.Colors.PRIMARY);
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();

                super.paintComponent(g);
            }
        };
        askButton.setFont(new Font(DesignSystem.Typography.FONT_FAMILY, Font.BOLD, 14));
        askButton.setForeground(DesignSystem.Colors.TEXT_ON_PRIMARY);
        askButton.setContentAreaFilled(false);
        askButton.setBorderPainted(false);
        askButton.setFocusPainted(false);
        askButton.setPreferredSize(new Dimension(120, 40));
        askButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAskButton();
            }
        });

        // Add action listener for Enter key in text field
        questionField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAskButton();
            }
        });

        // Assemble panel
        JPanel inputPanel = new JPanel(new BorderLayout(10, 0));
        inputPanel.setBackground(DesignSystem.Colors.BACKGROUND);
        inputPanel.add(questionField, BorderLayout.CENTER);
        inputPanel.add(askButton, BorderLayout.EAST);

        panel.add(questionLabel, BorderLayout.NORTH);
        panel.add(inputPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createResponsePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(0, 10));
        panel.setBackground(DesignSystem.Colors.BACKGROUND);

        // Response label
        JLabel responseLabel = new JLabel("Jawaban:");
        responseLabel.setFont(new Font(DesignSystem.Typography.FONT_FAMILY, Font.BOLD, 16));
        responseLabel.setForeground(DesignSystem.Colors.TEXT);

        // Response text area
        responseArea = new JTextArea();
        responseArea.setFont(new Font(DesignSystem.Typography.FONT_FAMILY, Font.PLAIN, 14));
        responseArea.setLineWrap(true);
        responseArea.setWrapStyleWord(true);
        responseArea.setEditable(false);
        responseArea.setBackground(DesignSystem.Colors.DISPLAY_BACKGROUND);
        responseArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        responseArea.setText("Tanyakan pertanyaan matematika untuk memulai!\n\nSaya adalah asisten guru matematika. Saya bisa membantu dengan aritmatika, aljabar, geometri, kalkulus, dan lainnya!");

        // Scroll pane for response area
        JScrollPane scrollPane = new JScrollPane(responseArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));

        // Clear history button
        clearHistoryButton = new JButton("Hapus Riwayat") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isPressed()) {
                    g2.setColor(DesignSystem.Colors.SECONDARY.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(DesignSystem.Colors.SECONDARY.brighter());
                } else {
                    g2.setColor(DesignSystem.Colors.SECONDARY);
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();

                super.paintComponent(g);
            }
        };
        clearHistoryButton.setFont(new Font(DesignSystem.Typography.FONT_FAMILY, Font.PLAIN, 12));
        clearHistoryButton.setForeground(DesignSystem.Colors.TEXT);
        clearHistoryButton.setContentAreaFilled(false);
        clearHistoryButton.setBorderPainted(false);
        clearHistoryButton.setFocusPainted(false);
        clearHistoryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleClearHistory();
            }
        });

        // Top panel with label and clear button
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(DesignSystem.Colors.BACKGROUND);
        topPanel.add(responseLabel, BorderLayout.WEST);
        topPanel.add(clearHistoryButton, BorderLayout.EAST);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void handleClearHistory() {
        geminiService.clearHistory();
        responseArea.setText("Riwayat percakapan telah dihapus!\n\nSaya adalah asisten guru matematika. Tanyakan pertanyaan matematika apapun!");
    }

    private void handleAskButton() {
        String question = questionField.getText().trim();

        if (question.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Silakan masukkan pertanyaan.",
                "Pertanyaan Kosong",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Disable button and show loading message
        askButton.setEnabled(false);
        responseArea.setText("Sedang berpikir...");

        // Call Gemini API in a background thread to avoid freezing the UI
        SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {
            @Override
            protected String doInBackground() throws Exception {
                return geminiService.askQuestion(question);
            }

            @Override
            protected void done() {
                try {
                    String response = get();
                    responseArea.setText(response);
                } catch (Exception e) {
                    responseArea.setText("Error: " + e.getMessage());
                }
                askButton.setEnabled(true);
            }
        };

        worker.execute();

        // Clear the question field
        questionField.setText("");
    }
}
