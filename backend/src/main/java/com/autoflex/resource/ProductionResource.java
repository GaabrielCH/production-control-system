package com.autoflex.resource;

import com.autoflex.dto.ProductionSuggestionDTO;
import com.autoflex.service.ProductionService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/api/production")
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Production", description = "Production suggestion operations")
public class ProductionResource {

    @Inject
    ProductionService productionService;

    @GET
    @Path("/suggestion")
    @Operation(summary = "Get production suggestion based on available stock")
    public ProductionSuggestionDTO getProductionSuggestion() {
        return productionService.calculateProductionSuggestion();
    }
}
