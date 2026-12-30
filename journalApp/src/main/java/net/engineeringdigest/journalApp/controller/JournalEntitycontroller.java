package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entities.JournalEntity;
import net.engineeringdigest.journalApp.service.JournalEntityService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.sql.Struct;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntitycontroller {

    @Autowired
    private JournalEntityService journalEntityService;

    @GetMapping("{userName}")
    public ResponseEntity<?> getAllJournalEntitesOfUserByUserName(@PathVariable String userName){
        List<JournalEntity> all = journalEntityService.getAllJournalEntitesByUsername(userName);
        if(all != null && !all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/id/{myid}")
    public ResponseEntity<JournalEntity> getJournalEntityById(@PathVariable ObjectId myid){
        Optional<JournalEntity> journalEntity =  journalEntityService.getById(myid);
        if(journalEntity.isPresent()){
            return  new ResponseEntity<>(journalEntity.get(), HttpStatus.OK);
        }
        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("{username}")
    public ResponseEntity<JournalEntity> creatnewJournalEntity(@RequestBody JournalEntity entites ,@PathVariable String username){
        try {
            journalEntityService.createJournalEntitesByUser(entites , username);
            return new ResponseEntity<>(entites, HttpStatus.CREATED );
        }catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/id/{userName}/{myid}")
    public boolean removeJournalEntityById(@PathVariable ObjectId myid, @PathVariable String userName){
         journalEntityService.deletById(myid,userName);
        return true;
    }

//    @PutMapping("/id/{myid}")
//    public String updateJournalEntity(@PathVariable ObjectId myid ,@RequestBody  JournalEntity myNewEntry){
//        Optional<JournalEntity> old = journalEntityService.getById(myid);
//        if(old.isPresent()){
//            old.get().setContent(myNewEntry.getContent() != null && !myNewEntry.getContent().equals("") ?myNewEntry.getContent() : old.get().getContent());
//            old.get().setTitle(myNewEntry.getTitle() != null && !myNewEntry.getTitle().equals("") ?myNewEntry.getTitle(): old.get().getTitle());
//        }
//        journalEntityService.createJournal(old.orElse(null));
//        return "updated";
//    }

}
