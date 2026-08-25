package com.example.calculator.remote;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CalculatorRemoteMcpApplication {

    public static void main(String[] args) {
        SpringApplication.run(CalculatorRemoteMcpApplication.class, args);
    }

    @Bean
    public ToolCallbackProvider calculatorToolCallbacks(CalculatorTools calculatorTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(calculatorTools)
                .build();
    }
}
