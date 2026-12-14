package so;

import dev.langchain4j.service.UserMessage;

public interface ResumeAssistant {
    @UserMessage(
            """
                    Extract candidate details from this text:
                    {{it}}
                    """
    )
    Candidate evaluateResume(String resumeText);
}
