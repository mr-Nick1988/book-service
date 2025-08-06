package telran.java58.book.dao;

import java.util.List;
import java.util.stream.Stream;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import telran.java58.book.model.Book;

public interface BookRepository extends JpaRepository<Book, String> {

//    Stream<Book> findByAuthorsAuthorNameIgnoreCase(String authorName);
//
//    Stream<Book> findByPublisherPublisherNameIgnoreCase(String publisherName);
//
//    void deleteByAuthorsAuthorNameIgnoreCase(String authorName);


}
