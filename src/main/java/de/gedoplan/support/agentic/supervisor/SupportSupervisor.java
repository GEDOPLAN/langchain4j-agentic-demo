package de.gedoplan.support.agentic.supervisor;

import de.gedoplan.support.agentic.common.FaqAgent;
import de.gedoplan.support.agentic.common.OrderStatusAgent;
import dev.langchain4j.agentic.declarative.SupervisorAgent;
import dev.langchain4j.agentic.supervisor.SupervisorResponseStrategy;

public interface SupportSupervisor {

    @SupervisorAgent(responseStrategy = SupervisorResponseStrategy.SUMMARY, maxAgentsInvocations = 4,
            subAgents = { OrderStatusAgent.class, FaqAgent.class })
    String answer(String request);
}
