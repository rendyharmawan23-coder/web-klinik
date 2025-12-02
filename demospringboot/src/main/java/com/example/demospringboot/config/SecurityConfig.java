    package com.example.demospringboot.config;

    import org.springframework.context.annotation.Bean;
    import org.springframework.context.annotation.Configuration;
    import org.springframework.security.authentication.AuthenticationManager;
    import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
    import org.springframework.security.config.annotation.web.builders.HttpSecurity;
    import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
    import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
    import org.springframework.security.crypto.password.PasswordEncoder;
    import org.springframework.security.web.SecurityFilterChain;

    import com.example.demospringboot.service.CustomUserDetailsService;
    import org.springframework.context.annotation.Lazy;

    @Configuration
    @EnableWebSecurity
    public class SecurityConfig {

        private final CustomUserDetailsService userDetailsService;
        private final PasswordEncoder passwordEncoder;

        // Use @Lazy for one of the dependencies to break the circular reference
        public SecurityConfig(@Lazy CustomUserDetailsService userDetailsService, @Lazy PasswordEncoder passwordEncoder) {
            this.userDetailsService = userDetailsService;
            this.passwordEncoder = passwordEncoder;
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }

        @Bean
        public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
            return http.getSharedObject(AuthenticationManagerBuilder.class)
                    .userDetailsService(userDetailsService)
                    .passwordEncoder(passwordEncoder)
                    .and()
                    .build();
        }

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            http
                .csrf(csrf -> csrf.disable()) // Disable CSRF for simplicity in development (enable in production)
                .authorizeHttpRequests(authz -> authz
                    .requestMatchers("/login", "/register", "/logout", "/css/**", "/js/**", "/images/**").permitAll() // Allow access to login and register without authentication
                    .requestMatchers("/admin/**").permitAll() // Permit all access to /admin/*
                    .requestMatchers("/pasien/**").permitAll() // Permit all access to /pasien/*
                    .anyRequest().authenticated() // Protect other endpoints
                )
                .formLogin(form -> form
                    .loginPage("/login") // Specify your custom login page if needed
                    .loginProcessingUrl("/proses-login") // Ensure login form uses the correct URL
                    .defaultSuccessUrl("/dashboard", true) // Redirect to dashboard after successful login
                    .permitAll() // Allow everyone to access the login page
                )
                .logout(logout -> logout
                    .logoutSuccessUrl("/login") // Redirect to login page after logout
                    .permitAll() // Allow access to logout
                );

            return http.build();
        }
    }

