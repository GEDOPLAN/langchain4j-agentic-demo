package de.gedoplan.support.aiservice;

import de.gedoplan.support.common.Topic;
import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class SupportService {

    private final SupportAssistant assistant;

    SupportService(SupportAssistant assistant) {
        this.assistant = assistant;
    }

    public String answer(String question) {
        Topic topic = assistant.classify(question);
        Log.info("Topic: " + topic);
        return switch (topic) {
            case ORDER_STATUS -> assistant.answerOrderStatus(question);
            case FAQ -> assistant.answerFaq(question);
        };
    }
}
