package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationRulesetsFilterBuilder {

    private Boolean includeParents;
    private List<GitHubRepositoryRulesetTarget> targets;

    private GitHubOrganizationRulesetsFilterBuilder() {}

    public static GitHubOrganizationRulesetsFilterBuilder builder() {
        return new GitHubOrganizationRulesetsFilterBuilder();
    }

    public static GitHubOrganizationRulesetsFilterBuilder builder(final GitHubOrganizationRulesetsFilter from) {
        return new GitHubOrganizationRulesetsFilterBuilder()
                .includeParents(from.includeParents())
                .targets(from.targets());
    }

    public GitHubOrganizationRulesetsFilterBuilder includeParents(final Boolean includeParents) {
        this.includeParents = includeParents;
        return this;
    }

    public GitHubOrganizationRulesetsFilterBuilder targets(final List<GitHubRepositoryRulesetTarget> targets) {
        this.targets = targets;
        return this;
    }

    public GitHubOrganizationRulesetsFilter build() {
        return new GitHubOrganizationRulesetsFilter(includeParents, targets);
    }
}
