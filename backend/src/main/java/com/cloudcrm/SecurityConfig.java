package com.cloudcrm;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;
@Configuration class SecurityConfig {
 @Bean UserDetailsService users(){var encoder=new BCryptPasswordEncoder(); return new InMemoryUserDetailsManager(User.withUsername("alpha-admin").password(encoder.encode("AlphaDemo123!")).roles("ADMIN").build(),User.withUsername("alpha-viewer").password(encoder.encode("ViewerDemo123!")).roles("VIEWER").build(),User.withUsername("beta-admin").password(encoder.encode("BetaDemo123!")).roles("ADMIN").build());}
 @Bean SecurityFilterChain filter(HttpSecurity http)throws Exception{return http.csrf(c->c.disable()).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).authorizeHttpRequests(a->a.requestMatchers(org.springframework.http.HttpMethod.GET,"/api/**").authenticated().requestMatchers("/api/**").hasRole("ADMIN").anyRequest().denyAll()).httpBasic(withDefaults()).build();}
 @Bean org.springframework.security.crypto.password.PasswordEncoder encoder(){return new BCryptPasswordEncoder();}
}
