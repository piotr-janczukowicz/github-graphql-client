package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateMigrationSourceInput(
        @Nullable String accessToken,
        @Nullable String clientMutationId,
        @Nullable String githubPat,
        String name,
        String ownerId,
        GitHubMigrationSourceType type,
        @Nullable String url) {
    public GitHubCreateMigrationSourceInput {
        requireNonNull(name, "name");
        requireNonNull(ownerId, "ownerId");
        requireNonNull(type, "type");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code accessToken}, {@code githubPat} redacted
     */
    @Override
    public String toString() {
        return "GitHubCreateMigrationSourceInput[accessToken=<redacted>, clientMutationId=" + clientMutationId
                + ", githubPat=<redacted>, name=" + name + ", ownerId=" + ownerId + ", type=" + type + ", url=" + url
                + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("accessToken", accessToken)
                .value("clientMutationId", clientMutationId)
                .value("githubPat", githubPat)
                .value("name", name)
                .value("ownerId", ownerId)
                .value("type", type, GitHubMigrationSourceType::value)
                .value("url", url)
                .build();
    }
}
