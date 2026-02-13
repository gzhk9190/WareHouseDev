package com.mbs.api.dto.request;

import com.mbs.api.enums.GeneralStatus;
import com.mbs.api.enums.ProfileRole;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProfileRequestDTO {
    String name;
    String surname;
    String phone;
    String password;
    ProfileRole role;
    GeneralStatus status;
}
