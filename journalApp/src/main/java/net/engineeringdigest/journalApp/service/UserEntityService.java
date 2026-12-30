package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entities.UsersEntity;
import net.engineeringdigest.journalApp.repository.UserEntityRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserEntityService {

    @Autowired
    private UserEntityRepository userEntityRepository;

    public void createUser(UsersEntity usersEntity){
         userEntityRepository.save(usersEntity);
    }

    public List<UsersEntity> getAll(){
        return  userEntityRepository.findAll();
    }

    public Optional<UsersEntity> getById(ObjectId myId){
       return userEntityRepository.findById(myId);
    }

    public void removeUserById(ObjectId id){
        userEntityRepository.deleteById(id);
    }

    public UsersEntity findByUserName(String username){
        return userEntityRepository.findByUsername(username);
    }
}
