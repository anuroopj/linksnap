
package com.linksnap.linksnap.controller;

import com.linksnap.linksnap.dto.LinkRequest;
import com.linksnap.linksnap.dto.LinkResponse;
import com.linksnap.linksnap.dto.LinkStatsResponse;
import com.linksnap.linksnap.entity.Link;
import com.linksnap.linksnap.mapper.LinkMapper;
import com.linksnap.linksnap.service.LinkService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Handles HTTP requests for LinkSnap.
 */
@RestController
public class LinkController {

    private final LinkService linkService;

    public LinkController(LinkService linkService) {
        this.linkService = linkService;
    }

    /**
     * Basic admin endpoint.
     */
    @GetMapping("/admin")
    public String welcome() {
        return "Admin page";
    }

    /**
     * Creates a shortened URL.
     */
    @PostMapping("/api/links")
    public LinkResponse createLink(
            @Valid @RequestBody LinkRequest request) {

        Link link = linkService.createShortLink(
                request.getUrl(),
                request.getCustomCode()
        );

        return LinkMapper.toResponse(link);
    }

    /**
     * Redirects to the original URL and tracks clicks.
     */
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(
            @PathVariable String shortCode) {

        Link link = linkService.getByShortCode(shortCode);

        return ResponseEntity.status(302)
                .header(HttpHeaders.LOCATION, link.getUrlOriginal())
                .build();
    }

    /**
     * Retrieves statistics for a shortened URL.
     */
    @GetMapping("/api/links/{shortCode}/stats")
    public LinkStatsResponse getLinkStats(
            @PathVariable String shortCode) {

        Link link = linkService.getLinkStats(shortCode);

        return LinkMapper.toStatsResponse(link);
    }

    /**
     * Deletes a shortened URL.
     */
    @DeleteMapping("/api/links/{shortCode}")
    public ResponseEntity<Void> deleteLink(
            @PathVariable String shortCode) {

        linkService.deleteLink(shortCode);

        return ResponseEntity.noContent().build();
    }

    /**
     * Retrieves all shortened URLs using pagination.
     *
     * Example:
     * GET /api/links?page=0&size=10
     */
    @GetMapping("/api/links")
    public Page<LinkResponse> getAllLinks(Pageable pageable) {

        return linkService.getAllLinks(pageable)
                .map(LinkMapper::toResponse);
    }
}
