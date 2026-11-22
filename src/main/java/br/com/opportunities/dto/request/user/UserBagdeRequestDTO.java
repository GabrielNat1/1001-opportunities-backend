package br.com.opportunities.dto.request.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public class UserBagdeRequestDTO {
    @NotBlank(message = "ID is necessary")
    @Size(max = 100)
    private String badgeId;

    @Size(max = 100)
    private String subject;

    @NotBlank(message = "name badge is necessary")
    @Size(max = 150)
    private String label;

    @Size(max = 500)
    private String icon;

    @Size(max = 50)
    private String color;

    private UUID grantedBy;
}
