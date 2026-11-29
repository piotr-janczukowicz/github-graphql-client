package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RepositoryPropertyConditionTargetInput(
        List<PropertyTargetDefinitionInput> exclude, List<PropertyTargetDefinitionInput> include) {
    public RepositoryPropertyConditionTargetInput {
        exclude = ListUtils.copyOf(exclude, "exclude");
        include = ListUtils.copyOf(include, "include");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("exclude", exclude, PropertyTargetDefinitionInput::toVariable)
                .values("include", include, PropertyTargetDefinitionInput::toVariable)
                .build();
    }
}
