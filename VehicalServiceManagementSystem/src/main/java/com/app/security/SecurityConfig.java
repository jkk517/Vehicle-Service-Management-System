package com.app.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final CustomUserDetailsService customUserDetailsService;

    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter,
            JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint,
            CustomUserDetailsService customUserDetailsService) {

        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;
        this.customUserDetailsService = customUserDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(customUserDetailsService);

        provider.setPasswordEncoder(passwordEncoder());

        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config)
            throws Exception {

        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http

            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                    session.sessionCreationPolicy(
                            SessionCreationPolicy.STATELESS))

            .exceptionHandling(exception ->
                    exception.authenticationEntryPoint(
                            jwtAuthenticationEntryPoint))

            .authenticationProvider(authenticationProvider())
            .authorizeHttpRequests(auth -> auth
            	    .requestMatchers("/api/auth/**").permitAll()
            	    
            	   /* .requestMatchers("/api/mechanics/**").hasRole("ADMIN")
            	    .requestMatchers("/api/customers/**").hasAnyRole("ADMIN", "CUSTOMER")
            	    .requestMatchers("/api/bookings/**").hasRole("CUSTOMER")
            	    .requestMatchers("/api/service-records/**").hasAnyRole("ADMIN", "MECHANIC")
            	    .requestMatchers("/api/vehicles/**").hasAnyRole("ADMIN", "CUSTOMER")
            	    //.requestMatchers(HttpMethod.POST, "/api/customers").hasAuthority("ADMIN")
            	    .requestMatchers("/api/invoices/**").hasRole("ADMIN")*/
            	    

            	   /* .requestMatchers(HttpMethod.GET, "/api/customers")
            	    .hasRole("ADMIN")
            	    
            	    .requestMatchers(HttpMethod.GET,"/api/customers/me")
            	    .hasRole("CUSTOMER")
            	    
            	    .requestMatchers(HttpMethod.PUT, "/api/customers/me")
            	    .hasRole("CUSTOMER")
            	    
            	    .requestMatchers(HttpMethod.POST, "/api/customers/**")
            	    .hasRole("ADMIN")
            	    
            	    .requestMatchers(HttpMethod.PUT, "/api/customers/me")
            	    .hasRole("CUSTOMER")

            	    
            	    .requestMatchers(HttpMethod.GET, "/api/customers/*")
            	    .hasAnyRole("ADMIN", "CUSTOMER")
            	    
            	    .requestMatchers(HttpMethod.PUT, "/api/customers/*")
            	    .hasAnyRole("ADMIN", "CUSTOMER")

            	    .requestMatchers(HttpMethod.DELETE, "/api/customers/*")
            	    .hasRole("ADMIN")
        
            	    .requestMatchers("/api/customers/me/**").hasRole("CUSTOMER")
            	    .requestMatchers(HttpMethod.GET, "/api/customers/*")
            	    .hasRole("ADMIN")
            	    .anyRequest().authenticated()
            	    */
            	    
            	    
            	    	    

            	    	    
            	    	    
            	    	    

            	    	    // ADMIN - Full CRUD
            	    	    .requestMatchers(HttpMethod.POST, "/api/customers").hasRole("ADMIN")
            	    	    .requestMatchers(HttpMethod.GET, "/api/customers").hasRole("ADMIN")
            	    	    .requestMatchers(HttpMethod.DELETE, "/api/customers/*").hasRole("ADMIN")

            	    	    // CUSTOMER - Own Profile
            	    	    .requestMatchers(HttpMethod.GET, "/api/customers/me").hasRole("CUSTOMER")
            	    	    .requestMatchers(HttpMethod.PUT, "/api/customers/me").hasRole("CUSTOMER")

            	    	    
            	    	    // VEHICLE MODULE
            	    	    

            	    	    // ADMIN
            	    	    .requestMatchers(HttpMethod.GET, "/api/vehicles").hasRole("ADMIN")
            	    	    .requestMatchers(HttpMethod.DELETE, "/api/vehicles/*").hasRole("ADMIN")

            	    	    // CUSTOMER
            	    	    .requestMatchers(HttpMethod.POST, "/api/vehicles").hasRole("CUSTOMER")
            	    	    .requestMatchers(HttpMethod.GET, "/api/vehicles/me").hasRole("CUSTOMER")
            	    	    .requestMatchers(HttpMethod.GET, "/api/vehicles/me/*").hasRole("CUSTOMER")
            	    	    .requestMatchers(HttpMethod.PUT, "/api/vehicles/me/*").hasRole("CUSTOMER")

            	    	   
            	    	    // MECHANIC MODULE
            	    	    

            	    	    // ADMIN CRUD
            	    	    .requestMatchers(HttpMethod.POST, "/api/mechanics").hasRole("ADMIN")
            	    	    .requestMatchers(HttpMethod.GET, "/api/mechanics").hasRole("ADMIN")
            	    	    .requestMatchers(HttpMethod.DELETE, "/api/mechanics/*").hasRole("ADMIN")

            	    	    // MECHANIC Own Profile
            	    	    .requestMatchers(HttpMethod.GET, "/api/mechanics/me").hasRole("MECHANIC")
            	    	    .requestMatchers(HttpMethod.PUT, "/api/mechanics/me").hasRole("MECHANIC")

            	    	    
            	    	    // BOOKING MODULE
            	    	    

            	    	    // CUSTOMER
            	    	    .requestMatchers(HttpMethod.POST, "/api/bookings").hasRole("CUSTOMER")
            	    	    .requestMatchers(HttpMethod.GET, "/api/bookings/me").hasRole("CUSTOMER")
            	    	    .requestMatchers(HttpMethod.DELETE, "/api/bookings/me/*").hasRole("CUSTOMER")

            	    	    // ADMIN
            	    	    .requestMatchers(HttpMethod.GET, "/api/bookings").hasRole("ADMIN")
            	    	    .requestMatchers(HttpMethod.PUT, "/api/bookings/*").hasRole("ADMIN")
            	    	    .requestMatchers(HttpMethod.DELETE, "/api/bookings/*").hasRole("ADMIN")

            	    	    // MECHANIC
            	    	    .requestMatchers(HttpMethod.PUT, "/api/bookings/status/*").hasRole("MECHANIC")

            	    	    
            	    	    // SERVICE RECORD MODULE
            	    	    

            	    	    // ADMIN
            	    	    .requestMatchers(HttpMethod.POST, "/api/service-records").hasRole("ADMIN")
            	    	    .requestMatchers(HttpMethod.PUT, "/api/service-records/*").hasRole("ADMIN")
            	    	    .requestMatchers(HttpMethod.DELETE, "/api/service-records/*").hasRole("ADMIN")

            	    	    // MECHANIC
            	    	    .requestMatchers(HttpMethod.POST, "/api/service-records/me").hasRole("MECHANIC")
            	    	    .requestMatchers(HttpMethod.PUT, "/api/service-records/me/*").hasRole("MECHANIC")

            	    	    // Everyone can View
            	    	    .requestMatchers(HttpMethod.GET, "/api/service-records/**")
            	    	    .hasAnyRole("ADMIN", "CUSTOMER", "MECHANIC")

            	    	    
            	    	    // INVOICE MODULE
            	    	   

            	    	    // ADMIN CRUD
            	    	    .requestMatchers(HttpMethod.POST, "/api/invoices").hasRole("ADMIN")
            	    	    .requestMatchers(HttpMethod.GET, "/api/invoices").hasRole("ADMIN")
            	    	    .requestMatchers(HttpMethod.PUT, "/api/invoices/*").hasRole("ADMIN")
            	    	    .requestMatchers(HttpMethod.DELETE, "/api/invoices/*").hasRole("ADMIN")

            	    	    // CUSTOMER View Own Invoice
            	    	    .requestMatchers(HttpMethod.GET, "/api/invoices/me").hasRole("CUSTOMER")
            	    	    .requestMatchers(HttpMethod.GET, "/api/invoices/me/*").hasRole("CUSTOMER")

            	    	    
            	    	    // DEFAULT
            	    	    

            	    	    .anyRequest().authenticated()
            	    	)
            	
            		
            		
            .addFilterBefore(
                    jwtAuthenticationFilter,
                    UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
/*
package com.app.config;

import org.springframework.context.annotation.*;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain security(HttpSecurity http)
            throws Exception {

        http

        .csrf(csrf->csrf.disable())

        .authorizeHttpRequests(auth->auth

                .requestMatchers("/auth/**")
                .permitAll()

                .anyRequest()
                .authenticated())

        .httpBasic(Customizer.withDefaults());

        return http.build();

    }
    
    @Bean 
	public PasswordEncoder getPasswordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	

}
*/