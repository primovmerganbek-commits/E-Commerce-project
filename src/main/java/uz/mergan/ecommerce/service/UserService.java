package uz.mergan.ecommerce.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.mergan.ecommerce.entity.Role;
import uz.mergan.ecommerce.entity.User;
import uz.mergan.ecommerce.repository.UserRepository;
import uz.mergan.ecommerce.response.ApiResponse;

import java.util.List;
import java.util.Optional;

@Service

@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User register(User user){
        User user1 = new User();
        user1.setFullName(user.getFullName());
        user1.setPassword(user.getPassword());
        user1.setEmail(user.getEmail());
        user1.setRole(Role.ROLE_USER);
        return userRepository.save(user1);
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getById(Long id) {
       return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public void delete(Long id) {
        if (!userRepository.existsById(id)){
            throw  new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }
    public ApiResponse update(Long id, User updatedUser) {
        Optional<User> byId = userRepository.findById(id);
        if (byId.isEmpty()){
            return new ApiResponse("User not fuond",false);
        }
        User user = byId.get();
        user.setFullName(updatedUser.getFullName());
        user.setPassword(updatedUser.getPassword());
        user.setEmail(updatedUser.getEmail());
        userRepository.save(user);
        return new ApiResponse("User saved",true);

    }
}
