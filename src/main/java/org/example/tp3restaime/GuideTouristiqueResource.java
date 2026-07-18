package org.example.tp3restaime;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.example.tp3restaime.llm.LlmClientPourGemini;

@Path("/guide")
public class GuideTouristiqueResource {

    @Inject
    private LlmClientPourGemini clientPourGemini;

    @GET
    @Produces("application/json")
    @Path("lieu/{ville_ou_pays}")
    public Response EndroitVisité(@PathParam("ville_ou_pays") String villeOuPays, @QueryParam("nb") @DefaultValue("2") int nb) {
        String result = clientPourGemini.envoyerRequete(villeOuPays);

        return Response.ok(result).build();

    }
}
