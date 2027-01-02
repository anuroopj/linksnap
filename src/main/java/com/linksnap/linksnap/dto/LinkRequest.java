
package com.linksnap.linksnap.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * DTO for receiving URL creation requests.
 */
public class LinkRequest {

    @NotBlank(message = "URL cannot be empty")
    @Pattern(
            regexp = "^https?://.+",
            message = "URL must start with http:// or https://"
    )
    private String url;

    @Pattern(
            regexp = "^$|^[a-zA-Z0-9]{3,20}$",
            message = "Custom code must contain 3-20 letters or numbers"
    )
    private String customCode;

    public LinkRequest() {
    }

    public LinkRequest(String url, String customCode) {
        this.url = url;
        this.customCode = customCode;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getCustomCode() {
        return customCode;
    }

    public void setCustomCode(String customCode) {
        this.customCode = customCode;
    }
}
