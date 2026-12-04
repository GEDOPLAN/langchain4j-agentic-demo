package de.gedoplan.support.agentic.common;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

import static de.gedoplan.support.common.Prompts.FAQ_SYSTEM;
import static de.gedoplan.support.common.Prompts.QUESTION_USER;

public interface FaqAgent {

    @SystemMessage(FAQ_SYSTEM)
    @UserMessage(QUESTION_USER)
    @Agent(description = "Answers general questions about shipping, returns, warranty and product care",
            outputKey = "answer")
    String answerFaq(String question);
}
