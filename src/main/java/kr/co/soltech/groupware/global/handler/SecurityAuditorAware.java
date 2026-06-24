package kr.co.soltech.groupware.global.handler;

import java.util.Optional;

import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import kr.co.soltech.groupware.global.model.CustomUserDetails;

@Component
public class SecurityAuditorAware implements AuditorAware<String> {
	@Override
	public Optional<String> getCurrentAuditor() {
		if (!ObjectUtils.isEmpty(SecurityContextHolder.getContext())) {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			if (!ObjectUtils.isEmpty(authentication)) {
				if (!ObjectUtils.isEmpty(authentication.getPrincipal())) {
					if (authentication.getPrincipal() instanceof CustomUserDetails) {
						CustomUserDetails customUserDetails = ((CustomUserDetails) authentication.getPrincipal());
						return Optional.of(customUserDetails.getUser().getUserId());
					}
				}
			}
		}

		return Optional.empty();
	}
}