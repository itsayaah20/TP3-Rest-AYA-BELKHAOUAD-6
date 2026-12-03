package ma.emsi.belkhaouad.tp3.llm;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ResponseFormat;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * Classe métier liée au LLM (Gemini) via LangChain4j.
 * Pas de mémoire : chaque requête REST est indépendante.
 */
@ApplicationScoped
public class LlmClientForGuideTouristique {

    private final GuideTouristique guideTouristique;

    public LlmClientForGuideTouristique() {
        String cle = System.getenv("GEMINI_KEY");
        if (cle == null || cle.isBlank()) {
            throw new IllegalStateException("La variable d'environnement GEMINI_KEY n'est pas définie.");
        }
        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.3)
                .responseFormat(ResponseFormat.JSON)
                .build();

        this.guideTouristique = AiServices.builder(GuideTouristique.class)
                .chatModel(model)
                .build();
    }

    /** Demande au LLM les {@code nb} principaux endroits à visiter dans le lieu. */
    public String guide(String lieu, int nb) {
        return guideTouristique.guide(lieu, nb);
    }
}
