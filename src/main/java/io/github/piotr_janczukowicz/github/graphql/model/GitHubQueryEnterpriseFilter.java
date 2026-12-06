package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubQueryEnterpriseFilter(@Nullable String invitationToken) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code invitationToken} redacted
     */
    @Override
    public String toString() {
        return "GitHubQueryEnterpriseFilter[invitationToken=<redacted>]";
    }
}
