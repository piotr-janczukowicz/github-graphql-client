package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryNameConditionTargetInput(
        List<String> exclude,
        List<String> include,
        @Nullable Boolean isProtected) {
    public GitHubRepositoryNameConditionTargetInput {
        exclude = ListUtils.copyOf(exclude, "exclude");
        include = ListUtils.copyOf(include, "include");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("exclude", exclude)
                .value("include", include)
                .value("protected", isProtected)
                .build();
    }
}
