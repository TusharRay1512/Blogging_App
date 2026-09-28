package com.example.blogapp.articles;

import com.example.blogapp.articles.Dtos.CreateArticlesRequest;
import com.example.blogapp.comments.CommentsRepository;
import com.example.blogapp.user.UserRepository;
import com.example.blogapp.user.UsersService;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AticlesService {

    private final ArticlesRepository articlessRepository;
    private final UserRepository userRepository;

    public AticlesService(ArticlesRepository articlessRepository ,UserRepository userRepository) {
        this.articlessRepository = articlessRepository;
        this.userRepository = userRepository;
    }


    public Iterable<ArticlesEntity> getArticles(){
        return articlessRepository.findAll();
    }

    public ArticlesEntity getArticleBySlug(String slug){
        var article = articlessRepository.findBySlug(slug);
        if(article == null){
        throw new ArticlesNotFoundException(slug);
        }
        return article;
    }

public ArticlesEntity createArticle(CreateArticlesRequest dto ,Long authorId){
        var author = userRepository.findById(authorId).orElseThrow(() -> new UsersService.UserNotFoundException(authorId));

return articlessRepository.save(ArticlesEntity.builder().title(dto.getTitle()).slug(dto.getTitle().toLowerCase(Locale.ROOT).replaceAll("//s","-")).body(dto.getBody()).author(author).subtitle(dto.getSubtitle()).build());
    }

    public ArticlesEntity updateEntity(Long articleId, CreateArticlesRequest dto){

    var article = articlessRepository.findById(articleId).orElseThrow(() -> new ArticlesNotFoundException(articleId));

        if(dto.getTitle() != null){
            article.setTitle(dto.getTitle());
        }
        if(dto.getBody() != null){
            article.setTitle(dto.getBody());
        }
        if(dto.getSubtitle() != null){
            article.setTitle(dto.getSubtitle());
        }

        return articlessRepository.save(article);

    }



    static class ArticlesNotFoundException extends IllegalArgumentException {
        public ArticlesNotFoundException(String slug){
            super("Articles "+ slug + " not found");
        }
        public ArticlesNotFoundException(Long id){
            super("Articles id "+ id + " not found");
        }
    }
}
