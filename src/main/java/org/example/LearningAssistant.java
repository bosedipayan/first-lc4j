package org.example;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface LearningAssistant {
    @SystemMessage("You are a helpful assistant that explains complex topics in simple terms.")

    @UserMessage("Explain {{topic}} to a {{level}} developer in 3 lines.")
    String explain(
            @V("topic") String topic,
            @V("level") String level
    );
}
