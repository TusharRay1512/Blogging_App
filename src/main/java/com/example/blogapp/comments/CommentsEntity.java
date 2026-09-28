package com.example.blogapp.comments;

import com.example.blogapp.articles.ArticlesEntity;
import com.example.blogapp.user.UserEntity;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@ToString
@Builder
@Entity(name = "comments")
@RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor
public class CommentsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;


    @Nullable
    private String title;

    @NonNull
    private String body;

    @NonNull
    private Date CreateAt;

    @ManyToOne
    @JoinColumn(name="articleId",nullable = false)
    private ArticlesEntity article;

    @ManyToOne
    @JoinColumn(name="authorId",nullable = false)
    private UserEntity author;



}
