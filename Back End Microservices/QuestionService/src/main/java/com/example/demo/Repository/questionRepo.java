package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.Models.question;

import java.util.List;


@Repository
public interface questionRepo extends JpaRepository<question, Integer> {

	List<question> findByCategory(String category);

	@Query(value = "SELECT q.id FROM question q WHERE q.category=?1 ORDER BY RAND()",nativeQuery = true)
	List<Integer> findRandomquestionsByCategory(String category);
}
