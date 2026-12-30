package in.tajdar.ims.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.tajdar.ims.entity.User;

public interface UserRepo extends JpaRepository<User, Long>{
	Optional<User>findByUsername(String username);

}
