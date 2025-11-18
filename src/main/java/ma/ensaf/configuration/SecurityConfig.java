package ma.ensaf.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import ma.ensaf.service.CustomUserDetailsService;

@Configuration
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;
    
    public SecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }
    
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    DaoAuthenticationProvider authProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
    
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authenticationProvider(authProvider())
            .authorizeHttpRequests(auth -> auth
                // Public
                .requestMatchers("/login", "/webjars/**", "/css/**", "/js/**").permitAll()
                
                // ADMIN - Tout accès
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/produits/delete/**").hasRole("ADMIN") // Seul ADMIN peut supprimer
                
                // PHARMACIEN - Consultation + Modification
                .requestMatchers("/produits/add", "/produits/save", "/produits/edit/**")
                    .hasAnyRole("ADMIN", "PHARMACIEN")
                
                // CAISSIER - Ventes uniquement
                .requestMatchers("/ventes/**").hasAnyRole("CAISSIER", "ADMIN", "PHARMACIEN")
                
                // CLIENT + CAISSIER - Consultation seule
                .requestMatchers("/produits/**").hasAnyRole("CLIENT", "CAISSIER", "PHARMACIEN", "ADMIN")
                
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/home", true)
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                .logoutSuccessUrl("/login?logout=true")
                .permitAll()
            )
            .exceptionHandling(ex -> ex
                .accessDeniedPage("/access-denied")
            )
            .csrf(csrf -> csrf.disable());
        
        return http.build();
    }
}