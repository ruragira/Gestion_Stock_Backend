package bi.pds_gl4_g4.gestion_vente.feature.categorie.controller;

import bi.pds_gl4_g4.gestion_vente.feature.categorie.dto.CategorieDTO;
import bi.pds_gl4_g4.gestion_vente.feature.categorie.service.CategorieService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping(value = "/api/categories", produces = MediaType.APPLICATION_JSON_VALUE)
public class CategorieResource {

    private final CategorieService categorieService;

    public CategorieResource(final CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    @GetMapping
    public ResponseEntity<List<CategorieDTO>> getAllCategories() {
        return ResponseEntity.ok(categorieService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategorieDTO> getCategorie(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(categorieService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Integer> createCategorie(
            @RequestBody @Valid final CategorieDTO categorieDTO) {
        final Integer createdId = categorieService.create(categorieDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updateCategorie(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final CategorieDTO categorieDTO) {
        categorieService.update(id, categorieDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteCategorie(@PathVariable(name = "id") final Integer id) {
        categorieService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
