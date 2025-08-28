package com.example.library.repository;

import com.example.library.model.User;
import com.example.library.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    List<User> findByRole(UserRole role);
    
    @Query("SELECT u FROM User u WHERE u.role = 'MEMBER' AND EXISTS (SELECT br FROM BorrowRecord br WHERE br.user = u AND br.returnDate IS NULL)")
    List<User> findMembersWithActiveBorrows();
    
    @Query("SELECT u FROM User u WHERE u.role = 'MEMBER' AND EXISTS (SELECT br FROM BorrowRecord br WHERE br.user = u AND br.returnDate IS NULL AND br.dueDate < CURRENT_TIMESTAMP)")
    List<User> findMembersWithOverdueBooks();
    
    @Query("SELECT COUNT(u) FROM User u WHERE u.role = :role")
    long countByRole(@Param("role") UserRole role);
}
