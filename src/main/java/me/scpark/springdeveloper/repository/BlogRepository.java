package me.scpark.springdeveloper.repository;

import me.scpark.springdeveloper.dao.Article;
import org.springframework.data.jpa.repository.JpaRepository; // JpaRepository 내부에 Optional이 숨어있습니

public interface BlogRepository extends JpaRepository<Article, Long> {

}
