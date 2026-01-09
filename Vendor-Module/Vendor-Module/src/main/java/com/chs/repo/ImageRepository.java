package com.chs.repo;


import com.chs.model.ImageModule;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ImageRepository extends MongoRepository<ImageModule,String> {
}
