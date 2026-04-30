package com.example.demo;

// Import JPA annotations
import jakarta.persistence.*;

// Marks this class as a JPA Entity (table in DB)
@Entity

// Specifies table name in database
@Table(name = "students")
public class Student {

    // Primary Key
    @Id

    // Auto-increment ID (handled by database)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Column: name (cannot be null)
    @Column(nullable = false)
    private String name;

    // Column: email (cannot be null + must be unique)
    @Column(nullable = false, unique = true)
    private String email;

    // Column: course (cannot be null)
    @Column(nullable = false)
    private String course;

    // Column: phone (optional field)
    private String phone;

    // Default Constructor (required by JPA)
    public Student() {
    }

    // Getter for id
    public Long getId() {
        return id;
    }

    // Setter for id
    public void setId(Long id) {
        this.id = id;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for email
    public String getEmail() {
        return email;
    }

    // Setter for email
    public void setEmail(String email) {
        this.email = email;
    }

    // Getter for course
    public String getCourse() {
        return course;
    }

    // Setter for course
    public void setCourse(String course) {
        this.course = course;
    }

    // Getter for phone
    public String getPhone() {
        return phone;
    }

    // Setter for phone
    public void setPhone(String phone) {
        this.phone = phone;
    }
}