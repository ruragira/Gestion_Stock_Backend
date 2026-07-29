package bi.pds_gl4_g4.gestion_vente.model;


import java.util.Set;

import bi.pds_gl4_g4.gestion_vente.domain.Role;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class RoleUpdateRequest {
    @NotEmpty(message = "At least one role is required")
    private Set<Role> roles;
}
