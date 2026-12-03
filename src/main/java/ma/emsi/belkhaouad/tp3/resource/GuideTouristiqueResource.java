package ma.emsi.belkhaouad.tp3.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.emsi.belkhaouad.tp3.llm.LlmClientForGuideTouristique;

/**
 * Ressource REST : /api/guide/lieu/{ville_ou_pays}?nb=...
 */
@Path("/guide")
public class GuideTouristiqueResource {

    @Inject
    private LlmClientForGuideTouristique llm;

    /**
     * Retourne un document JSON avec les principaux endroits à visiter dans un lieu.
     *
     * @param lieu nom de la ville ou du pays
     * @param nb   nombre d'endroits à visiter (2 par défaut)
     * @return la réponse JSON du LLM
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response endroitsDeVisite(@PathParam("ville_ou_pays") String lieu,
                                     @QueryParam("nb") @DefaultValue("2") int nb) {
        String reponseJson = llm.guide(lieu, nb);
        return Response.ok(reponseJson)
                .header("Access-Control-Allow-Origin", "*")
                .build();
    }
}
