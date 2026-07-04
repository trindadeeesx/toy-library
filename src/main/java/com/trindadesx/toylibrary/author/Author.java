package com.trindadesx.toylibrary.author;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.trindadesx.toylibrary.book.Book;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "authors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Author {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	public UUID id;
	
	@Column(nullable = false)
	public String name;
	
	@Column(nullable = false)
	@OneToMany(mappedBy = "author")
	public List<Book> publishedBooks;
}
