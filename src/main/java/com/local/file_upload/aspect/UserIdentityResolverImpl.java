package com.local.file_upload.aspect;

import com.local.file_upload.Exception.RequestValidationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class UserIdentityResolverImpl implements UserIdentityResolver {

    @Override
    public String resolveIdentity() {
        /*HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
        return request.getParameter("customerId");*/

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) throw new RequestValidationException("Error resolving Identity of user");
        return auth.getPrincipal().toString();

    }
}
