package com.diplomatura.product.controller;

import com.diplomatura.product.dto.CreateAccountRequest;
import com.diplomatura.product.dto.ProductResponse;
import com.diplomatura.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
@Tag(name = "Products", description = "Operaciones sobre los productos financieros")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista todos los productos")
    public List<ProductResponse> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Busca un producto por ID")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Producto encontrado"), @ApiResponse(responseCode = "404", description = "Producto inexistente")})
    public ProductResponse findById(@PathVariable Long id) { return service.findById(id); }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Lista los productos asociados a un cliente")
    public List<ProductResponse> findByCustomerId(@PathVariable Long customerId) {
        return service.findByCustomerId(customerId);
    }

    @PostMapping("/accounts")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crea una cuenta bancaria")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Cuenta creada"), @ApiResponse(responseCode = "409", description = "CBU duplicado")})
    public ProductResponse createAccount(@Valid @RequestBody CreateAccountRequest request) {
        return service.createAccount(request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Desactiva un producto")
    public void softDelete(@PathVariable Long id) { service.softDeleteById(id); }

    @DeleteMapping("/{id}/physical")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Elimina físicamente un producto")
    public void physicalDelete(@PathVariable Long id) { service.deleteById(id); }
}
