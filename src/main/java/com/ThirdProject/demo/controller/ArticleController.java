package com.ThirdProject.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.ThirdProject.demo.dto.ArticleForm;
import com.ThirdProject.demo.entity.Article;
import com.ThirdProject.demo.repository.ArticleRepository;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    private final ArticleRepository articleRepository;

    // read all
    @GetMapping
    public List<Article> getArticles(){
        return articleRepository.findAll();
    }

    // read one
    @GetMapping("/{id}")
    public Article getArticle(@PathVariable Long id) {
        return articleRepository.findById(id).orElse(null);
    }

    // insert
    @PostMapping
    public Article createArticle(@RequestBody ArticleForm articleForm){
        Article article = articleForm.toEntity();

        Article saved = articleRepository.save(article);

        return saved;
    }

    //patch
    @PatchMapping("/{id}")
    public ResponseEntity<Article> updateArticle(@PathVariable Long id, @RequestBody ArticleForm articleForm){

        // 요청 데이터 검증
        if(!id.equals(articleForm.getId())){
            log.warn("ID 불일치 pathId={}, bodyId={}",
                id, articleForm.getId()
            );
            return ResponseEntity.badRequest().build();
        }

        Article target = articleRepository.findById(id).orElse(null);

        // 대상 없음
        if (target == null) {
            log.warn("존재하지 않는 게시글 수정 요청 id={}",id);
            return ResponseEntity.notFound().build();
        }

        // 수정
        target.patch(articleForm.toEntity());
        Article updated = articleRepository.save(target);
        return ResponseEntity.ok(updated);
    }

    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Article> deleteArticle(@PathVariable Long id) {
        Article target = articleRepository.findById(id).orElse(null);

        if(target == null){
            log.warn("id = {}에 존재하는 게시글이 없습니다.",id);
            return ResponseEntity.notFound().build();
        }

        articleRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
    
}
