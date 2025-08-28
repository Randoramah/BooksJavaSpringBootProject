package com.luv2code.books.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class Bookrequest {
    @Size(min=1, max = 30 , message = "Category should between 1 and 30 characters")
    private String title;
    @Size(min=1, max = 30 , message = "Category should between 1 and 30 characters")
    private String author;

    @Size(min=1, max = 30 , message = "Category should between 1 and 30 characters")
    private String  category;

    @Min(value =1, message = "Rating should be above 1")
    @Max(value=1, message = "Ratings should be less than 5")
    private int rating;

    public Bookrequest(String title, String author, String category, int rating) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}
