package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubStartRepositoryMigrationInput(
        @Nullable String accessToken,
        @Nullable String clientMutationId,
        @Nullable Boolean continueOnError,
        @Nullable String gitArchiveUrl,
        @Nullable String githubPat,
        @Nullable Boolean lockSource,
        @Nullable String metadataArchiveUrl,
        String ownerId,
        String repositoryName,
        @Nullable Boolean skipReleases,
        String sourceId,
        String sourceRepositoryUrl,
        @Nullable String targetRepoVisibility) {
    public GitHubStartRepositoryMigrationInput {
        requireNonNull(ownerId, "ownerId");
        requireNonNull(repositoryName, "repositoryName");
        requireNonNull(sourceId, "sourceId");
        requireNonNull(sourceRepositoryUrl, "sourceRepositoryUrl");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code accessToken}, {@code githubPat} redacted
     */
    @Override
    public String toString() {
        return "GitHubStartRepositoryMigrationInput[accessToken=<redacted>, clientMutationId=" + clientMutationId
                + ", continueOnError=" + continueOnError + ", gitArchiveUrl=" + gitArchiveUrl
                + ", githubPat=<redacted>, lockSource=" + lockSource + ", metadataArchiveUrl=" + metadataArchiveUrl
                + ", ownerId=" + ownerId + ", repositoryName=" + repositoryName + ", skipReleases=" + skipReleases
                + ", sourceId=" + sourceId + ", sourceRepositoryUrl=" + sourceRepositoryUrl + ", targetRepoVisibility="
                + targetRepoVisibility + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("accessToken", accessToken)
                .value("clientMutationId", clientMutationId)
                .value("continueOnError", continueOnError)
                .value("gitArchiveUrl", gitArchiveUrl)
                .value("githubPat", githubPat)
                .value("lockSource", lockSource)
                .value("metadataArchiveUrl", metadataArchiveUrl)
                .value("ownerId", ownerId)
                .value("repositoryName", repositoryName)
                .value("skipReleases", skipReleases)
                .value("sourceId", sourceId)
                .value("sourceRepositoryUrl", sourceRepositoryUrl)
                .value("targetRepoVisibility", targetRepoVisibility)
                .build();
    }
}
