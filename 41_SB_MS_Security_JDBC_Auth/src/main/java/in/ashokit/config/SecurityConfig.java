package in.ashokit.config;

import javax.sql.DataSource;

 
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
		
	 @Bean
	    public JdbcUserDetailsManager userDetailsService(DataSource dataSource) {

	        JdbcUserDetailsManager manager = new JdbcUserDetailsManager(dataSource);

	        manager.setUsersByUsernameQuery(
	            "select username, password, enabled from users where username=?"
	        );

	        manager.setAuthoritiesByUsernameQuery(
	            "select username, authority from authorities where username=?"
	        );

	        return manager;
	    }

	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }

	    @Bean
	    public DaoAuthenticationProvider authenticationProvider(
	            JdbcUserDetailsManager userDetailsService,
	            PasswordEncoder passwordEncoder) {

	        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
	        provider.setUserDetailsService(userDetailsService);
	        provider.setPasswordEncoder(passwordEncoder);
	        return provider;
	    }
	    
	    @Bean
	    public AuthenticationManager authenticationManager(
	            HttpSecurity http,
	            DaoAuthenticationProvider authenticationProvider) throws Exception {

	        return http.getSharedObject(AuthenticationManagerBuilder.class)
	                   .authenticationProvider(authenticationProvider)
	                   .build();
	    }
	
	@Bean
	public SecurityFilterChain securityFilter(HttpSecurity http) throws Exception{
		
		http.authorizeHttpRequests((request) -> request
				.requestMatchers("/admin").hasRole("ADMIN")
				.requestMatchers("/user").hasAnyRole("ADMIN","USER")
				.requestMatchers("/").permitAll()
				.anyRequest().authenticated()
				).formLogin(form -> form.permitAll())
	            .logout(logout -> logout.permitAll());
		
		return http.build();
	}

}
