package org.example;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface JavaAssistant {
    @SystemMessage("You are a helpful assistant that explains complex topics in simple terms.")

    @UserMessage("Explain {{topic}} to a 5-year old kid")
    String explain(@V("topic") String topic);
}
