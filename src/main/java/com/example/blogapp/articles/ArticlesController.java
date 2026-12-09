package com.example.blogapp.articles;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/articles")
public class ArticlesController {
    @GetMapping("")
    String getArticles(){
        return "Articles";
    }


    @GetMapping("/{id}")
    String getArticlesById(@PathVariable("id") String id ){
        return "Get By id" ;

    }
}
