package com.techstore.user.service;

import com.techstore.user.dto.UserProfileResponse;
import com.techstore.user.dto.UserProfileUpdateRequest;
import com.techstore.user.entity.UserProfile;
import com.techstore.user.exception.ResourceNotFoundException;
import com.techstore.user.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final UserProfileRepository profileRepository;

    @Transactional(readOnly = true)
    public UserProfileResponse getByUserId(Long userId) {
        UserProfile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile", userId));
        return toResponse(profile);
    }

    @Transactional
    public UserProfileResponse createOrUpdate(Long userId, UserProfileUpdateRequest request) {
        UserProfile profile = profileRepository.findByUserId(userId)
                .orElseGet(() -> UserProfile.builder().userId(userId).build());

        if (request.firstName() != null) profile.setFirstName(request.firstName());
        if (request.lastName() != null) profile.setLastName(request.lastName());
        if (request.phone() != null) profile.setPhone(request.phone());
        if (request.address() != null) profile.setAddress(request.address());

        profile = profileRepository.save(profile);
        return toResponse(profile);
    }

    @Transactional
    public UserProfileResponse createFromAuth(Long userId, String email, String firstName, String lastName) {
        // Если профиль уже есть — вернуть его
        return profileRepository.findByUserId(userId)
                .map(this::toResponse)
                .orElseGet(() -> {
                    UserProfile profile = UserProfile.builder()
                            .userId(userId)
                            .firstName(firstName)
                            .lastName(lastName)
                            .build();
                    profile = profileRepository.save(profile);
                    return toResponse(profile);
                });
    }

    private UserProfileResponse toResponse(UserProfile profile) {
        return new UserProfileResponse(
                profile.getId(),
                profile.getUserId(),
                profile.getFirstName(),
                profile.getLastName(),
                profile.getPhone(),
                profile.getAddress(),
                profile.getCreatedAt()
        );
    }
}