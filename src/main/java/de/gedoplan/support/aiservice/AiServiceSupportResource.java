package de.gedoplan.support.aiservice;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/aiservice")
public class AiServiceSupportResource {

    private final SupportService supportService;

    AiServiceSupportResource(SupportService supportService) {
        this.supportService = supportService;
    }

    @POST
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.TEXT_PLAIN)
    public String answer(String question) {
        return supportService.answer(question);
    }
}
