package com.ecommerce.userservice.controller;
import com.ecommerce.userservice.entity.User;
import com.ecommerce.userservice.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {
  private final UserRepository repository;
  public UserController(UserRepository repository){this.repository=repository;}
  @PostMapping public User create(@Valid @RequestBody User user){
    if(repository.existsByEmail(user.getEmail())) throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already registered");
    return repository.save(user);
  }
  @GetMapping public List<User> all(){return repository.findAll();}
  @GetMapping("/{id}") public User get(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));}
  @PutMapping("/{id}") public User update(@PathVariable Long id,@Valid @RequestBody User details){
    User existing=repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
    if(repository.existsByEmailAndIdNot(details.getEmail(),id)) throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already registered");
    existing.setName(details.getName()); existing.setEmail(details.getEmail());
    if(details.getPassword()!=null && !details.getPassword().isBlank()) existing.setPassword(details.getPassword());
    return repository.save(existing);
  }
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){if(!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"); repository.deleteById(id);}
}