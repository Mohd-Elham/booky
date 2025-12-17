package com.elu.booky.booky.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class BookResponseDto {

  protected Long id;

  protected String title;

  protected String author;

  protected LocalDate publishedDate;

}
