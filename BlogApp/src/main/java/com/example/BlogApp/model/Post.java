package com.example.BlogApp.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity//tells spring this class is DB table
public class Post {
    
    @Id//tells spring that this field is primary key
    @GeneratedValue(strategy=GenerationType.IDENTITY)//auto-generated id
    private long id;
    private String title;

    @Column(columnDefinition="TEXT")
    private String content;

    private String author;
}
