package tutorial.spring_security;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tutorial.spring_security.persistence.entity.PermissionEntity;
import tutorial.spring_security.persistence.entity.RoleEntity;
import tutorial.spring_security.persistence.entity.RoleEnum;
import tutorial.spring_security.persistence.entity.UserEntity;
import tutorial.spring_security.persistence.repository.UserRepository;

import java.util.List;
import java.util.Set;

@SpringBootApplication
public class SpringSecurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityApplication.class, args);
	}

	// este método se ejecuta cuando se lavanta la app
	@Bean
	CommandLineRunner init(UserRepository userRepository){
		// create permissions
		return args -> {
			PermissionEntity createPermission = new PermissionEntity("CREATE");
			PermissionEntity readPermission = new PermissionEntity("READ");
			PermissionEntity updatePermission = new PermissionEntity("UPDATE");
			PermissionEntity deletePermission = new PermissionEntity("DELETE");
			PermissionEntity refactorPermission = new PermissionEntity("REFACTOR");

			// create roles
			RoleEntity roleAdmin = new RoleEntity(
					RoleEnum.ADMIN,
					Set.of(createPermission, readPermission, updatePermission, deletePermission)
			);

			RoleEntity roleUser = new RoleEntity(
					RoleEnum.USER,
					Set.of(createPermission, readPermission)
			);

			RoleEntity roleInvited = new RoleEntity(
					RoleEnum.INVITED,
					Set.of(readPermission)
			);

			RoleEntity roleDeveloper = new RoleEntity(
					RoleEnum.DEVELOPER,
					Set.of(createPermission, readPermission, updatePermission, deletePermission, refactorPermission)
			);

			// create users
			UserEntity userDaniel = UserEntity.builder()
					.username("daniel")
					.password("123456")
					.isEnabled(true)
					.accountNoExpired(true)
					.accountNoLocked(true)
					.credentialsNoExpired(true)
					.roleList(Set.of(roleAdmin))
					.build();

			UserEntity userAlejandro = UserEntity.builder()
					.username("alejandro")
					.password("123456")
					.isEnabled(true)
					.accountNoExpired(true)
					.accountNoLocked(true)
					.credentialsNoExpired(true)
					.roleList(Set.of(roleUser))
					.build();

			UserEntity userAndrea = UserEntity.builder()
					.username("andrea")
					.password("123456")
					.isEnabled(true)
					.accountNoExpired(true)
					.accountNoLocked(true)
					.credentialsNoExpired(true)
					.roleList(Set.of(roleInvited))
					.build();

			UserEntity userClaudia = UserEntity.builder()
					.username("claudia")
					.password("123456")
					.isEnabled(true)
					.accountNoExpired(true)
					.accountNoLocked(true)
					.credentialsNoExpired(true)
					.roleList(Set.of(roleDeveloper))
					.build();

			userRepository.saveAll(
					List.of(userDaniel, userAlejandro, userAndrea, userClaudia)
			);
		};
	}
}
