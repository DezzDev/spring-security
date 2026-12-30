package tutorial.spring_security.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "user")
public class UserEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(unique = true)
  private String username;
  private String password;

  // Estos atributos los necesitaría spring security
  @Column(name = "is_enabled")
  private boolean isEnabled;
  @Column(name = "account_no_expired")
  private boolean accountNoExpired;
  @Column(name = "account_no_locked")
  private boolean accountNoLocked;
  @Column(name = "credentials_no_Expired")
  private boolean credentialsNoExpired;

  // hacemos la relación con role entity
  // user y role tienen una relación M:N Unidireccional desde user hacia rol
  @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  // declaramos el nombre de la tabla de asociación y los campos que tendra
  @JoinTable(name="user_role", joinColumns = @JoinColumn(name = "user_id"), inverseJoinColumns = @JoinColumn(name = "role_id"))
  private Set<RoleEntity> roleList = new HashSet<>();
}
