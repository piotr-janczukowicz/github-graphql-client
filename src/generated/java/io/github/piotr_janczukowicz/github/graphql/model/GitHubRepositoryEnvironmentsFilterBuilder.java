package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryEnvironmentsFilterBuilder {

    private List<String> names;
    private GitHubEnvironments orderBy;
    private GitHubEnvironmentPinnedFilterField pinnedEnvironmentFilter;

    private GitHubRepositoryEnvironmentsFilterBuilder() {}

    public static GitHubRepositoryEnvironmentsFilterBuilder builder() {
        return new GitHubRepositoryEnvironmentsFilterBuilder();
    }

    public static GitHubRepositoryEnvironmentsFilterBuilder builder(final GitHubRepositoryEnvironmentsFilter from) {
        return new GitHubRepositoryEnvironmentsFilterBuilder()
                .names(from.names())
                .orderBy(from.orderBy())
                .pinnedEnvironmentFilter(from.pinnedEnvironmentFilter());
    }

    public GitHubRepositoryEnvironmentsFilterBuilder names(final List<String> names) {
        this.names = names;
        return this;
    }

    public GitHubRepositoryEnvironmentsFilterBuilder orderBy(final GitHubEnvironments orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryEnvironmentsFilterBuilder pinnedEnvironmentFilter(final GitHubEnvironmentPinnedFilterField pinnedEnvironmentFilter) {
        this.pinnedEnvironmentFilter = pinnedEnvironmentFilter;
        return this;
    }

    public GitHubRepositoryEnvironmentsFilter build() {
        return new GitHubRepositoryEnvironmentsFilter(names, orderBy, pinnedEnvironmentFilter);
    }
}
