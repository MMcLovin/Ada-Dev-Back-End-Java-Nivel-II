package br.gov.caixa.course.resource;

import br.gov.caixa.course.mapper.CourseMapper;
import br.gov.caixa.course.resource.dtos.request.CourseRequest;
import br.gov.caixa.course.resource.dtos.response.CourseResponse;
import br.gov.caixa.course.service.CourseService;
import br.gov.caixa.shared.constants.UserRoles;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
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

    @Inject
    jakarta.ws.rs.core.UriInfo uriInfo;

    @PermitAll
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll(){
        var courses = courseService.getAll();
        List<CourseResponse> responseList = mapper.toResponse(courses);
        return Response.status(Response.Status.OK).entity(responseList).build();
    }

    @PermitAll
    @Path("/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getById(@PathParam("id") Long id){
        var course = courseService.getById(id);
        if (course == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        var response = mapper.toResponse(course);
        return Response.status(Response.Status.OK).entity(response).build();
    }

    @RolesAllowed(UserRoles.ADMIN)
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response create(@Valid CourseRequest courseRequest){
        var course = mapper.toEntity(courseRequest);
        var createdCourse = courseService.create(course);
        var response = mapper.toResponse(createdCourse);
        var uri = uriInfo.getAbsolutePathBuilder().path(createdCourse.getId().toString()).build();
        return Response.created(uri).entity(response).build();
    }

    @RolesAllowed(UserRoles.ADMIN)
    @Path("/{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(
            @PathParam("id") Long courseId,
            @Valid CourseRequest courseRequest
    ){
        var courseData = mapper.toEntity(courseRequest);
        var updatedCourse = courseService.update(courseId, courseData);
        if (updatedCourse == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        var response = mapper.toResponse(updatedCourse);
        return Response.status(Response.Status.OK).entity(response).build();
    }

    @RolesAllowed(UserRoles.ADMIN)
    @Path("/{id}")
    @DELETE
    public Response delete(@PathParam("id") Long courseId){
        if(courseService.deleteById(courseId)) {
            return Response.status(Response.Status.NO_CONTENT).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
}
