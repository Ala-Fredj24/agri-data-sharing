package tn.itbs.agri.producteurs.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tn.itbs.agri.producteurs.entity.Role;

public record ProducteurRequest(
        @NotBlank(message = "Le nom est obligatoire") String nom,
        @NotBlank @Email(message = "Email invalide") String email,
        String region,
        @NotNull(message = "Le role est obligatoire") Role role
) {}
