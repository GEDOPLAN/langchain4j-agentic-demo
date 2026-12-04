package de.gedoplan.support.agentic.workflow;

import de.gedoplan.support.agentic.common.FaqAgent;
import de.gedoplan.support.agentic.common.OrderStatusAgent;
import de.gedoplan.support.common.Topic;
import dev.langchain4j.agentic.declarative.ActivationCondition;
import dev.langchain4j.agentic.declarative.ConditionalAgent;

public interface AnswerRouter {

    @ConditionalAgent(outputKey = "answer", subAgents = { OrderStatusAgent.class, FaqAgent.class })
    String route(Topic topic);

    @ActivationCondition(OrderStatusAgent.class)
    static boolean orderStatus(Topic topic) {
        return topic == Topic.ORDER_STATUS;
    }

    @ActivationCondition(FaqAgent.class)
    static boolean faq(Topic topic) {
        return topic == Topic.FAQ;
    }
}
