
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class main {
    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Duzgun tam eded daxil edin.");
            }
        }
    }

    // bu kodun çoxu hissesi ai ile yazilib müellim amma kodun her hissesini basadüsürem ve izah edebilerem
    // cox sagolun

    static double toFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    static void task1() {
        System.out.printf("%5s %8s%n", "C", "F");

        for (int c = -20; c <= 40; c += 5) {
            System.out.printf("%5d %8.1f%n", c, toFahrenheit(c));
        }
    }

    static void task2() {
        System.out.print("Password: ");
        String password = sc.nextLine();
        boolean upper = false, lower = false, digit = false, symbol = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) upper = true;
            if (Character.isLowerCase(ch)) lower = true;
            if (Character.isDigit(ch)) digit = true;
            if (!Character.isLetterOrDigit(ch)) symbol = true;
        }

        int score = 0;
        ArrayList<String> missing = new ArrayList<>();

        if (password.length() >= 8) score++;
        else missing.add("minimum 8 herfli soz");

        if (upper) score++;
        else missing.add("boyük herf");

        if (lower) score++;
        else missing.add("kicik herf");

        if (digit) score++;
        else missing.add("reqem");

        if (symbol) score++;
        else missing.add("simbol");

        String strength = score <= 2 ? "Weak" : score <= 4 ? "Medium" : "Strong";

        System.out.println("Score: " + score + "/5 -> " + strength);
        System.out.println("Missing: " +
                (missing.isEmpty() ? "none" : String.join(", ", missing)));
    }

    static void task3() {
        int number = random.nextInt(50) + 1;
        int triesLeft = 6;
        int triesUsed = 0;
        boolean won = false;

        while (triesLeft > 0 && !won) {
            int guess = readInt("Guess (1-50): ");

            if (guess < 1 || guess > 50) {
                System.out.println("Eded 1 ile 50 arasinda olmalidir.");
                continue;
            }

            triesLeft--;
            triesUsed++;

            if (guess == number) {
                won = true;
                System.out.println("Correct! Tries used: " + triesUsed);
            } else if (guess < number) {
                System.out.println("Higher. " + triesLeft + " tries left.");
            } else {
                System.out.println("Lower. " + triesLeft + " tries left.");
            }
        }

        if (!won) System.out.println("You lost! Number was: " + number);
    }

    static void task4() {
        String[] items = {"Notebook", "Backpack", "Pen", "Mouse", "Headphones"};
        double[] prices = {3.50, 45.00, 1.50, 20.00, 30.00};
        int[] quantities = {4, 1, 5, 2, 1};

        double subtotal = 0;

        System.out.printf("%-15s %8s %5s %10s%n", "Item", "Price", "Qty", "Total");
        System.out.println("------------------------------------------");

        for (int i = 0; i < items.length; i++) {
            double lineTotal = prices[i] * quantities[i];
            subtotal += lineTotal;

            System.out.printf("%-15s %8.2f %5d %10.2f%n",
                    items[i], prices[i], quantities[i], lineTotal);
        }

        double discount = subtotal > 100 ? subtotal * 0.10 : 0;

        System.out.printf("%nSubtotal: %.2f%n", subtotal);
        System.out.printf("Discount (10%%): -%.2f%n", discount);
        System.out.printf("Total: %.2f%n", subtotal - discount);
    }

    static void task5() {
        System.out.print("Text: ");
        String text = sc.nextLine();

        String trimmed = text.trim();
        String[] words = trimmed.isEmpty() ? new String[0] : trimmed.split("\\s+");

        int vowels = 0, consonants = 0, digits = 0, spaces = 0;
        String longestWord = "";

        for (String word : words) {
            if (word.length() > longestWord.length()) longestWord = word;
        }

        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));

            if (ch == ' ') spaces++;
            else if (Character.isDigit(ch)) digits++;
            else if (Character.isLetter(ch)) {
                if ("aeiou".indexOf(ch) >= 0) vowels++;
                else consonants++;
            }
        }

        System.out.println("Words: " + words.length);
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);
        System.out.println("Longest word: " + longestWord);
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;

        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }

        return true;
    }

    static int[] primeFactors(int n) {
        int[] factors = new int[32];
        int count = 0;

        for (int divisor = 2; divisor <= n / divisor; divisor++) {
            while (n % divisor == 0) {
                factors[count++] = divisor;
                n /= divisor;
            }
        }

        if (n > 1) factors[count++] = n;

        return Arrays.copyOf(factors, count);
    }

    static void task6() {
        int number = readInt("Number: ");

        if (number < 2) {
            System.out.println("Number must be at least 2.");
            return;
        }

        int[] factors = primeFactors(number);

        for (int i = 0; i < factors.length; i++) {
            if (i > 0) System.out.print(" x ");
            System.out.print(factors[i]);
        }

        System.out.println();
    }

    static double studentAverage(int[][] scores, int student) {
        int sum = 0;

        for (int score : scores[student]) sum += score;

        return (double) sum / scores[student].length;
    }

    static double subjectAverage(int[][] scores, int subject) {
        int sum = 0;

        for (int[] score : scores) sum += score[subject];

        return (double) sum / scores.length;
    }

    static void task7() {
        int[][] scores = {
                {85, 80, 88},
                {70, 75, 70},
                {90, 88, 92},
                {65, 60, 70}
        };

        double bestAverage = -1;
        int bestStudent = 0;

        System.out.println("Student averages:");

        for (int i = 0; i < scores.length; i++) {
            double avg = studentAverage(scores, i);
            System.out.printf("Student %d: %.1f%n", i + 1, avg);

            if (avg > bestAverage) {
                bestAverage = avg;
                bestStudent = i;
            }
        }

        double hardestAverage = Double.MAX_VALUE;
        int hardestSubject = 0;

        System.out.println("Subject averages:");

        for (int i = 0; i < scores[0].length; i++) {
            double avg = subjectAverage(scores, i);
            System.out.printf("Subject %d: %.1f%n", i + 1, avg);

            if (avg < hardestAverage) {
                hardestAverage = avg;
                hardestSubject = i;
            }
        }

        System.out.println("Best student: " + (bestStudent + 1));
        System.out.println("Hardest subject: " + (hardestSubject + 1));
    }

    static int judge(char player, char computer) {
        return switch (player) {
            case 'r' -> switch (computer) {
                case 'r' -> 0;
                case 's' -> 1;
                default -> -1;
            };
            case 'p' -> switch (computer) {
                case 'p' -> 0;
                case 'r' -> 1;
                default -> -1;
            };
            case 's' -> switch (computer) {
                case 's' -> 0;
                case 'p' -> 1;
                default -> -1;
            };
            default -> 0;
        };
    }

    static void task8() {
        int playerScore = 0, computerScore = 0;
        char[] moves = {'r', 'p', 's'};

        for (int round = 1;
             round <= 5 && playerScore < 3 && computerScore < 3;
             round++) {

            char player;

            while (true) {
                System.out.print("Your move (r/p/s): ");
                String input = sc.nextLine().trim().toLowerCase();

                if (input.length() == 1 &&
                        "rps".indexOf(input.charAt(0)) >= 0) {
                    player = input.charAt(0);
                    break;
                }

                System.out.println("Invalid move. Enter r, p or s.");
            }

            char computer = moves[random.nextInt(3)];
            int result = judge(player, computer);

            System.out.print("Computer chose " + computer + ". ");

            if (result == 1) {
                playerScore++;
                System.out.print("You win the round. ");
            } else if (result == -1) {
                computerScore++;
                System.out.print("Computer wins the round. ");
            } else {
                System.out.print("Draw. ");
            }

            System.out.println("Score " + playerScore + "-" + computerScore);
        }

        if (playerScore == 3) System.out.println("You win the game!");
        else if (computerScore == 3) System.out.println("Computer wins the game!");
        else System.out.println("Game ended.");
    }

    static void printBoard(char[][] board) {
        for (int row = 0; row < 3; row++) {
            System.out.println(" " + board[row][0] + " | " +
                    board[row][1] + " | " + board[row][2]);

            if (row < 2) System.out.println("---+---+---");
        }
    }

    static boolean isWin(char[][] board, char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player &&
                    board[i][1] == player &&
                    board[i][2] == player) return true;

            if (board[0][i] == player &&
                    board[1][i] == player &&
                    board[2][i] == player) return true;
        }

        if (board[0][0] == player &&
                board[1][1] == player &&
                board[2][2] == player) return true;

        return board[0][2] == player &&
                board[1][1] == player &&
                board[2][0] == player;
    }

    static boolean isFull(char[][] board) {
        for (char[] row : board) {
            for (char cell : row) {
                if (cell == ' ') return false;
            }
        }

        return true;
    }

    static void task9() {
        char[][] board = new char[3][3];

        for (char[] row : board) Arrays.fill(row, ' ');

        char player = 'X';

        while (true) {
            printBoard(board);
            System.out.println("Player " + player);

            int row = readInt("Row (1-3): ");
            int col = readInt("Column (1-3): ");

            if (row < 1 || row > 3 || col < 1 || col > 3) {
                System.out.println("Row and column must be from 1 to 3.");
                continue;
            }

            if (board[row - 1][col - 1] != ' ') {
                System.out.println("Square already taken.");
                continue;
            }

            board[row - 1][col - 1] = player;

            if (isWin(board, player)) {
                printBoard(board);
                System.out.println(player + " wins!");
                return;
            }

            if (isFull(board)) {
                printBoard(board);
                System.out.println("Draw");
                return;
            }

            player = player == 'X' ? 'O' : 'X';
        }
    }

    static double balance = 500.00;
    static String[] transactions = new String[5];
    static int transactionCount = 0;

    static void addTransaction(String transaction) {
        if (transactionCount < transactions.length) {
            transactions[transactionCount++] = transaction;
        } else {
            for (int i = 0; i < transactions.length - 1; i++) {
                transactions[i] = transactions[i + 1];
            }

            transactions[transactions.length - 1] = transaction;
        }
    }

    static void showBalance() {
        System.out.printf("Balance: %.2f%n", balance);
    }

    static double readAmount(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Duzgun mebleg daxil edin.");
            }
        }
    }

    static void deposit() {
        double amount = readAmount("Amount: ");

        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
            return;
        }

        balance += amount;
        addTransaction(String.format("Deposit: +%.2f", amount));
        System.out.printf("Deposited: %.2f%n", amount);
        showBalance();
    }

    static void withdraw() {
        double amount = readAmount("Amount: ");

        if (amount <= 0 || amount % 10 != 0) {
            System.out.println("Amounts must be positive multiples of 10.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }

        balance -= amount;
        addTransaction(String.format("Withdraw: -%.2f", amount));
        System.out.printf("Withdrawn: %.2f%n", amount);
        showBalance();
    }

    static void miniStatement() {
        System.out.println("=== MINI STATEMENT ===");

        if (transactionCount == 0) {
            System.out.println("No transactions.");
            return;
        }

        for (int i = transactionCount - 1; i >= 0; i--) {
            System.out.println(transactions[i]);
        }
    }

    static void task10() {
        int pin = 2008;
        boolean authenticated = false;

        for (int attempt = 1; attempt <= 3; attempt++) {
            int enteredPin = readInt("Enter 4-digit PIN: ");

            if (enteredPin >= 1000 && enteredPin <= 9999 &&
                    enteredPin == pin) {
                authenticated = true;
                break;
            }
            System.out.println("Incorrect PIN. Attempts left: " + (3 - attempt));
        }
        if (!authenticated) {
            System.out.println("Card blocked.");
            return;
        }

        int choice;

        do {
            System.out.println("\n=== ATM ===");
            System.out.println("1) Balance");
            System.out.println("2) Deposit");
            System.out.println("3) Withdraw");
            System.out.println("4) Mini-statement");
            System.out.println("5) Quit");
            choice = readInt("Choice: ");
            switch (choice) {
                case 1 -> showBalance();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> miniStatement();
                case 5 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }

    static void tasksMenu() {
        while (true) {
            System.out.println("\n===== TASKS MENU =====");
            System.out.println("1. Temperature table");
            System.out.println("2. Password strength checker");
            System.out.println("3. Guessing game");
            System.out.println("4. Shopping cart");
            System.out.println("5. Text analyzer");
            System.out.println("6. Prime factorization");
            System.out.println("7. Grade book");
            System.out.println("8. Rock, paper, scissors");
            System.out.println("9. Tic-tac-toe");
            System.out.println("10. ATM simulator");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> task1();
                case "2" -> task2();
                case "3" -> task3();
                case "4" -> task4();
                case "5" -> task5();
                case "6" -> task6();
                case "7" -> task7();
                case "8" -> task8();
                case "9" -> task9();
                case "10" -> task10();
                case "0" -> {
                    System.out.println("Program ended.");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    public static void main(String[] args) {
        tasksMenu();
        sc.close();
    }
}
