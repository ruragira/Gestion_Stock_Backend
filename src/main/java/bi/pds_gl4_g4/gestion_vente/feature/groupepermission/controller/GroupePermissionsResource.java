package bi.pds_gl4_g4.gestion_vente.feature.groupepermission.controller;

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

import bi.pds_gl4_g4.gestion_vente.feature.groupepermission.dto.GroupePermissionsDTO;
import bi.pds_gl4_g4.gestion_vente.feature.groupepermission.service.GroupePermissionsService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

<<<<<<< HEAD

=======
>>>>>>> main
@RestController
@RequestMapping(value = "/api/groupePermissionss", produces = MediaType.APPLICATION_JSON_VALUE)
public class GroupePermissionsResource {

    private final GroupePermissionsService groupePermissionsService;

    public GroupePermissionsResource(final GroupePermissionsService groupePermissionsService) {
        this.groupePermissionsService = groupePermissionsService;
    }

    @GetMapping
    public ResponseEntity<List<GroupePermissionsDTO>> getAllGroupePermissionss() {
        return ResponseEntity.ok(groupePermissionsService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupePermissionsDTO> getGroupePermissions(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(groupePermissionsService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<GroupePermissionsDTO> createGroupePermissions(
            @RequestBody @Valid final GroupePermissionsDTO groupePermissionsDTO) {
        final GroupePermissionsDTO createdId = groupePermissionsService.create(groupePermissionsDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroupePermissionsDTO> updateGroupePermissions(
            @PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final GroupePermissionsDTO groupePermissionsDTO) {
        final GroupePermissionsDTO updatedDto = groupePermissionsService.update(id, groupePermissionsDTO);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteGroupePermissions(
            @PathVariable(name = "id") final Integer id) {
        groupePermissionsService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
