
package com.linksnap.linksnap.exception;

/**
 * Custom exception thrown when a requested short link
 * cannot be found in the database.
 */
public class LinkNotFoundException extends RuntimeException {

    public LinkNotFoundException(String message) {
        super(message);
    }
}
