package com.practice.cards.audit;

public class AuditAwareImpl implements org.springframework.data.domain.AuditorAware<String> {
    @Override
    public java.util.Optional<String> getCurrentAuditor() {
        return java.util.Optional.of("CARDS_MS");
    }
}
