
package com.linksnap.linksnap.dto;

import java.time.LocalDateTime;

/**
 * Represents analytics information for a shortened URL.
 */
public class LinkStatsResponse {

    private String urlOriginal;
    private String shortCode;
    private int clickCount;
    private LocalDateTime createdAt;

    public LinkStatsResponse(
            String urlOriginal,
            String shortCode,
            int clickCount,
            LocalDateTime createdAt
    ) {
        this.urlOriginal = urlOriginal;
        this.shortCode = shortCode;
        this.clickCount = clickCount;
        this.createdAt = createdAt;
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
