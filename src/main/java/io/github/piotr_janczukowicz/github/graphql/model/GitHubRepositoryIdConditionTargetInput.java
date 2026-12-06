package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryIdConditionTargetInput(List<String> repositoryIds) {
    public GitHubRepositoryIdConditionTargetInput {
        repositoryIds = ListUtils.copyOf(repositoryIds, "repositoryIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("repositoryIds", repositoryIds).build();
    }
}
