package com.elu.booky.booky.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.elu.booky.booky.dto.BookRequestDto;
import com.elu.booky.booky.dto.BookResponseDto;
import com.elu.booky.booky.model.Book;
import com.elu.booky.booky.repo.BookRepo;

@Service
public class BookService {

  private final BookRepo bookRepo;

  public BookService(BookRepo bookRepo) {
    this.bookRepo = bookRepo;
  }

  public List<BookResponseDto> getAllBooks() {
    List<Book> books = bookRepo.findAll();
    List<BookResponseDto> bookResponseDtos = new ArrayList<>();
    for (Book book : books) {
      bookResponseDtos.add(convertToResponseDto(book));
    }
    return bookResponseDtos;
  }

  public Optional<BookResponseDto> getBookById(Long id) {
    return bookRepo.findById(id)
        .map(this::convertToResponseDto);
  }

  public BookResponseDto createBook(BookRequestDto bookRequestDto) {
    Book book = new Book();
    book.setTitle(bookRequestDto.getTitle());
    book.setAuthor(bookRequestDto.getAuthor());
    book.setPublishedDate(bookRequestDto.getPublishedDate());

    Book savedBook = bookRepo.save(book);
    return convertToResponseDto(savedBook);
  }

  public Optional<BookResponseDto> updateBook(Long id, BookRequestDto bookRequestDto) {
    return bookRepo.findById(id)
        .map(existingBook -> {
          existingBook.setTitle(bookRequestDto.getTitle());
          existingBook.setAuthor(bookRequestDto.getAuthor());
          existingBook.setPublishedDate(bookRequestDto.getPublishedDate());
          Book updatedBook = bookRepo.save(existingBook);
          return convertToResponseDto(updatedBook);
        });
  }

  public boolean deleteBook(Long id) {
    if (bookRepo.existsById(id)) {
      bookRepo.deleteById(id);
      return true;
    }
    return false;
  }

  private BookResponseDto convertToResponseDto(Book book) {
    return BookResponseDto.builder()
        .id(book.getId())
        .title(book.getTitle())
        .author(book.getAuthor())
        .publishedDate(book.getPublishedDate())
        .build();
  }
}
