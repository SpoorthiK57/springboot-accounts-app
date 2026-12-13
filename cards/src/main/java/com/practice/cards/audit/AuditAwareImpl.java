package com.practice.cards.audit;

import org.springframework.stereotype.Component;

@Component("auditAwareImpl")
public class AuditAwareImpl implements org.springframework.data.domain.AuditorAware<String> {
    @Override
    public java.util.Optional<String> getCurrentAuditor() {
        return java.util.Optional.of("CARDS_MS");
    }
}
