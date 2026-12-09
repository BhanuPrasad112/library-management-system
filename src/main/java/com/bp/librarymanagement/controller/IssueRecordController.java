package com.bp.librarymanagement.controller;


import com.bp.librarymanagement.entity.IssueRecord;
import com.bp.librarymanagement.service.IssueRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/issueRecords")
public class IssueRecordController {

    @Autowired
    private IssueRecordService issueRecordService;


    @PostMapping ("/id")
    public ResponseEntity<IssueRecord> issueTheBook(@PathVariable Long bookId) {
        return ResponseEntity.ok(issueRecordService.issueTheBook(bookId));
    }


    @PostMapping ("/returnBook/{issueRecordid}")
    public ResponseEntity<IssueRecord> returnTheBook(@PathVariable Long issueRecordId) {
        return ResponseEntity.ok(issueRecordService.returnTheBook(issueRecordId));
    }
}
