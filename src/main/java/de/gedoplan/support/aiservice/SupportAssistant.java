package de.gedoplan.support.aiservice;

import de.gedoplan.support.common.OrderTools;
import de.gedoplan.support.common.Topic;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import io.quarkiverse.langchain4j.ToolBox;

import static de.gedoplan.support.common.Prompts.*;

@RegisterAiService
public interface SupportAssistant {

    @SystemMessage(CLASSIFY_SYSTEM)
    @UserMessage(QUESTION_USER)
    Topic classify(String question);

    @SystemMessage(FAQ_SYSTEM)
    @UserMessage(QUESTION_USER)
    String answerFaq(String question);

    @SystemMessage(ORDER_STATUS_SYSTEM)
    @UserMessage(QUESTION_USER)
    @ToolBox(OrderTools.class)
    String answerOrderStatus(String question);
}
