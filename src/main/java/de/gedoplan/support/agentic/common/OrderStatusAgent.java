package de.gedoplan.support.agentic.common;

import de.gedoplan.support.common.OrderTools;
import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.ToolBox;

import static de.gedoplan.support.common.Prompts.ORDER_STATUS_SYSTEM;
import static de.gedoplan.support.common.Prompts.QUESTION_USER;

public interface OrderStatusAgent {

    @SystemMessage(ORDER_STATUS_SYSTEM)
    @UserMessage(QUESTION_USER)
    @Agent(description = "Answers questions about the status and delivery of a specific order. Needs the order id.",
            outputKey = "answer")
    @ToolBox(OrderTools.class)
    String answerOrderStatus(String question);
}
