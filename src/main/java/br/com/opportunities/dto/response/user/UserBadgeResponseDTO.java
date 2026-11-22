package br.com.opportunities.dto.response.user;

import lombok.Builder;
import lombok.Getter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Builder
public class UserBadgeResponseDTO {
    private UUID id;
    private UUID userId;

    private String badgeId;
    private String subject;
    private String label;
    private String icon;
    private String color;
    private UUID grantedBy;

    private OffsetDateTime grantedAt;
}
