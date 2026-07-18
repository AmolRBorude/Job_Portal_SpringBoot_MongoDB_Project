package com.mongodblearn.example.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.mongodblearn.example.model.Post;

public interface PostRepository extends MongoRepository<Post,String>
{

}