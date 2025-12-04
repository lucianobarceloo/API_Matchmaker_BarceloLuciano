/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/GenericResource.java to edit this template
 */
package api;

import dtos.ProfileDTO;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.logging.Logger;
import services.PerfilesService;

/**
 * REST Web Service
 *
 * @author Hp
 */
@Path("perfiles")
@RequestScoped
public class PerfilesResource {

    @Context
    private UriInfo context;
    Logger logger = Logger.getLogger(PerfilesResource.class.getName());
    PerfilesService servicio = PerfilesService.getInstanceBD();

    /**
     * Creates a new instance of PerfilesResource
     */
    public PerfilesResource() {
    }

    /**
     * Retrieves representation of an instance of api.PerfilesResource
     *
     * @return an instance of dtos.ProfileDTO
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getJson(
            @QueryParam("genero") String genero,
            @QueryParam("pais") String pais,
            @QueryParam("edad") int edad) {

        logger.info("Buscando perfil: Genero=" + genero + ", Pais=" + pais + ", Edad=" + edad);

        ProfileDTO encontrado = servicio.obtenerPerfilCandidato(genero, pais, edad);

        if (encontrado != null) {
            return Response.ok(encontrado).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"mensaje\": \"No se encontraron perfiles con esos criterios.\"}")
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }
    }

    /**
     * PUT method for updating or creating an instance of PerfilesResource
     *
     * @param content representation for the resource
     */
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    public void putJson(ProfileDTO content) {
        logger.info(content.toString());
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addProfile(ProfileDTO content) {
        logger.info("Recibiendo nuevo perfil: " + content.getNombre());

        servicio.agregarPerfil(content);

        return Response.status(Response.Status.CREATED)
                .entity("{\"mensaje\": \"Perfil creado exitosamente\"}")
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
