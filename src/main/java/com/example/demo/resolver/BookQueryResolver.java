package com.example.demo.resolver;

import graphql.kickstart.tools.GraphQLQueryResolver;
import com.example.demo.model.Book;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class BookQueryResolver implements GraphQLQueryResolver {

    private final List<Book> books = Arrays.asList(
            new Book("1", "Clean Code", "Robert C. Martin"),
            new Book("2", "Effective Java", "Joshua Bloch")
    );

    public Book bookById(String id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Book> allBooks() {
        return books;
    }
}
