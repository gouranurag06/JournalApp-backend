package net.engineeringdigest.journalApp.service;

import lombok.Data;
import net.engineeringdigest.journalApp.entities.JournalEntity;
import net.engineeringdigest.journalApp.entities.UsersEntity;
import net.engineeringdigest.journalApp.repository.JournalEntityRepository;
import org.bson.types.ObjectId;

import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Data
public class JournalEntityService {


    private final JournalEntityRepository journalEntityRepository;
    private final UserEntityService userEntityService;



    public void createJournalEntitesByUser(JournalEntity journalEntity,String username){
        UsersEntity user = userEntityService.findByUserName(username);
        journalEntity.setDate(LocalDateTime.now());
         JournalEntity saved =  journalEntityRepository.save(journalEntity);
         user.getJournalEntities().add(saved);
        userEntityService.createUser(user);
    }

    public List<JournalEntity> getAllJournalEntitesByUsername(String userName){
        UsersEntity user = userEntityService.findByUserName(userName);
        List<JournalEntity> all = user.getJournalEntities();
        return all;
    }

    public Optional<JournalEntity> getById(ObjectId id){
      return  journalEntityRepository.findById(id);
    }

    public void deletById(ObjectId id, String userName){
        UsersEntity user = userEntityService.findByUserName(userName);
        user.getJournalEntities().removeIf(x->x.getId().equals(id));
        userEntityService.createUser(user);// not create a user exiting user me se journalenties remve karke usee update kr rahe hai abhi createUser me hi kam chala rahe hai tho ye mt smjhna ki new user ban raha hai 
         journalEntityRepository.deleteById(id);
    }

    public void update(JournalEntity newEntity){
        journalEntityRepository.save(newEntity);
    }
}
