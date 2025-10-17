package com.example.Librarymanagement.Service;

import com.example.Librarymanagement.Entity.Book;
import com.example.Librarymanagement.Entity.IssueRecords;
import com.example.Librarymanagement.Entity.User;
import com.example.Librarymanagement.Repository.BookRepository;
import com.example.Librarymanagement.Repository.IssueRecordRepository;
import com.example.Librarymanagement.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class IssueRecordService {
    @Autowired
    private IssueRecordRepository issueRecordRepository;
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private UserRepository userRepository;

    public IssueRecords issueTheBook(Long bookId) {
        Book book=bookRepository.findById(bookId).orElseThrow(()->new RuntimeException("Book not found"));
        if(book.getQuantity()<=0 || !book.getIsAvailable()){
            throw new RuntimeException("Book is not available ");
        }
        String username= SecurityContextHolder.getContext().getAuthentication().getName();
        User user =userRepository.findByUsername(username).orElseThrow(()->new RuntimeException("User not found"));

        //by passing the user id we geting all
        IssueRecords issueRecords=new IssueRecords();
        issueRecords.setIssueDate(LocalDate.now());
        issueRecords.setDueDate(LocalDate.now().plusDays(14));
        issueRecords.setIsReturned(false);
        issueRecords.setUser(user);
        issueRecords.setBook(book);

        book.setQuantity(book.getQuantity()-1);
        if(book.getQuantity()==0){
            book.setIsAvailable(false);
        }
        bookRepository.save(book);
        return issueRecordRepository.save(issueRecords);

    }

    public IssueRecords returnTheBook(Long issueRecordId) {
       IssueRecords issueRecords =issueRecordRepository.findById(issueRecordId).orElseThrow(()->new RuntimeException("Record not found"));

       if(issueRecords.getIsReturned()){
           throw new RuntimeException("Book is already return ");
       }

       Book book =issueRecords.getBook();
       book.setQuantity(book.getQuantity()+1);
       book.setIsAvailable(true);
       bookRepository.save(book);

       issueRecords.setReturnDate(LocalDate.now());
       issueRecords.setIsReturned(true);
       return issueRecordRepository.save(issueRecords);
    }
}
