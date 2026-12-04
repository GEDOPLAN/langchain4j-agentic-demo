package de.gedoplan.support.agentic.workflow;

import de.gedoplan.support.aiservice.SupportService;
import dev.langchain4j.agentic.declarative.SequenceAgent;

public interface SupportWorkflow {

    @SequenceAgent(outputKey = "answer", subAgents = { TopicClassifier.class, AnswerRouter.class })
    String answer(String question);
}
