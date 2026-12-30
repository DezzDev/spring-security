package tutorial.spring_security.persistence.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tutorial.spring_security.persistence.entity.UserEntity;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<UserEntity, Long> {

    // query methods, crea la sentencia a partir del nombre del metodo
    Optional<UserEntity> findUserEntityByUsername(String username);

    // otra forma de hacerlo, es crear la sentencia con la anotacion query
//    @Query("SELECT u from UserEntity u WHERE u.username = ?")
//    Optional<UserEntity> findUser(String username);

}