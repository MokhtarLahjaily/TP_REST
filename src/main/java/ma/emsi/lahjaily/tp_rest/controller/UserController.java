package ma.emsi.lahjaily.tp_rest.controller;

import ma.emsi.lahjaily.tp_rest.model.User;
import ma.emsi.lahjaily.tp_rest.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getUsers();
    }
    @GetMapping("/user/{p}")
    public User getUser(@PathVariable("p") int id) {
        User user = userService.getUser(id);
        if (user != null){
            return user;
        } else {
            return null;
        }
    }
    @PostMapping("/add")
    public String addUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    @PutMapping("/update/{p}")
    public String updateUser(@RequestBody User user, @PathVariable("p") int id) {
        return userService.updateUser(user, id);
    }
    @DeleteMapping("/delete/{p}")
    public void deleteUser(@PathVariable("p") int id) {
        userService.delete(id);
    }
}
