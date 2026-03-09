package br.gov.caixa.course.resource;

import br.gov.caixa.course.mapper.CourseMapper;
import br.gov.caixa.course.resource.dtos.request.CourseRequest;
import br.gov.caixa.course.resource.dtos.response.CourseResponse;
import br.gov.caixa.course.service.CourseService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

import static br.gov.caixa.shared.constants.ApiPaths.COURSES;

@Path(COURSES)
public class CourseResource {
    @Inject
    CourseService courseService;

    @Inject
    CourseMapper mapper;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll(){
        var courses = courseService.getAll();
        List<CourseResponse> responseList = mapper.toResponse(courses);
        return Response.status(Response.Status.OK).entity(responseList).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response create(@Valid CourseRequest courseRequest){
        //todo: implementar
        // retornar 201
        // retornar Location no header
        return null;
    }

    @Path("/{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(
            @PathParam("id") Long courseId,
            @Valid CourseRequest courseRequest
    ){
        //todo: implementar
        // retornar 404 se não encontrado
        return null;
    }

    @Path("/{id}")
    @DELETE
    public void delete(@PathParam("id") Long courseId){
        var status = Response.Status.NOT_FOUND;
        if(courseService.deleteById(courseId)) status = Response.Status.NO_CONTENT;
        Response.status(status).build();
    }
}
