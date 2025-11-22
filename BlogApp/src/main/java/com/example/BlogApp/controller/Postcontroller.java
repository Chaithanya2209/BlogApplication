package com.example.BlogApp.controller;

import com.example.BlogApp.model.Post;
import com.example.BlogApp.service.PostService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class Postcontroller {

    @Autowired
    private PostService service;

    @PostMapping
    public Post create(@RequestBody Post post){
        return service.createPost(post);
    }

    @GetMapping("/{id}")
    public Post getOne(@PathVariable Long id){
        return service.getPostById(id);
    }

    @PutMapping("/{id}")
    public Post update(@PathVariable Long id, @RequestBody Post post){
        return service.updatePost(id,post);
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        service.deletePost(id);
        return "deleted successfully";
    }
}
