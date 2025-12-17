package com.elu.booky.booky.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elu.booky.booky.dto.ApiResponse;
import com.elu.booky.booky.dto.BookRequestDto;
import com.elu.booky.booky.dto.BookResponseDto;
import com.elu.booky.booky.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

  private final BookService bookService;

  public BookController(BookService bookService) {
    this.bookService = bookService;
  }

  // GET /api/books - Fetch all books
  @GetMapping("")
  public ResponseEntity<ApiResponse<List<BookResponseDto>>> getAllBooks() {
    try {
      var books = bookService.getAllBooks();
      return ResponseEntity.ok(ApiResponse.success(books, "Books fetched successfully"));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.error("Failed to fetch books: " + e.getMessage()));
    }
  }

  // GET /api/books/{id} - Fetch a book by ID
  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<BookResponseDto>> getBookById(@PathVariable Long id) {
    try {
      return bookService.getBookById(id)
          .map(book -> ResponseEntity.ok(ApiResponse.success(book, "Book found")))
          .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
              .body(ApiResponse.error("Book not found with id: " + id)));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.error("Error fetching book: " + e.getMessage()));
    }
  }

  // POST /api/books - Add a new book
  @PostMapping("")
  public ResponseEntity<ApiResponse<BookResponseDto>> createBook(@RequestBody BookRequestDto bookRequestDto) {
    try {
      BookResponseDto createdBook = bookService.createBook(bookRequestDto);
      URI location = URI.create("/api/books/" + createdBook.getId());
      return ResponseEntity.created(location)
          .body(ApiResponse.success(createdBook, "Book created successfully"));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.error("Failed to create book: " + e.getMessage()));
    }
  }

  // PUT /api/books/{id} - Update an existing book
  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<BookResponseDto>> updateBook(
      @PathVariable Long id,
      @RequestBody BookRequestDto bookRequestDto) {
    try {
      return bookService.updateBook(id, bookRequestDto)
          .map(book -> ResponseEntity.ok(ApiResponse.success(book, "Book updated successfully")))
          .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
              .body(ApiResponse.error("Cannot update. Book not found with id: " + id)));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.error("Failed to update book: " + e.getMessage()));
    }
  }

  // DELETE /api/books/{id} - Delete a book
  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Void>> deleteBook(@PathVariable Long id) {
    try {
      if (bookService.deleteBook(id)) {
        return ResponseEntity.ok(ApiResponse.success(null, "Book deleted successfully"));
      }
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
          .body(ApiResponse.error("Cannot delete. Book not found with id: " + id));
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body(ApiResponse.error("Failed to delete book: " + e.getMessage()));
    }
  }
}
