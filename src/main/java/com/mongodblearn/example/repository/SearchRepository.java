package com.mongodblearn.example.repository;

import java.util.List;

import com.mongodblearn.example.model.Post;

public interface SearchRepository {
	
	  List<Post> findByText(String text);


}
