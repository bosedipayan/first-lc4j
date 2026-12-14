package so;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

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

        ResumeAssistant assistant = AiServices.create(ResumeAssistant.class, model);

        Candidate candidate =  assistant.evaluateResume("John Doe\n" +
                "Software Engineer with 5 years of experience in Java and Python.\n" +
                "Skills: Java, Python, Spring Boot, REST APIs, SQL");

        System.out.println(candidate);
    }}