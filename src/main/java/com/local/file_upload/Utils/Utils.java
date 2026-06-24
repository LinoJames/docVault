package com.local.file_upload.Utils;

import com.local.file_upload.Exception.RequestValidationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class Utils {

    public static String getCustomerIdFromContext() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) throw new RequestValidationException("Error resolving Identity of user");
        return authentication.getPrincipal().toString();
    }
}
