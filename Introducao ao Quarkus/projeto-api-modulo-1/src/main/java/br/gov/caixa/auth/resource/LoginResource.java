package br.gov.caixa.auth.resource;

import br.gov.caixa.auth.resource.dtos.request.LoginRequest;
import br.gov.caixa.auth.resource.dtos.response.LoginResponse;
import br.gov.caixa.auth.service.LoginService;
import br.gov.caixa.shared.constants.ApiPaths;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@Path(ApiPaths.TOKEN_AUTH)
public class LoginResource {
    @Inject
    LoginService loginService;

    @ConfigProperty(name = "smallrye.jwt.new-token.expires-in")
    Long expirationTime;

    @PermitAll
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(@Valid LoginRequest loginRequest){
        String token = loginService.login(loginRequest.email(), loginRequest.password());
        LoginResponse responseBody = new LoginResponse(token, expirationTime);
        return Response.status(Response.Status.OK).entity(responseBody).build();
    }
}
