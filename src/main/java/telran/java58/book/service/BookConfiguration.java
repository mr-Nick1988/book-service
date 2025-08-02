package telran.java58.book.service;

import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration.AccessLevel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import telran.java58.book.dto.BookDto;
import telran.java58.book.model.Book;
import telran.java58.book.model.Publisher;

@Configuration
public class BookConfiguration {
    ModelMapper modelMapper = new ModelMapper();

    @Bean
    public ModelMapper getModelMapper() {
        modelMapper.getConfiguration()
                .setFieldMatchingEnabled(true)
                .setFieldAccessLevel(AccessLevel.PRIVATE);
        return modelMapper;
    }
}
