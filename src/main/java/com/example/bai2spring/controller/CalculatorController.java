package com.example.bai2spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {

    // Hiển thị form
    @GetMapping("/calculator")
    public String showCalculator() {
        return "calculator"; // trỏ tới calculator.html
    }

    // Xử lý form POST
    @PostMapping("/calculate")
    public String calculate(
            @RequestParam("a") double a,
            @RequestParam("b") double b,
            @RequestParam("operator") String operator,
            Model model) {

        double result = 0;

        switch (operator) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            case "/":
                result = (b != 0) ? a / b : 0;
                break;
        }

        model.addAttribute("a", a);
        model.addAttribute("b", b);
        model.addAttribute("operator", operator);
        model.addAttribute("result", result);

        return "calculator"; // quay lại trang calculator.html
    }
}
