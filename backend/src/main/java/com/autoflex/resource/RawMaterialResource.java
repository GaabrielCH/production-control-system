package com.autoflex.resource;

import com.autoflex.dto.RawMaterialDTO;
import com.autoflex.service.RawMaterialService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/api/raw-materials")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Raw Materials", description = "Raw material management operations")
public class RawMaterialResource {

    @Inject
    RawMaterialService rawMaterialService;

    @GET
    @Operation(summary = "Get all raw materials")
    public List<RawMaterialDTO> getAll() {
        return rawMaterialService.findAll();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Get raw material by ID")
    public RawMaterialDTO getById(@PathParam("id") Long id) {
        return rawMaterialService.findById(id);
    }

    @POST
    @Operation(summary = "Create new raw material")
    public Response create(RawMaterialDTO rawMaterialDTO) {
        RawMaterialDTO created = rawMaterialService.create(rawMaterialDTO);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update raw material")
    public RawMaterialDTO update(@PathParam("id") Long id, RawMaterialDTO rawMaterialDTO) {
        return rawMaterialService.update(id, rawMaterialDTO);
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete raw material")
    public Response delete(@PathParam("id") Long id) {
        rawMaterialService.delete(id);
        return Response.noContent().build();
    }
}
