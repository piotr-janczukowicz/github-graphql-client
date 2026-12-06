package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRulesetFilterBuilder {

    private Boolean includeParents;

    private GitHubRepositoryRulesetFilterBuilder() {}

    public static GitHubRepositoryRulesetFilterBuilder builder() {
        return new GitHubRepositoryRulesetFilterBuilder();
    }

    public static GitHubRepositoryRulesetFilterBuilder builder(final GitHubRepositoryRulesetFilter from) {
        return new GitHubRepositoryRulesetFilterBuilder()
                .includeParents(from.includeParents());
    }

    public GitHubRepositoryRulesetFilterBuilder includeParents(final Boolean includeParents) {
        this.includeParents = includeParents;
        return this;
    }

    public GitHubRepositoryRulesetFilter build() {
        return new GitHubRepositoryRulesetFilter(includeParents);
    }
}
