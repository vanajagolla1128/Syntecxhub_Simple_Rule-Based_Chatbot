
import java.time.LocalDateTime;
import java.util.*;

public class SimpleChatbot {

    // Conversation history
    static List<String> history = new ArrayList<>();

    // Knowledge Base
    static Map<String, String> knowledgeBase = new HashMap<>();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        initializeKnowledgeBase();

        System.out.println("ChatBot: Hello! I am a simple chatbot. Type 'exit' to quit.");

        while (true) {

            System.out.print("You: ");
            String input = scanner.nextLine().toLowerCase();

            if (input.equals("exit")) {
                System.out.println("ChatBot: Goodbye!");
                break;
            }

            String response = getResponse(input);

            System.out.println("ChatBot: " + response);

            // Log conversation
            history.add(LocalDateTime.now() + " | User: " + input);
            history.add(LocalDateTime.now() + " | Bot: " + response);
        }

        printHistory();
    }

    // Initialize Knowledge Base
    public static void initializeKnowledgeBase() {
        knowledgeBase.put("java", "Java is a popular object-oriented programming language.");
        knowledgeBase.put("ai", "Artificial Intelligence is the simulation of human intelligence in machines.");
        knowledgeBase.put("chatbot", "A chatbot is a program that simulates conversation with users.");
        knowledgeBase.put("machine learning", "Machine learning allows computers to learn from data.");
        knowledgeBase.put("python", "Python is a popular programming language for AI and data science.");
        knowledgeBase.put("database", "A database is used to store and manage data.");
        knowledgeBase.put("cloud", "Cloud computing provides computing services over the internet.");
        knowledgeBase.put("vanaja", "vanaja is a very good girl.");
        knowledgeBase.put("cloud", "Cloud computing provides computing services over the internet.");
    }

    // Pattern Matching for Intents
    public static String getResponse(String input) {

        // Greeting intent
        if (input.matches(".*(hello|hi|hey).*")) {
            return "Hello! How can I help you today?";
        }

        // Help intent
        if (input.matches(".*(help|support).*")) {
            return "You can ask me about Java, AI, chatbots, or general questions.";
        }

        // Small talk intent
        if (input.matches(".*how are you.*")) {
            return "I'm just a bot, but I'm functioning perfectly!";
        }

        if (input.matches(".*your name.*")) {
            return "I am a simple Java Rule-Based Chatbot.";
        }

        // Knowledge base lookup
        for (String key : knowledgeBase.keySet()) {
            if (input.contains(key)) {
                return knowledgeBase.get(key);
            }
        }

        // Default response
        return "Sorry, I don't understand that yet.";
    }

    // Print conversation history
    public static void printHistory() {

        System.out.println("\n--- Conversation History ---");

        for (String entry : history) {
            System.out.println(entry);
        }
    }
}
