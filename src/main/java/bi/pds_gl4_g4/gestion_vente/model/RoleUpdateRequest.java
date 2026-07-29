package bi.pds_gl4_g4.gestion_vente.model;


import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.Set;

import bi.pds_gl4_g4.gestion_vente.feature.requisition.entity.domain.Role;

@Data
public class RoleUpdateRequest {
    @NotEmpty(message = "At least one role is required")
    private Set<Role> roles;
}
