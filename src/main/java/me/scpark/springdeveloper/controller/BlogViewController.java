package me.scpark.springdeveloper.controller;

import lombok.RequiredArgsConstructor;
import me.scpark.springdeveloper.dao.Article;
import me.scpark.springdeveloper.dto.ArticleViewResponse;
import me.scpark.springdeveloper.dto.ArticleResponse;
import me.scpark.springdeveloper.service.BlogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RequiredArgsConstructor
@Controller
public class BlogViewController {


//    @Autowired 의존성을 주입
//    private BlogService blogService;

//    public BlogViewController(BlogService service){ 생성자로 가지고 오기
//        this.blogService = service;
//    }

    private final BlogService blogService;
//    RequiredArgsConstructor를 통해서 final 객체들에게 의존성 주입

    @GetMapping("/articles")
    public String getArticles(Model model){
        List<ArticleResponse> articles =
                blogService.findAll().stream().map(ArticleResponse::new).toList();

        model.addAttribute("articles", articles);
        return "articleList";
    }

    @GetMapping("/articles/{id}")
    public String getArticle(@PathVariable Long id, Model model){
        Article article = blogService.findById(id);
        model.addAttribute("article", new ArticleViewResponse(article));
        return "article";
    }

    @GetMapping("/new-article") // http://hocalhost:8080/new-article?id=1
    public String newArticle(@RequestParam(name = "id", required = false) Long id, Model model){
        if( id != null){ // 수정 폼 페이지 요청하는 경우
            Article article = blogService.findById(id);
            model.addAttribute("article", new ArticleViewResponse(article));
        }else{ // 등록 폼 페이지 요청하는 경우
            model.addAttribute("article", new ArticleViewResponse());
        }

        return "newArticle";
    }
}
