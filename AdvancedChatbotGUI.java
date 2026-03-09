
import java.awt.*;
import java.util.*;
import javax.swing.*;
import javax.swing.Timer;
import javax.swing.text.*;

public class AdvancedChatbotGUI extends JFrame {

    JTextPane chatArea;
    JTextField inputField;
    JButton sendButton;

    Map<String, String> knowledgeBase = new HashMap<>();
    Random random = new Random();

    public AdvancedChatbotGUI() {

        setTitle("AI Chatbot Assistant");
        setSize(520, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Chat area
        chatArea = new JTextPane();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));
        chatArea.setBackground(new Color(30, 30, 30));
        chatArea.setForeground(Color.WHITE);
        chatArea.setCaretColor(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(40, 40, 40));

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));
        inputField.setBackground(new Color(50, 50, 50));
        inputField.setForeground(Color.WHITE);
        inputField.setCaretColor(Color.WHITE);

        sendButton = new JButton("Send");
        sendButton.setBackground(new Color(0, 120, 215));
        sendButton.setForeground(Color.WHITE);

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        initializeKnowledge();

        addMessage("🤖 Bot: Hello! I'm your AI assistant.", Color.GREEN);

        sendButton.addActionListener(e -> processInput());
        inputField.addActionListener(e -> processInput());

        setVisible(true);
    }

    // Add colored message
    void addMessage(String message, Color color) {

        StyledDocument doc = chatArea.getStyledDocument();

        Style style = chatArea.addStyle("Style", null);
        StyleConstants.setForeground(style, color);

        try {
            doc.insertString(doc.getLength(), message + "\n\n", style);
        } catch (Exception e) {
            e.printStackTrace();
        }

        chatArea.setCaretPosition(doc.getLength());
    }

    // Knowledge base
    void initializeKnowledge() {

        knowledgeBase.put("java", "Java is an object-oriented programming language.");
        knowledgeBase.put("python", "Python is widely used in AI and data science.");
        knowledgeBase.put("ai", "Artificial Intelligence enables machines to learn and think.");
        knowledgeBase.put("cpu", "CPU is the brain of a computer.");
        knowledgeBase.put("internet", "The internet connects computers worldwide.");
        knowledgeBase.put("chatbot", "A chatbot simulates human conversation.");
        knowledgeBase.put("machine learning", "Machine learning allows systems to learn from data.");
        knowledgeBase.put("algorithm", "An algorithm is a step-by-step solution to a problem.");
        knowledgeBase.put("c", "C is a procedural programming language.");
        knowledgeBase.put("c++", "C++ supports object-oriented programming.");
        knowledgeBase.put("html", "HTML is used to create web pages.");
        knowledgeBase.put("css", "CSS styles web pages.");
        knowledgeBase.put("earth", "Earth is the third planet from the Sun.");
        knowledgeBase.put("moon", "The Moon is Earth's satellite.");
        knowledgeBase.put("sun", "The Sun is the center of our solar system.");
        knowledgeBase.put("cpu", "CPU is the brain of a computer.");
        knowledgeBase.put("internet", "The internet connects computers worldwide.");
        knowledgeBase.put("chatbot", "A chatbot simulates human conversation.");
        knowledgeBase.put("machine learning", "Machine learning allows systems to learn from data.");
        knowledgeBase.put("algorithm", "An algorithm is a step-by-step solution to a problem.");
        knowledgeBase.put("vanaja", "Vanaja is a very good girl.");
        knowledgeBase.put("java", "Java is an object-oriented programming language used for web and mobile applications.");
        knowledgeBase.put("python", "Python is a popular programming language used in AI and data science.");
        knowledgeBase.put("c", "C is a procedural programming language widely used for system programming.");
        knowledgeBase.put("c++", "C++ is an extension of C that supports object-oriented programming.");
        knowledgeBase.put("javascript", "JavaScript is a scripting language used to create interactive web pages.");
        knowledgeBase.put("html", "HTML stands for HyperText Markup Language used to create web pages.");
        knowledgeBase.put("css", "CSS is used to style and design web pages.");
        knowledgeBase.put("programming", "Programming is the process of writing instructions for computers.");
        knowledgeBase.put("algorithm", "An algorithm is a step-by-step procedure to solve a problem.");
        knowledgeBase.put("debugging", "Debugging is the process of finding and fixing errors in code.");
        knowledgeBase.put("compiler", "A compiler converts source code into machine code.");
        knowledgeBase.put("interpreter", "An interpreter executes code line by line.");
        knowledgeBase.put("oop", "Object Oriented Programming organizes code using objects and classes.");
        knowledgeBase.put("class", "A class is a blueprint for creating objects.");
        knowledgeBase.put("object", "An object is an instance of a class.");
        knowledgeBase.put("method", "A method is a function defined inside a class.");
        knowledgeBase.put("variable", "A variable stores data values.");
        knowledgeBase.put("array", "An array stores multiple values of the same type.");
        knowledgeBase.put("loop", "A loop is used to repeat a block of code.");
        knowledgeBase.put("function", "A function is a reusable block of code.");
        knowledgeBase.put("ai", "Artificial Intelligence allows machines to simulate human intelligence.");
        knowledgeBase.put("machine learning", "Machine learning enables computers to learn from data.");
        knowledgeBase.put("deep learning", "Deep learning uses neural networks with many layers.");
        knowledgeBase.put("nlp", "Natural Language Processing helps computers understand human language.");
        knowledgeBase.put("chatbot", "A chatbot is a program that simulates conversation with humans.");
        knowledgeBase.put("robotics", "Robotics involves designing and building robots.");
        knowledgeBase.put("data science", "Data science extracts insights from data.");
        knowledgeBase.put("neural network", "A neural network is a model inspired by the human brain.");
        knowledgeBase.put("training data", "Training data is used to train machine learning models.");
        knowledgeBase.put("prediction", "Prediction is estimating future outcomes using data.");
        knowledgeBase.put("automation", "Automation uses technology to perform tasks automatically.");
        knowledgeBase.put("computer vision", "Computer vision enables computers to interpret images.");
        knowledgeBase.put("speech recognition", "Speech recognition converts spoken language into text.");
        knowledgeBase.put("big data", "Big data refers to very large datasets.");
        knowledgeBase.put("model", "A model is a system trained to make predictions.");
        knowledgeBase.put("dataset", "A dataset is a collection of related data.");
        knowledgeBase.put("classification", "Classification groups data into categories.");
        knowledgeBase.put("regression", "Regression predicts continuous values.");
        knowledgeBase.put("ai assistant", "An AI assistant helps users by answering questions or performing tasks.");
        knowledgeBase.put("intelligent system", "An intelligent system can learn and adapt.");
        knowledgeBase.put("computer", "A computer is an electronic device that processes data.");
        knowledgeBase.put("cpu", "CPU stands for Central Processing Unit.");
        knowledgeBase.put("ram", "RAM is temporary memory used during program execution.");
        knowledgeBase.put("hard disk", "A hard disk stores data permanently.");
        knowledgeBase.put("ssd", "SSD is a faster storage device than HDD.");
        knowledgeBase.put("keyboard", "A keyboard is an input device.");
        knowledgeBase.put("mouse", "A mouse is used to control the cursor.");
        knowledgeBase.put("monitor", "A monitor displays visual output.");
        knowledgeBase.put("printer", "A printer produces hard copies of documents.");
        knowledgeBase.put("motherboard", "The motherboard connects all components of a computer.");
        knowledgeBase.put("gpu", "GPU processes graphics and images.");
        knowledgeBase.put("operating system", "An operating system manages hardware and software.");
        knowledgeBase.put("windows", "Windows is a popular operating system developed by Microsoft.");
        knowledgeBase.put("linux", "Linux is an open-source operating system.");
        knowledgeBase.put("macos", "MacOS is the operating system used by Apple computers.");
        knowledgeBase.put("file", "A file stores information on a computer.");
        knowledgeBase.put("folder", "A folder organizes files.");
        knowledgeBase.put("software", "Software is a set of programs.");
        knowledgeBase.put("hardware", "Hardware refers to physical components of a computer.");
        knowledgeBase.put("memory", "Memory stores data for processing.");
        knowledgeBase.put("internet", "The internet connects millions of computers worldwide.");
        knowledgeBase.put("website", "A website is a collection of web pages.");
        knowledgeBase.put("browser", "A browser is used to access websites.");
        knowledgeBase.put("google", "Google is a popular search engine.");
        knowledgeBase.put("email", "Email is used to send electronic messages.");
        knowledgeBase.put("ip address", "An IP address identifies devices on a network.");
        knowledgeBase.put("http", "HTTP is a protocol used for web communication.");
        knowledgeBase.put("https", "HTTPS is the secure version of HTTP.");
        knowledgeBase.put("wifi", "WiFi allows wireless internet connectivity.");
        knowledgeBase.put("router", "A router connects networks together.");
        knowledgeBase.put("server", "A server provides services to other computers.");
        knowledgeBase.put("client", "A client requests services from a server.");
        knowledgeBase.put("cloud computing", "Cloud computing provides online computing resources.");
        knowledgeBase.put("download", "Downloading means receiving data from the internet.");
        knowledgeBase.put("upload", "Uploading means sending data to the internet.");
        knowledgeBase.put("domain name", "A domain name is the address of a website.");
        knowledgeBase.put("dns", "DNS translates domain names into IP addresses.");
        knowledgeBase.put("network", "A network connects multiple computers.");
        knowledgeBase.put("lan", "LAN is a local area network.");
        knowledgeBase.put("vpn", "VPN creates a secure network connection.");
        knowledgeBase.put("earth", "Earth is the third planet from the Sun.");
        knowledgeBase.put("sun", "The Sun is a star at the center of our solar system.");
        knowledgeBase.put("moon", "The Moon is Earth's natural satellite.");
        knowledgeBase.put("water", "Water is essential for life.");
        knowledgeBase.put("oxygen", "Oxygen is necessary for breathing.");
        knowledgeBase.put("gravity", "Gravity pulls objects toward the Earth.");
        knowledgeBase.put("science", "Science studies the natural world.");
        knowledgeBase.put("technology", "Technology uses scientific knowledge to solve problems.");
        knowledgeBase.put("education", "Education is the process of learning.");
        knowledgeBase.put("teacher", "A teacher helps students learn.");
        knowledgeBase.put("student", "A student is a person who studies.");
        knowledgeBase.put("university", "A university provides higher education.");
        knowledgeBase.put("library", "A library contains books and resources.");
        knowledgeBase.put("mathematics", "Mathematics studies numbers and calculations.");
        knowledgeBase.put("physics", "Physics studies matter and energy.");
        knowledgeBase.put("chemistry", "Chemistry studies substances and reactions.");
        knowledgeBase.put("biology", "Biology studies living organisms.");
        knowledgeBase.put("history", "History studies past events.");
        knowledgeBase.put("geography", "Geography studies Earth's surface.");
        knowledgeBase.put("language", "Language is a system of communication.");
        knowledgeBase.put("college", "st.martin's college of enggineering.");

    }

    // Typing indicator
    void showTyping(String response) {

        addMessage("🤖 Bot is typing...", Color.GRAY);

        Timer timer = new Timer(700, e -> {

            try {
                StyledDocument doc = chatArea.getStyledDocument();
                doc.remove(doc.getLength() - 18, 18);
            } catch (Exception ex) {
            }

            typeResponse(response);

        });

        timer.setRepeats(false);
        timer.start();
    }

    // Letter typing animation
    void typeResponse(String response) {

        new Thread(() -> {

            try {

                StyledDocument doc = chatArea.getStyledDocument();
                Style style = chatArea.addStyle("Bot", null);
                StyleConstants.setForeground(style, Color.GREEN);

                doc.insertString(doc.getLength(), "🤖 Bot: ", style);

                for (char c : response.toCharArray()) {

                    doc.insertString(doc.getLength(), String.valueOf(c), style);

                    Thread.sleep(35);
                }

                doc.insertString(doc.getLength(), "\n\n", style);

                chatArea.setCaretPosition(doc.getLength());

            } catch (Exception e) {
                e.printStackTrace();
            }

        }).start();
    }

    // Handle user input
    void processInput() {

        String userText = inputField.getText().trim();

        if (userText.isEmpty()) {
            return;
        }

        addMessage("👤 You: " + userText, new Color(0, 200, 255));

        inputField.setText("");

        String response = generateResponse(userText.toLowerCase());

        showTyping(response);
    }

    // Chatbot logic
    String generateResponse(String input) {

        if (input.contains("hello") || input.contains("hi")) {

            String[] greetings = {
                "Hello there!",
                "Hi! How can I help you?",
                "Hey! Nice to chat with you.",
                "Greetings!"
            };

            return greetings[random.nextInt(greetings.length)];
        }

        if (input.contains("how are you")) {
            return "I'm functioning perfectly!";
        }

        if (input.contains("your name")) {
            return "I'm an Advanced Java Chatbot.";
        }

        if (input.contains("thank")) {
            return "You're welcome!";
        }

        if (input.contains("bye")) {
            return "Goodbye! Have a great day.";
        }

        for (String key : knowledgeBase.keySet()) {

            if (input.contains(key)) {
                return knowledgeBase.get(key);
            }
        }

        return "I'm not sure about that yet. Try asking about programming or computers.";
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new AdvancedChatbotGUI());
    }
}
