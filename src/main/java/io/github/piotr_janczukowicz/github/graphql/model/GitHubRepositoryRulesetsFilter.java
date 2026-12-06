package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryRulesetsFilter(
        @Nullable Boolean includeParents, @Nullable List<GitHubRepositoryRulesetTarget> targets) {
    public GitHubRepositoryRulesetsFilter {
        targets = ListUtils.copy(targets);
    }
}
