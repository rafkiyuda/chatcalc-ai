package com.calculator.model;

/**
 * Calculator model class that handles all calculation logic
 * Supports arithmetic operations (+, -, *, /) and trigonometric functions (sin, cos, tan)
 */
public class Calculator {
    private double currentValue;
    private double storedValue;
    private String currentOperation;
    private boolean shouldResetDisplay;

    public Calculator() {
        reset();
    }

    /**
     * Reset calculator to initial state
     */
    public void reset() {
        currentValue = 0;
        storedValue = 0;
        currentOperation = null;
        shouldResetDisplay = false;
    }

    /**
     * Append a digit to the current value
     * @param digit The digit as a string
     */
    public void appendDigit(String digit) {
        if (shouldResetDisplay) {
            currentValue = 0;
            shouldResetDisplay = false;
        }
    }

    /**
     * Set the current value from string input
     * @param value The value as a string
     */
    public void setValue(String value) {
        try {
            currentValue = Double.parseDouble(value);
        } catch (NumberFormatException e) {
            currentValue = 0;
        }
    }

    /**
     * Get the current value
     * @return Current value as double
     */
    public double getCurrentValue() {
        return currentValue;
    }

    /**
     * Set an operation (+, -, *, /)
     * @param operation The operation symbol
     */
    public void setOperation(String operation) {
        if (currentOperation != null && !shouldResetDisplay) {
            calculate();
        } else {
            storedValue = currentValue;
        }
        currentOperation = operation;
        shouldResetDisplay = true;
    }

    /**
     * Calculate the result based on the stored operation
     * @return The result of the calculation
     */
    public double calculate() {
        if (currentOperation == null) {
            return currentValue;
        }

        double result = 0;
        switch (currentOperation) {
            case "+":
                result = storedValue + currentValue;
                break;
            case "-":
                result = storedValue - currentValue;
                break;
            case "*":
            case "×":
                result = storedValue * currentValue;
                break;
            case "/":
                if (currentValue != 0) {
                    result = storedValue / currentValue;
                } else {
                    throw new ArithmeticException("Cannot divide by zero");
                }
                break;
            default:
                result = currentValue;
        }

        currentValue = result;
        storedValue = result;
        currentOperation = null;
        shouldResetDisplay = true;
        return result;
    }

    /**
     * Calculate sine of current value (in degrees)
     * @return Sine value
     */
    public double sine() {
        currentValue = Math.sin(Math.toRadians(currentValue));
        shouldResetDisplay = true;
        return currentValue;
    }

    /**
     * Calculate cosine of current value (in degrees)
     * @return Cosine value
     */
    public double cosine() {
        currentValue = Math.cos(Math.toRadians(currentValue));
        shouldResetDisplay = true;
        return currentValue;
    }

    /**
     * Calculate tangent of current value (in degrees)
     * @return Tangent value
     */
    public double tangent() {
        currentValue = Math.tan(Math.toRadians(currentValue));
        shouldResetDisplay = true;
        return currentValue;
    }

    /**
     * Check if display should be reset on next input
     * @return true if display should be reset
     */
    public boolean shouldResetDisplay() {
        return shouldResetDisplay;
    }

    /**
     * Set whether display should be reset on next input
     * @param shouldReset true to reset display on next input
     */
    public void setShouldResetDisplay(boolean shouldReset) {
        this.shouldResetDisplay = shouldReset;
    }
}
