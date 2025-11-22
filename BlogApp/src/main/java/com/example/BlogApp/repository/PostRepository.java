package com.example.BlogApp.repository;
import com.example.BlogApp.model.Post;

import org.springframework.data.jpa.repository.JpaRepository;
public interface PostRepository extends 
    JpaRepository<Post,Long> {

    }

