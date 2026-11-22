package br.com.opportunities.model.jobs;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "job_sync_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobsSyncLogs {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "source")
    private String source;

    @Column(name = "status")
    private String status;

    @Column(name = "jobs_imported")
    private Integer jobsImported;

    @Column(name = "jobs_updated")
    private Integer jobsUpdated;

    @Column(name = "jobs_deleted")
    private Integer jobsDeleted;

    @Column(name = "error_message")
    private String errorMessage;

    @Column(name = "synced_at")
    private LocalDateTime syncedAt;

    @Column(name = "next_sync")
    private LocalDateTime nextSync;
}
