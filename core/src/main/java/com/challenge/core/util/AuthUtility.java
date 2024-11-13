package com.challenge.core.util;

import com.challenge.core.enums.EApplicationError;
import com.challenge.core.exception.CarUsersException;
import com.challenge.core.security.UserDetailsImpl;
import lombok.experimental.UtilityClass;
import org.springframework.security.core.context.SecurityContextHolder;

@UtilityClass
public class AuthUtility {

    public UserDetailsImpl getLoggedUser() {
        try {
            return (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        } catch (Exception e) {
            throw new CarUsersException(EApplicationError.NO_AUTHENTICATION);
        }
    }
}
