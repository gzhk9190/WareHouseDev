package com.mbs.api.config.details;

import com.mbs.api.enums.ProfileRole;
import lombok.Getter;
import lombok.Setter;

import org.springframework.lang.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

@Component
@Setter
@Getter
public class CustomUserDetails implements UserDetails {
    String id;
    String login;
    ProfileRole role;



    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    @Override
    public @Nullable String getPassword() {
        return "";
    }

    @Override
    public String getUsername() {
        return login;
    }

}
