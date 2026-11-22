package br.com.opportunities.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "failed_login_attemps")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FailedLoginAttempts {
    /*
        context: this model is necessary for the security of the user's account on the site.
        in cases of account invasion, a small basic system will validate the IP address to compare it with the
        last one used on the account during the login attempt. In the future, there will be a better system
        with two-step authentication for accessing confidential information like IP in the database,
        but for now, it will be just a basic system
     */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private UUID id;

    @Column(name = "email")
    private String email;

    @Column(name = "ip_address")
    private String ipAddress;

    @Column(name = "attempted_at")
    private LocalDateTime attemptedAt;
}
