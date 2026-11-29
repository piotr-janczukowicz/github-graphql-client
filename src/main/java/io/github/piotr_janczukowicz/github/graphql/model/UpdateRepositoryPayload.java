package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateRepositoryPayload(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable Boolean hasDiscussionsEnabled,
        @Nullable Boolean hasIssuesEnabled,
        @Nullable Boolean hasProjectsEnabled,
        @Nullable Boolean hasPullRequestsEnabled,
        @Nullable Boolean hasSponsorshipsEnabled,
        @Nullable Boolean hasWikiEnabled,
        @Nullable String homepageUrl,
        @Nullable IssueCreationPolicy issueCreationPolicy,
        @Nullable String name,
        @Nullable PullRequestCreationPolicy pullRequestCreationPolicy,
        String repositoryId,
        @Nullable Boolean template) {
    public UpdateRepositoryPayload {
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("hasDiscussionsEnabled", hasDiscussionsEnabled)
                .value("hasIssuesEnabled", hasIssuesEnabled)
                .value("hasProjectsEnabled", hasProjectsEnabled)
                .value("hasPullRequestsEnabled", hasPullRequestsEnabled)
                .value("hasSponsorshipsEnabled", hasSponsorshipsEnabled)
                .value("hasWikiEnabled", hasWikiEnabled)
                .value("homepageUrl", homepageUrl)
                .value("issueCreationPolicy", issueCreationPolicy, IssueCreationPolicy::value)
                .value("name", name)
                .value("pullRequestCreationPolicy", pullRequestCreationPolicy, PullRequestCreationPolicy::value)
                .value("repositoryId", repositoryId)
                .value("template", template)
                .build();
    }
}
