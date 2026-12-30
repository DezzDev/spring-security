package tutorial.spring_security.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity 
public class SecurityConfig {

// configuramos el acceso a las rutas en el securityFilterChain
//  @Bean
//  public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
//
//		// Configuramos nuestro filtro
//		return httpSecurity
//			.csrf(csrf -> csrf.disable())
//			.httpBasic(Customizer.withDefaults())
//			.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//			.authorizeHttpRequests(http -> {
//				// Primero configuramos endpoints públicos
//				http.requestMatchers(HttpMethod.GET, "/auth/hello").permitAll();
//
//				// Luego configuramos endpoints privados
//				http.requestMatchers(HttpMethod.GET, "/auth/hello-secured").hasAuthority("CREATE");
//
//				// Finalmente Configuramos todos los otros endpoints NO ESPECIFICADOS
//				http.anyRequest().denyAll();
//			})
//			.build();
//  }

	// en este caso configuramos el acceso a las rutas mediante anotaciones
	// en el controller, gracias a que tenemos la anotación EnabledMethodSecurity
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

		// Configuramos nuestro filtro
		return httpSecurity
						.csrf(csrf -> csrf.disable())
						.httpBasic(Customizer.withDefaults())
						.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
						.build();
	}



	@Bean 
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
		return authenticationConfiguration.getAuthenticationManager();
	}

	// Componente encargado de autenticar a los usuarios, en este caso se utiliza un 
	// DaoAuthenticationProvider que valida los usuarios a través de un UserDetailsService y un PasswordEncoder.
	@Bean
	public AuthenticationProvider authenticationProvider(){
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService());
		provider.setPasswordEncoder(passwordEncoder());
		return provider;
	}

	@Bean 
	public PasswordEncoder passwordEncoder(){
		return NoOpPasswordEncoder.getInstance();
	}

	// Creamos los usuarios en memoria
//	@Bean
//	public UserDetailsService userDetailsService(){
//		// Spring Security valida los usuarios a traves de UserDetails, cada usuario
//		// que traería de la base de datos debe implementar esta interfaz. En este caso, se utiliza un usuario en memoria para fines de demostración.
//		List<UserDetails> userDetailsList = new ArrayList<>();
//		userDetailsList.add(User.withUsername("daniel")
//				.password("123456")
//				.roles("ADMIN")
//				.authorities("READ", "CREATE") // permisos que se le asignan al usuario
//				.build());
//
//		userDetailsList.add(User.withUsername("juan")
//				.password("123456")
//				.roles("USER")
//				.authorities("READ") // permisos que se le asignan al usuario
//				.build());
//
//		return new InMemoryUserDetailsManager(userDetailsList);
//	}



 
}
