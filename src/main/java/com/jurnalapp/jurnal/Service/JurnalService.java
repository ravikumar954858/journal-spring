package com.jurnalapp.jurnal.Service;

import com.jurnalapp.jurnal.Repository.JurnalRepository;
import com.jurnalapp.jurnal.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;


@Component
public class JurnalService {

    @Autowired
    private JurnalRepository jurnalRepository;

    public void saveEntry(JournalEntry journalEntry){
        jurnalRepository.save(journalEntry);
    }
public Optional<JournalEntry> findById(ObjectId id){
        return jurnalRepository.findById(id);
}

 public  void DeleteById(ObjectId id){
        jurnalRepository.deleteById(id);

 }
}
