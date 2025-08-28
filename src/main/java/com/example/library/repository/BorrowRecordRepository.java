package com.example.library.repository;

import com.example.library.model.Book;
import com.example.library.model.BorrowRecord;
import com.example.library.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {

    List<BorrowRecord> findByUser(User user);
    
    List<BorrowRecord> findByBook(Book book);
    
    @Query("SELECT br FROM BorrowRecord br JOIN FETCH br.book JOIN FETCH br.user WHERE br.user = :user AND br.returnDate IS NULL")
    List<BorrowRecord> findByUserAndReturnDateIsNull(@Param("user") User user);
    
    List<BorrowRecord> findByBookAndReturnDateIsNull(Book book);
    
    @Query("SELECT br FROM BorrowRecord br WHERE br.returnDate IS NULL AND br.dueDate < :currentTime")
    List<BorrowRecord> findOverdueRecords(@Param("currentTime") LocalDateTime currentTime);
    
    @Query("SELECT br FROM BorrowRecord br WHERE br.user = :user AND br.returnDate IS NULL")
    List<BorrowRecord> findActiveBorrowsByUser(@Param("user") User user);
    
    @Query("SELECT br FROM BorrowRecord br WHERE br.book = :book AND br.returnDate IS NULL")
    List<BorrowRecord> findActiveBorrowsByBook(@Param("book") Book book);
    
    @Query("SELECT COUNT(br) FROM BorrowRecord br WHERE br.user = :user AND br.returnDate IS NULL")
    long countActiveBorrowsByUser(@Param("user") User user);
    
    @Query("SELECT br FROM BorrowRecord br WHERE br.borrowDate BETWEEN :startDate AND :endDate")
    List<BorrowRecord> findBorrowsInDateRange(@Param("startDate") LocalDateTime startDate, 
                                             @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT br FROM BorrowRecord br JOIN FETCH br.book JOIN FETCH br.user WHERE br.id = :id")
    Optional<BorrowRecord> findByIdWithBookAndUser(@Param("id") Long id);
}
