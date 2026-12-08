package com.example.library;

import io.micronaut.serde.annotation.Serdeable;
import io.micronaut.data.annotation.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;

@Serdeable
@MappedEntity("books")
public class Book {

    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Book title cannot be empty")
    private String title;

    private String isbn;

    @Min(value = 1, message = "Publication year must be greater than 0")
    private Integer publicationYear;

    @MappedProperty("author_id")
    private Long authorId;

    @MappedProperty("category_id")
    private Long categoryId;

    public Book() {
    }

    public Book(String title, String isbn, Integer publicationYear,
                Long authorId, Long categoryId) {
        this.title = title;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.authorId = authorId;
        this.categoryId = categoryId;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getIsbn() {
        return isbn;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}