package bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.controller;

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

import bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.dto.UtilisateurGroupesDTO;
import bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.service.UtilisateurGroupesService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/utilisateurGroupess", produces = MediaType.APPLICATION_JSON_VALUE)
public class UtilisateurGroupesResource {

    private final UtilisateurGroupesService utilisateurGroupesService;

    public UtilisateurGroupesResource(final UtilisateurGroupesService utilisateurGroupesService) {
        this.utilisateurGroupesService = utilisateurGroupesService;
    }

    @GetMapping
    public ResponseEntity<List<UtilisateurGroupesDTO>> getAllUtilisateurGroupess() {
        return ResponseEntity.ok(utilisateurGroupesService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurGroupesDTO> getUtilisateurGroupes(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(utilisateurGroupesService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<UtilisateurGroupesDTO> createUtilisateurGroupes(
            @RequestBody @Valid final UtilisateurGroupesDTO utilisateurGroupesDTO) {
        final UtilisateurGroupesDTO createdId = utilisateurGroupesService.create(utilisateurGroupesDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurGroupesDTO> updateUtilisateurGroupes(
            @PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final UtilisateurGroupesDTO utilisateurGroupesDTO) {
        final UtilisateurGroupesDTO updatedDto = utilisateurGroupesService.update(id, utilisateurGroupesDTO);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteUtilisateurGroupes(
            @PathVariable(name = "id") final Integer id) {
        utilisateurGroupesService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
