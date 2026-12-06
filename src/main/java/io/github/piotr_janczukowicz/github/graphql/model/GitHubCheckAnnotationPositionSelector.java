package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubCheckAnnotationPositionSelector {

    @Nullable Integer column();

    int line();
}
