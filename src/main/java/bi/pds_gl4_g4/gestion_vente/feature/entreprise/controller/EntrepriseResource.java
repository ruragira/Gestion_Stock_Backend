package bi.pds_gl4_g4.gestion_vente.feature.entreprise.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bi.pds_gl4_g4.gestion_vente.feature.entreprise.dto.EntrepriseDTO;
import bi.pds_gl4_g4.gestion_vente.feature.entreprise.service.EntrepriseService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/entreprises", produces = MediaType.APPLICATION_JSON_VALUE)
public class EntrepriseResource {

    private final EntrepriseService entrepriseService;

    public EntrepriseResource(final EntrepriseService entrepriseService) {
        this.entrepriseService = entrepriseService;
    }

    @GetMapping
    public ResponseEntity<List<EntrepriseDTO>> getAllEntreprises() {
        return ResponseEntity.ok(entrepriseService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntrepriseDTO> getEntreprise(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(entrepriseService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<EntrepriseDTO> createEntreprise(
            @RequestBody @Valid final EntrepriseDTO entrepriseDTO) {
        final EntrepriseDTO createdId = entrepriseService.create(entrepriseDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntrepriseDTO> updateEntreprise(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final EntrepriseDTO entrepriseDTO) {
        final EntrepriseDTO updatedDto = entrepriseService.update(id, entrepriseDTO);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteEntreprise(@PathVariable(name = "id") final Integer id) {
        entrepriseService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
