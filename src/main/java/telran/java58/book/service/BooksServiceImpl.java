package telran.java58.book.service;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import telran.java58.book.dao.AuthorRepository;
import telran.java58.book.dao.BookRepository;
import telran.java58.book.dao.PublisherRepository;
import telran.java58.book.dto.AuthorDto;
import telran.java58.book.dto.BookDto;
import telran.java58.book.dto.exceptions.EntityExistsException;
import telran.java58.book.dto.exceptions.NotFoundException;
import telran.java58.book.model.Author;
import telran.java58.book.model.Book;
import telran.java58.book.model.Publisher;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class BooksServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final PublisherRepository publisherRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public void addBook(BookDto bookDto) {
        if (bookRepository.existsById(bookDto.getIsbn())) {
            throw new EntityExistsException();
        }
        //Publisher
        Publisher publisher = publisherRepository.findById(bookDto.getPublisher())
                .orElseGet(() -> publisherRepository.save(new Publisher(bookDto.getPublisher())));
        //Authors
        Set<Author> authors = bookDto.getAuthors().stream()
                .map(a -> authorRepository.findById(a.getAuthorName())
                        .orElseGet(() -> authorRepository.save(new Author(a.getAuthorName(), a.getBirthDate()))))
                .collect(Collectors.toSet());
        Book book = new Book(bookDto.getIsbn(), bookDto.getTitle(), publisher, authors);
        bookRepository.save(book);
    }

    @Override
    @Transactional
    public BookDto deleteBook(String isbn) {
        Book book = bookRepository.findById(isbn).orElseThrow(NotFoundException::new);
        bookRepository.delete(book);
        return modelMapper.map(book, BookDto.class);
    }

    @Override
    @Transactional
    public BookDto updateBookTitle(String isbn, String title) {
        Book book = bookRepository.findById(isbn).orElseThrow(NotFoundException::new);
        book.setTitle(title);
        return modelMapper.map(book, BookDto.class);
    }

    @Override
    public BookDto getBook(String isbn) {
        Book book = bookRepository.findById(isbn).orElseThrow(NotFoundException::new);
        return modelMapper.map(book, BookDto.class);

    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<BookDto> findBooksByAuthor(String authorName) {
        try (Stream<Book> stream = bookRepository.findByAuthorsAuthorName(authorName)) {
            return stream.map(b -> modelMapper.map(b, BookDto.class))
                    .collect(Collectors.toList());
        }

    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<BookDto> findBooksPublisher(String publisherName) {
        try (Stream<Book> stream = bookRepository.findByPublisherPublisherName(publisherName)) {
            return stream.map(b -> modelMapper.map(b, BookDto.class))
                    .collect(Collectors.toList());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<AuthorDto> findBookAuthors(String isbn) {
        Book book = bookRepository.findById(isbn).orElseThrow(NotFoundException::new);
        return book.getAuthors().stream()
                .map(a -> modelMapper.map(a, AuthorDto.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<String> findPublishersByAuthor(String authorName) {
        try (Stream<Book> stream = bookRepository.findByAuthorsAuthorName(authorName)) {
            return stream
                    .map(b -> b.getPublisher().getPublisherName())
                    .distinct()
                    .collect(Collectors.toList());
        }
    }

    @Override
    @Transactional
    public AuthorDto removeAuthor(String authorName) {
        Author author = authorRepository.findById(authorName).orElseThrow(NotFoundException::new);
        List<Book> books = bookRepository.findByAuthorsAuthorName(authorName).toList();
        books.forEach(b->{
            if (b.getAuthors().size() == 1) {
                bookRepository.delete(b);
            } else {
                b.getAuthors().remove(author);
            }
        });
        authorRepository.delete(author);
        return modelMapper.map(author, AuthorDto.class);
    }
}
