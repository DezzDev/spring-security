package tutorial.spring_security.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/auth")
@PreAuthorize("denyAll()") // por defecto niega el acceso a todas las rutas a menos que se indique
public class TestAuthController {

  @GetMapping("/hello")
  @PreAuthorize("permitAll()") // indicamos que todos tienen acceso a esta ruta
  public String getHello() {
    return "Hello world";
  }

  @GetMapping("/hello-secured")
  @PreAuthorize("hasAuthority('READ')")
  public String getHelloSecured() {
    return "Hello world secured";
  }

  @GetMapping("/hello-secured2")
  @PreAuthorize("hasAuthority('CREATE')")
  public String helloSecured2() {
    return "Hello World Secured2";
  }

  ;
}
	

