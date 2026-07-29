package bi.pds_gl4_g4.gestion_vente.feature.paiment.controller;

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

import bi.pds_gl4_g4.gestion_vente.feature.paiment.dto.PaiementDTO;
import bi.pds_gl4_g4.gestion_vente.feature.paiment.service.PaiementService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/paiements", produces = MediaType.APPLICATION_JSON_VALUE)
public class PaiementResource {

    private final PaiementService paiementService;

    public PaiementResource(final PaiementService paiementService) {
        this.paiementService = paiementService;
    }

    @GetMapping
    public ResponseEntity<List<PaiementDTO>> getAllPaiements() {
        return ResponseEntity.ok(paiementService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaiementDTO> getPaiement(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(paiementService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<PaiementDTO> createPaiement(
            @RequestBody @Valid final PaiementDTO paiementDTO) {
        final PaiementDTO createdId = paiementService.create(paiementDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaiementDTO> updatePaiement(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final PaiementDTO paiementDTO) {
        final PaiementDTO updatedDto = paiementService.update(id, paiementDTO);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deletePaiement(@PathVariable(name = "id") final Integer id) {
        paiementService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
