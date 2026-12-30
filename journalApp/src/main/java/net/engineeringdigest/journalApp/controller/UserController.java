package net.engineeringdigest.journalApp.controller;


import lombok.RequiredArgsConstructor;
import net.engineeringdigest.journalApp.entities.UsersEntity;
import net.engineeringdigest.journalApp.service.UserEntityService;
import org.bson.types.ObjectId;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserEntityService userEntityService;

    @GetMapping
    public List<UsersEntity> getAll(){
        return userEntityService.getAll();
    }

    @GetMapping("/id/{myId}")
    public Optional<UsersEntity> getById(@PathVariable ObjectId myId){
        return userEntityService.getById(myId);
    }

    @PostMapping
    public void created(@RequestBody UsersEntity usersEntity){
        userEntityService.createUser(usersEntity);
    }

    @DeleteMapping("/id/{myId}")
    public void deleteById(@PathVariable ObjectId myId){
        userEntityService.removeUserById(myId);
    }

    @PutMapping("/Username/{username}")
    public UsersEntity updateUser(@PathVariable String username, @RequestBody UsersEntity newUsersEntity){
        UsersEntity user = userEntityService.findByUserName(username);
        if(user != null){
            user.setUsername(newUsersEntity.getUsername());
            user.setPassword(newUsersEntity.getPassword());
            userEntityService.createUser(user);
        }
        return user;
    }




}
