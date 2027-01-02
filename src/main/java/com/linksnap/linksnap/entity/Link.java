
package com.linksnap.linksnap.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Represents a shortened URL stored in the database.
 */
@Entity
public class Link {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Column(name = "URL_ORIGINAL", nullable = false)
    private String urlOriginal;

    @Column(name = "URL_SHORT", nullable = false, unique = true)
    private String shortCode;

    @Column(name = "CLICK_COUNT", nullable = false)
    private int clickCount;

    @Column(name = "CREATED_AT", nullable = false)
    private LocalDateTime createdAt;

    /**
     * Required by JPA.
     */
    public Link() {
        this.clickCount = 0;
    }

    /**
     * Creates a new shortened link.
     *
     * @param urlOriginal original URL
     * @param shortCode generated short code
     */
    public Link(String urlOriginal, String shortCode) {
        this.urlOriginal = urlOriginal;
        this.shortCode = shortCode;
        this.clickCount = 0;
    }

    /**
     * Sets the creation timestamp before database insertion.
     */
    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    /**
     * Increases the click count by one.
     */
    public void incrementClickCount() {
        this.clickCount++;
    }

    public Integer getId() {
        return id;
    }

    public String getUrlOriginal() {
        return urlOriginal;
    }

    public String getShortCode() {
        return shortCode;
    }

    public int getClickCount() {
        return clickCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
