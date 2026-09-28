package com.example.blogapp.articles.Dtos;

import lombok.NonNull;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NonNull;
import lombok.Setter;

@Data
@Setter(AccessLevel.NONE)
public class UpdateArticleRequest {

    @NonNull
    private String title;
    @NonNull
    private String body;
    @NonNull
    private  String subtitle;

}
