package com.elu.booky.booky.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elu.booky.booky.model.Book;

public interface BookRepo extends JpaRepository<Book, Long> {
}
