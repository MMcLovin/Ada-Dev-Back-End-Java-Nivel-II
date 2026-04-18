package br.gov.caixa.user.resource;

import br.gov.caixa.shared.constants.ApiPaths;
import br.gov.caixa.user.mapper.UserMapper;
import br.gov.caixa.user.resource.dtos.request.UserRequest;
import br.gov.caixa.user.resource.dtos.response.UserResponse;
import br.gov.caixa.user.service.UserService;
import io.quarkus.security.Authenticated;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.net.URI;

@Path(ApiPaths.USERS)
public class UserResource {
    @Inject
    UserService userService;
    @Inject
    UserMapper mapper;
    @Inject
    UriInfo uriInfo;
    @Inject
    JsonWebToken jwt;

    @PermitAll
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response register(@Valid UserRequest request){
        var userEntity = mapper.toEntity(request);
        var createdUser = userService.create(userEntity);
        URI location = uriInfo.getAbsolutePathBuilder().path(createdUser.getId().toString()).build();
        return Response.created(location).build();
    }

    @Authenticated
    @Path(ApiPaths.SELF)
    @GET
    public Response checkCurrentUser(){
        var loggedUser = new UserResponse(jwt.getSubject());
        return Response.status(Response.Status.OK).entity(loggedUser).build();
    }
}
