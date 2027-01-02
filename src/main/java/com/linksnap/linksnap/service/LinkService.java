
package com.linksnap.linksnap.service;

import com.linksnap.linksnap.entity.Link;
import com.linksnap.linksnap.exception.LinkCodeAlreadyExistsException;
import com.linksnap.linksnap.exception.LinkNotFoundException;
import com.linksnap.linksnap.repository.LinkRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Handles the business logic for LinkSnap.
 *
 * Responsibilities:
 * 1. Create shortened URLs.
 * 2. Generate unique short codes.
 * 3. Support custom short codes.
 * 4. Retrieve links and track clicks.
 * 5. Retrieve link statistics.
 * 6. Delete shortened links.
 * 7. Retrieve links using pagination.
 */
@Service
public class LinkService {

    private final LinkRepository linkRepository;

    public LinkService(LinkRepository linkRepository) {
        this.linkRepository = linkRepository;
    }

    /**
     * Creates a shortened URL using a custom or generated code.
     *
     * @param originalLink original URL
     * @param customCode optional custom short code
     * @return saved Link entity
     */
    public Link createShortLink(String originalLink, String customCode) {

        String shortCode;

        if (customCode != null && !customCode.isBlank()) {

            if (linkRepository.existsByShortCode(customCode)) {
                throw new LinkCodeAlreadyExistsException(
                        "The short code '" + customCode + "' is already taken."
                );
            }

            shortCode = customCode;

        } else {

            do {
                shortCode = UUID.randomUUID()
                        .toString()
                        .replace("-", "")
                        .substring(0, 8);

            } while (linkRepository.existsByShortCode(shortCode));
        }

        Link link = new Link(originalLink, shortCode);

        return linkRepository.save(link);
    }

    /**
     * Retrieves a link and increments its click count.
     *
     * @param shortCode short code to find
     * @return matching Link entity
     */
    @Transactional
    public Link getByShortCode(String shortCode) {

        Link link = findLink(shortCode);

        link.incrementClickCount();

        return link;
    }

    /**
     * Retrieves link statistics without incrementing clicks.
     *
     * @param shortCode short code to find
     * @return matching Link entity
     */
    @Transactional(readOnly = true)
    public Link getLinkStats(String shortCode) {
        return findLink(shortCode);
    }

    /**
     * Deletes a shortened URL.
     *
     * @param shortCode short code of the link to delete
     */
    @Transactional
    public void deleteLink(String shortCode) {

        Link link = findLink(shortCode);

        linkRepository.delete(link);
    }

    /**
     * Retrieves all links using pagination.
     *
     * @param pageable pagination settings
     * @return a page of Link entities
     */
    @Transactional(readOnly = true)
    public Page<Link> getAllLinks(Pageable pageable) {

        return linkRepository.findAll(pageable);
    }

    /**
     * Finds a link using its short code.
     *
     * @param shortCode short code to find
     * @return matching Link entity
     * @throws LinkNotFoundException if the link does not exist
     */
    private Link findLink(String shortCode) {

        return linkRepository.findByShortCode(shortCode)
                .orElseThrow(() ->
                        new LinkNotFoundException(
                                "Short link not found: " + shortCode
                        ));
    }
}
