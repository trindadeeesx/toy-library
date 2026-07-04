package com.trindadesx.toylibrary.dtos.response;

import com.trindadesx.toylibrary.author.Author;

import java.util.List;
import java.util.UUID;

public record AuthorResponseDTO(UUID id, String name, List<BookSummaryDTO> books) {
	public static AuthorResponseDTO from(Author author) {
		List<BookSummaryDTO> books = author.getPublishedBooks().stream()
			.map(BookSummaryDTO::from)
			.toList();
		
		return new AuthorResponseDTO(author.getId(), author.getName(), books);
	}
}
