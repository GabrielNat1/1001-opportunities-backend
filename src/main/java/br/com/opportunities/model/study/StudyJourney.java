package br.com.opportunities.model.study;

import br.com.opportunities.model.user.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;
import tools.jackson.databind.JsonNode;

import java.time.OffsetDateTime;

@Entity
@Table(name = "study_journey")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudyJourney {
    @Id
    @PrimaryKeyJoinColumn
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User userId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "journey", columnDefinition = "jsonb", nullable = false)
    private JsonNode journey;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;
}
