package org.example.tp3restaime.llm;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;

import jakarta.enterprise.context.Dependent;

import java.io.Serializable;

@Dependent
public class LlmClientPourGemini implements Serializable {

    private String systemRole;

    private GuideTouristique guideTouristique;

    private ChatMemory chatMemory;

    public LlmClientPourGemini() {
        String geminiKey = System.getenv("GEMINI_KEY");

        if (geminiKey == null || geminiKey.isBlank()) {
            System.err.println("Environment variable GEMINI_KEY is missing.");
            return;
        }

        // Creation du modele
        ChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey(geminiKey) // cle de connexion
                .modelName("gemini-2.5-flash") // model utilise
                .temperature(0.3) // temperature
                .build();

        this.chatMemory = MessageWindowChatMemory.withMaxMessages(10);

        this.guideTouristique = AiServices.builder(GuideTouristique.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .build();
    }

    public String envoyerRequete(String question){
        return guideTouristique.chat(question);
    }

    public void addReponse(AiMessage message) {
        this.chatMemory.add(message);
    }

}
