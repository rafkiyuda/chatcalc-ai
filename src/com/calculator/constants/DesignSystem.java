package com.calculator.constants;

import java.awt.*;

public class DesignSystem {

    // Colors
    public static class Colors {
        public static final Color PRIMARY = Color.decode("#00C853");
        public static final Color SECONDARY = Color.decode("#E8E8E8");
        public static final Color TEXT = Color.decode("#000000");
        public static final Color TEXT_ON_PRIMARY = Color.decode("#FFFFFF");
        public static final Color BACKGROUND = Color.decode("#FFFFFF");
        public static final Color DISPLAY_BACKGROUND = Color.decode("#F5F5F5");
        public static final Color ICON = Color.decode("#4CAF50");
    }

    // Typography
    public static class Typography {
        public static final int DISPLAY_SIZE = 48;
        public static final int EXPRESSION_SIZE = 16;
        public static final int BUTTON_SIZE = 24;
        public static final String FONT_FAMILY = "Roboto";

        public static Font getDisplayFont() {
            return new Font(FONT_FAMILY, Font.BOLD, DISPLAY_SIZE);
        }

        public static Font getExpressionFont() {
            return new Font(FONT_FAMILY, Font.PLAIN, EXPRESSION_SIZE);
        }

        public static Font getButtonFont() {
            return new Font(FONT_FAMILY, Font.PLAIN, BUTTON_SIZE);
        }
    }

    // Spacing
    public static class Spacing {
        public static final int PADDING = 16;
        public static final int BUTTON_GAP = 12;
    }

    // Border Radius
    public static class BorderRadius {
        public static final int BUTTON = 8;
        public static final int DISPLAY = 4;
    }

    // Component Dimensions
    public static class Dimensions {
        public static final int CALCULATOR_WIDTH = 400;
        public static final int CALCULATOR_MIN_HEIGHT = 640;
        public static final int DISPLAY_MIN_HEIGHT = 120;
        public static final int BUTTON_WIDTH = 85;
        public static final int BUTTON_HEIGHT = 80;
        public static final int EQUALS_BUTTON_HEIGHT = 156;
    }
}
