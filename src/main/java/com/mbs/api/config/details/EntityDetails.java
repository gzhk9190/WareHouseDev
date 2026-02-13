package com.mbs.api.config.details;


import com.mbs.api.enums.ProfileRole;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;


public class EntityDetails {
    private static CustomUserDetails getEntity() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (CustomUserDetails) authentication.getPrincipal();
    }

    public static String getId() {
        return getEntity().getId();
    }

    public static ProfileRole getRole() {
        return getEntity().getRole();
    }
}
