
package com.linksnap.linksnap.controller;

import com.linksnap.linksnap.entity.Link;
import com.linksnap.linksnap.exception.LinkCodeAlreadyExistsException;
import com.linksnap.linksnap.service.LinkService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests all HTTP endpoints exposed by LinkController.
 */
@WebMvcTest(LinkController.class)
class LinkControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private LinkService linkService;

    @Test
    void adminShouldReturnWelcomeMessage() throws Exception {

        mockMvc.perform(get("/admin"))
                .andExpect(status().isOk())
                .andExpect(content().string("Admin page"));
    }

    @Test
    void createLinkShouldReturnLinkResponse() throws Exception {

        Link link = new Link(
                "https://www.google.com",
                "abc12345"
        );

        when(linkService.createShortLink(
                "https://www.google.com",
                null
        )).thenReturn(link);

        mockMvc.perform(post("/api/links")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "url": "https://www.google.com"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.urlOriginal")
                        .value("https://www.google.com"))
                .andExpect(jsonPath("$.shortCode")
                        .value("abc12345"))
                .andExpect(jsonPath("$.clickCount")
                        .value(0));
    }

    @Test
    void createLinkShouldSupportCustomCode() throws Exception {

        Link link = new Link(
                "https://www.google.com",
                "google"
        );

        when(linkService.createShortLink(
                "https://www.google.com",
                "google"
        )).thenReturn(link);

        mockMvc.perform(post("/api/links")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "url": "https://www.google.com",
                                    "customCode": "google"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.shortCode").value("google"));
    }

    @Test
    void createLinkShouldRejectInvalidUrl() throws Exception {

        mockMvc.perform(post("/api/links")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "url": "not-a-valid-url"
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createLinkShouldRejectDuplicateCustomCode() throws Exception {

        when(linkService.createShortLink(
                "https://www.google.com",
                "google"
        )).thenThrow(
                new LinkCodeAlreadyExistsException(
                        "The short code 'google' is already taken."
                )
        );

        mockMvc.perform(post("/api/links")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "url": "https://www.google.com",
                                    "customCode": "google"
                                }
                                """))
                .andExpect(status().isConflict());
    }

    @Test
    void redirectShouldReturnRedirectResponse() throws Exception {

        Link link = new Link(
                "https://www.google.com",
                "abc12345"
        );

        when(linkService.getByShortCode("abc12345"))
                .thenReturn(link);

        mockMvc.perform(get("/abc12345"))
                .andExpect(status().isFound())
                .andExpect(header().string(
                        "Location",
                        "https://www.google.com"
                ));
    }

    @Test
    void getLinkStatsShouldReturnStatistics() throws Exception {

        Link link = new Link(
                "https://www.google.com",
                "abc12345"
        );

        when(linkService.getLinkStats("abc12345"))
                .thenReturn(link);

        mockMvc.perform(get("/api/links/abc12345/stats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.shortCode").value("abc12345"))
                .andExpect(jsonPath("$.clickCount").value(0));
    }

    @Test
    void deleteLinkShouldReturnNoContent() throws Exception {

        doNothing().when(linkService).deleteLink("abc12345");

        mockMvc.perform(delete("/api/links/abc12345"))
                .andExpect(status().isNoContent());

        verify(linkService).deleteLink("abc12345");
    }

    @Test
    void getAllLinksShouldReturnPaginatedResults() throws Exception {

        Link link = new Link(
                "https://www.google.com",
                "abc12345"
        );

        Page<Link> page = new PageImpl<>(
                List.of(link),
                PageRequest.of(0, 10),
                1
        );

        when(linkService.getAllLinks(any()))
                .thenReturn(page);

        mockMvc.perform(get("/api/links")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].shortCode")
                        .value("abc12345"))
                .andExpect(jsonPath("$.totalElements").value(1));
    }
}
