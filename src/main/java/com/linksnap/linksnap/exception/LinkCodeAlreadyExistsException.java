
package com.linksnap.linksnap.exception;

/**
 * Thrown when a requested custom short code is already in use.
 */
public class LinkCodeAlreadyExistsException extends RuntimeException {

    public LinkCodeAlreadyExistsException(String message) {
        super(message);
    }
}
