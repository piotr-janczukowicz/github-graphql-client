package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubOrganizationRepositoriesFilter(
        @Nullable List<GitHubRepositoryAffiliation> affiliations,
        @Nullable Boolean hasIssuesEnabled,
        @Nullable Boolean isArchived,
        @Nullable Boolean isFork,
        @Nullable Boolean isLocked,
        @Nullable GitHubRepositoryOrder orderBy,
        @Nullable List<GitHubRepositoryAffiliation> ownerAffiliations,
        @Nullable GitHubRepositoryPrivacy privacy,
        @Nullable GitHubRepositoryVisibility visibility) {
    public GitHubOrganizationRepositoriesFilter {
        affiliations = ListUtils.copy(affiliations);
        ownerAffiliations = ListUtils.copy(ownerAffiliations);
    }
}
