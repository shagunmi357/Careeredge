import java.util.ArrayList;
import java.util.Scanner;

/**
 * CareerEdge Assistant
 * A simple menu-driven Java console application for professional skill
 * enhancement, based on the TCS iON Career Edge - Young Professional course.
 *
 * Roll No: 11252372
 */
public class CareerEdgeAssistant {

    static Scanner sc = new Scanner(System.in);

    // ---------- Data stored in String arrays ----------
    static String[] softSkillsTips = {
        "Communicate clearly: keep your message short, specific and polite.",
        "Listen actively: let the other person finish before you reply.",
        "Be punctual: reach meetings and submit work on time.",
        "Work as a team: share credit and help colleagues when needed.",
        "Manage your time: plan your day and prioritise important tasks.",
        "Stay positive: treat feedback as a chance to improve.",
        "Maintain professional etiquette in person, on calls and in emails."
    };

    static String[] interviewQuestions = {
        "Tell me about yourself.",
        "What are your strengths?",
        "What is your biggest weakness?",
        "Why do you want to join this company?",
        "Where do you see yourself in five years?"
    };

    static String[] interviewAnswers = {
        "Give a short summary of your education, key skills and projects, and end with why you are interested in the role.",
        "Mention two or three strengths relevant to the job, such as problem solving or teamwork, and support them with a short example.",
        "Choose a real but minor weakness and explain what you are doing to improve it.",
        "Show that you have researched the company and link its work to your skills and goals.",
        "Talk about learning, growing in your field and taking more responsibility, while staying realistic."
    };

    static String[] quizQuestions = {
        "Which part of an email tells the reader what it is about?\n  1. Salutation\n  2. Subject line\n  3. Signature\n  4. Attachment",
        "Which section of a resume lists your degrees and institutions?\n  1. Education\n  2. Declaration\n  3. Hobbies\n  4. References",
        "Which of these is a good habit during an interview?\n  1. Arriving late\n  2. Interrupting the interviewer\n  3. Maintaining eye contact\n  4. Using your phone"
    };

    static int[] quizAnswers = {2, 1, 3};

    // ---------- Main method ----------
    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("   Welcome to CareerEdge Assistant");
        System.out.println("====================================");

        int choice = 0;
        do {
            showMainMenu();
            choice = readInt();

            switch (choice) {
                case 1:
                    showSoftSkillsTips();
                    break;
                case 2:
                    practiceInterview();
                    break;
                case 3:
                    buildSimpleResume();
                    break;
                case 4:
                    showEmailTemplates();
                    break;
                case 5:
                    takeQuiz();
                    break;
                case 6:
                    System.out.println("\nThank you for using CareerEdge Assistant. Goodbye!");
                    break;
                default:
                    System.out.println("\nInvalid choice, please enter a number from 1 to 6.");
            }
        } while (choice != 6);

        sc.close();
    }

    // ---------- Menu ----------
    static void showMainMenu() {
        System.out.println("\n1. Soft Skills Tips");
        System.out.println("2. Interview Preparation");
        System.out.println("3. Simple Resume Builder");
        System.out.println("4. Email Templates");
        System.out.println("5. Quick Quiz");
        System.out.println("6. Exit");
        System.out.print("Enter your choice (1-6): ");
    }

    // Reads an integer safely; returns -1 if the input is not a number
    static int readInt() {
        String line = sc.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // ---------- Module 1: Soft skills ----------
    static void showSoftSkillsTips() {
        System.out.println("\n--- Soft Skills Tips ---");
        for (int i = 0; i < softSkillsTips.length; i++) {
            System.out.println((i + 1) + ". " + softSkillsTips[i]);
        }
    }

    // ---------- Module 2: Interview ----------
    static void practiceInterview() {
        System.out.println("\n--- Interview Preparation ---");
        for (int i = 0; i < interviewQuestions.length; i++) {
            System.out.println("\nQ" + (i + 1) + ": " + interviewQuestions[i]);
            System.out.println("Sample answer: " + interviewAnswers[i]);
        }
    }

    // ---------- Module 3: Resume ----------
    static void buildSimpleResume() {
        System.out.println("\n--- Simple Resume Builder ---");
        System.out.print("Full name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        System.out.print("Career objective: ");
        String objective = sc.nextLine();
        System.out.print("Education (degree, college, year): ");
        String education = sc.nextLine();

        ArrayList<String> skills = new ArrayList<String>();
        System.out.println("Enter your skills one by one (type 'done' to finish):");
        while (true) {
            String skill = sc.nextLine().trim();
            if (skill.equalsIgnoreCase("done")) {
                break;
            }
            if (!skill.isEmpty()) {
                skills.add(skill);
            }
        }

        System.out.print("Project (name and one line): ");
        String project = sc.nextLine();

        System.out.println("\n========== RESUME ==========");
        System.out.println("Name      : " + name);
        System.out.println("Email     : " + email);
        System.out.println("Phone     : " + phone);
        System.out.println("\nCAREER OBJECTIVE");
        System.out.println(objective);
        System.out.println("\nEDUCATION");
        System.out.println(education);
        System.out.println("\nSKILLS");
        for (String s : skills) {
            System.out.println("- " + s);
        }
        System.out.println("\nPROJECT");
        System.out.println(project);
        System.out.println("============================");
    }

    // ---------- Module 4: Email templates ----------
    static void showEmailTemplates() {
        System.out.println("\n--- Email Templates ---");

        System.out.println("\nTemplate 1: Job Application");
        System.out.println("Subject: Application for the Post of [Job Title]");
        System.out.println("Dear [Hiring Manager's Name],");
        System.out.println("I am writing to apply for the position of [Job Title]. I have completed my");
        System.out.println("[Degree] and have skills in [Skills]. My resume is attached for your review.");
        System.out.println("I would welcome the opportunity to discuss my application.");
        System.out.println("Yours sincerely,");
        System.out.println("[Your Name]");

        System.out.println("\nTemplate 2: Thank You After Interview");
        System.out.println("Subject: Thank You for the Interview");
        System.out.println("Dear [Interviewer's Name],");
        System.out.println("Thank you for taking the time to interview me for [Job Title] today.");
        System.out.println("I enjoyed learning more about the role and remain very interested.");
        System.out.println("Kind regards,");
        System.out.println("[Your Name]");

        System.out.println("\nTemplate 3: Leave Request");
        System.out.println("Subject: Leave Request for [Date(s)]");
        System.out.println("Dear [Manager's Name],");
        System.out.println("I would like to request leave on [Date(s)] due to [Reason]. I will complete");
        System.out.println("my pending work before leaving. Kindly approve my request.");
        System.out.println("Regards,");
        System.out.println("[Your Name]");
    }

    // ---------- Module 5: Quiz ----------
    static void takeQuiz() {
        System.out.println("\n--- Quick Quiz ---");
        int score = 0;
        for (int i = 0; i < quizQuestions.length; i++) {
            System.out.println("\nQ" + (i + 1) + ". " + quizQuestions[i]);
            System.out.print("Your answer (1-4): ");
            int ans = readInt();
            if (ans == quizAnswers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong. The correct answer is option " + quizAnswers[i] + ".");
            }
        }
        System.out.println("\nYour score: " + score + " out of " + quizQuestions.length);
    }
}