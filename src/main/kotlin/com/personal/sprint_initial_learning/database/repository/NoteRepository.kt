package com.personal.sprint_initial_learning.database.repository

import com.personal.sprint_initial_learning.database.model.Note
import org.bson.types.ObjectId
import org.springframework.data.mongodb.repository.MongoRepository

interface NoteRepository : MongoRepository<Note, ObjectId>{
    fun findByOwnerId(ownerId: ObjectId): List<Note>

}