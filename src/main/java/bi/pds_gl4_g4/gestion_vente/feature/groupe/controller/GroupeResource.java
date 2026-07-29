package bi.pds_gl4_g4.gestion_vente.feature.groupe.controller;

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

import bi.pds_gl4_g4.gestion_vente.feature.groupe.dto.GroupeDTO;
import bi.pds_gl4_g4.gestion_vente.feature.groupe.service.GroupeService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

<<<<<<< HEAD

=======
>>>>>>> main
@RestController
@RequestMapping(value = "/api/groupes", produces = MediaType.APPLICATION_JSON_VALUE)
public class GroupeResource {

    private final GroupeService groupeService;

    public GroupeResource(final GroupeService groupeService) {
        this.groupeService = groupeService;
    }

    @GetMapping
    public ResponseEntity<List<GroupeDTO>> getAllGroupes() {
        return ResponseEntity.ok(groupeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupeDTO> getGroupe(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(groupeService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<GroupeDTO> createGroupe(@RequestBody @Valid final GroupeDTO groupeDTO) {
        final GroupeDTO createdId = groupeService.create(groupeDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroupeDTO> updateGroupe(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final GroupeDTO groupeDTO) {
        final GroupeDTO updatedDto = groupeService.update(id, groupeDTO);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteGroupe(@PathVariable(name = "id") final Integer id) {
        groupeService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
