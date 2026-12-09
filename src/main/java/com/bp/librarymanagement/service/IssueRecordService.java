package com.bp.librarymanagement.service;



import com.bp.librarymanagement.entity.Book;
import com.bp.librarymanagement.entity.IssueRecord;
import com.bp.librarymanagement.entity.User;
import com.bp.librarymanagement.repository.BookRepository;
import com.bp.librarymanagement.repository.IssueRecordRespository;
import com.bp.librarymanagement.repository.UserRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class IssueRecordService {

    @Autowired
    private IssueRecordRespository issueRecordRespository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRespository userRespository;

    public IssueRecord issueTheBook(Long bookId){

        Book book = bookRepository.findById(bookId).orElseThrow(()->new RuntimeException("book not found"));

        if(book.getQuantity() <= 0 && !book.getIsAvailable()) {
            throw  new RuntimeException("book not available");
        }

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRespository.findByUsername(username).orElseThrow(()-> new RuntimeException("user not found"));

        IssueRecord issueRecord = new IssueRecord();

        issueRecord.setIssueDate(LocalDate.now());
        issueRecord.setDueDate(LocalDate.now().plusDays(14));
        issueRecord.setIsReturned(false);
        issueRecord.setUser(user);
        issueRecord.setBook(book);

        return issueRecord;

    }


    public IssueRecord returnTheBook(Long issueRecordId){

        IssueRecord issueRecord = issueRecordRespository.findById(issueRecordId).orElseThrow(()-> new RuntimeException("no issue record found"));

        if(issueRecord.getIsReturned()) {
            throw new RuntimeException("book already returned");
        }

        Book book = issueRecord.getBook();

        book.setQuantity(book.getQuantity() + 1);
        book.setIsAvailable(true);
        bookRepository.save(book);

        issueRecord.setIsReturned(true);
        issueRecord.setReturnDate(LocalDate.now());
        issueRecordRespository.save(issueRecord);

        return issueRecord;

    }
}
