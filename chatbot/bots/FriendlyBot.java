package chatbot.bots;

import java.io.*;
import java.util.*;

public class FriendlyBot extends ChatBot {

    private Map<String, String> knowledge = new HashMap<>();
	private Set<String> stopWords = new HashSet<>(Arrays.asList(
    "what", "is", "the", "a", "an", "of", "in", "on", "at", "and", "to", "who", "your", "do", "you"));

    public FriendlyBot(String name) {
        super(name);
        loadKnowledge("knowledge.txt"); // Load Q/A from text file
    }

    private void loadKnowledge(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean inSection = false;

            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.startsWith("# ---------------- FRIENDLYBOT")) {
                    inSection = true;
                    continue;
                }
                if (line.startsWith("#") && inSection) break; // end section

                if (inSection && line.contains("=")) {
                    String[] parts = line.split("=", 2);
                    knowledge.put(parts[0].toLowerCase().trim(), parts[1].trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading knowledge file: " + e.getMessage());
        }
    }

    @Override
    public String respond(String input) {
        String msg = input.toLowerCase().trim();

        // 1. Exact match
        if (knowledge.containsKey(msg)) {
            return knowledge.get(msg);
        }

        // 2. Keyword-based matching
        String bestMatchKey = "";
        int maxMatchedWords = 0;

        for (String key : knowledge.keySet()) {
            String[] keyWords = key.split(" ");
            int count = 0;
            for (String kw : keyWords) {
				if (stopWords.contains(kw)) continue;
                if (msg.contains(kw)) count++;
            }

            // Keep the key with most matching words
            if (count > maxMatchedWords) {
                maxMatchedWords = count;
                bestMatchKey = key;
            }
        }

        if (maxMatchedWords > 0) {
            return knowledge.get(bestMatchKey);
        }

        // 3. Default response
        return "I love chatting with you! Can you rephrase or ask something else?";
    }
}
