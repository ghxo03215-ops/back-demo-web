package com.ThirdProject.demo.repository;

import com.ThirdProject.demo.entity.Article;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface ArticleRepository extends CrudRepository<Article, Long>{
    @Override
    List<Article> findAll();
}
