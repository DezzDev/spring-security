package tutorial.spring_security.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "role")
public class RoleEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "role_name")
  @Enumerated(EnumType.STRING)
  private RoleEnum roleEnum;

  // hacemos la relacion con permission
  // role y permission tienen una relación M:N Unidireccional desde role hacia permission
  @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  // declaramos el nombre de la tabla de asociación y los campos que tendra
  @JoinTable(name = "role_permission", joinColumns = @JoinColumn(name="role_id"), inverseJoinColumns = @JoinColumn(name= "permission_id"))
  private Set<PermissionEntity> permissionList = new HashSet<>();

  public RoleEntity(RoleEnum roleEnum, Set<PermissionEntity> permissionList) {
    this.roleEnum = roleEnum;
    this.permissionList = permissionList;
  }
}
