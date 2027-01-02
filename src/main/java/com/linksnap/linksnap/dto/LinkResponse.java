
package com.linksnap.linksnap.dto;

import java.time.LocalDateTime;

/**
 * DTO returned to API clients after creating a shortened URL.
 *
 * Keeps the API response separate from the database entity.
 */
public class LinkResponse {

    private Integer id;
    private String urlOriginal;
    private String shortCode;
    private int clickCount;
    private LocalDateTime createdAt;

    public LinkResponse() {
    }

    public LinkResponse(
            Integer id,
            String urlOriginal,
            String shortCode,
            int clickCount,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.urlOriginal = urlOriginal;
        this.shortCode = shortCode;
        this.clickCount = clickCount;
        this.createdAt = createdAt;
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
