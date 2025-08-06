package telran.java58.book.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import telran.java58.book.model.Publisher;

import java.util.List;
import java.util.stream.Stream;

public interface PublisherRepository extends JpaRepository<Publisher, String> {


//    @Query("select p.publisherName from Book b join b.publisher p join b.authors a where a.authorName =?1" )
//    @Query("SELECT DISTINCT b.publisher.publisherName FROM Book b JOIN b.authors a WHERE a.authorName = :authorName")
//    List<String> findPublishersByAuthor(@Param("authorName") String authorName);

    Stream<Publisher> findByDistinctByBooksAuthorsAuthorNameIgnoreCase(String name);

}
