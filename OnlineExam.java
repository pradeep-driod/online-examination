import java.util.*;

class User {
    String username;
    String password;
    String name;

    public User(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
    }

    public boolean login(String u, String p) {
        return username.equals(u) && password.equals(p);
    }

    public void updateProfile(String newName) {
        this.name = newName;
        System.out.println("✅ Profile updated successfully!");
    }

    public void updatePassword(String newPass) {
        this.password = newPass;
        System.out.println("✅ Password updated successfully!");
    }
}

class Quiz {
    String[] questions = {
        "1) Which language is platform-independent?\nA) Java  B) C++  C) Python  D) C",
        "2) Which keyword is used to inherit a class in Java?\nA) extend  B) extends  C) implement  D) implements",
        "3) Which method is the entry point in Java?\nA) main  B) start  C) run  D) init"
    };
    char[] answers = {'A', 'B', 'A'};
    char[] userAnswers = new char[questions.length];
    int timeLimit = 30; // seconds

    public void startQuiz() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== Quiz Started ===");
        System.out.println("⏳ You have " + timeLimit + " seconds to complete the quiz.");
        long startTime = System.currentTimeMillis();

        for (int i = 0; i < questions.length; i++) {
            long elapsed = (System.currentTimeMillis() - startTime) / 1000;
            if (elapsed >= timeLimit) {
                System.out.println("\n⏰ Time up! Auto-submitting your answers...");
                break;
            }
            System.out.println(questions[i]);
            System.out.print("Your answer: ");
            String ans = sc.nextLine().toUpperCase();
            if (!ans.isEmpty()) userAnswers[i] = ans.charAt(0);
        }
        showResult();
    }

    public void showResult() {
        int score = 0;
        System.out.println("\n=== Quiz Result ===");
        for (int i = 0; i < answers.length; i++) {
            System.out.println("Q" + (i + 1) + " Correct: " + answers[i] +
                               " | Your: " + (userAnswers[i] == '\u0000' ? "No answer" : userAnswers[i]));
            if (userAnswers[i] == answers[i]) score++;
        }
        System.out.println("✅ Your Score: " + score + "/" + answers.length);
    }
}

class OnlineExam {
    static Scanner sc = new Scanner(System.in);
    static User currentUser;

    public static void main(String[] args) {
        User user = new User("user1", "1234", "Bittu");
        currentUser = user;
        boolean loggedIn = false;

        System.out.println("=== Welcome to the Online Examination System ===");

        // Login
        while (!loggedIn) {
            System.out.print("Enter Username: ");
            String u = sc.nextLine();
            System.out.print("Enter Password: ");
            String p = sc.nextLine();
            if (user.login(u, p)) {
                loggedIn = true;
                System.out.println("✅ Login successful! Welcome, " + user.name);
            } else {
                System.out.println("❌ Invalid credentials. Try again.");
            }
        }

        // Main Menu
        int choice;
        do {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Update Profile");
            System.out.println("2. Update Password");
            System.out.println("3. Start Quiz");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();
                    currentUser.updateProfile(newName);
                    break;
                case 2:
                    System.out.print("Enter new password: ");
                    String newPass = sc.nextLine();
                    currentUser.updatePassword(newPass);
                    break;
                case 3:
                    Quiz quiz = new Quiz();
                    quiz.startQuiz();
                    break;
                case 4:
                    System.out.println("👋 Logged out. Session closed.");
                    break;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        } while (choice != 4);
    }
}
