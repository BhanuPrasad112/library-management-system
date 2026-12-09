package com.bp.librarymanagement.repository;

import com.bp.librarymanagement.entity.IssueRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueRecordRespository extends JpaRepository<IssueRecord,Long> {
}
