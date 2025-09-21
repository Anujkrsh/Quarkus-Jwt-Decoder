package com.olivedevs.controllers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.Base64;
import java.util.Map;

@Path("/decode")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class JwtController {

    private final ObjectMapper mapper = new ObjectMapper();

    @POST
    @Path("/jwt")
    public Uni<Map<String, Object>> decode(Map<String, String> request) {
        return Uni.createFrom().item(request.get("token"))
                .onItem().transformToUni(token -> {
                    try {
                        String[] parts = token.split("\\.");
                        if (parts.length != 3) {
                            return Uni.createFrom().failure(new IllegalArgumentException("Invalid JWT format"));
                        }
                        String payload = new String(Base64.getUrlDecoder().decode(parts[1]));
                        Map<String, Object> claims = mapper.readValue(payload, new TypeReference<>() {
                        });
                        return Uni.createFrom().item(claims);
                    } catch (Exception e) {
                        return Uni.createFrom().failure(e);
                    }
                }).onFailure().recoverWithItem(e -> Map.of("error", "Invalid JWT: " + e.getMessage()));
    }
}
