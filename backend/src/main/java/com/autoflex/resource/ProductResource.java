package com.autoflex.resource;

import com.autoflex.dto.ProductDTO;
import com.autoflex.dto.ProductRawMaterialDTO;
import com.autoflex.service.ProductService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/api/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Products", description = "Product management operations")
public class ProductResource {

    @Inject
    ProductService productService;

    @GET
    @Operation(summary = "Get all products")
    public List<ProductDTO> getAll() {
        return productService.findAll();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Get product by ID")
    public ProductDTO getById(@PathParam("id") Long id) {
        return productService.findById(id);
    }

    @POST
    @Operation(summary = "Create new product")
    public Response create(ProductDTO productDTO) {
        ProductDTO created = productService.create(productDTO);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update product")
    public ProductDTO update(@PathParam("id") Long id, ProductDTO productDTO) {
        return productService.update(id, productDTO);
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete product")
    public Response delete(@PathParam("id") Long id) {
        productService.delete(id);
        return Response.noContent().build();
    }

    @POST
    @Path("/{id}/raw-materials")
    @Operation(summary = "Add raw material to product")
    public ProductDTO addRawMaterial(
            @PathParam("id") Long productId,
            ProductRawMaterialDTO rawMaterialDTO) {
        return productService.addRawMaterialToProduct(productId, rawMaterialDTO);
    }

    @DELETE
    @Path("/{id}/raw-materials/{rawMaterialAssociationId}")
    @Operation(summary = "Remove raw material from product")
    public ProductDTO removeRawMaterial(
            @PathParam("id") Long productId,
            @PathParam("rawMaterialAssociationId") Long rawMaterialAssociationId) {
        return productService.removeRawMaterialFromProduct(productId, rawMaterialAssociationId);
    }
}
