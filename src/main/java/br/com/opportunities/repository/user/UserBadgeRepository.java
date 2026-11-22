package br.com.opportunities.repository.user;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.opportunities.model.user.UserBadge;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserBadgeRepository
        extends JpaRepository<UserBadge, UUID> {

    @Query("""
        SELECT COUNT(ub) > 0
        FROM UserBadge ub
        WHERE ub.userId.id = :userId
          AND ub.badgeId = :badgeId
          AND (
              ub.subject = :subject
              OR (ub.subject IS NULL AND :subject IS NULL)
          )
        """)
    boolean existsByUserAndBadge(
            @Param("userId") UUID userId,
            @Param("badgeId") String badgeId,
            @Param("subject") String subject
    );

    List<UserBadge> findByUserId_Id(UUID userId);
}