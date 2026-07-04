package com.trindadesx.toylibrary.author;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface AuthorRepository extends JpaRepository<Author, UUID> {
	@Query("SELECT DISTINCT a FROM Author a JOIN FETCH a.publishedBooks")
	List<Author> findAllWithBooks();
	
}
