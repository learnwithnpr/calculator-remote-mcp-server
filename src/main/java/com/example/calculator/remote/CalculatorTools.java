package com.example.calculator.remote;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class CalculatorTools {

    private final CalculatorService calculatorService;

    public CalculatorTools(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @Tool(name = "add", description = "Adds two numbers together")
    public double add(
            @ToolParam(description = "First number") double a,
            @ToolParam(description = "Second number") double b) {
        return calculatorService.add(a, b);
    }

    @Tool(name = "subtract", description = "Subtracts the second number from the first number")
    public double subtract(
            @ToolParam(description = "Number to subtract from") double a,
            @ToolParam(description = "Number to subtract") double b) {
        return calculatorService.subtract(a, b);
    }

    @Tool(name = "multiply", description = "Multiplies two numbers")
    public double multiply(
            @ToolParam(description = "First number") double a,
            @ToolParam(description = "Second number") double b) {
        return calculatorService.multiply(a, b);
    }

    @Tool(name = "divide", description = "Divides the first number by the second number")
    public double divide(
            @ToolParam(description = "Dividend") double a,
            @ToolParam(description = "Divisor (must not be zero)") double b) {
        return calculatorService.divide(a, b);
    }
}
