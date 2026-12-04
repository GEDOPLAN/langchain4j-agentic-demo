package de.gedoplan.support.agentic.workflow;

import de.gedoplan.support.common.Topic;
import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

import static de.gedoplan.support.common.Prompts.CLASSIFY_SYSTEM;
import static de.gedoplan.support.common.Prompts.QUESTION_USER;

public interface TopicClassifier {

    @SystemMessage(CLASSIFY_SYSTEM)
    @UserMessage(QUESTION_USER)
    @Agent(description = "Classifies the customer question", outputKey = "topic")
    Topic classify(String question);
}
