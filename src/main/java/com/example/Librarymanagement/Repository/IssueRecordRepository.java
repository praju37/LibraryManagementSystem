package com.example.Librarymanagement.Repository;

import com.example.Librarymanagement.Entity.IssueRecords;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueRecordRepository extends JpaRepository<IssueRecords, Long> {

}
