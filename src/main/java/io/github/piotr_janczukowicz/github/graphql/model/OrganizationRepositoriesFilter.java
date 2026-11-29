package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record OrganizationRepositoriesFilter(
        @Nullable List<RepositoryAffiliation> affiliations,
        @Nullable Boolean hasIssuesEnabled,
        @Nullable Boolean isArchived,
        @Nullable Boolean isFork,
        @Nullable Boolean isLocked,
        @Nullable RepositoryOrder orderBy,
        @Nullable List<RepositoryAffiliation> ownerAffiliations,
        @Nullable RepositoryPrivacy privacy,
        @Nullable RepositoryVisibility visibility) {
    public OrganizationRepositoriesFilter {
        affiliations = ListUtils.copy(affiliations);
        ownerAffiliations = ListUtils.copy(ownerAffiliations);
    }
}
