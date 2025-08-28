package com.luv2code.books.Controller;

import com.luv2code.books.entity.Book;
import com.luv2code.books.exceptions.BooKNotFoundException;
import com.luv2code.books.request.Bookrequest;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final List<Book> books= new  ArrayList<>();
    public BookController(){
        intializelistofbooks();
    }
    private  void intializelistofbooks(){

        books.addAll(List.of(
                new Book(1,"Rando", "Author 1", "Science",5),
                new Book(2, "Echoes of Tomorrow", "Author 2", "Fiction", 4),
                new Book(3, "Code Unlocked", "Author 3", "Technology", 5),
                new Book(4, "Mindful Moments", "Author 4", "Self-Help", 3),
                new Book(5, "The Quantum Veil", "Author 5", "Physics", 5),
                new Book(6, "Culinary Trails", "Author 6", "Cooking", 4)


        ));
    }

    @GetMapping()
    public List<Book> FirstApi(@RequestParam(required = false) String category) {
        if(category == null){

            return  null;
        }
        List<Book> listofiltered= new  ArrayList<>();
        for(Book book:  books){

            if (book.getCategory().equalsIgnoreCase(category)){
                 listofiltered.add(book);
            }
        }
        return  listofiltered;
    }

    @GetMapping("/{id}")
    public Book getBooksbyID(@PathVariable @Min(value=1) long id) {

        return books.stream()
                .filter(book -> book.getId()==id)
                .findFirst()
                .orElseThrow(()->new BooKNotFoundException("Book Not found"));
    }

    @ResponseStatus(HttpStatus.CREATED)
 @PostMapping()
    public void createbook (@RequestBody Bookrequest bookrequest){
       long id=books.isEmpty()?1:books.get(books.size()-1).getId()+1;
        Book book= convertoBook(id,bookrequest);
       books.add(book);
    }
    @PutMapping()
    public  void updateBook(@PathVariable @Min(value=1) long id, @RequestBody  Bookrequest bookrequest){

        for(int i=0;i<books.size();i++){
             if(books.get(i).getId()==id){
                 Book update= convertoBook(id,bookrequest);
                 books.set(i,update);
                 return;
             }

        }


    }
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deletebook (@PathVariable @Min(value=1)long id){
      books.removeIf(book -> book.getId()==id );
    }

    private Book convertoBook(long id , Bookrequest bookrequest){

        return new  Book(
                 id,
                bookrequest.getTitle(),
                bookrequest.getAuthor(),
                bookrequest.getCategory(),
                bookrequest.getRating()

        );


    }
}
