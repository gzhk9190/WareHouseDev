package com.mbs.api.config.details;

import com.mbs.api.entity.ProfileEntity;
import com.mbs.api.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Objects;



@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private final ProfileRepository profileRepository;

    public CustomUserDetailsService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        ProfileEntity entity = profileRepository.findByPhoneAndVisibleIsTrue(username);
        if (Objects.isNull(entity)) {
            throw new UsernameNotFoundException("Bunday foydalanuvchi yo'q");
        }
        CustomUserDetails user = new CustomUserDetails();
        user.setId(entity.getId());
        user.setLogin(entity.getPhone());
        user.setRole(entity.getRole());
        return user;
    }
}
