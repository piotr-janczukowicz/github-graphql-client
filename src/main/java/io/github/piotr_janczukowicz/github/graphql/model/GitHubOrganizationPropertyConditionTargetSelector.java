package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubOrganizationPropertyConditionTargetSelector {

    <R extends @Nullable Object> List<R> exclude(
            Function<GitHubOrganizationPropertyTargetDefinitionSelector, R> selection);

    <R extends @Nullable Object> List<R> include(
            Function<GitHubOrganizationPropertyTargetDefinitionSelector, R> selection);
}
