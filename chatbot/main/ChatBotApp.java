package chatbot.main;

import java.util.Scanner;
import chatbot.bots.*;

public class ChatBotApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create bots (all read knowledge.txt internally)
        ChatBot friendly = new FriendlyBot("FriendlyBot");
        ChatBot helper = new HelperBot("HelperBot");
        ChatBot info = new InfoBot("InfoBot");

        System.out.println("Welcome to the Mini ChatBot Project!");
        System.out.println("You can chat with: FriendlyBot, HelperBot, InfoBot.");
        System.out.println("Type 'exit' at any time to quit.\n");

        while (true) {
            ChatBot selectedBot = null;

            // Ask user to select a bot
            while (selectedBot == null) {
                System.out.print("Enter bot name (F = friendly/H = helper/I = info): ");
                String choice = sc.nextLine().toLowerCase();

                switch (choice) {
                    case "f":
                        selectedBot = friendly;
                        break;
                    case "h":
                        selectedBot = helper;
                        break;
                    case "i":
                        selectedBot = info;
                        break;
                    case "exit":
                        System.out.println("Goodbye! Thanks for using ChatBot.");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid bot name. Try again.");
                }
            }

            // Greet the selected bot
            selectedBot.greetUser();

            // Chat loop
            while (true) {
                System.out.print("You: ");
                String userInput = sc.nextLine();

                // Exit if user types 'exit'
                if (userInput.equalsIgnoreCase("exit")) {
                    System.out.println("Goodbye! Thanks for using ChatBot.");
                    sc.close();
                    return;
                }

                // End chat if user says 'thank you' or 'ok'
                if (userInput.toLowerCase().contains("bye")) {
                    selectedBot.exit();
                    System.out.println("----------------------------------------------------");
                    break; // go back to bot selection
                }

                // Get response from the bot
                String response = selectedBot.respond(userInput);
                System.out.println(selectedBot.botName + ": " + response);
            }
        }
    }
}
