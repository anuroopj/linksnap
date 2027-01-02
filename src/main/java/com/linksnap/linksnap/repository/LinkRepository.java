
package com.linksnap.linksnap.repository;

import com.linksnap.linksnap.entity.Link;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Provides database operations for Link entities.
 */
@Repository
public interface LinkRepository extends JpaRepository<Link, Integer> {

    /**
     * Finds a link using its short code.
     *
     * @param shortCode generated short code
     * @return matching link, if found
     */
    Optional<Link> findByShortCode(String shortCode);

    /**
     * Checks whether a short code already exists.
     *
     * @param shortCode code to check
     * @return true if the code exists
     */
    boolean existsByShortCode(String shortCode);
}
