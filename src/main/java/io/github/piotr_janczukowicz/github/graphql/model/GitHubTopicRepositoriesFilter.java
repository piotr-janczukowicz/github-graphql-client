package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubTopicRepositoriesFilter(
        @Nullable List<GitHubRepositoryAffiliation> affiliations,
        @Nullable Boolean hasIssuesEnabled,
        @Nullable Boolean isLocked,
        @Nullable GitHubRepositoryOrder orderBy,
        @Nullable List<GitHubRepositoryAffiliation> ownerAffiliations,
        @Nullable GitHubRepositoryPrivacy privacy,
        @Nullable Boolean sponsorableOnly,
        @Nullable GitHubRepositoryVisibility visibility) {
    public GitHubTopicRepositoriesFilter {
        affiliations = ListUtils.copy(affiliations);
        ownerAffiliations = ListUtils.copy(ownerAffiliations);
    }
}
