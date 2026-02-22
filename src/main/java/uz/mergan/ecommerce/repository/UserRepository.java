package uz.mergan.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.mergan.ecommerce.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findAllByEmail(String email);
}
