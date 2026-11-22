package br.com.opportunities.service.user;

import br.com.opportunities.dto.request.user.UserBadgeRequestDTO;
import br.com.opportunities.dto.response.user.UserBadgeResponseDTO;
import br.com.opportunities.model.user.User;
import br.com.opportunities.model.user.UserBadge;
import br.com.opportunities.repository.user.UserBadgeRepository;
import br.com.opportunities.repository.user.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserBadgeService {
    private final UserBadgeRepository userBadgeRepository;
    private final UserRepository userRepository;

    @Transactional
    public UserBadgeResponseDTO create(UUID userId, UserBadgeRequestDTO userBadgeRequestDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User with id: " + userId + " not found!"
                ));

        boolean alreadyExist = userBadgeRepository.existsByUserAndBadge(
                userId,
                userBadgeRequestDTO.getBadgeId(),
                userBadgeRequestDTO.getSubject()
        );
        if (alreadyExist) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "User with id: " + userId + " already exists!"
            );
        }

        UserBadge Badge = UserBadge.builder()
                .userId(user)
                .badgeId(userBadgeRequestDTO.getBadgeId())
                .subject(userBadgeRequestDTO.getSubject())
                .label(userBadgeRequestDTO.getLabel())
                .icon(userBadgeRequestDTO.getIcon())
                .color(userBadgeRequestDTO.getColor())
                .grantedBy(userBadgeRequestDTO.getGrantedBy())
                .build();

        UserBadge savedUserBadge = userBadgeRepository.save(Badge);
        return toResponse(savedUserBadge);
    }

    @Transactional
    public List<UserBadgeResponseDTO> findByUserId(UUID userId){
        if(!userRepository.existsById(userId)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found!"
            );
        }

        return userBadgeRepository.findByUserId_Id(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public UserBadgeResponseDTO findById(UUID id) {
        UserBadge badge = userBadgeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Badge with id: " + id + " not found!"
                ));

        return toResponse(badge);
    }

    @Transactional
    public void delete(UUID id) {
        UserBadge badge = userBadgeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Badge with id: " + id + " not found!"
                ));

        userBadgeRepository.delete(badge);
    }

    private UserBadgeResponseDTO toResponse(UserBadge badge) {

        return UserBadgeResponseDTO.builder()
                .id(badge.getId())
                .userId(badge.getUserId().getId())
                .badgeId(badge.getBadgeId())
                .subject(badge.getSubject())
                .label(badge.getLabel())
                .icon(badge.getIcon())
                .color(badge.getColor())
                .grantedBy(badge.getGrantedBy())
                .grantedAt(badge.getGrantedAt())
                .build();
    }
}
