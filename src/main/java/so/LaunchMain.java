package so;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class LaunchMain {
    public static void main() {
        String apikey = System.getenv("OPENAI_API_KEY");

        ChatModel model = OpenAiChatModel.builder()
                .apiKey(apikey)
                .modelName("gpt-6-luna")
                .temperature(0.7)
                .maxCompletionTokens(500)
                .reasoningEffort("none")
                .build();


    }};