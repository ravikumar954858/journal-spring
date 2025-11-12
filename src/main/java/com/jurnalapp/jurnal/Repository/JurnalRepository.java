package com.jurnalapp.jurnal.Repository;

import com.jurnalapp.jurnal.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JurnalRepository extends MongoRepository<JournalEntry, ObjectId> {
}
