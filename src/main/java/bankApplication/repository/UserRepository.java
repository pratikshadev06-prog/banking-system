package bankApplication.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import bankApplication.model.User;

public interface UserRepository extends JpaRepository<User,Long>{
	
	Optional<User>findByAccountno(int accno);

}
