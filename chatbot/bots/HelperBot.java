package chatbot.bots;

import java.io.*;
import java.util.*;

public class HelperBot extends ChatBot {

    public HelperBot(String name) {
        super(name);
    }

    @Override
    public String respond(String input) {
        String msg = input.toLowerCase().trim();

        // Check for addition
        if (msg.contains("add") || msg.contains("+")) {
            return handleAddition(msg);
        }

        // Check for subtraction
        else if (msg.contains("subtract") || msg.contains("-")) {
            return handleSubtraction(msg);
        }

        // Check for multiplication
        else if (msg.contains("multiply") || msg.contains("*") || msg.contains("x")) {
            return handleMultiplication(msg);
        }

        // Check for division
        else if (msg.contains("divide") || msg.contains("/")) {
            return handleDivision(msg);
        }

        // Check for square
        else if (msg.contains("square")) {
            return handleSquare(msg);
        }

        // Check for square root
        else if (msg.contains("sqrt") || msg.contains("square root")) {
            return handleSqrt(msg);
        }

        return "I can perform simple calculations: add, subtract, multiply, divide, square, square root.";
    }

    // ---------------- Math Handlers ----------------

    private String handleAddition(String msg) {
        List<Integer> nums = extractNumbers(msg);
        if (nums.isEmpty()) return "Please provide numbers to add.";
        int sum = 0;
        for (int n : nums) sum += n;
        return "The sum is: " + sum;
    }

    private String handleSubtraction(String msg) {
        List<Integer> nums = extractNumbers(msg);
        if (nums.size() < 2) return "Please provide two numbers to subtract.";
        return "The difference is: " + (nums.get(0) - nums.get(1));
    }

    private String handleMultiplication(String msg) {
        List<Integer> nums = extractNumbers(msg);
        if (nums.isEmpty()) return "Please provide numbers to multiply.";
        int product = 1;
        for (int n : nums) product *= n;
        return "The product is: " + product;
    }

    private String handleDivision(String msg) {
        List<Integer> nums = extractNumbers(msg);
        if (nums.size() < 2) return "Please provide numerator and denominator.";
        int numerator = nums.get(0);
        int denominator = nums.get(1);
        if (denominator == 0) return "Cannot divide by zero!";
        return "The quotient is: " + ((double) numerator / denominator);
    }

    private String handleSquare(String msg) {
        List<Integer> nums = extractNumbers(msg);
        if (nums.isEmpty()) return "Please provide a number to square.";
        int n = nums.get(0);
        return "The square is: " + (n * n);
    }

    private String handleSqrt(String msg) {
        List<Integer> nums = extractNumbers(msg);
        if (nums.isEmpty()) return "Please provide a number to find the square root.";
        int n = nums.get(0);
        if (n < 0) return "Cannot find square root of negative number!";
        return "The square root is: " + Math.sqrt(n);
    }

    // ---------------- Helper Method ----------------
    private List<Integer> extractNumbers(String msg) {
        List<Integer> nums = new ArrayList<>();
        String[] tokens = msg.split("[^0-9]+"); // split by non-digit characters
        for (String t : tokens) {
            if (!t.isEmpty()) {
                try {
                    nums.add(Integer.parseInt(t));
                } catch (NumberFormatException e) {
                    // skip invalid numbers
                }
            }
        }
        return nums;
    }
}
