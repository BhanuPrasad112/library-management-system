package com.bp.librarymanagement.service;

import com.bp.librarymanagement.dto.BookDTO;
import com.bp.librarymanagement.entity.Book;
import com.bp.librarymanagement.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public Book addBook(BookDTO bookDTO) {
        Book book = new Book();

        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setQuantity(book.getQuantity());
        bookDTO.setIsbn(bookDTO.getIsbn());
        bookDTO.setIsAvailable(bookDTO.getIsAvailable());
        bookRepository.save(book);
        return book;
    }


    public Book getBook(Long id){
        return bookRepository.findById(id).orElseThrow(() -> new RuntimeException("book not found"));
    }



    public List<Book> getAllBooks(){

        return bookRepository.findAll();

    }

    public Book updateBook(BookDTO bookDTO,Long id) {

        Book oldBook = bookRepository.findById(id).orElseThrow(()-> new RuntimeException("book not found"));
        oldBook.setTitle(bookDTO.getTitle());
        oldBook.setAuthor(bookDTO.getAuthor());
        oldBook.setIsbn(bookDTO.getIsbn());
        oldBook.setQuantity(bookDTO.getQuantity());
        oldBook.setIsAvailable(bookDTO.getIsAvailable());

        return oldBook;

    }


    public void deleteBook(Long id){
        bookRepository.deleteById(id);
    }
}
