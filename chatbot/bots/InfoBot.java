package chatbot.bots;

import java.io.*;
import java.util.*;

public class InfoBot extends ChatBot {

    private Map<String, String> knowledge = new HashMap<>();
	private Set<String> stopWords = new HashSet<>(Arrays.asList(
    "what", "is", "the", "a", "an", "of", "in", "on", "at", "and", "to"
));


    public InfoBot(String name) {
        super(name);
        loadKnowledge("knowledge.txt"); // Load Q/A from text file
    }

    private void loadKnowledge(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean inSection = false;

            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.startsWith("# ---------------- INFOBOT")) {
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

        for (String key : knowledge.keySet()) {               // loop through all keys (questions)
            String[] keyWords = key.split(" ");               // split question into words
            int count = 0;
            for (String kw : keyWords) {   
                  // loop through each word in the question
				if (stopWords.contains(kw)) continue;
                if (msg.contains(kw)) count++;              // increment count if user input contains the word
            }

            if (count > maxMatchedWords) {                   // keep the key with most matched words
                maxMatchedWords = count;
                bestMatchKey = key;
            }
        }

        if (maxMatchedWords > 0) {
            return knowledge.get(bestMatchKey);
        }

        // 3. Default fallback
        return "I only answer programming and Java-related questions. Can you ask differently?";
    }
}
