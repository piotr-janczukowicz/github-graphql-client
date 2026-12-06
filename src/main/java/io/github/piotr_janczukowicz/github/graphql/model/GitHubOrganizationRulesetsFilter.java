package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubOrganizationRulesetsFilter(
        @Nullable Boolean includeParents, @Nullable List<GitHubRepositoryRulesetTarget> targets) {
    public GitHubOrganizationRulesetsFilter {
        targets = ListUtils.copy(targets);
    }
}
