package org.hcc.nextorg;

import tools.jackson.core.StreamReadConstraints;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.boot.jackson.autoconfigure.JsonFactoryBuilderCustomizer;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.core.*;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
class SecurityConfiguration {
    @Bean
    @org.springframework.core.annotation.Order(1)
    @org.springframework.boot.autoconfigure.condition.ConditionalOnProperty(name="NEXTORG_LOCAL_VOICE_ENABLED",havingValue="true")
    SecurityFilterChain localVoiceSecurity(HttpSecurity http) throws Exception {
        return http.securityMatcher("/internal/nextvoice/nextorg-routing-targets")
            .csrf(AbstractHttpConfigurer::disable).formLogin(AbstractHttpConfigurer::disable)
            .httpBasic(AbstractHttpConfigurer::disable).logout(AbstractHttpConfigurer::disable)
            .requestCache(AbstractHttpConfigurer::disable)
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(a -> a.requestMatchers(org.springframework.http.HttpMethod.GET,
                "/internal/nextvoice/nextorg-routing-targets").permitAll().anyRequest().denyAll()).build();
    }

    @Bean
    SecurityFilterChain security(HttpSecurity http) throws Exception {
        return http.csrf(AbstractHttpConfigurer::disable).formLogin(AbstractHttpConfigurer::disable)
            .httpBasic(AbstractHttpConfigurer::disable).logout(AbstractHttpConfigurer::disable)
            .requestCache(AbstractHttpConfigurer::disable)
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(a -> {
                a.requestMatchers("/actuator/health").permitAll();
                a.requestMatchers("/api/nextorg/**").authenticated().anyRequest().denyAll();
            })
            .oauth2ResourceServer(o -> o.jwt(j -> {})).build();
    }
    @Bean @Profile("!test")
    JwtDecoder jwtDecoder(@Value("${spring.security.oauth2.resourceserver.jwt.jwk-set-uri}") String jwks,
                          @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}") String issuer,
                          @Value("${nextorg.security.audience}") String audience) {
        var decoder=NimbusJwtDecoder.withJwkSetUri(jwks).build();decoder.setJwtValidator(validators(issuer,audience));return decoder;
    }
    static OAuth2TokenValidator<Jwt> validators(String issuer,String audience) {
        OAuth2TokenValidator<Jwt> required = jwt -> {
            if(jwt.getSubject()==null || jwt.getSubject().isBlank() || jwt.getSubject().length()>200 ||
                jwt.getExpiresAt()==null || !jwt.getAudience().contains(audience))
                return OAuth2TokenValidatorResult.failure(new OAuth2Error("invalid_token","Required identity or audience is missing",null));
            return OAuth2TokenValidatorResult.success();
        };
        return new DelegatingOAuth2TokenValidator<>(JwtValidators.createDefaultWithIssuer(issuer),required);
    }
    @Bean JsonFactoryBuilderCustomizer boundedJsonFactory() {
        return builder -> builder.streamReadConstraints(StreamReadConstraints.builder().maxStringLength(12000).maxNestingDepth(8).maxNumberLength(20).maxDocumentLength(65536).build());
    }
}
