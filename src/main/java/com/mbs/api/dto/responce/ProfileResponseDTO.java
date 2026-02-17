package com.mbs.api.dto.responce;

import com.mbs.api.dto.request.ProfileRequestDTO;
import com.mbs.api.entity.ProfileEntity;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProfileResponseDTO extends ProfileRequestDTO {
    String id;
    String token;
    Boolean visible;
    LocalDateTime createdDate;

    public static ProfileResponseDTO toDTO(ProfileEntity profileEntity) {
        ProfileResponseDTO profileResponseDTO = new ProfileResponseDTO();
        profileResponseDTO.id = profileEntity.getId();
        profileResponseDTO.visible = profileEntity.getVisible();
        profileResponseDTO.createdDate = LocalDateTime.now();
        profileResponseDTO.setName(profileEntity.getName());
        profileResponseDTO.setSurname(profileEntity.getSurname());
        profileResponseDTO.setPassword(profileEntity.getPassword());
        profileResponseDTO.setPhone(profileEntity.getPhone());
        profileResponseDTO.setRole(profileEntity.getRole());
        profileResponseDTO.setStatus(profileEntity.getStatus());
        return profileResponseDTO;
    }

}
