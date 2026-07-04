package com.trindadesx.toylibrary.dtos.response;

import com.trindadesx.toylibrary.book.Book;

import java.util.UUID;

public record BookSummaryDTO(UUID id, String title) {
	public static BookSummaryDTO from(Book book) {
		return new BookSummaryDTO(book.getId(), book.getTitle());
	}
}
