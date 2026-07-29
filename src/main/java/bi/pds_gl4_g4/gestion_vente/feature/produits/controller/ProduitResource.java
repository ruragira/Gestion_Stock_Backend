package bi.pds_gl4_g4.gestion_vente.feature.produits.controller;

<<<<<<< HEAD
import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.ProduitDTO;
import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.ProduitResponse;
import bi.pds_gl4_g4.gestion_vente.feature.produits.service.ProduitService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
=======
>>>>>>> main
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

import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.ProduitDTO;
import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.OutProduitDTO;
import bi.pds_gl4_g4.gestion_vente.feature.produits.service.ProduitService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/produits", produces = MediaType.APPLICATION_JSON_VALUE)
public class ProduitResource {

    private final ProduitService produitService;

    public ProduitResource(final ProduitService produitService) {
        this.produitService = produitService;
    }

    @GetMapping
    public ResponseEntity<List<ProduitResponse>> getAllProduits() {
        return ResponseEntity.ok(produitService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProduitDTO> getProduit(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(produitService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
<<<<<<< HEAD
    public ResponseEntity<?> createProduit(@RequestBody @Valid final ProduitDTO produitDTO) {
        ProduitResponse createdId = produitService.create(produitDTO);
=======
    public ResponseEntity<ProduitDTO> createProduit(@RequestBody @Valid final ProduitDTO produitDTO) {
        final ProduitDTO createdId = produitService.create(produitDTO);
>>>>>>> main
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProduitDTO> updateProduit(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final ProduitDTO produitDTO) {
        final ProduitDTO updatedDto = produitService.update(id, produitDTO);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteProduit(@PathVariable(name = "id") final Integer id) {
        produitService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
