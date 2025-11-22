package com.example.BlogApp.service;

import com.example.BlogApp.model.Post;
import com.example.BlogApp.repository.PostRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PostService {
    private PostRepository repo;
    public Post createPost(Post post){
        return repo.save(post);
    }

    public List<Post> getAllPost(){
        return repo.findAll();
    }

    public Post getPostById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Post updatePost(Long id, Post updatedPost){
        Post existing = getPostById(id);
        if(existing==null){
            return null;
        }
        existing.setTitle(updatedPost.getTitle());
        existing.setContent(updatedPost.getContent());
        existing.setAuthor(updatedPost.getAuthor());

        return repo.save(existing);

    }
    public void deletePost(Long id){
        repo.deleteById(id);
    }
}
