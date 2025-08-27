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
}

class OnlineExam {
    // ANSI escape codes for colors
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_WHITE = "\u001B[37m";

    Scanner sc = new Scanner(System.in);
    User currentUser;
    boolean isLoggedIn = false;

    // question for mcq
    String[] questions = {
            "1) Which is the capital of India?\n   a) Delhi\n   b) Mumbai\n   c) Kolkata\n   d) Chennai",
            "2) 5 + 3 = ?\n   a) 6\n   b) 7\n   c) 8\n   d) 9",
            "3) Which is the largest ocean?\n   a) Indian\n   b) Pacific\n   c) Atlantic\n   d) Arctic",
            "4) What is the capital of Bihar?\n   a) Patna\n   b) Gaya\n   c) Bhagalpur\n   d) Muzaffarpur",
            "5) Which planet is known as the Red Planet?\n   a) Earth\n   b) Mars\n   c) Jupiter\n   d) Venus",
            "6) How many continents are there?\n   a) 5\n   b) 6\n   c) 7\n   d) 8"
    };

    // Correct answers 
    char[] correctAnswers = { 'a', 'c', 'b', 'a', 'b', 'c' };
    char[] userAnswers = new char[questions.length];

    // Login
    public void login(User user) {
        System.out.print(ANSI_YELLOW + "Enter username: " + ANSI_RESET);
        String u = sc.nextLine();
        System.out.print(ANSI_YELLOW + "Enter password: " + ANSI_RESET);
        String p = sc.nextLine();

        if (u.equals(user.username) && p.equals(user.password)) {
            currentUser = user;
            isLoggedIn = true;
            System.out.println(ANSI_GREEN + "\n Login successful! Welcome " + currentUser.name + ANSI_RESET);
        } else {
            System.out.println(ANSI_RED + "\n Invalid credentials." + ANSI_RESET);
        }
    }

    // Update profile and password
    public void updateProfile() {
        System.out.println(ANSI_CYAN + "\n--- UPDATE PROFILE ---" + ANSI_RESET);
        System.out.print(ANSI_YELLOW + "Enter new name: " + ANSI_RESET);
        currentUser.name = sc.nextLine();
        System.out.print(ANSI_YELLOW + "Enter new password: " + ANSI_RESET);
        currentUser.password = sc.nextLine();
        System.out.println(ANSI_GREEN + " Profile updated successfully!" + ANSI_RESET);
    }

    // Start exam with timer
    public void startExam() {
        System.out.println(ANSI_BLUE + "\n Exam started! You have 60 seconds." + ANSI_RESET);
        long startTime = System.currentTimeMillis();
        long endTime = startTime + 60000; // 60 seconds

        for (int i = 0; i < questions.length; i++) {
            if (System.currentTimeMillis() >= endTime) {
                System.out.println(ANSI_RED + "\n Time up! Auto-submitting..." + ANSI_RESET);
                break;
            }
            System.out.println(ANSI_WHITE + "\n" + questions[i] + ANSI_RESET);
            System.out.print(ANSI_YELLOW + "Your answer (a/b/c/d): " + ANSI_RESET);
            // Ensure user input is not empty before processing
            String input = sc.nextLine().toLowerCase();
            if (!input.isEmpty()) {
                userAnswers[i] = input.charAt(0);
            } else {
                userAnswers[i] = ' '; // Mark as unanswered
            }
        }
        submitExam();
    }

    // Submit exam
    public void submitExam() {
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            if (userAnswers[i] == correctAnswers[i]) {
                score++;
            }
        }
        System.out.println(ANSI_GREEN + "\n Exam submitted!" + ANSI_RESET);
        System.out.println(ANSI_CYAN + "Your score: " + score + "/" + questions.length + ANSI_RESET);
    }

    // Logout
    public void logout() {
        isLoggedIn = false;
        System.out.println(ANSI_PURPLE + "\n Logged out successfully. Goodbye!" + ANSI_RESET);
    }
}

public class OnlineExamSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User user = new User("sarvesh", "1234", "Sarvesh Soumil");
        OnlineExam exam = new OnlineExam();

        while (true) {
            System.out.println(OnlineExam.ANSI_PURPLE + "\n===== ONLINE EXAMINATION SYSTEM =====" + OnlineExam.ANSI_RESET);
            
            // --if logged in
            if (!exam.isLoggedIn) {
                System.out.println(OnlineExam.ANSI_WHITE + "1. Login" + OnlineExam.ANSI_RESET);
            }
            System.out.println(OnlineExam.ANSI_WHITE + "2. Update Profile/Password");
            System.out.println("3. Start Exam");
            System.out.println("4. Logout");
            System.out.println("5. Exit" + OnlineExam.ANSI_RESET);
            System.out.print(OnlineExam.ANSI_YELLOW + "Choose an option: " + OnlineExam.ANSI_RESET);
            

            int choice;
            try {
                 choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(OnlineExam.ANSI_RED + " Invalid input. Please enter a number." + OnlineExam.ANSI_RESET);
                continue;
            }

            switch (choice) {
                case 1:
                    if (!exam.isLoggedIn)
                        exam.login(user);
                    else
                        System.out.println(OnlineExam.ANSI_RED + " Already logged in! Choose another option." + OnlineExam.ANSI_RESET);
                    break;
                case 2:
                    if (exam.isLoggedIn)
                        exam.updateProfile();
                    else
                        System.out.println(OnlineExam.ANSI_RED + "Please login first!" + OnlineExam.ANSI_RESET);
                    break;
                case 3:
                    if (exam.isLoggedIn)
                        exam.startExam();
                    else
                        System.out.println(OnlineExam.ANSI_RED + " Please login first!" + OnlineExam.ANSI_RESET);
                    break;
                case 4:
                    if (exam.isLoggedIn)
                        exam.logout();
                    else
                        System.out.println(OnlineExam.ANSI_RED + " Not logged in!" + OnlineExam.ANSI_RESET);
                    break;
                case 5:
                    System.out.println(OnlineExam.ANSI_CYAN + " Exiting system..." + OnlineExam.ANSI_RESET);
                    sc.close();
                    return;
                default:
                    System.out.println(OnlineExam.ANSI_RED + " Invalid choice!" + OnlineExam.ANSI_RESET);
            }
        }
    }
}
