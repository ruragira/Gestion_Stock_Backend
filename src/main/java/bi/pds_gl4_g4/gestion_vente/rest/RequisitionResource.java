package bi.pds_gl4_g4.gestion_vente.rest;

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

import bi.pds_gl4_g4.gestion_vente.model.RequisitionDTO;
import bi.pds_gl4_g4.gestion_vente.model.InRequisitionDTO;
import bi.pds_gl4_g4.gestion_vente.service.RequisitionService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/requisitions", produces = MediaType.APPLICATION_JSON_VALUE)
public class RequisitionResource {

    private final RequisitionService requisitionService;

    public RequisitionResource(final RequisitionService requisitionService) {
        this.requisitionService = requisitionService;
    }

    @GetMapping
    public ResponseEntity<List<RequisitionDTO>> getAllRequisitions() {
        return ResponseEntity.ok(requisitionService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RequisitionDTO> getRequisition(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(requisitionService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<RequisitionDTO> createRequisition(@RequestBody @Valid final InRequisitionDTO requisitionDTO) {
        final RequisitionDTO createdId = requisitionService.create(requisitionDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RequisitionDTO> updateRequisition(@PathVariable(name = "id") final Integer id, @RequestBody @Valid final RequisitionDTO requisitionDTO) {
        final RequisitionDTO updatedDto = requisitionService.update(id, requisitionDTO);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteRequisition(@PathVariable(name = "id") final Integer id) {
        requisitionService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
