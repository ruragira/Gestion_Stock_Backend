package bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.controller;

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

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.service.UtilisateurService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/utilisateurs", produces = MediaType.APPLICATION_JSON_VALUE)
public class UtilisateurResource {

    private final UtilisateurService utilisateurService;

    public UtilisateurResource(final UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @GetMapping
    public ResponseEntity<List<UtilisateurDTO>> getAllUtilisateurs() {
        return ResponseEntity.ok(utilisateurService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> getUtilisateur(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(utilisateurService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<UtilisateurDTO> createUtilisateur(
            @RequestBody @Valid final UtilisateurDTO utilisateurDTO) {
        final UtilisateurDTO createdId = utilisateurService.create(utilisateurDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> updateUtilisateur(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final UtilisateurDTO utilisateurDTO) {
        final UtilisateurDTO updatedDto = utilisateurService.update(id, utilisateurDTO);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteUtilisateur(@PathVariable(name = "id") final Integer id) {
        utilisateurService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
