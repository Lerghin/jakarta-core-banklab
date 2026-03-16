package com.banklab.rest;

import com.banklab.entity.User;
import com.banklab.service.UserService;
import jakarta.ejb.PostActivate;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Optional;
import java.util.UUID;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {
    @Inject
    private UserService userService;


    @POST
    @Path("/register")
    public Response register(@QueryParam("username") String username,
                             @QueryParam("password") String password) {
        User user = userService.registerUser(username, password);
        return Response.status(Response.Status.CREATED).entity(user).build();
    }

    @GET
    @Path("/id/{id}")
    public Response getUserById(@PathParam("id") UUID id) {
        Optional<User> user = userService.findById(id);
        return Response.status(Response.Status.OK).entity(user).build();
    }
    @GET
    @Path("/username/{username}")
    public Response getUserByUsername(@PathParam("username") String username) {
        Optional<User> user = userService.findByUsername(username);
        return Response.status(Response.Status.OK).entity(user).build();
    }


}
