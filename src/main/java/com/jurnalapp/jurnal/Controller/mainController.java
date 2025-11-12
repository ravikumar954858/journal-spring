package com.jurnalapp.jurnal.Controller;

import com.jurnalapp.jurnal.Service.JurnalService;
import com.jurnalapp.jurnal.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/joural")
public class mainController {

    @Autowired
    private JurnalService jurnalService;

    @GetMapping
    private List<JournalEntry>GetAll(){
        return null;
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry) {
        myEntry.setDate(LocalDateTime.now());
        jurnalService.saveEntry(myEntry);
        return true;
    }
    @GetMapping("/id")
    public JournalEntry GetJournalEntryById(@PathVariable ObjectId myId){

        return jurnalService.findById(myId).orElse(null);
    }
@DeleteMapping
    public  boolean DeleteById(@PathVariable ObjectId myId){
        jurnalService.DeleteById(myId);
        return  true;

    }
    @PutMapping
    public JournalEntry UpdateEntry( @PathVariable ObjectId Id, @RequestBody JournalEntry myEntry) {
      JournalEntry Old = jurnalService.findById(Id).orElse(null);
       if(Old!=null){
           Old.setTitle(myEntry.getTitle()!=null && myEntry.getTitle().equals("")? myEntry.getTitle():Old.getTitle());
           Old.setContent(myEntry.getContent()!=null && myEntry.getContent().equals("")? myEntry.getContent():Old.getContent());
       }
      jurnalService.saveEntry(myEntry);
        return Old;
    }
}
