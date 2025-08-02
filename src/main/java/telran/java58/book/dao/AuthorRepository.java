package telran.java58.book.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import telran.java58.book.dto.AuthorDto;
import telran.java58.book.dto.BookDto;
import telran.java58.book.model.Author;

import java.util.stream.Stream;

public interface AuthorRepository extends JpaRepository<Author, String> {



}
