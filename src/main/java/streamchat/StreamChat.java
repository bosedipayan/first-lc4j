package streamchat;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.chat.response.StreamingChatResponseHandler;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;

public class StreamChat {
    static void main() {
        String apikey = System.getenv("OPENAI_API_KEY");

        OpenAiStreamingChatModel model = OpenAiStreamingChatModel.builder()
                .apiKey(apikey)
                .modelName("gpt-6-luna")
                .temperature(0.7)
                .maxCompletionTokens(500)
                .reasoningEffort("none")
                .build();

        model.chat("Explain about AI Agents", new StreamingChatResponseHandler() {

            @Override
            public void onPartialResponse(String partialResponse) {
                System.out.print(partialResponse);
            }

            @Override
            public void onCompleteResponse(ChatResponse chatResponse) {

                System.out.println("\n\nFinal Response: " + chatResponse.aiMessage().text());
            }

            @Override
            public void onError(Throwable error) {
                System.err.println("Error occurred: " + error.getMessage());
            }
        });
    }
}
