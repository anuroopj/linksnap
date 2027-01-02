
package com.linksnap.linksnap.mapper;

import com.linksnap.linksnap.dto.LinkResponse;
import com.linksnap.linksnap.dto.LinkStatsResponse;
import com.linksnap.linksnap.entity.Link;

/**
 * Converts Link entities into response DTOs.
 */
public class LinkMapper {

    private LinkMapper() {
        // Prevent instantiation.
    }

    /**
     * Converts a Link entity into a creation response.
     */
    public static LinkResponse toResponse(Link link) {

        return new LinkResponse(
                link.getId(),
                link.getUrlOriginal(),
                link.getShortCode(),
                link.getClickCount(),
                link.getCreatedAt()
        );
    }

    /**
     * Converts a Link entity into a statistics response.
     */
    public static LinkStatsResponse toStatsResponse(Link link) {

        return new LinkStatsResponse(
                link.getUrlOriginal(),
                link.getShortCode(),
                link.getClickCount(),
                link.getCreatedAt()
        );
    }
}
