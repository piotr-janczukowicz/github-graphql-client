package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubBranchNamePatternParametersSelector {

    @Nullable String name();

    boolean negate();

    String operator();

    String pattern();
}
