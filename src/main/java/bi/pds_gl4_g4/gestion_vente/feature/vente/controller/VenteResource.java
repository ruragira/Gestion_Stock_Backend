package bi.pds_gl4_g4.gestion_vente.feature.vente.controller;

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

import bi.pds_gl4_g4.gestion_vente.feature.vente.dto.VenteDTO;
import bi.pds_gl4_g4.gestion_vente.feature.vente.service.VenteService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/ventes", produces = MediaType.APPLICATION_JSON_VALUE)
public class VenteResource {

    private final VenteService venteService;

    public VenteResource(final VenteService venteService) {
        this.venteService = venteService;
    }

    @GetMapping
    public ResponseEntity<List<VenteDTO>> getAllVentes() {
        return ResponseEntity.ok(venteService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VenteDTO> getVente(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(venteService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<VenteDTO> createVente(@RequestBody @Valid final VenteDTO venteDTO) {
        final VenteDTO createdId = venteService.create(venteDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VenteDTO> updateVente(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final VenteDTO venteDTO) {
        final VenteDTO updatedDto = venteService.update(id, venteDTO);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteVente(@PathVariable(name = "id") final Integer id) {
        venteService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
