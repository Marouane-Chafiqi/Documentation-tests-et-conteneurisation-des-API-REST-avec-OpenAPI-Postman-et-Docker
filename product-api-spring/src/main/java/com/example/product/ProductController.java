package com.example.product;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController @RequestMapping("/api/products")
public class ProductController {
  record ProductDto(@NotBlank String name, @NotNull @PositiveOrZero Double price) {}
  record PriceDto(@NotNull @PositiveOrZero Double price) {}
  private final ProductRepository repo;
  public ProductController(ProductRepository repo) { this.repo = repo; }

  @Operation(summary = "Liste des produits")
  @GetMapping public List<Product> all() { return repo.findAll(); }

  @Operation(summary = "Créer un produit")
  @PostMapping @ResponseStatus(HttpStatus.CREATED)
  public Product create(@Valid @RequestBody ProductDto d) {
    var p = new Product(); p.name = d.name(); p.price = d.price(); return repo.save(p);
  }

  @Operation(summary = "Modifier le prix")
  @PatchMapping("/{id}/price")
  public Product price(@PathVariable Long id, @Valid @RequestBody PriceDto d) {
    var p = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    p.price = d.price(); return repo.save(p);
  }
}
