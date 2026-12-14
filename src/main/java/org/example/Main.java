package org.example;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String apiKey = System.getenv("OPENAI_API_KEY");

//        // Setting the behaviour of the system message or setting the tone of AI
//        SystemMessage systemMessage = SystemMessage.systemMessage(
//                "You are a helpful assistant that explains complex topics in simple terms."
//        );
//
//        // As a user, asks the system
//        UserMessage userMessage = UserMessage.userMessage(
//                "Explain Java to a 5-year old kid"
//        );

        ChatModel model = OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gpt-6-luna")
                .temperature(0.7)
                .maxCompletionTokens(500)
                .reasoningEffort("none")
                .build();

////        String response = model.chat("Explain Java to a 5-year old kid");
//        ChatResponse chatResponse = model.chat(systemMessage, userMessage);
//        String answer = chatResponse.aiMessage().text();

//        JavaAssistant assistant = AiServices.builder(JavaAssistant.class)
//                .chatModel(model)
//                .build();
//        String answer = assistant.explain("Java");
//
//        System.out.println(answer);

//        PromptTemplate template = PromptTemplate.from(
//                "Explain {{topic}} to a {{level}} developer in 3 lines."
//        );
//
//        Prompt prompt = template.apply(
//                Map.of(
//                        "topic", "Java",
//                        "level", "Mid-level"
//                )
//        );
//
//        String request = prompt.text();
//
//        System.out.println("Final Prompt:" + request);
//
//        System.out.println("Final answer:" + model.chat(request));

       LearningAssistant learningAssistant = AiServices.create(LearningAssistant.class, model);
       String answer = learningAssistant.explain("Go programming language", "Mid-level");

        System.out.println(answer);
    }
}
