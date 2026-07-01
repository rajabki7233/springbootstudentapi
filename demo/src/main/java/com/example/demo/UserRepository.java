package com.example.demo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    // Find user by email (custom query)
    Optional<UserEntity> findByEmail(String email);

    // Find users by name (custom query)
    List<UserEntity> findByNameContainingIgnoreCase(String name);

    // Find users older than certain age
    List<UserEntity> findByAgeGreaterThan(int age);

    // Custom query using JPQL
    @Query("SELECT u FROM UserEntity u WHERE u.age >= :minAge AND u.age <= :maxAge")
    List<UserEntity> findByAgeBetween(@Param("minAge") int minAge, @Param("maxAge") int maxAge);

    // Check if user exists by email
    boolean existsByEmail(String email);
}