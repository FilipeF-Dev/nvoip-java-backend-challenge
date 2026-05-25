package RestAPI.com.br.TestNvoipJava.demo.database.repository;

import RestAPI.com.br.TestNvoipJava.demo.database.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserModel,Long> {

    Optional<UserModel> findByEmail(String email);

    boolean existsByEmail(String email);
}
