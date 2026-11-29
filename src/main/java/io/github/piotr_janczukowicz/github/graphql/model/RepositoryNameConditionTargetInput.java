package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RepositoryNameConditionTargetInput(
        List<String> exclude,
        List<String> include,
        @Nullable Boolean protectedValue) {
    public RepositoryNameConditionTargetInput {
        exclude = ListUtils.copyOf(exclude, "exclude");
        include = ListUtils.copyOf(include, "include");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("exclude", exclude)
                .value("include", include)
                .value("protected", protectedValue)
                .build();
    }
}
