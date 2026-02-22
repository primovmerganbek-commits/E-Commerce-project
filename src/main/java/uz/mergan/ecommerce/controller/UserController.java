package uz.mergan.ecommerce.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.mergan.ecommerce.entity.User;
import uz.mergan.ecommerce.response.ApiResponse;
import uz.mergan.ecommerce.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    @PostMapping("/register")
    public User register(@RequestBody User user) {

        return userService.register(user);
    }

    @GetMapping
    public List<User> getAll(){
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id){
        return userService.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        userService.delete(id);
        return "User deleted";
    }

    @PutMapping("/{id}")
    public ApiResponse update(@PathVariable Long id,
                              @RequestBody User user) {
        return userService.update(id, user);
    }
}
