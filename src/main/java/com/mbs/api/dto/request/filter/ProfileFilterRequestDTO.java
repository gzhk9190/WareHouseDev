package com.mbs.api.dto.request.filter;

import com.mbs.api.enums.ProfileRole;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProfileFilterRequestDTO {
    String title,phone;
    ProfileRole role;
    LocalDate created_date_from,created_date_to;
}
