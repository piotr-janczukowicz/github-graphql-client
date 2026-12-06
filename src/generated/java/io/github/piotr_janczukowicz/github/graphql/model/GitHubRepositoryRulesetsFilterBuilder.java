package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRulesetsFilterBuilder {

    private Boolean includeParents;
    private List<GitHubRepositoryRulesetTarget> targets;

    private GitHubRepositoryRulesetsFilterBuilder() {}

    public static GitHubRepositoryRulesetsFilterBuilder builder() {
        return new GitHubRepositoryRulesetsFilterBuilder();
    }

    public static GitHubRepositoryRulesetsFilterBuilder builder(final GitHubRepositoryRulesetsFilter from) {
        return new GitHubRepositoryRulesetsFilterBuilder()
                .includeParents(from.includeParents())
                .targets(from.targets());
    }

    public GitHubRepositoryRulesetsFilterBuilder includeParents(final Boolean includeParents) {
        this.includeParents = includeParents;
        return this;
    }

    public GitHubRepositoryRulesetsFilterBuilder targets(final List<GitHubRepositoryRulesetTarget> targets) {
        this.targets = targets;
        return this;
    }

    public GitHubRepositoryRulesetsFilter build() {
        return new GitHubRepositoryRulesetsFilter(includeParents, targets);
    }
}
