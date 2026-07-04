package com.trindadesx.toylibrary.author;

import com.trindadesx.toylibrary.book.BookRepository;
import com.trindadesx.toylibrary.dtos.response.AuthorResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {
	private final AuthorRepository authorRepository;
	
	@GetMapping()
	public ResponseEntity<List<AuthorResponseDTO>> listAll() {
		List<AuthorResponseDTO> authors = authorRepository.findAllWithBooks().stream()
			.map(AuthorResponseDTO::from)
			.toList();
		
		return ResponseEntity.ok(authors);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Optional<Author>> listById(@PathVariable UUID id) {
		return ResponseEntity.ok(this.authorRepository.findById(id));
	}
}
