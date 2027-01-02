
package com.linksnap.linksnap.service;

import com.linksnap.linksnap.entity.Link;
import com.linksnap.linksnap.exception.LinkCodeAlreadyExistsException;
import com.linksnap.linksnap.exception.LinkNotFoundException;
import com.linksnap.linksnap.repository.LinkRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for LinkService.
 */
@ExtendWith(MockitoExtension.class)
class LinkServiceTest {

    @Mock
    private LinkRepository linkRepository;

    @InjectMocks
    private LinkService linkService;

    private Link testLink;

    @BeforeEach
    void setUp() {
        testLink = new Link(
                "https://www.google.com",
                "abc12345"
        );
    }

    @Test
    void createShortLinkShouldSaveLink() {

        when(linkRepository.existsByShortCode(anyString()))
                .thenReturn(false);

        when(linkRepository.save(any(Link.class)))
                .thenReturn(testLink);

        Link result = linkService.createShortLink(
                "https://www.google.com",
                null
        );

        assertNotNull(result);
        assertEquals("https://www.google.com", result.getUrlOriginal());

        verify(linkRepository).save(any(Link.class));
    }

    @Test
    void createShortLinkShouldUseCustomCode() {

        when(linkRepository.existsByShortCode("google"))
                .thenReturn(false);

        when(linkRepository.save(any(Link.class)))
                .thenReturn(testLink);

        Link result = linkService.createShortLink(
                "https://www.google.com",
                "google"
        );

        assertNotNull(result);

        verify(linkRepository).existsByShortCode("google");
        verify(linkRepository).save(any(Link.class));
    }

    @Test
    void createShortLinkShouldRejectDuplicateCustomCode() {

        when(linkRepository.existsByShortCode("google"))
                .thenReturn(true);

        assertThrows(
                LinkCodeAlreadyExistsException.class,
                () -> linkService.createShortLink(
                        "https://www.google.com",
                        "google"
                )
        );

        verify(linkRepository, never()).save(any(Link.class));
    }

    @Test
    void createShortLinkShouldRetryWhenGeneratedCodeExists() {

        when(linkRepository.existsByShortCode(anyString()))
                .thenReturn(true, false);

        when(linkRepository.save(any(Link.class)))
                .thenReturn(testLink);

        Link result = linkService.createShortLink(
                "https://www.google.com",
                null
        );

        assertNotNull(result);

        verify(linkRepository, times(2))
                .existsByShortCode(anyString());

        verify(linkRepository).save(any(Link.class));
    }

    @Test
    void getByShortCodeShouldIncrementClickCount() {

        when(linkRepository.findByShortCode("abc12345"))
                .thenReturn(Optional.of(testLink));

        Link result = linkService.getByShortCode("abc12345");

        assertEquals(1, result.getClickCount());
    }

    @Test
    void getLinkStatsShouldNotIncrementClickCount() {

        when(linkRepository.findByShortCode("abc12345"))
                .thenReturn(Optional.of(testLink));

        Link result = linkService.getLinkStats("abc12345");

        assertEquals(0, result.getClickCount());
    }

    @Test
    void getByShortCodeShouldThrowExceptionWhenNotFound() {

        when(linkRepository.findByShortCode("unknown"))
                .thenReturn(Optional.empty());

        assertThrows(
                LinkNotFoundException.class,
                () -> linkService.getByShortCode("unknown")
        );
    }
}
