package br.gov.caixa.lesson.resource;

import br.gov.caixa.lesson.mapper.LessonMapper;
import br.gov.caixa.lesson.resource.dtos.request.LessonRequest;
import br.gov.caixa.lesson.service.LessonService;
import br.gov.caixa.shared.constants.UserRoles;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import static br.gov.caixa.shared.constants.ApiPaths.COURSES;

@Path(COURSES)
public class LessonResource {
    @Inject
    LessonService lessonService;

    @Inject
    LessonMapper mapper;

    @RolesAllowed(UserRoles.ADMIN)
    @Path("/{courseId}/lessons")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response create(@Valid LessonRequest lessonRequest, @PathParam("courseId") Long courseId){
        var lesson = mapper.toEntity(lessonRequest);
        var responseEntity = lessonService.create(courseId, lesson);
        if (responseEntity == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        var response = mapper.toResponse(responseEntity);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @PermitAll
    @Path("/{courseId}/lessons")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response get(@PathParam("courseId") Long courseId){
        var responseEntity = lessonService.getLessons(courseId);
        var response = mapper.toResponse(responseEntity);
        return Response.status(Response.Status.OK).entity(response).build();
    }
}
