
package com.fundoo.notes.repository;

import com.fundoo.notes.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/*
 * Interface Name : UserRepository
 * Description    : Provides database operations for User entities.
 * Author         : Utakarsh Jain
 * Date           : 04/12/2026
 */

public interface UserRepository extends JpaRepository<User, Long> {

    // Finds a user by email address.
    Optional<User> findByEmail(String email);

}
