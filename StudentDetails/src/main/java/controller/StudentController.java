package controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import Model.Users;

@RestController
@RequestMapping("/students")
public class StudentController {

    List<Users> students = new ArrayList<>();

    // CREATE
    @PostMapping
    public String addUser(@RequestBody Users user) {
        students.add(user);
        return "Added successfully";
    }

    // READ ALL
    @GetMapping
    public List<Users> getAllUsers() {
        return students;
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Users getUserById(@PathVariable int id) {
        for (Users u : students) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateUser(@PathVariable int id,
                             @RequestBody Users user) {

        for (Users u : students) {
            if (u.getId() == id) {
                u.setName(user.getName());
                u.setCourse(user.getCourse());
                u.setDept(user.getDept());
                u.setCity(user.getCity());              
                u.setPhno(user.getPhno());
                return "Updated Successfully";
            }
        }
        return "User not found";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        for (Users u : students) {
            if (u.getId() == id) {
                students.remove(u);
                return "Deleted Successfully";
            }
        }
        return "User not found";
    }
}
