package bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.controller;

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

import bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.dto.UtilisateurPermissionsDTO;
import bi.pds_gl4_g4.gestion_vente.feature.utilisateurpermission.service.UtilisateurPermissionsService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/utilisateurPermissionss", produces = MediaType.APPLICATION_JSON_VALUE)
public class UtilisateurPermissionsResource {

    private final UtilisateurPermissionsService utilisateurPermissionsService;

    public UtilisateurPermissionsResource(
            final UtilisateurPermissionsService utilisateurPermissionsService) {
        this.utilisateurPermissionsService = utilisateurPermissionsService;
    }

    @GetMapping
    public ResponseEntity<List<UtilisateurPermissionsDTO>> getAllUtilisateurPermissionss() {
        return ResponseEntity.ok(utilisateurPermissionsService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurPermissionsDTO> getUtilisateurPermissions(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(utilisateurPermissionsService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<UtilisateurPermissionsDTO> createUtilisateurPermissions(
            @RequestBody @Valid final UtilisateurPermissionsDTO utilisateurPermissionsDTO) {
        final UtilisateurPermissionsDTO createdId = utilisateurPermissionsService.create(utilisateurPermissionsDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurPermissionsDTO> updateUtilisateurPermissions(
            @PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final UtilisateurPermissionsDTO utilisateurPermissionsDTO) {
        final UtilisateurPermissionsDTO updatedDto = utilisateurPermissionsService.update(id, utilisateurPermissionsDTO);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteUtilisateurPermissions(
            @PathVariable(name = "id") final Integer id) {
        utilisateurPermissionsService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
