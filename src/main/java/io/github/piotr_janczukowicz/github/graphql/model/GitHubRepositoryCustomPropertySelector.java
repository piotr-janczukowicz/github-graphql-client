package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryCustomPropertySelector {

    List<String> allowedValues();

    @Nullable GitHubCustomPropertyValue defaultValue();

    @Nullable String description();

    String id();

    String propertyName();

    @Nullable String regex();

    @Nullable Boolean requireExplicitValues();

    @Nullable Boolean required();

    <R extends @Nullable Object> R source(Function<GitHubCustomPropertySourceSelector, R> selection);

    GitHubCustomPropertyValueType valueType();

    GitHubRepositoryCustomPropertyValuesEditableBy valuesEditableBy();
}
