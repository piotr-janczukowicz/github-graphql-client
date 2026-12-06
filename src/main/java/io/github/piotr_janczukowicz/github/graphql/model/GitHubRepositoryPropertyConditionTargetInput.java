package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryPropertyConditionTargetInput(
        List<GitHubPropertyTargetDefinitionInput> exclude, List<GitHubPropertyTargetDefinitionInput> include) {
    public GitHubRepositoryPropertyConditionTargetInput {
        exclude = ListUtils.copyOf(exclude, "exclude");
        include = ListUtils.copyOf(include, "include");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("exclude", exclude, GitHubPropertyTargetDefinitionInput::toVariable)
                .values("include", include, GitHubPropertyTargetDefinitionInput::toVariable)
                .build();
    }
}
