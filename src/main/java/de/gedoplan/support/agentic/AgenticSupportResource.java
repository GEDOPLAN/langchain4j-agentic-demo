package de.gedoplan.support.agentic;

import de.gedoplan.support.agentic.supervisor.SupportSupervisor;
import de.gedoplan.support.agentic.workflow.SupportWorkflow;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/agentic")
public class AgenticSupportResource {

    private final SupportWorkflow workflow;
    private final SupportSupervisor supervisor;

    AgenticSupportResource(SupportWorkflow workflow, SupportSupervisor supervisor) {
        this.workflow = workflow;
        this.supervisor = supervisor;
    }

    @POST
    @Path("workflow")
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.TEXT_PLAIN)
    public String workflow(String question) {
        return workflow.answer(question);
    }

    @POST
    @Path("supervisor")
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.TEXT_PLAIN)
    public String supervisor(String question) {
        return supervisor.answer(question);
    }
}
