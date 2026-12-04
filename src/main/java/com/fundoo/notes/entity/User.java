
package com.fundoo.notes.entity;

import jakarta.persistence.*;

/*
 * Class Name  : User
 * Description : Represents an application user account persisted in the database.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private boolean emailVerified = false;

    // Default constructor required by JPA
    public User() {
    }

    // Parameterized constructor
    public User(String firstName, String email, String password) {
        this.firstName = firstName;
        this.email = email;
        this.password = password;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    // Handles set id.
    public void setId(Long id) {
        this.id = id;
    }

    // Handles get first name.
    public String getFirstName() {
        return firstName;
    }

    // Handles set first name.
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Handles get email.
    public String getEmail() {
        return email;
    }

    // Handles set email.
    public void setEmail(String email) {
        this.email = email;
    }

    // Handles get password.
    public String getPassword() {
        return password;
    }

    // Handles set password.
    public void setPassword(String password) {
        this.password = password;
    }

    // Handles is email verified.
    public boolean isEmailVerified() {
        return emailVerified;
    }

    // Handles set email verified.
    public void setEmailVerified(boolean emailVerified) {
        this.emailVerified = emailVerified;
    }
}

