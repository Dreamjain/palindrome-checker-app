import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class UseCase13PalindromeCheckerApp {

    private static final int BENCHMARK_ITERATIONS = 10_000;

    // Method 1: Two Pointer Approach - O(n) time, O(1) auxiliary space.
    public static boolean twoPointerCheck(String str) {
        int start = 0;
        int end = str.length() - 1;

        while (start < end) {
            if (str.charAt(start) != str.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    // Method 2: Stack Approach - O(n) time, O(n) auxiliary space.
    public static boolean stackCheck(String str) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : str.toCharArray()) {
            stack.push(c);
        }

        for (char c : str.toCharArray()) {
            if (c != stack.pop()) {
                return false;
            }
        }
        return true;
    }

    // Method 3: Deque Approach - O(n) time, O(n) auxiliary space.
    public static boolean dequeCheck(String str) {
        Deque<Character> deque = new ArrayDeque<>();

        for (char c : str.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }

        return true;
    }

    private static long benchmark(String input, PalindromeChecker checker) {
        // Warm up the JVM so the comparison is less affected by first-run overhead.
        for (int i = 0; i < 1_000; i++) {
            checker.check(input);
        }

        long start = System.nanoTime();
        for (int i = 0; i < BENCHMARK_ITERATIONS; i++) {
            checker.check(input);
        }
        return (System.nanoTime() - start) / BENCHMARK_ITERATIONS;
    }

    @FunctionalInterface
    private interface PalindromeChecker {
        boolean check(String input);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("Input cannot be empty.");
            return;
        }

        long twoPointerTime = benchmark(input, UseCase13PalindromeCheckerApp::twoPointerCheck);
        long stackTime = benchmark(input, UseCase13PalindromeCheckerApp::stackCheck);
        long dequeTime = benchmark(input, UseCase13PalindromeCheckerApp::dequeCheck);

        boolean expected = twoPointerCheck(input);
        boolean stackResult = stackCheck(input);
        boolean dequeResult = dequeCheck(input);

        if (expected != stackResult || expected != dequeResult) {
            throw new IllegalStateException("Palindrome implementations returned different results.");
        }

        System.out.println("\nResults:");
        System.out.println("Palindrome: " + expected);
        System.out.println("Two Pointer Average: " + twoPointerTime + " ns");
        System.out.println("Stack Average:       " + stackTime + " ns");
        System.out.println("Deque Average:       " + dequeTime + " ns");
        System.out.println("Iterations per method: " + BENCHMARK_ITERATIONS);

        scanner.close();
    }
}
